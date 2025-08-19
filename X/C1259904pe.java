package X;

import android.view.View;
import android.view.ViewGroup;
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
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS527S0200000_2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.04pe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1259904pe {
    public static void LIZ(View view, Function1 onClick) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        final ALambdaS527S0200000_2 aLambdaS527S0200000_2 = new ALambdaS527S0200000_2(onClick, (Function1<? super View, Unit>) view, (View) 50);
        final long j = 500;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new View.OnClickListener(j, aLambdaS527S0200000_2) { // from class: X.04l0
            public final long a;
            public final Function0<Unit> b;
            public long c;

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                ViewEventTracker.onViewClick(view2);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view2);
                } else {
                    OperateMonitor.onClick(view2, ViewOnClickListenerC1231104l0.class.getName());
                    LIZ(this, view2);
                }
            }

            {
                Intrinsics.checkNotNullParameter(aLambdaS527S0200000_2, "callback");
                this.a = j;
                this.b = aLambdaS527S0200000_2;
            }

            public static void LIZ(ViewOnClickListenerC1231104l0 viewOnClickListenerC1231104l0, View view2) {
                String simpleName;
                viewOnClickListenerC1231104l0.getClass();
                if (view2 != null) {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    if (Math.abs(jCurrentTimeMillis - viewOnClickListenerC1231104l0.c) > viewOnClickListenerC1231104l0.a) {
                        viewOnClickListenerC1231104l0.c = jCurrentTimeMillis;
                        viewOnClickListenerC1231104l0.b.invoke();
                    }
                }
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(viewOnClickListenerC1231104l0.toString());
                        sb.append(',');
                        if (view2 == null) {
                            simpleName = null;
                        } else {
                            simpleName = view2.getClass().getSimpleName();
                        }
                        sb.append(simpleName);
                        sb.append(',');
                        sb.append(strLIZ);
                        C0XNL.LIZJ.LIZ(sb.toString());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.rel1.ut.RelationDebounceClickListener", "com_ss_android_ugc_aweme_relation_utils_RelationDebounceClickListener_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
    }

    public static void LIZIZ(View view, int i) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        if (view != null) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                if (i >= 0) {
                    marginLayoutParams.topMargin = i;
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, marginLayoutParams);
            }
        }
    }
}
