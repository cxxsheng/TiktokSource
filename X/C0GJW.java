package X;

import com.ss.android.ugc.aweme.shortvideo.editmodel.AICreationEditModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AICreationQueueInfo;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AIGCUgcFusionToolsData;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AigcMedia;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditPageSlideEffectMobModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModelKt;
import com.ss.android.ugc.aweme.shortvideo.editmodel.UGCFusionPostProcessResource;
import com.ss.android.ugc.aweme.shortvideo.editmodel.UGCFusionResultAlgorithmLabel;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniEditEffectData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.ugc.aweme.creative.AigcLoraCoverImgModel;
import com.ss.ugc.aweme.creative.CoverImgModel;
import com.ss.ugc.aweme.creative.PublishModel;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0GJW, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C0GJW {
    public static final List<String> LIZLLL(CreationData creationData) {
        InfiniEditEffectData editPageEffectData;
        EditPageSlideEffectMobModel editPageSlideEffectMobModel;
        List<String> listListOf;
        List<String> rawMediaList;
        Intrinsics.checkNotNullParameter(creationData, "<this>");
        InfiniPackData infiniPackData = (InfiniPackData) CollectionsKt___CollectionsKt.firstOrNull((List) creationData.getEditorData().getPackData());
        if (infiniPackData != null && (editPageEffectData = infiniPackData.getEditPageEffectData()) != null && (editPageSlideEffectMobModel = editPageEffectData.getEditPageSlideEffectMobModel()) != null) {
            AICreationEditModel aiCreationEditModel = editPageSlideEffectMobModel.getAiCreationEditModel();
            if (aiCreationEditModel == null || (rawMediaList = aiCreationEditModel.getRawMediaList()) == null) {
                String aiCreationSelectedImgPath = editPageSlideEffectMobModel.getAiCreationSelectedImgPath();
                if (aiCreationSelectedImgPath != null && (listListOf = CollectionsKt__CollectionsJVMKt.listOf(aiCreationSelectedImgPath)) != null) {
                    return listListOf;
                }
            } else {
                return rawMediaList;
            }
        }
        return CollectionsKt__CollectionsKt.emptyList();
    }

    public static final String LIZ(CreationData creationData) {
        InfiniEditEffectData editPageEffectData;
        EditPageSlideEffectMobModel editPageSlideEffectMobModel;
        AICreationQueueInfo aiCreationQueueInfo;
        String savePath;
        String strLJ;
        CoverImgModel coverImgModel;
        AigcLoraCoverImgModel aigcLoraCoverImgModel;
        String aigcResultImg;
        Intrinsics.checkNotNullParameter(creationData, "<this>");
        InfiniPackData infiniPackData = (InfiniPackData) CollectionsKt___CollectionsKt.firstOrNull((List) creationData.getEditorData().getPackData());
        if (infiniPackData != null && (editPageEffectData = infiniPackData.getEditPageEffectData()) != null && (editPageSlideEffectMobModel = editPageEffectData.getEditPageSlideEffectMobModel()) != null) {
            AICreationEditModel aiCreationEditModel = editPageSlideEffectMobModel.getAiCreationEditModel();
            if (aiCreationEditModel == null || (strLJ = aiCreationEditModel.getCoverPath()) == null) {
                PublishModel publishModel = creationData.getPublishModel();
                if (publishModel != null && (coverImgModel = publishModel.getCoverImgModel()) != null && (aigcLoraCoverImgModel = coverImgModel.getAigcLoraCoverImgModel()) != null && (aigcResultImg = aigcLoraCoverImgModel.getAigcResultImg()) != null) {
                    return aigcResultImg;
                }
                AICreationEditModel aiCreationEditModel2 = editPageSlideEffectMobModel.getAiCreationEditModel();
                if (aiCreationEditModel2 == null || (aiCreationQueueInfo = aiCreationEditModel2.getAiCreationQueueInfo()) == null || (savePath = aiCreationQueueInfo.getSavePath()) == null || (strLJ = EditReportModelKt.LJ(savePath)) == null) {
                    return "";
                }
            }
            return strLJ;
        }
        return "";
    }

    public static final List<AigcMedia> LIZJ(CreationData creationData) {
        InfiniEditEffectData editPageEffectData;
        EditPageSlideEffectMobModel editPageSlideEffectMobModel;
        AICreationEditModel aiCreationEditModel;
        List<AigcMedia> asyncGeneratedResult;
        Intrinsics.checkNotNullParameter(creationData, "<this>");
        InfiniPackData infiniPackData = (InfiniPackData) CollectionsKt___CollectionsKt.firstOrNull((List) creationData.getEditorData().getPackData());
        if (infiniPackData != null && (editPageEffectData = infiniPackData.getEditPageEffectData()) != null && (editPageSlideEffectMobModel = editPageEffectData.getEditPageSlideEffectMobModel()) != null && (aiCreationEditModel = editPageSlideEffectMobModel.getAiCreationEditModel()) != null) {
            AICreationQueueInfo aiCreationQueueInfo = aiCreationEditModel.getAiCreationQueueInfo();
            if (aiCreationQueueInfo == null || (asyncGeneratedResult = aiCreationQueueInfo.getAsyncGeneratedResult()) == null) {
                List<AigcMedia> synGeneratedResult = aiCreationEditModel.getSynGeneratedResult();
                if (synGeneratedResult == null) {
                    List<AigcMedia> listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                    if (listEmptyList != null) {
                        return listEmptyList;
                    }
                } else {
                    return synGeneratedResult;
                }
            } else {
                return asyncGeneratedResult;
            }
        }
        return CollectionsKt__CollectionsKt.emptyList();
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:0x0095, code lost:
    
        if (kotlin.collections.CollectionsKt___CollectionsKt.contains(r6, r0) != false) goto L29;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.util.List<com.ss.android.ugc.aweme.shortvideo.editmodel.AigcMedia> LIZIZ(com.ss.android.ugc.aweme.shortvideo.infini.CreationData r16) {
        /*
            Method dump skipped, instructions count: 356
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0GJW.LIZIZ(com.ss.android.ugc.aweme.shortvideo.infini.CreationData):java.util.List");
    }

    public static final void LJFF(CreationData creationData, String coverPath) {
        InfiniEditEffectData editPageEffectData;
        EditPageSlideEffectMobModel editPageSlideEffectMobModel;
        AICreationEditModel aiCreationEditModel;
        Intrinsics.checkNotNullParameter(creationData, "<this>");
        Intrinsics.checkNotNullParameter(coverPath, "coverPath");
        InfiniPackData infiniPackData = (InfiniPackData) CollectionsKt___CollectionsKt.firstOrNull((List) creationData.getEditorData().getPackData());
        if (infiniPackData != null && (editPageEffectData = infiniPackData.getEditPageEffectData()) != null && (editPageSlideEffectMobModel = editPageEffectData.getEditPageSlideEffectMobModel()) != null && (aiCreationEditModel = editPageSlideEffectMobModel.getAiCreationEditModel()) != null) {
            aiCreationEditModel.setCoverPath(coverPath);
        }
    }

    public static final void LJI(CreationData creationData, List<String> watermarkPaths) {
        InfiniEditEffectData editPageEffectData;
        EditPageSlideEffectMobModel editPageSlideEffectMobModel;
        AICreationEditModel aiCreationEditModel;
        Intrinsics.checkNotNullParameter(creationData, "<this>");
        Intrinsics.checkNotNullParameter(watermarkPaths, "watermarkPaths");
        InfiniPackData infiniPackData = (InfiniPackData) CollectionsKt___CollectionsKt.firstOrNull((List) creationData.getEditorData().getPackData());
        if (infiniPackData != null && (editPageEffectData = infiniPackData.getEditPageEffectData()) != null && (editPageSlideEffectMobModel = editPageEffectData.getEditPageSlideEffectMobModel()) != null && (aiCreationEditModel = editPageSlideEffectMobModel.getAiCreationEditModel()) != null) {
            aiCreationEditModel.setRawMediaList(watermarkPaths);
        }
    }

    public static final void LJII(CreationData creationData, Effect effect) {
        InfiniEditEffectData editPageEffectData;
        EditPageSlideEffectMobModel editPageSlideEffectMobModel;
        AICreationEditModel aiCreationEditModel;
        AIGCUgcFusionToolsData fusionToolsData;
        Intrinsics.checkNotNullParameter(creationData, "<this>");
        Intrinsics.checkNotNullParameter(effect, "effect");
        InfiniPackData infiniPackData = (InfiniPackData) CollectionsKt___CollectionsKt.firstOrNull((List) creationData.getEditorData().getPackData());
        if (infiniPackData != null && (editPageEffectData = infiniPackData.getEditPageEffectData()) != null && (editPageSlideEffectMobModel = editPageEffectData.getEditPageSlideEffectMobModel()) != null && (aiCreationEditModel = editPageSlideEffectMobModel.getAiCreationEditModel()) != null && (fusionToolsData = aiCreationEditModel.getFusionToolsData()) != null) {
            C0GJI.LIZIZ(fusionToolsData, effect);
        }
    }

    public static final void LJIIIIZZ(CreationData creationData, Effect ugcEffect) {
        InfiniEditEffectData editPageEffectData;
        EditPageSlideEffectMobModel editPageSlideEffectMobModel;
        Intrinsics.checkNotNullParameter(creationData, "<this>");
        Intrinsics.checkNotNullParameter(ugcEffect, "ugcEffect");
        InfiniPackData infiniPackData = (InfiniPackData) CollectionsKt___CollectionsKt.firstOrNull((List) creationData.getEditorData().getPackData());
        if (infiniPackData != null && (editPageEffectData = infiniPackData.getEditPageEffectData()) != null && (editPageSlideEffectMobModel = editPageEffectData.getEditPageSlideEffectMobModel()) != null) {
            editPageSlideEffectMobModel.setEffect(ugcEffect);
            AICreationEditModel aiCreationEditModel = editPageSlideEffectMobModel.getAiCreationEditModel();
            if (aiCreationEditModel != null) {
                aiCreationEditModel.setBackupEffect(ugcEffect);
            }
            editPageSlideEffectMobModel.setCustomizedPropId(ugcEffect.getEffectId());
        }
    }

    public static final void LJIIIZ(CreationData creationData, UGCFusionResultAlgorithmLabel algorithmLabel) {
        InfiniEditEffectData editPageEffectData;
        EditPageSlideEffectMobModel editPageSlideEffectMobModel;
        AICreationEditModel aiCreationEditModel;
        AIGCUgcFusionToolsData fusionToolsData;
        Intrinsics.checkNotNullParameter(creationData, "<this>");
        Intrinsics.checkNotNullParameter(algorithmLabel, "algorithmLabel");
        InfiniPackData infiniPackData = (InfiniPackData) CollectionsKt___CollectionsKt.firstOrNull((List) creationData.getEditorData().getPackData());
        if (infiniPackData != null && (editPageEffectData = infiniPackData.getEditPageEffectData()) != null && (editPageSlideEffectMobModel = editPageEffectData.getEditPageSlideEffectMobModel()) != null && (aiCreationEditModel = editPageSlideEffectMobModel.getAiCreationEditModel()) != null && (fusionToolsData = aiCreationEditModel.getFusionToolsData()) != null) {
            fusionToolsData.setResultAlgorithmLabel(algorithmLabel);
        }
    }

    public static final void LJIIJ(CreationData creationData, List<UGCFusionPostProcessResource> ids) {
        InfiniEditEffectData editPageEffectData;
        EditPageSlideEffectMobModel editPageSlideEffectMobModel;
        AICreationEditModel aiCreationEditModel;
        AIGCUgcFusionToolsData fusionToolsData;
        Intrinsics.checkNotNullParameter(creationData, "<this>");
        Intrinsics.checkNotNullParameter(ids, "ids");
        InfiniPackData infiniPackData = (InfiniPackData) CollectionsKt___CollectionsKt.firstOrNull((List) creationData.getEditorData().getPackData());
        if (infiniPackData != null && (editPageEffectData = infiniPackData.getEditPageEffectData()) != null && (editPageSlideEffectMobModel = editPageEffectData.getEditPageSlideEffectMobModel()) != null && (aiCreationEditModel = editPageSlideEffectMobModel.getAiCreationEditModel()) != null && (fusionToolsData = aiCreationEditModel.getFusionToolsData()) != null) {
            fusionToolsData.setPostProcessResources(ids);
        }
    }

    public static final void LJ(CreationData creationData, String coverPath) {
        CoverImgModel coverImgModel;
        AigcLoraCoverImgModel aigcLoraCoverImgModel;
        Intrinsics.checkNotNullParameter(creationData, "<this>");
        Intrinsics.checkNotNullParameter(coverPath, "coverPath");
        creationData.getPublishModel().setCoverImagePath(coverPath);
        InfiniPackData infiniPackData = (InfiniPackData) CollectionsKt___CollectionsKt.firstOrNull((List) creationData.getEditorData().getPackData());
        if (infiniPackData != null) {
            infiniPackData.setCoverUrl(coverPath);
            if (infiniPackData.getAigcSetCoverBySelf() == null) {
                infiniPackData.setAigcSetCoverBySelf(Boolean.TRUE);
            }
        }
        PublishModel publishModel = creationData.getPublishModel();
        if (publishModel != null && (coverImgModel = publishModel.getCoverImgModel()) != null && (aigcLoraCoverImgModel = coverImgModel.getAigcLoraCoverImgModel()) != null) {
            aigcLoraCoverImgModel.setAigcResultImg(coverPath);
        }
    }
}
