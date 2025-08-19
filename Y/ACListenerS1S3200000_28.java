package Y;

import X.C0XNL;
import X.C1257830ijC;
import X.C1329170kaG;
import android.app.Activity;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.discover.model.TaskDetailLiteStruct;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;

/* loaded from: classes22.dex */
public class ACListenerS1S3200000_28 implements View.OnClickListener {
    public final int $t;
    public Object l3;
    public Object l4;
    public String s0;
    public String s1;
    public String s2;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.$t) {
            case 0:
                onClick$0(this, view);
                break;
            case 1:
                onClick$1(this, view);
                break;
        }
    }

    public static final void onClick$0(ACListenerS1S3200000_28 aCListenerS1S3200000_28, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$0(aCListenerS1S3200000_28, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS1S3200000_28.class.getName());
            LIZ$0(aCListenerS1S3200000_28, view);
        }
    }

    public static final void onClick$1(ACListenerS1S3200000_28 aCListenerS1S3200000_28, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$1(aCListenerS1S3200000_28, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS1S3200000_28.class.getName());
            LIZ$1(aCListenerS1S3200000_28, view);
        }
    }

    public static void LIZ$0(ACListenerS1S3200000_28 aCListenerS1S3200000_28, View view) {
        String simpleName;
        aCListenerS1S3200000_28.getClass();
        C1257830ijC.LIZ.LIZ().LJIILIIL((Activity) aCListenerS1S3200000_28.l3, aCListenerS1S3200000_28.s0, aCListenerS1S3200000_28.s1, aCListenerS1S3200000_28.s2, C1329170kaG.LIZ((TaskDetailLiteStruct) aCListenerS1S3200000_28.l4));
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS1S3200000_28.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com15.v.ela.ChallengeDescPopUpView$Companion$create$challengeDescPopUpView$1$1$1", "com_ss_android_ugc_aweme_commerce_challenge_impl_view_elasticlayer_ChallengeDescPopUpView$Companion$create$challengeDescPopUpView$1$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$1(ACListenerS1S3200000_28 aCListenerS1S3200000_28, View view) {
        String simpleName;
        aCListenerS1S3200000_28.getClass();
        C1257830ijC.LIZ.LIZ().LJIILIIL((Activity) aCListenerS1S3200000_28.l3, aCListenerS1S3200000_28.s0, aCListenerS1S3200000_28.s1, aCListenerS1S3200000_28.s2, C1329170kaG.LIZ((TaskDetailLiteStruct) aCListenerS1S3200000_28.l4));
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS1S3200000_28.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com15.v.ela.ChallengeDescPopUpView$Companion$setNationalLiteDescPopUpView$1$1$1", "com_ss_android_ugc_aweme_commerce_challenge_impl_view_elasticlayer_ChallengeDescPopUpView$Companion$setNationalLiteDescPopUpView$1$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public ACListenerS1S3200000_28(Activity activity, TaskDetailLiteStruct taskDetailLiteStruct, int i) {
        this.$t = i;
        this.l3 = activity;
        this.s0 = "MusicDetail";
        this.s1 = "task_platform";
        this.s2 = "music_detail";
        this.l4 = taskDetailLiteStruct;
    }

    public ACListenerS1S3200000_28(FragmentActivity fragmentActivity, TaskDetailLiteStruct taskDetailLiteStruct, int i) {
        this.$t = i;
        this.l3 = fragmentActivity;
        this.s0 = "StickerPropDetail";
        this.s1 = "task_platform";
        this.s2 = "prop_detail";
        this.l4 = taskDetailLiteStruct;
    }
}
