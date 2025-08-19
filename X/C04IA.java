package X;

import Y.ARunnableS41S1100000_2;
import android.app.Activity;
import android.text.TextUtils;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTransaction;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.MainThreadPostUtils;
import com.bytedance.android.live.core.utils.statusbar.StatusBarInfoType;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.room.RoomSession;
import com.bytedance.android.livesdk.config.LIVE_END_PAGE_DISABLE_SCREEN_ON;
import com.bytedance.android.livesdk.padutils.PadConfigUtils;
import com.bytedance.android.livesdk.room.data.LiveContext;
import com.bytedance.android.livesdk.room.state.RoomStateChangeLifecycle;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.utils.OrientationUtils;
import com.bytedance.android.livesdk.widget.ScreenShotShareDialog;
import com.bytedance.android.livesdkapi.service.IHostCommerceServiceLive;
import com.bytedance.android.logsdk.collect.NewOnScreenCaptureListener;
import com.bytedance.android.logsdk.collect.NewScreenCaptureHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.04IA, reason: invalid class name */
/* loaded from: classes23.dex */
public final class C04IA extends AbstractC1132304Og<LiveContext> {
    public boolean b;
    public ScreenShotShareDialog c;
    public C1116204Ib d;
    public C04IW e;
    public final C04ID f = new NewOnScreenCaptureListener() { // from class: X.04ID
        @Override // com.bytedance.android.logsdk.collect.NewOnScreenCaptureListener
        public final void onChange(final String str) {
            Activity activity;
            Fragment fragmentFindFragmentByTag;
            C04IA c04ia = this.LIZ;
            c04ia.getClass();
            if (!PadConfigUtils.LIZJ()) {
                C1130004Nj.LIZ(c04ia.d.LJIIZILJ, str);
                if ((!C1125304Lo.LIZ.getValue().booleanValue() && C04LL.LIZ.getValue().intValue() == 0) || (activity = c04ia.d.LJIIIZ) == null || activity.isFinishing() || str.contains("douyin_quick_screenshot") || TextUtils.isEmpty(str) || c04ia.b) {
                    return;
                }
                ScreenShotShareDialog screenShotShareDialog = c04ia.c;
                if (screenShotShareDialog != null && screenShotShareDialog.isShowing()) {
                    c04ia.c.dismissAllowingStateLoss();
                }
                if (c04ia.d.LJII.getFragmentManager() != null && (fragmentFindFragmentByTag = c04ia.d.LJII.getFragmentManager().findFragmentByTag("ScreenShotShareDialog")) != null) {
                    FragmentTransaction fragmentTransactionBeginTransaction = c04ia.d.LJII.getFragmentManager().beginTransaction();
                    fragmentTransactionBeginTransaction.remove(fragmentFindFragmentByTag);
                    fragmentTransactionBeginTransaction.commit();
                }
                RoomSession roomSession = c04ia.e.LIZLLL;
                if (roomSession != null && OrientationUtils.LJ(roomSession.LJII())) {
                    MainThreadPostUtils.LIZJ(new Runnable() { // from class: X.04KF
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            RxBus.LIZJ().LIZ(new C04NL(str));
                        }
                    }, 800L);
                    return;
                }
                IHostCommerceServiceLive iHostCommerceServiceLive = (IHostCommerceServiceLive) ServiceManager.getService(IHostCommerceServiceLive.class);
                if (iHostCommerceServiceLive != null && iHostCommerceServiceLive.isProductDetailPageExpanded()) {
                    return;
                }
                ARunnableS41S1100000_2 aRunnableS41S1100000_2 = new ARunnableS41S1100000_2(c04ia, str, 1);
                int iIntValue = C04LO.LIZ.getValue().intValue();
                if (iIntValue <= 0) {
                    aRunnableS41S1100000_2.run();
                } else {
                    c04ia.b = true;
                    MainThreadPostUtils.LIZJ(aRunnableS41S1100000_2, iIntValue);
                }
            }
        }
    };

    @Override // X.C04Q5
    public final LiveContext LIZIZ() {
        return null;
    }

    @Override // X.AbstractC1132304Og
    public final void LJIIJJI(C1116204Ib c1116204Ib) {
        this.d = c1116204Ib;
        this.e = (C04IW) c1116204Ib.LIZIZ("RoomDataConst_live_room_common_context");
    }

    @Override // X.AbstractC1132304Og
    public final void LJI(C1116204Ib c1116204Ib, C04JK c04jk) {
        Activity activity;
        if (LIVE_END_PAGE_DISABLE_SCREEN_ON.INSTANCE.getValue().booleanValue() && (activity = c1116204Ib.LJIIIZ) != null && activity.getWindow() != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(c1116204Ib.LJIIIZ.getWindow(), 128);
        }
        boolean z = C1503405np.LIZIZ;
        if (z && C1503405np.LIZJ) {
            C1503405np.LIZ = c1116204Ib.LIZLLL.getInt("live.intent.extra.DESIRED_TOP_SPACE_HEIGHT", 0);
            C071K.LIZJ.LIZ();
            C071K.LIZ(C1503405np.LIZ, StatusBarInfoType.STE_STATUSBAR_HEIGHT);
        }
        if (z && C1503405np.LIZJ && !((Boolean) c1116204Ib.LJIIZILJ.get("data_is_anchor", (String) Boolean.FALSE)).booleanValue()) {
            if (C1503405np.LIZJ()) {
                c1116204Ib.LJIIZILJ.lambda$put$1("interaction_layer_margin_top", Integer.valueOf(C1503405np.LIZ(c1116204Ib.LJIIIZ)));
                return;
            } else {
                c1116204Ib.LJIIZILJ.lambda$put$1("interaction_layer_margin_top", 0);
                return;
            }
        }
        c1116204Ib.LJIIZILJ.lambda$put$1("interaction_layer_margin_top", Integer.valueOf(c1116204Ib.LIZLLL.getInt("live.intent.extra.EXTRA_INTERACTION_LAYER_MARGIN_TOP", 0)));
    }

    @Override // X.AbstractC1132304Og
    public final void LJIIIIZZ(C1116204Ib context, RoomStateChangeLifecycle roomStateChangeLifecycle, C1128804Mx c1128804Mx) {
        if (roomStateChangeLifecycle == RoomStateChangeLifecycle.LIVE_PAGE_ON_VISIBLE && !PadConfigUtils.LIZJ() && C1125304Lo.LIZ.getValue().booleanValue()) {
            NewScreenCaptureHelper newScreenCaptureHelper = NewScreenCaptureHelper.INSTANCE;
            newScreenCaptureHelper.getClass();
            C441640HDj c441640HDj = NewScreenCaptureHelper.LIZ;
            if (C1125004Ll.LIZ.getValue().booleanValue()) {
                c441640HDj.LJ = c441640HDj.LIZLLL;
            } else {
                c441640HDj.LJ = c441640HDj.LIZJ;
            }
            NewScreenCaptureHelper.observers.put(context.LJIIIZ, this.f);
            newScreenCaptureHelper.registerScreenCaptureObserver(context.LJIIIZ);
        }
        if (roomStateChangeLifecycle == RoomStateChangeLifecycle.LIVE_PAGE_ON_IN_VISIBLE) {
            if (context.LJIIJ != null) {
                NewScreenCaptureHelper newScreenCaptureHelper2 = NewScreenCaptureHelper.INSTANCE;
                newScreenCaptureHelper2.getClass();
                C441640HDj c441640HDj2 = NewScreenCaptureHelper.LIZ;
                if (C1125004Ll.LIZ.getValue().booleanValue()) {
                    c441640HDj2.LJ = c441640HDj2.LIZLLL;
                } else {
                    c441640HDj2.LJ = c441640HDj2.LIZJ;
                }
                NewScreenCaptureHelper.observers.put(context.LJIIJ, null);
                newScreenCaptureHelper2.unRegisterScreenCaptureObserver(context.LJIIJ);
            }
            if (C277910Ao6.LIZ.getValue().booleanValue()) {
                HashMap map = new HashMap();
                map.put("rts_preload_state", String.valueOf(context.LIZLLL.getInt("rts_preload_state", -1)));
                map.put("slide_down", String.valueOf(context.LIZLLL.getInt("slide_down", -1)));
                map.put("enter_type", context.LIZLLL.getString("live.intent.extra.ENTER_TYPE", "null"));
                context.LIZLLL.putInt("rts_preload_state", 0);
                C2359291HGy.LIZLLL().sendLog("livesdk_rts_preload_state", map, new Object[0]);
            }
        }
        Intrinsics.checkNotNullParameter(context, "context");
    }
}
