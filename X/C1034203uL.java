package X;

import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.03uL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C1034203uL {
    public static final boolean LIZ(C1034103uK c1034103uK) {
        Intrinsics.checkNotNullParameter(c1034103uK, "<this>");
        if (c1034103uK.LIZIZ != 0 || c1034103uK.LIZJ != 0) {
            return false;
        }
        return true;
    }

    public static final boolean LIZIZ(C1034103uK c1034103uK) {
        Intrinsics.checkNotNullParameter(c1034103uK, "<this>");
        if (c1034103uK.LIZIZ == 0 && c1034103uK.LIZJ == 0) {
            return true;
        }
        return false;
    }

    public static final void LIZJ(final long j, View view, final Function1 block) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        Intrinsics.checkNotNullParameter(block, "block");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new View.OnClickListener(j, block) { // from class: X.04kt
            public final long a;
            public final Function1<? super View, Unit> b;
            public long c;

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                ViewEventTracker.onViewClick(view2);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view2);
                } else {
                    OperateMonitor.onClick(view2, ViewOnClickListenerC1230404kt.class.getName());
                    LIZ(this, view2);
                }
            }

            {
                Intrinsics.checkNotNullParameter(block, "block");
                this.a = j;
                this.b = block;
            }

            public static void LIZ(ViewOnClickListenerC1230404kt viewOnClickListenerC1230404kt, View v) {
                viewOnClickListenerC1230404kt.getClass();
                Intrinsics.checkNotNullParameter(v, "v");
                long jCurrentTimeMillis = System.currentTimeMillis();
                if (jCurrentTimeMillis - viewOnClickListenerC1230404kt.c > viewOnClickListenerC1230404kt.a) {
                    viewOnClickListenerC1230404kt.c = jCurrentTimeMillis;
                    viewOnClickListenerC1230404kt.b.invoke(v);
                }
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        C0XNL.LIZJ.LIZ(System.currentTimeMillis() + ",2," + viewOnClickListenerC1230404kt.toString() + ',' + v.getClass().getSimpleName() + ',' + v2.LIZ());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.cam.coi.ali1.co.h.ThrottleClickListener", "com_ss_android_ugc_campaign_coin_alienation_core_helper_ThrottleClickListener_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
    }
}
