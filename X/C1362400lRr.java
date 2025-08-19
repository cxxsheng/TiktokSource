package X;

import Y.AObjectS295S0100000_2;
import Y.AObjectS337S0200000_29;
import Y.AObjectS508S0100000_29;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.widget.CompoundButton;
import android.widget.FrameLayout;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.appcompat.widget.SwitchCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.group.impl.business.setting.util.GroupEntryLimitHelper;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import io.reactivex.disposables.Disposable;
import java.util.HashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lRr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1362400lRr extends FrameLayout {
    public final AppCompatTextView a;
    public final AppCompatImageView b;
    public final SwitchCompat c;
    public C1832960xgp d;
    public Function3<? super C1832960xgp, ? super String, ? super Function0<Unit>, Unit> e;
    public Function0<String> f;
    public Disposable g;
    public String h;
    public final C1362420lRt i;
    public final RunnableC1362410lRs j;

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        Disposable disposable = this.g;
        if (disposable != null) {
            disposable.dispose();
        }
    }

    public final void LIZ(final boolean z) {
        String str;
        C1832960xgp c1832960xgp = this.d;
        if (c1832960xgp != null) {
            if (z) {
                str = ProfileManager.VERSION;
            } else {
                str = "0";
            }
            Function3<? super C1832960xgp, ? super String, ? super Function0<Unit>, Unit> function3 = this.e;
            if (function3 != null) {
                function3.invoke(c1832960xgp, str, new Function0<Unit>() { // from class: X.0lDq
                    @Override // kotlin.jvm.functions.Function0
                    public final Unit invoke() {
                        String str2;
                        String str3 = this.a.h;
                        if (str3 != null) {
                            if (z) {
                                str2 = "on";
                            } else {
                                str2 = "off";
                            }
                            HashMap map = new HashMap();
                            map.put("conversation_id", str3);
                            map.put("to_value", str2);
                            C1866710yZG.LJFF("click_remove_expired_member_switch", map);
                        }
                        return Unit.INSTANCE;
                    }
                });
            }
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.gr.im.bu.set.ui.entrylimit.AutoRemoveExpiredVipSwitchView", "com_ss_android_ugc_aweme_im_group_impl_business_setting_ui_entrylimit_AutoRemoveExpiredVipSwitchView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v12, types: [X.0lRt] */
    /* JADX WARN: Type inference failed for: r0v13, types: [X.0lRs] */
    public C1362400lRr(final Context context) throws Throwable {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d1caf, this, true);
        this.a = (AppCompatTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.title);
        this.b = (AppCompatImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.u_h_res_0x7f0a8bb8);
        this.c = (SwitchCompat) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.zpa);
        this.i = new CompoundButton.OnCheckedChangeListener() { // from class: X.0lRt
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                String strInvoke;
                if (!z) {
                    this.a.LIZ(false);
                    return;
                }
                if (StringExtKt.isNotNullOrEmpty(this.a.h)) {
                    Disposable disposable = this.a.g;
                    if (disposable != null) {
                        disposable.dispose();
                    }
                    C1362400lRr c1362400lRr = this.a;
                    Context context2 = context;
                    String str = c1362400lRr.h;
                    if (str == null) {
                        str = "";
                    }
                    Function0<String> function0 = c1362400lRr.f;
                    if (function0 == null || (strInvoke = function0.invoke()) == null) {
                        strInvoke = "{}";
                    }
                    C1362400lRr c1362400lRr2 = this.a;
                    c1362400lRr.g = GroupEntryLimitHelper.LIZ(context2, str, strInvoke, new AObjectS508S0100000_29(c1362400lRr2, 5), new AObjectS337S0200000_29(compoundButton, c1362400lRr2, 1), new AObjectS295S0100000_2(context, 5));
                    return;
                }
                this.a.LIZ(true);
                IMLog2.LJIIJ(IMModuleTag.GROUP_SETTING, "AutoRemoveExpiredVipSwitchView click cid = null", null);
            }
        };
        this.j = new Runnable() { // from class: X.0lRs
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnCheckedChangeListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnCheckedChangeListener(this.a.c, null);
                this.a.c.setChecked(false);
                C1362400lRr c1362400lRr = this.a;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnCheckedChangeListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnCheckedChangeListener(c1362400lRr.c, c1362400lRr.i);
            }
        };
    }
}
