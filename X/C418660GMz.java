package X;

import android.app.Activity;
import androidx.lifecycle.LifecycleCoroutineScope;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AICreationEditModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AICreationQueueInfo;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditPageSlideEffectMobModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModelKt;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniEditEffectData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData;
import com.ss.android.ugc.aweme.shortvideo.model.AICreationRetryContext;
import com.ss.android.ugc.aweme.tools.infini.effect.ai.retry.RetryHandler$startLoraRetry$1;
import com.ss.android.ugc.aweme.tools.infini.effect.ai.retry.RetryManager;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0GMz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C418660GMz {
    public static final C0GN0 LJI = new C0GN0();
    public final Activity LIZ;
    public final LifecycleCoroutineScope LIZIZ;
    public final CreationData LIZJ;
    public final C416920GGh LIZLLL;
    public final C0GN6 LJ;
    public final C0GN1 LJFF;

    /* JADX WARN: Type inference failed for: r2v2, types: [X.0GN5] */
    /* JADX WARN: Type inference failed for: r2v5, types: [X.0GN3] */
    public final void LIZ() {
        InfiniEditEffectData editPageEffectData;
        EditPageSlideEffectMobModel editPageSlideEffectMobModel;
        Integer numValueOf;
        String retryScene;
        InfiniEditEffectData editPageEffectData2;
        EditPageSlideEffectMobModel editPageSlideEffectMobModel2;
        String taskId;
        String retryScene2;
        String effectId;
        Integer numValueOf2;
        AICreationQueueInfo aiCreationQueueInfo;
        String strLJIIJ;
        InfiniPackData infiniPackData = (InfiniPackData) CollectionsKt___CollectionsKt.firstOrNull((List) this.LIZJ.getEditorData().getPackData());
        if (infiniPackData != null && (editPageEffectData = infiniPackData.getEditPageEffectData()) != null && (editPageSlideEffectMobModel = editPageEffectData.getEditPageSlideEffectMobModel()) != null) {
            AICreationEditModel aiCreationEditModel = editPageSlideEffectMobModel.getAiCreationEditModel();
            if (aiCreationEditModel != null) {
                numValueOf = Integer.valueOf(aiCreationEditModel.getAigcType());
            } else {
                numValueOf = null;
            }
            Effect effect = editPageSlideEffectMobModel.getEffect();
            if ((effect == null || (strLJIIJ = C418540GMn.LJIIJ(effect)) == null || !EditReportModelKt.LJIIIIZZ(strLJIIJ)) && 0 == 0) {
                AICreationEditModel aiCreationEditModel2 = editPageSlideEffectMobModel.getAiCreationEditModel();
                if (aiCreationEditModel2 != null) {
                    retryScene = aiCreationEditModel2.getRetryScene();
                } else {
                    retryScene = null;
                }
                if (!Intrinsics.areEqual(retryScene, "custom_ugc_lora") && (numValueOf == null || (numValueOf.intValue() != 6 && numValueOf.intValue() != 4))) {
                    ?? r2 = new Object() { // from class: X.0GN5
                        public final void LIZ() {
                            this.LIZ.LJ.LIZIZ();
                        }
                    };
                    Object value = RetryManager.LIZIZ.getValue();
                    Activity activity = this.LIZ;
                    C416920GGh retryData = this.LIZLLL;
                    CreationData creationData = this.LIZJ;
                    C0GN1 mobParams = this.LJFF;
                    value.getClass();
                    Intrinsics.checkNotNullParameter(activity, "activity");
                    Intrinsics.checkNotNullParameter(retryData, "retryData");
                    Intrinsics.checkNotNullParameter(creationData, "creationData");
                    Intrinsics.checkNotNullParameter(mobParams, "mobParams");
                    InfiniPackData infiniPackData2 = (InfiniPackData) CollectionsKt___CollectionsKt.firstOrNull((List) creationData.getEditorData().getPackData());
                    if (infiniPackData2 == null || (editPageEffectData2 = infiniPackData2.getEditPageEffectData()) == null || (editPageSlideEffectMobModel2 = editPageEffectData2.getEditPageSlideEffectMobModel()) == null) {
                        return;
                    }
                    AICreationEditModel aiCreationEditModel3 = editPageSlideEffectMobModel2.getAiCreationEditModel();
                    if (aiCreationEditModel3 != null && (aiCreationQueueInfo = aiCreationEditModel3.getAiCreationQueueInfo()) != null) {
                        taskId = aiCreationQueueInfo.getTaskId();
                    } else {
                        taskId = null;
                    }
                    Effect effect2 = editPageSlideEffectMobModel2.getEffect();
                    AICreationEditModel aiCreationEditModel4 = editPageSlideEffectMobModel2.getAiCreationEditModel();
                    if (aiCreationEditModel4 != null) {
                        retryScene2 = aiCreationEditModel4.getRetryScene();
                    } else {
                        retryScene2 = null;
                    }
                    boolean zAreEqual = Intrinsics.areEqual(retryScene2, "create_ugc_effect");
                    if (effect2 != null) {
                        effectId = effect2.getEffectId();
                    } else {
                        effectId = null;
                    }
                    List<String> customizedKeywords = editPageSlideEffectMobModel2.getCustomizedKeywords();
                    if (customizedKeywords == null) {
                        customizedKeywords = CollectionsKt__CollectionsKt.emptyList();
                    }
                    AICreationRetryContext aICreationRetryContext = new AICreationRetryContext(taskId, creationData.getEditContextModel().getCreationId(), null, customizedKeywords, null, effectId, false, mobParams.LIZIZ);
                    C0GID c0gid = retryData.LIZJ;
                    if (c0gid == null || (numValueOf2 = Integer.valueOf(c0gid.LIZJ)) == null) {
                        return;
                    }
                    if (numValueOf2.intValue() == 2) {
                        editPageSlideEffectMobModel2.setAigcCreateWay(mobParams.LIZIZ);
                        creationData.getEditReportModel().setEnterFrom(C417700GJh.LIZ(creationData.getEditReportModel().getEnterFrom()));
                        r2.LIZ();
                        return;
                    } else if (numValueOf2.intValue() == 4) {
                        C418640GMx.LIZ(zAreEqual, aICreationRetryContext, mobParams, r2, activity, editPageSlideEffectMobModel2, true);
                        return;
                    } else {
                        if (numValueOf2.intValue() != 3) {
                            return;
                        }
                        C418640GMx.LIZ(zAreEqual, aICreationRetryContext, mobParams, r2, activity, editPageSlideEffectMobModel2, false);
                        return;
                    }
                }
            }
            this.LIZIZ.launchWhenCreated(new RetryHandler$startLoraRetry$1(this, editPageSlideEffectMobModel, new C0GNA() { // from class: X.0GN3
                @Override // X.C0GNA
                public final void LIZIZ() {
                    this.LIZ.LJ.LIZIZ();
                }

                @Override // X.C0GNA
                public final void LIZ(C0GN7 uiStatus) {
                    Intrinsics.checkNotNullParameter(uiStatus, "uiStatus");
                    this.LIZ.LJ.LIZ(uiStatus);
                }
            }, null));
        }
    }

    public C418660GMz(Activity activity, LifecycleCoroutineScope lifeCycleScope, CreationData creationData, C416920GGh retryData, C0GN6 retryActionHandler, C0GN1 mobParams) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(lifeCycleScope, "lifeCycleScope");
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        Intrinsics.checkNotNullParameter(retryData, "retryData");
        Intrinsics.checkNotNullParameter(retryActionHandler, "retryActionHandler");
        Intrinsics.checkNotNullParameter(mobParams, "mobParams");
        this.LIZ = activity;
        this.LIZIZ = lifeCycleScope;
        this.LIZJ = creationData;
        this.LIZLLL = retryData;
        this.LJ = retryActionHandler;
        this.LJFF = mobParams;
    }
}
