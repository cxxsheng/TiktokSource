package X;

import android.app.Activity;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AiPortraitModelListResponse;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.LoraUgcPrompt;
import com.ss.android.ugc.aweme.services.AsyncAVService;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.external.ui.IRecordService;
import com.ss.android.ugc.aweme.servicimpl.aicreation.queue.retry.AIGCRetryControllerImpl;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AIGCUGCLORAData;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditPageSlideEffectMobModel;
import com.ss.android.ugc.aweme.shortvideo.model.AICreationModel;
import com.ss.android.ugc.aweme.shortvideo.model.AICreationRetryContext;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0GMy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C418650GMy {
    public final AICreationRetryContext LIZ;
    public final AiPortraitModelListResponse LIZIZ;
    public final Effect LIZJ;
    public final String LIZLLL;
    public final boolean LJ;
    public final boolean LJFF;
    public final C0GN1 LJI;

    public final void LIZ(final Activity activity, final EditPageSlideEffectMobModel editSlideModel) {
        String effectId;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(editSlideModel, "editSlideModel");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CustomLoraRetryFlow ");
        Effect effect = this.LIZJ;
        if (effect != null) {
            effectId = effect.getEffectId();
        } else {
            effectId = null;
        }
        sb.append(effectId);
        sb.append(' ');
        sb.append(this.LIZLLL);
        sb.append(" needCustomKeywords=");
        sb.append(this.LJ);
        sb.append(" clearUserInput=");
        sb.append(this.LJFF);
        StringBuilderCache.release(sb);
        IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).asyncService("AIGCRetry", new IExternalService.ServiceLoadCallback() { // from class: X.0GMv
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
                LoraUgcPrompt loraUgcPromptLJJIIZI;
                Intrinsics.checkNotNullParameter(service, "service");
                AICreationModel aICreationModelLIZ = C417960GKh.LIZ(editSlideModel, this.LIZ);
                C418650GMy c418650GMy = this;
                AICreationModel aICreationModelCopy = aICreationModelLIZ.copy(aICreationModelLIZ.isAICreationProp, aICreationModelLIZ.effect, aICreationModelLIZ.effectList, aICreationModelLIZ.keyword, aICreationModelLIZ.effectString, c418650GMy.LJI.LIZIZ, aICreationModelLIZ.fromPropId, aICreationModelLIZ.aiCreationEnterFrom, aICreationModelLIZ.presetMusic, aICreationModelLIZ.suiteEffectId, aICreationModelLIZ.aigcMobData, aICreationModelLIZ.aiType, aICreationModelLIZ.rawMediaList, aICreationModelLIZ.coverPath, aICreationModelLIZ.extra, aICreationModelLIZ.aigcFromGroupId, aICreationModelLIZ.fromScenario, aICreationModelLIZ.ugcLoraData, aICreationModelLIZ.aiEntrance, aICreationModelLIZ.loraModel, c418650GMy.LIZIZ, aICreationModelLIZ.aigcRecordParams, aICreationModelLIZ.loraPortraitPic, aICreationModelLIZ.aiCreationQueueInfo, aICreationModelLIZ.newPipelineData, aICreationModelLIZ.aigcInputResource, aICreationModelLIZ.forceDurationMS, aICreationModelLIZ.referenceImageInfoString, aICreationModelLIZ.initInsertTopMusic, aICreationModelLIZ.modelIdList, aICreationModelLIZ.backupEffect, aICreationModelLIZ.aigcGeneratedMode, aICreationModelLIZ.publishModelId, aICreationModelLIZ.publishModelPicPath, aICreationModelLIZ.infiniAvatarList, aICreationModelLIZ.aigcGenerateResourceType, aICreationModelLIZ.retryScene, aICreationModelLIZ.loraRetryContext, aICreationModelLIZ.aigcGenerateLivePhotoList, aICreationModelLIZ.unifyLoadingCover, aICreationModelLIZ.fusionToolsData);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("CustomLoraRetryFlow userTags:");
                Effect effect2 = aICreationModelCopy.getEffect();
                LoraUgcPrompt loraUgcPromptCopy = null;
                if (effect2 != null) {
                    loraUgcPromptLJJIIZI = C418540GMn.LJJIIZI(effect2);
                } else {
                    loraUgcPromptLJJIIZI = null;
                }
                sb2.append(loraUgcPromptLJJIIZI);
                StringBuilderCache.release(sb2);
                C418650GMy c418650GMy2 = this;
                if (c418650GMy2.LJFF) {
                    c418650GMy2.LIZ.setKeyWords(CollectionsKt__CollectionsKt.emptyList());
                    this.LIZ.setRefImageResources(null);
                    aICreationModelCopy.setKeyword(CollectionsKt__CollectionsKt.emptyList());
                    aICreationModelCopy.setReferenceImageInfoString(null);
                    AIGCUGCLORAData ugcLoraData = aICreationModelCopy.getUgcLoraData();
                    if (ugcLoraData != null) {
                        LoraUgcPrompt ugcPrompts = ugcLoraData.getUgcPrompts();
                        if (ugcPrompts != null) {
                            loraUgcPromptCopy = ugcPrompts.copy(CollectionsKt__CollectionsKt.emptyList(), ugcPrompts.negativePrompts);
                        }
                        ugcLoraData.setUgcPrompts(loraUgcPromptCopy);
                    }
                }
                C2268221DjV.LIZ().LJJLIL().getClass();
                AIGCRetryControllerImpl.LIZ.LJI(activity);
                IRecordService iRecordServiceRecordService = service.uiService().recordService();
                Activity activity2 = activity;
                C418650GMy c418650GMy3 = this;
                C0GN1 c0gn1 = c418650GMy3.LJI;
                IRecordService.DefaultImpls.startAiCreationPage$default(iRecordServiceRecordService, activity2, aICreationModelCopy, c0gn1.LIZ, c0gn1.LJ, c0gn1.LJFF, c0gn1.LIZLLL, null, null, null, null, null, null, null, null, null, false, null, c418650GMy3.LJ, null, null, null, null, null, null, null, 33423296, null);
            }
        });
    }

    public /* synthetic */ C418650GMy(AICreationRetryContext aICreationRetryContext, AiPortraitModelListResponse aiPortraitModelListResponse, Effect effect, String str, boolean z, C0GN1 c0gn1) {
        this(aICreationRetryContext, aiPortraitModelListResponse, effect, str, z, false, c0gn1);
    }

    public C418650GMy(AICreationRetryContext loraRetryContext, AiPortraitModelListResponse response, Effect effect, String str, boolean z, boolean z2, C0GN1 mobParams) {
        Intrinsics.checkNotNullParameter(loraRetryContext, "loraRetryContext");
        Intrinsics.checkNotNullParameter(response, "response");
        Intrinsics.checkNotNullParameter(mobParams, "mobParams");
        this.LIZ = loraRetryContext;
        this.LIZIZ = response;
        this.LIZJ = effect;
        this.LIZLLL = str;
        this.LJ = z;
        this.LJFF = z2;
        this.LJI = mobParams;
    }
}
