package X;

import Y.AObjectS112S1100000_44;
import Y.AObjectS166S0100000_29;
import android.content.Context;
import com.bytedance.android.ec.adapter.api.state.ECRoomState;
import com.bytedance.android.ec.core.hybrid.utils.ECMegaUrlDataUtils;
import com.bytedance.android.ec.core.monitor.ECExceptionMonitor;
import com.bytedance.android.ec.core.plugin.PluginResourcesKt;
import com.bytedance.android.ec.core.utils.EventBusWrapper;
import com.bytedance.android.ec.sdk.helper.ECAppInfoService;
import com.bytedance.android.ec.sdk.log.ECLogService;
import com.bytedance.android.livesdk.livecommerce.ab.ECLiveABUtils;
import com.bytedance.android.livesdk.livecommerce.dialog.ECEnterRoomCouponGrowDialog;
import com.bytedance.android.livesdk.livecommerce.dialog.ECExitRoomCouponGrowDialog;
import com.bytedance.android.livesdk.livecommerce.room.controller.ControllerCenter;
import com.bytedance.android.livesdk.livecommerce.room.coupon.AutoApplyCoupon;
import com.bytedance.android.livesdk.livecommerce.room.coupon.CouponEventRegisterHelper;
import com.bytedance.android.livesdk.livecommerce.room.coupon.CouponGrowProvider;
import com.bytedance.android.livesdk.livecommerce.room.coupon.ReferralCoupon;
import com.bytedance.android.livesdk.livecommerce.room.model.ShortTouchCouponMsgEvent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.lang.ref.WeakReference;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.json.JSONObject;

/* renamed from: X.1GlI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2345771GlI extends C0OXR {
    public static final /* synthetic */ int h = 0;
    public final C20596715bu c;
    public boolean d;
    public boolean e;
    public ECEnterRoomCouponGrowDialog f;
    public ECExitRoomCouponGrowDialog g;

    private final void LJJIJL() {
    }

    public final C0OWR LJJJI() {
        return null;
    }

    public final void LJJJJLL(C0OWR c0owr) {
    }

    public final ECEnterRoomCouponGrowDialog LJJIL() {
        return this.f;
    }

    public final ECExitRoomCouponGrowDialog LJJIZ() {
        return this.g;
    }

    @Override // X.C0OXR
    public void LJIIJ() {
        super.LJIIJ();
        LJJIJL();
    }

    @Override // X.C0OXR, X.InterfaceC2346611Gme
    public void onCreate() {
        super.onCreate();
        EventBusWrapper.register(this);
    }

    @Override // X.C0OXR, X.InterfaceC2346611Gme
    public void onDestroy() {
        super.onDestroy();
        EventBusWrapper.unregister(this);
    }

    @JvmStatic
    public static final C2345771GlI LJJIJIL() {
        return ControllerCenter.LIZJ(null, null).LJJIII();
    }

    private final boolean LJJIJLIJ() {
        if (ECLiveABUtils.INSTANCE.getECOM_DISABLE_LEGACY_LOAD_COUPON_LOGIC() && ECAppInfoService.INSTANCE.isAweme()) {
            return true;
        }
        return false;
    }

    private final String LJJJ() {
        String str;
        if (!LJIJ() || (str = LJIIL().get("preview_coupon_id")) == null) {
            return "";
        }
        return str;
    }

    @Override // X.C0OXR
    public void LJJIJIIJI() {
        super.LJJIJIIJI();
        C20596715bu c20596715bu = this.c;
        c20596715bu.LIZ = 1;
        c20596715bu.LIZLLL = null;
        WeakReference<InterfaceC1902420zUr<C20597215bz>> weakReference = c20596715bu.LIZIZ;
        if (weakReference != null) {
            weakReference.clear();
        }
        WeakReference<InterfaceC1902420zUr<C20597315c0>> weakReference2 = c20596715bu.LIZJ;
        if (weakReference2 != null) {
            weakReference2.clear();
        }
    }

    @Override // X.C0OXR, X.InterfaceC2346611Gme
    public void onDestroyView() {
        super.onDestroyView();
        try {
            CouponGrowProvider.LJFF.LJFF(LJJIIJZLJL(), true);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.li.liv.r.con2.bu.cou3", "odesv", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public final void LJJJJJL() {
        CouponGrowProvider couponGrowProvider = CouponGrowProvider.LJFF;
        couponGrowProvider.getClass();
        CouponGrowProvider.Companion.LIZ("levrom");
        try {
            ((LinkedHashMap) CouponGrowProvider.LJIIJ).clear();
            ((LinkedHashMap) couponGrowProvider.LIZIZ).clear();
            couponGrowProvider.LIZIZ();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.li.liv.r.cou.cou12", "olea1liv", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // X.C0OXR, X.InterfaceC2346611Gme
    public void onExitRoom() {
        super.onExitRoom();
        EventBusWrapper.unregister(this);
        this.d = false;
        this.e = false;
        try {
            CouponGrowProvider.LJFF.LJFF(LJJIIJZLJL(), true);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.li.liv.r.con2.bu.cou3", "oexiro", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public final void LJJJJ() {
        if (LJJIJLIJ()) {
            if (LJJ()) {
                CouponEventRegisterHelper.LIZ();
            }
            ECLogService.INSTANCE.tag("[CouponController]").i("disable legacy load coupon render logic");
        } else if (!this.d && LJJ()) {
            C2335031GLq value = LJIIJJI().ml1().getValue();
            if (Intrinsics.areEqual(LJJIFFI().getValue(), Boolean.TRUE)) {
                LJJJJI();
            } else {
                LJJIFFI().observe(value, new AObjectS166S0100000_29(this, 22));
            }
            this.d = true;
        }
    }

    public final void LJJJJI() {
        C2346411GmK c2346411GmKLJIIJJI = LJIIJJI();
        if (c2346411GmKLJIIJJI != null) {
            LJJIJ().LIZLLL(new C2347421Gnx(C2347521Go7.LIZ, PluginResourcesKt.pluginContext(LJIIIZ(), true), c2346411GmKLJIIJJI, LJJJ(), LJJIIJ().LJJII()));
        }
        C2346411GmK c2346411GmKLJIIJJI2 = LJIIJJI();
        if (c2346411GmKLJIIJJI2 != null) {
            LJJIJ().LJIIIZ(new C2347431Gny(C2347541Go9.LIZ, PluginResourcesKt.pluginContext(LJIIIZ(), true), c2346411GmKLJIIJJI2, LJJJ(), LJJIIJ().LJJII()));
        }
    }

    public final void LJJJJJ() {
        if (C624970OWm.LIZLLL()) {
            Context context = LJIIIZ();
            Map<String, String> ecomParams = LJIIL();
            String roomId = LJJIIJZLJL();
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(ecomParams, "ecomParams");
            Intrinsics.checkNotNullParameter(roomId, "roomId");
            CouponGrowProvider.Companion.LIZ("oacfgs");
            if (!ControllerCenter.LIZLLL(null, null).LJJJZ()) {
                CouponGrowProvider.Companion.LIZ("noln");
                return;
            }
            JSONObject jSONObjectOrNull = ECMegaUrlDataUtils.INSTANCE.toJSONObjectOrNull(ecomParams.get("enter_request"));
            boolean zLJ = CouponGrowProvider.Companion.LJ(jSONObjectOrNull);
            if (!zLJ) {
                CouponGrowProvider.Companion.LJI(context, jSONObjectOrNull, roomId, false, null);
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("hgc: ");
            sb.append(zLJ);
            CouponGrowProvider.Companion.LIZ(StringBuilderCache.release(sb));
        }
    }

    @Override // X.C0OXR, X.InterfaceC2346611Gme
    public void onWidgetLoadFinished() {
        C2346411GmK c2346411GmKLJIILLIIL;
        InterfaceC1702306eo<C2335031GLq> interfaceC1702306eoMl1;
        C2335031GLq value;
        super.onWidgetLoadFinished();
        if (!LJIIZILJ() && LJIJ()) {
            AutoApplyCoupon autoApplyCoupon = new AutoApplyCoupon(LJJIIZ(), LJIIIZ(), LJJIFFI());
            String str = autoApplyCoupon.LIZ.getEnterRoomParams().get("coupon_id");
            if (str != null && str.length() > 0 && (c2346411GmKLJIILLIIL = autoApplyCoupon.LIZLLL.LJIILLIIL()) != null && (interfaceC1702306eoMl1 = c2346411GmKLJIILLIIL.ml1()) != null && (value = interfaceC1702306eoMl1.getValue()) != null) {
                if (Intrinsics.areEqual(autoApplyCoupon.LIZJ.getValue(), Boolean.TRUE)) {
                    autoApplyCoupon.LIZ(str);
                } else {
                    autoApplyCoupon.LIZJ.observe(value, new AObjectS112S1100000_44(autoApplyCoupon, str, 0));
                }
            }
        }
        LJJJIL(false, LJIIIZ(), LJJIIZ());
        try {
            CouponGrowProvider.LJFF.LJ(LJIIIZ(), ECMegaUrlDataUtils.INSTANCE.toJSONObjectOrNull(LJIIL().get("enter_request")), LJJIIJZLJL(), true, LJJIIJ().LJJIJL());
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.liv.r.con2.bu.cou3", "owidlofin2", "java/lang/Exception", ProfileManager.VERSION);
            ECExceptionMonitor.ensureNotReachHere(e);
        }
    }

    public final void LJJJJL(ECEnterRoomCouponGrowDialog eCEnterRoomCouponGrowDialog) {
        this.f = eCEnterRoomCouponGrowDialog;
    }

    public final void LJJJJLI(ECExitRoomCouponGrowDialog eCExitRoomCouponGrowDialog) {
        this.g = eCExitRoomCouponGrowDialog;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2345771GlI(InterfaceC625260OXp roomResources) {
        super(roomResources);
        Intrinsics.checkNotNullParameter(roomResources, "roomResources");
        this.c = C560440Lrj.LIZ;
    }

    public final boolean LJJJJZ(boolean z) {
        try {
            if (LJJ()) {
                this.f = CouponGrowProvider.Companion.LJIIIIZZ(LJIIIZ(), z, LJIIL(), LJJIIJZLJL(), LJIJ(), LJJIIJ().LJJIJL());
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.li.liv.r.con2.bu.cou3", "senrocou1exp2di", "java/lang/Throwable", ProfileManager.VERSION);
            ECExceptionMonitor.ensureNotReachHere(th);
        }
        if (this.f != null) {
            return true;
        }
        return false;
    }

    @Subscribe
    public final void updateShortTouchCouponMsg(ShortTouchCouponMsgEvent event) {
        C2346411GmK c2346411GmKLIZ;
        InterfaceC1162704Zy<ShortTouchCouponMsgEvent> interfaceC1162704ZyQl1;
        Intrinsics.checkNotNullParameter(event, "event");
        if (LJJ() && LJJIJLIJ() && Intrinsics.areEqual(event.getRoomId(), LJIIJJI().pl1().getValue()) && (c2346411GmKLIZ = C2346551GmY.LIZ(null, false)) != null && (interfaceC1162704ZyQl1 = c2346411GmKLIZ.ql1()) != null) {
            interfaceC1162704ZyQl1.setValue(event);
        }
    }

    @JvmStatic
    public static final C2345771GlI LJJJJIZL(String str, String str2) {
        return ControllerCenter.LIZJ(str, str2).LJJIII();
    }

    public final boolean LJJJJZI(boolean z, Runnable runnable) {
        try {
            this.g = CouponGrowProvider.Companion.LJIIIZ(LJIIIZ(), z, LJIIL(), LJJIIJZLJL(), LJJIIJ().LJJIJL(), runnable);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.li.liv.r.con2.bu.cou3", "sexirocou1exp2di", "java/lang/Throwable", ProfileManager.VERSION);
            ECExceptionMonitor.ensureNotReachHere(th);
        }
        if (this.g != null) {
            return true;
        }
        return false;
    }

    @Override // X.C0OXR, X.InterfaceC2346611Gme
    public void onLiveFinished(Context context, ECRoomState eCRoomState) {
        super.onLiveFinished(context, eCRoomState);
        EventBusWrapper.unregister(this);
        if (eCRoomState != null && context != null) {
            LJJJIL(true, context, eCRoomState);
        }
        try {
            CouponGrowProvider couponGrowProvider = CouponGrowProvider.LJFF;
            String roomId = LJJIIJZLJL();
            couponGrowProvider.getClass();
            Intrinsics.checkNotNullParameter(roomId, "roomId");
            CouponGrowProvider.LJIIJ.remove(roomId);
            couponGrowProvider.LIZIZ.remove(roomId);
            if (couponGrowProvider.LIZJ.length() > 0 && Intrinsics.areEqual(couponGrowProvider.LIZJ, roomId)) {
                couponGrowProvider.LIZIZ();
            }
            ECEnterRoomCouponGrowDialog eCEnterRoomCouponGrowDialog = this.f;
            if (eCEnterRoomCouponGrowDialog != null) {
                eCEnterRoomCouponGrowDialog.closeDialog();
            }
            ECExitRoomCouponGrowDialog eCExitRoomCouponGrowDialog = this.g;
            if (eCExitRoomCouponGrowDialog != null) {
                eCExitRoomCouponGrowDialog.closeDialog();
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.li.liv.r.con2.bu.cou3", "olivfin2", "java/lang/Throwable", ProfileManager.VERSION);
        }
        LJJIJL();
    }

    private final void LJJJIL(boolean z, Context context, ECRoomState eCRoomState) {
        if (!this.e) {
            this.e = true;
            try {
                if (!LJIIZILJ()) {
                    ReferralCoupon.LIZIZ(eCRoomState, context, z);
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.liv.r.con2.bu.cou3", "han1shcou1bacflo1", "java/lang/Exception", ProfileManager.VERSION);
                ECExceptionMonitor.ensureNotReachHere(e);
            }
        }
    }
}
