package X;

import android.view.View;
import androidx.appcompat.widget.ViewStubCompat;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.commerce_challenge_impl.duet.CommerceChallengeTaskDuetView;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0kQi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1323250kQi {
    public final ViewStubCompat LIZ;
    public CommerceChallengeTaskDuetView LIZIZ;

    public final boolean LIZ() throws Throwable {
        if (this.LIZIZ != null) {
            return true;
        }
        ViewStubCompat viewStubCompat = this.LIZ;
        if (viewStubCompat != null) {
            View viewLIZ = null;
            if (viewStubCompat.getParent() != null) {
                ViewStubCompat viewStubCompat2 = this.LIZ;
                if (viewStubCompat2 != null) {
                    viewLIZ = viewStubCompat2.LIZ();
                }
                Intrinsics.checkNotNull(viewLIZ, "null cannot be cast to non-null type com.ss.android.ugc.aweme.commerce_challenge_impl.duet.CommerceChallengeTaskDuetView");
                CommerceChallengeTaskDuetView commerceChallengeTaskDuetView = (CommerceChallengeTaskDuetView) viewLIZ;
                this.LIZIZ = commerceChallengeTaskDuetView;
                if (commerceChallengeTaskDuetView != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(commerceChallengeTaskDuetView, new View.OnClickListener() { // from class: X.04gQ
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            ViewEventTracker.onViewClick(view);
                            if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                                LIZ(this, view);
                            } else {
                                OperateMonitor.onClick(view, ViewOnClickListenerC1202704gQ.class.getName());
                                LIZ(this, view);
                            }
                        }

                        public static void LIZ(ViewOnClickListenerC1202704gQ viewOnClickListenerC1202704gQ, View view) {
                            String simpleName;
                            viewOnClickListenerC1202704gQ.getClass();
                            try {
                                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                    String strLIZ = v2.LIZ();
                                    StringBuilder sb = new StringBuilder();
                                    sb.append(System.currentTimeMillis());
                                    sb.append(",2,");
                                    sb.append(viewOnClickListenerC1202704gQ.toString());
                                    sb.append(',');
                                    if (view == null) {
                                        simpleName = null;
                                    } else {
                                        simpleName = view.getClass().getSimpleName();
                                    }
                                    sb.append(simpleName);
                                    sb.append(',');
                                    sb.append(strLIZ);
                                    C0XNL.LIZJ.LIZ(sb.toString());
                                }
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com15.due.ChallengeTaskDuetModule$inflateChallengeTaskDuetView$1", "com_ss_android_ugc_aweme_commerce_challenge_impl_duet_ChallengeTaskDuetModule$inflateChallengeTaskDuetView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                            }
                        }
                    });
                }
                return true;
            }
            return false;
        }
        return false;
    }

    public C1323250kQi(FragmentActivity fragmentActivity, ViewStubCompat viewStub) {
        Intrinsics.checkNotNullParameter(viewStub, "viewStub");
        if (fragmentActivity != null && !fragmentActivity.isFinishing()) {
            this.LIZ = viewStub;
        }
    }
}
