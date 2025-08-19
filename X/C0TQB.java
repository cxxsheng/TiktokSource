package X;

import Y.AConsumerS105S0100000_18;
import android.util.Log;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.aigc.AigcUgcFusionMainConfig;
import com.ss.android.ugc.aweme.aigc.utils.AigcFeedBackInput;
import com.ss.android.ugc.aweme.aigc.utils.AigcUgcFusionFeedbackUtil;
import com.ss.android.ugc.aweme.aigc.utils.IAigcFeedbackApi;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AICreationEditModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AICreationQueueInfo;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditPageSlideEffectMobModel;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import kotlin.Lazy;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS371S0000000_16;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TQB, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0TQB {
    public static final void LIZ(CreationData creationData, String enterFrom) {
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        LIZJ(enterFrom, CreationReviewerExtKt.LJJIFFI(creationData), creationData.getEditReportModel().getShootWay(), creationData.getEditContextModel().getCreationId());
    }

    public static final void LIZIZ(InterfaceC744940T3x creationData, String enterFrom) {
        AICreationEditModel aiCreationEditModel;
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        EditPageSlideEffectMobModel editPageSlideEffectMobModelRl = creationData.rl();
        if (editPageSlideEffectMobModelRl != null) {
            aiCreationEditModel = editPageSlideEffectMobModelRl.getAiCreationEditModel();
        } else {
            aiCreationEditModel = null;
        }
        LIZJ(enterFrom, aiCreationEditModel, creationData.getEditReportModel().getShootWay(), creationData.getEditContextModel().getCreationId());
    }

    public static final void LIZJ(String enterFrom, AICreationEditModel aICreationEditModel, String str, String str2) {
        String taskId;
        Effect backupEffect;
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        if (AigcUgcFusionMainConfig.LIZ() && aICreationEditModel != null) {
            if (aICreationEditModel.getFusionToolsData() != null || ((backupEffect = aICreationEditModel.getBackupEffect()) != null && C418540GMn.LJJJJL(backupEffect))) {
                AICreationQueueInfo aiCreationQueueInfo = aICreationEditModel.getAiCreationQueueInfo();
                if (aiCreationQueueInfo == null || (taskId = aiCreationQueueInfo.getTaskId()) == null) {
                    taskId = GeckoXAdapter.INVALID_BUCKET_ID;
                }
                if (str2 == null) {
                    str2 = "";
                }
                if (str == null) {
                    str = "";
                }
                C0TQF c0tqf = new C0TQF(taskId, str2, str);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("enterFrom:");
                sb.append(enterFrom);
                sb.append(" aigcUgcFusionFeedbackModel:");
                sb.append(c0tqf);
                C417920GKd.LJI("aigcUgcFusionFeedBack", StringBuilderCache.release(sb));
                Lazy lazy = AigcUgcFusionFeedbackUtil.LIZ;
                String json = GsonUtil.toJson(c0tqf);
                Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
                try {
                    ((IAigcFeedbackApi) AigcUgcFusionFeedbackUtil.LIZ.getValue()).aigcUgcFusionFeedback(new AigcFeedBackInput(enterFrom, json)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS105S0100000_18((Function1) AFLambdaS371S0000000_16.get$arr$(17), 1));
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.aig.ut.AigcUgcFusionFeedbackUtil", "aigcUgcFusionFeedback", "java/lang/Exception", ProfileManager.VERSION);
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("e:");
                    sb2.append(Log.getStackTraceString(e));
                    C417920GKd.LJI("aigcUgcFusionFeedback", StringBuilderCache.release(sb2));
                }
            }
        }
    }
}
