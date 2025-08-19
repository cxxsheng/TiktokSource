package X;

import android.app.Activity;
import android.os.Bundle;
import com.ss.android.ugc.aweme.services.AsyncAVService;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.external.ui.IRecordService;
import com.ss.android.ugc.aweme.servicimpl.aicreation.queue.retry.AIGCRetryControllerImpl;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditPageSlideEffectMobModel;
import com.ss.android.ugc.aweme.shortvideo.model.AICreationModel;
import com.ss.android.ugc.aweme.shortvideo.model.AICreationRetryContext;
import com.ss.android.ugc.aweme.utils.FragmentBundleDataDelegateKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0GMx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C418640GMx {
    public static final void LIZ(boolean z, AICreationRetryContext aICreationRetryContext, C0GN1 c0gn1, C0GN5 c0gn5, final Activity activity, final EditPageSlideEffectMobModel editSlideModel, boolean z2) {
        if (z) {
            C0GN2 c0gn2 = new C0GN2(aICreationRetryContext, z2, c0gn1);
            Intrinsics.checkNotNullParameter(activity, "activity");
            Intrinsics.checkNotNullParameter(editSlideModel, "editSlideModel");
            C2268221DjV.LIZ().LJJLIL().getClass();
            AIGCRetryControllerImpl.LIZ.LJI(activity);
            if (c0gn2.LIZIZ) {
                c0gn2.LIZ.setKeyWords(CollectionsKt__CollectionsKt.emptyList());
            }
            C2249161Ctr c2249161CtrLJI = C2268221DjV.LIZ().LJI();
            Bundle bundle = new Bundle();
            FragmentBundleDataDelegateKt.put(bundle, "enter_from", c0gn2.LIZJ.LIZ);
            FragmentBundleDataDelegateKt.put(bundle, "force_dark", Boolean.TRUE);
            FragmentBundleDataDelegateKt.put(bundle, "aigc_create_way", c0gn2.LIZJ.LIZIZ);
            FragmentBundleDataDelegateKt.put(bundle, "shoot_way", c0gn2.LIZJ.LJ);
            FragmentBundleDataDelegateKt.put(bundle, "shoot_enter_from", c0gn2.LIZJ.LJFF);
            Boolean bool = Boolean.FALSE;
            FragmentBundleDataDelegateKt.put(bundle, "filter_multiple_styles", bool);
            FragmentBundleDataDelegateKt.put(bundle, "filter_new_pipelines", bool);
            FragmentBundleDataDelegateKt.put(bundle, "effect_id", c0gn2.LIZ.getEffectId());
            FragmentBundleDataDelegateKt.put(bundle, "preset_keywords", c0gn2.LIZ.getKeyWords());
            FragmentBundleDataDelegateKt.put(bundle, "retry_context", c0gn2.LIZ);
            c2249161CtrLJI.LIZIZ(activity, bundle, "//tools/ai_creation/add");
            return;
        }
        final C0GN4 c0gn4 = new C0GN4(aICreationRetryContext, c0gn1);
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(editSlideModel, "editSlideModel");
        IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).asyncService("AIGCRetry", new IExternalService.ServiceLoadCallback() { // from class: X.0GMw
            @Override // com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
            public final void onDismiss() {
                IExternalService.ServiceLoadCallback.DefaultImpls.onDismiss(this);
            }

            @Override // com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
            public final void onFailed() {
                IExternalService.ServiceLoadCallback.DefaultImpls.onFailed(this);
            }

            @Override // com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
            public final void onOK() {
                IExternalService.ServiceLoadCallback.DefaultImpls.onOK(this);
            }

            @Override // com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
            public final void onLoad(AsyncAVService service, long j) {
                Intrinsics.checkNotNullParameter(service, "service");
                AICreationModel aICreationModelLIZ = C417960GKh.LIZ(editSlideModel, c0gn4.LIZ);
                C2268221DjV.LIZ().LJJLIL().getClass();
                AIGCRetryControllerImpl.LIZ.LJI(activity);
                AICreationModel aICreationModelCopy = aICreationModelLIZ.copy(aICreationModelLIZ.isAICreationProp, aICreationModelLIZ.effect, aICreationModelLIZ.effectList, aICreationModelLIZ.keyword, aICreationModelLIZ.effectString, c0gn4.LIZIZ.LIZIZ, aICreationModelLIZ.fromPropId, aICreationModelLIZ.aiCreationEnterFrom, aICreationModelLIZ.presetMusic, aICreationModelLIZ.suiteEffectId, aICreationModelLIZ.aigcMobData, aICreationModelLIZ.aiType, aICreationModelLIZ.rawMediaList, aICreationModelLIZ.coverPath, aICreationModelLIZ.extra, aICreationModelLIZ.aigcFromGroupId, aICreationModelLIZ.fromScenario, aICreationModelLIZ.ugcLoraData, aICreationModelLIZ.aiEntrance, aICreationModelLIZ.loraModel, aICreationModelLIZ.multiPortraitModel, aICreationModelLIZ.aigcRecordParams, aICreationModelLIZ.loraPortraitPic, aICreationModelLIZ.aiCreationQueueInfo, aICreationModelLIZ.newPipelineData, aICreationModelLIZ.aigcInputResource, aICreationModelLIZ.forceDurationMS, aICreationModelLIZ.referenceImageInfoString, aICreationModelLIZ.initInsertTopMusic, aICreationModelLIZ.modelIdList, aICreationModelLIZ.backupEffect, aICreationModelLIZ.aigcGeneratedMode, aICreationModelLIZ.publishModelId, aICreationModelLIZ.publishModelPicPath, aICreationModelLIZ.infiniAvatarList, aICreationModelLIZ.aigcGenerateResourceType, aICreationModelLIZ.retryScene, aICreationModelLIZ.loraRetryContext, aICreationModelLIZ.aigcGenerateLivePhotoList, aICreationModelLIZ.unifyLoadingCover, aICreationModelLIZ.fusionToolsData);
                IRecordService iRecordServiceRecordService = service.uiService().recordService();
                C0GN1 c0gn12 = c0gn4.LIZIZ;
                String str = c0gn12.LIZLLL;
                IRecordService.DefaultImpls.startAiCreationPage$default(iRecordServiceRecordService, activity, aICreationModelCopy, c0gn12.LIZ, c0gn12.LJ, c0gn12.LJFF, str, null, null, null, null, null, null, null, null, null, false, null, false, null, null, null, null, null, null, null, 33554368, null);
            }
        });
    }
}
