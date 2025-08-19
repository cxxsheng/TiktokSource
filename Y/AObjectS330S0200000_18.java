package Y;

import X.C0TH7;
import X.C0TKF;
import X.C2268221DjV;
import X.C545560LLb;
import X.InterfaceC765020Tsv;
import android.app.Activity;
import android.content.Intent;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.draft.PublishDraftManager;
import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.draft.model.DraftSaveFrom;
import com.ss.android.ugc.aweme.property.EnableLargeTransaction;
import com.ss.android.ugc.aweme.scheduler.PublishScheduler;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.publish.TitleSensitivityChecker;
import com.ss.android.ugc.aweme.shortvideo.ui.VideoPublishActivity;
import com.ss.android.ugc.tools.large.transaction.LargeTransaction;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes11.dex */
public class AObjectS330S0200000_18 implements Function0 {
    public final int $t;
    public Object l0;
    public Object l1;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            case 2:
                return invoke$2(this);
            case 3:
                return invoke$3(this);
            case 4:
                return invoke$4(this);
            case 5:
                return invoke$5(this);
            default:
                return null;
        }
    }

    public static final Object invoke$4(AObjectS330S0200000_18 aObjectS330S0200000_18) {
        C0TH7 c0th7 = (C0TH7) aObjectS330S0200000_18.l0;
        c0th7.getClass();
        c0th7.OV();
        return Unit.INSTANCE;
    }

    public static final Object invoke$0(AObjectS330S0200000_18 aObjectS330S0200000_18) {
        Activity activity = (Activity) aObjectS330S0200000_18.l0;
        InterfaceC765020Tsv interfaceC765020Tsv = (InterfaceC765020Tsv) aObjectS330S0200000_18.l1;
        if (activity.getClass() == interfaceC765020Tsv.LJIILLIIL().getVideoRecordActivityClass()) {
            return Boolean.valueOf(interfaceC765020Tsv.LJJLJLI().finishVideoRecordNewActivityCompat(activity));
        }
        return Boolean.FALSE;
    }

    public static final Object invoke$1(AObjectS330S0200000_18 aObjectS330S0200000_18) {
        InterfaceC765020Tsv interfaceC765020Tsv = (InterfaceC765020Tsv) aObjectS330S0200000_18.l0;
        Activity activity = (Activity) aObjectS330S0200000_18.l1;
        if (interfaceC765020Tsv.LJJLJLI().isRecordPageCompat(activity)) {
            return Boolean.valueOf(interfaceC765020Tsv.LJJLJLI().finishVideoRecordNewActivityCompat(activity));
        }
        return Boolean.FALSE;
    }

    public static final Object invoke$2(AObjectS330S0200000_18 aObjectS330S0200000_18) {
        String strLJJIJIIJI;
        AwemeDraft awemeDraft = (AwemeDraft) aObjectS330S0200000_18.l0;
        Object obj = aObjectS330S0200000_18.l1;
        if (awemeDraft != null) {
            strLJJIJIIJI = awemeDraft.LJJIJIIJI();
        } else {
            strLJJIJIIJI = null;
        }
        PublishDraftManager.LIZJ(obj, strLJJIJIIJI, "uploadFrames");
        if (!PublishScheduler.nextPublishTaskExist()) {
            C545560LLb.LIZJ.LJIIJ("OriginFramesUploader CleanRecordIntermediateFile");
            C2268221DjV.LIZ().LJIILLIIL().cleanInvalidIntermediateFile("publish_page");
        }
        return Unit.INSTANCE;
    }

    public static final Object invoke$3(AObjectS330S0200000_18 aObjectS330S0200000_18) {
        VideoPublishActivity videoPublishActivity = (VideoPublishActivity) aObjectS330S0200000_18.l0;
        Intent intent = (Intent) aObjectS330S0200000_18.l1;
        int i = VideoPublishActivity.f12579t;
        videoPublishActivity.getClass();
        if (EnableLargeTransaction.LIZ()) {
            LargeTransaction.LIZ.getClass();
            LargeTransaction.LJIIIIZZ(videoPublishActivity, intent, false);
        } else {
            GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(videoPublishActivity, intent);
        }
        return Unit.INSTANCE;
    }

    public static final Object invoke$5(AObjectS330S0200000_18 aObjectS330S0200000_18) {
        C0TH7 c0th7 = (C0TH7) aObjectS330S0200000_18.l0;
        TitleSensitivityChecker titleSensitivityChecker = (TitleSensitivityChecker) aObjectS330S0200000_18.l1;
        c0th7.getClass();
        Boolean bool = titleSensitivityChecker.LIZ;
        if (bool != null && bool.booleanValue()) {
            CreativeMonitorExperiment.LJII("tns_video_push_words_sh", new AObjectS309S0100000_18(c0th7, 4));
            C0TKF.LIZ(c0th7.getActivity(), titleSensitivityChecker, new AObjectS498S0100000_18(c0th7, 10), new AObjectS498S0100000_18(c0th7, 11));
            return null;
        }
        c0th7.vV();
        return null;
    }

    public AObjectS330S0200000_18(Object obj, Object obj2, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
    }

    public AObjectS330S0200000_18(Activity activity, InterfaceC765020Tsv interfaceC765020Tsv, int i) {
        this.$t = i;
        if (i != 0) {
            this.l0 = interfaceC765020Tsv;
            this.l1 = activity;
        } else {
            this.l0 = activity;
            this.l1 = interfaceC765020Tsv;
        }
    }

    public AObjectS330S0200000_18(C0TH7 c0th7, boolean z, DraftSaveFrom draftSaveFrom, Runnable runnable, int i) {
        this.$t = i;
        this.l0 = c0th7;
        this.l1 = runnable;
    }
}
