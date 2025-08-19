package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.ss.android.ugc.aweme.aigc.IAIGCMobService;
import com.ss.android.ugc.aweme.aigc.model.AigcRefImageResource;
import com.ss.android.ugc.aweme.aigc.model.monitor.AigcMediaEnum;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AigcPromptStruct;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AICreationEditModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AIGCUgcFusionToolsData;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AigcMedia;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditPageSlideEffectMobModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModelKt;
import com.ss.android.ugc.aweme.shortvideo.editmodel.LoraAigcResource;
import com.ss.android.ugc.aweme.shortvideo.editmodel.UGCFusionAIIntentExtra;
import com.ss.android.ugc.aweme.shortvideo.editmodel.UGCFusionResultAlgorithmLabel;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniEditEffectData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0GJH, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C0GJH {
    public static final AIGCUgcFusionToolsData.ContentType LIZIZ(CreationData creationData) {
        InfiniEditEffectData editPageEffectData;
        EditPageSlideEffectMobModel editPageSlideEffectMobModel;
        Intrinsics.checkNotNullParameter(creationData, "<this>");
        InfiniPackData infiniPackData = (InfiniPackData) CollectionsKt___CollectionsKt.firstOrNull((List) creationData.getEditorData().getPackData());
        if (infiniPackData != null && (editPageEffectData = infiniPackData.getEditPageEffectData()) != null && (editPageSlideEffectMobModel = editPageEffectData.getEditPageSlideEffectMobModel()) != null) {
            return LIZ(editPageSlideEffectMobModel);
        }
        return null;
    }

    public static final Map<String, String> LIZLLL(EditPageSlideEffectMobModel editPageSlideEffectMobModel) {
        String value;
        String str;
        Intrinsics.checkNotNullParameter(editPageSlideEffectMobModel, "<this>");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        AICreationEditModel aiCreationEditModel = editPageSlideEffectMobModel.getAiCreationEditModel();
        if (aiCreationEditModel == null || (value = aiCreationEditModel.getAigcGenerateResourceType()) == null) {
            value = AigcMediaEnum.Image.getValue();
        }
        linkedHashMap.put("create_format", value);
        AIGCUgcFusionToolsData.ContentType contentTypeLIZ = LIZ(editPageSlideEffectMobModel);
        if (contentTypeLIZ != null) {
            if (contentTypeLIZ == AIGCUgcFusionToolsData.ContentType.Portrait) {
                str = "aigc_role";
            } else {
                str = "album_pic";
            }
        } else {
            str = "null";
        }
        linkedHashMap.put("aigc_create_role_type", str);
        linkedHashMap.putAll(LIZJ(editPageSlideEffectMobModel));
        return linkedHashMap;
    }

    public static final Map<String, String> LIZJ(EditPageSlideEffectMobModel editPageSlideEffectMobModel) {
        AIGCUgcFusionToolsData fusionToolsData;
        UGCFusionAIIntentExtra uGCFusionAIIntentExtra;
        UGCFusionResultAlgorithmLabel algorithmLabel;
        Map<String, String> algorithmLabelMobData;
        Map<String, String> algorithmLabelMobData2;
        Intrinsics.checkNotNullParameter(editPageSlideEffectMobModel, "<this>");
        AICreationEditModel aiCreationEditModel = editPageSlideEffectMobModel.getAiCreationEditModel();
        if (aiCreationEditModel != null && (fusionToolsData = aiCreationEditModel.getFusionToolsData()) != null) {
            UGCFusionResultAlgorithmLabel resultAlgorithmLabel = fusionToolsData.getResultAlgorithmLabel();
            if (resultAlgorithmLabel == null || (algorithmLabelMobData2 = resultAlgorithmLabel.getAlgorithmLabelMobData()) == null) {
                String aiAutoExtraInfo = fusionToolsData.getAiAutoExtraInfo();
                if (aiAutoExtraInfo == null || !StringExtKt.isNotNullOrEmpty(aiAutoExtraInfo) || (uGCFusionAIIntentExtra = (UGCFusionAIIntentExtra) GsonProtectorUtils.fromJson(C2317371Fga.LIZIZ, aiAutoExtraInfo, UGCFusionAIIntentExtra.class)) == null || (algorithmLabel = uGCFusionAIIntentExtra.getAlgorithmLabel()) == null || (algorithmLabelMobData = algorithmLabel.getAlgorithmLabelMobData()) == null) {
                    Map<String, String> mapEmptyMap = MapsKt__MapsKt.emptyMap();
                    if (mapEmptyMap != null) {
                        return mapEmptyMap;
                    }
                } else {
                    return algorithmLabelMobData;
                }
            } else {
                return algorithmLabelMobData2;
            }
        }
        return MapsKt__MapsKt.emptyMap();
    }

    public static final AIGCUgcFusionToolsData.ContentType LIZ(EditPageSlideEffectMobModel editPageSlideEffectMobModel) {
        AIGCUgcFusionToolsData.ContentType createObjectType;
        Effect effectLJJIIZI;
        List<AigcMedia> aigcInputResource;
        AIGCUgcFusionToolsData fusionToolsData;
        AIGCUgcFusionToolsData fusionToolsData2;
        AIGCUgcFusionToolsData fusionToolsData3;
        Intrinsics.checkNotNullParameter(editPageSlideEffectMobModel, "<this>");
        AICreationEditModel aiCreationEditModel = editPageSlideEffectMobModel.getAiCreationEditModel();
        AIGCUgcFusionToolsData.ContentType createObjectType2 = null;
        if (aiCreationEditModel != null && (fusionToolsData3 = aiCreationEditModel.getFusionToolsData()) != null) {
            createObjectType = fusionToolsData3.getCreateObjectType();
        } else {
            createObjectType = null;
        }
        if (createObjectType != null) {
            AICreationEditModel aiCreationEditModel2 = editPageSlideEffectMobModel.getAiCreationEditModel();
            if (aiCreationEditModel2 != null && (fusionToolsData2 = aiCreationEditModel2.getFusionToolsData()) != null) {
                createObjectType2 = fusionToolsData2.getCreateObjectType();
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("1 value:");
            sb.append(createObjectType2);
            C417920GKd.LJI("aigcUgcFusionContentType", StringBuilderCache.release(sb));
            return createObjectType2;
        }
        AICreationEditModel aiCreationEditModel3 = editPageSlideEffectMobModel.getAiCreationEditModel();
        if ((aiCreationEditModel3 == null || (fusionToolsData = aiCreationEditModel3.getFusionToolsData()) == null || !Intrinsics.areEqual(fusionToolsData.getNeedGenerateSticker(), Boolean.TRUE)) && (effectLJJIIZI = CreationReviewerExtKt.LJJIIZI(editPageSlideEffectMobModel)) != null) {
            if (!C418540GMn.LJJIJLIJ(effectLJJIIZI) && !C418540GMn.LJJJIL(effectLJJIIZI)) {
                if (EditReportModelKt.LIZLLL(effectLJJIIZI) || C418540GMn.LJJIJL(effectLJJIIZI)) {
                    AIGCUgcFusionToolsData.ContentType contentType = AIGCUgcFusionToolsData.ContentType.Medias;
                    C417920GKd.LJI("aigcUgcFusionContentType", "3 value:Medias");
                    return contentType;
                }
            } else {
                AIGCUgcFusionToolsData.ContentType contentType2 = AIGCUgcFusionToolsData.ContentType.Portrait;
                C417920GKd.LJI("aigcUgcFusionContentType", "2 value:Portrait");
                return contentType2;
            }
        }
        AICreationEditModel aiCreationEditModel4 = editPageSlideEffectMobModel.getAiCreationEditModel();
        if (aiCreationEditModel4 != null && (aigcInputResource = aiCreationEditModel4.getAigcInputResource()) != null && !aigcInputResource.isEmpty()) {
            AIGCUgcFusionToolsData.ContentType contentType3 = AIGCUgcFusionToolsData.ContentType.Medias;
            C417920GKd.LJI("aigcUgcFusionContentType", "4 value:Medias");
            return contentType3;
        }
        C417920GKd.LJI("aigcUgcFusionContentType", "5 value:null");
        return null;
    }

    public static final Map<String, String> LJ(CreationData creationData) {
        String value;
        String str;
        Map<String, String> mapEmptyMap;
        InfiniEditEffectData editPageEffectData;
        EditPageSlideEffectMobModel editPageSlideEffectMobModel;
        InfiniEditEffectData editPageEffectData2;
        EditPageSlideEffectMobModel editPageSlideEffectMobModel2;
        AICreationEditModel aiCreationEditModel;
        Intrinsics.checkNotNullParameter(creationData, "<this>");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        InfiniPackData infiniPackData = (InfiniPackData) CollectionsKt___CollectionsKt.firstOrNull((List) creationData.getEditorData().getPackData());
        if (infiniPackData == null || (editPageEffectData2 = infiniPackData.getEditPageEffectData()) == null || (editPageSlideEffectMobModel2 = editPageEffectData2.getEditPageSlideEffectMobModel()) == null || (((aiCreationEditModel = editPageSlideEffectMobModel2.getAiCreationEditModel()) == null || (value = aiCreationEditModel.getAigcGenerateResourceType()) == null) && (value = AigcMediaEnum.Image.getValue()) == null)) {
            value = AigcMediaEnum.Image.getValue();
        }
        linkedHashMap.put("create_format", value);
        AIGCUgcFusionToolsData.ContentType contentTypeLIZIZ = LIZIZ(creationData);
        if (contentTypeLIZIZ != null) {
            if (contentTypeLIZIZ == AIGCUgcFusionToolsData.ContentType.Portrait) {
                str = "aigc_role";
            } else {
                str = "album_pic";
            }
        } else {
            str = "null";
        }
        linkedHashMap.put("aigc_create_role_type", str);
        InfiniPackData infiniPackData2 = (InfiniPackData) CollectionsKt___CollectionsKt.firstOrNull((List) creationData.getEditorData().getPackData());
        if (infiniPackData2 == null || (editPageEffectData = infiniPackData2.getEditPageEffectData()) == null || (editPageSlideEffectMobModel = editPageEffectData.getEditPageSlideEffectMobModel()) == null || (mapEmptyMap = LIZJ(editPageSlideEffectMobModel)) == null) {
            mapEmptyMap = MapsKt__MapsKt.emptyMap();
        }
        linkedHashMap.putAll(mapEmptyMap);
        return linkedHashMap;
    }

    public static final void LJFF(CreationData creationData, boolean z) {
        InfiniEditEffectData editPageEffectData;
        EditPageSlideEffectMobModel editPageSlideEffectMobModel;
        String shootWay;
        List<LoraAigcResource> loraPortraitPic;
        boolean z2;
        Integer numValueOf;
        String strLJJ;
        String publishModelId;
        int size;
        boolean z3;
        Object obj;
        Object obj2;
        AIGCUgcFusionToolsData fusionToolsData;
        Object obj3;
        AIGCUgcFusionToolsData fusionToolsData2;
        Object obj4;
        AIGCUgcFusionToolsData fusionToolsData3;
        List<AigcRefImageResource> refImageResources;
        AIGCUgcFusionToolsData fusionToolsData4;
        List<AigcPromptStruct> highlightUgcPrompts;
        List<AigcMedia> aigcInputResource;
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        InfiniPackData infiniPackData = (InfiniPackData) CollectionsKt___CollectionsKt.firstOrNull((List) creationData.getEditorData().getPackData());
        if (infiniPackData != null && (editPageEffectData = infiniPackData.getEditPageEffectData()) != null && (editPageSlideEffectMobModel = editPageEffectData.getEditPageSlideEffectMobModel()) != null) {
            IAIGCMobService iAIGCMobServiceLJJLIIIJJIZ = C2268221DjV.LIZ().LJJLIIIJJIZ();
            String enterFrom = creationData.getEditReportModel().getEnterFrom();
            EditReportModel editReportModel = creationData.getEditReportModel();
            List<String> modelIdList = null;
            if (editReportModel != null) {
                shootWay = editReportModel.getShootWay();
            } else {
                shootWay = null;
            }
            AICreationEditModel aiCreationEditModel = editPageSlideEffectMobModel.getAiCreationEditModel();
            if (aiCreationEditModel != null) {
                loraPortraitPic = aiCreationEditModel.getLoraPortraitPic();
            } else {
                loraPortraitPic = null;
            }
            if (loraPortraitPic != null) {
                z2 = true;
            } else {
                z2 = false;
            }
            AICreationEditModel aiCreationEditModel2 = editPageSlideEffectMobModel.getAiCreationEditModel();
            if (aiCreationEditModel2 != null && (aigcInputResource = aiCreationEditModel2.getAigcInputResource()) != null) {
                numValueOf = Integer.valueOf(aigcInputResource.size());
            } else {
                numValueOf = null;
            }
            Effect effect = editPageSlideEffectMobModel.getEffect();
            if (effect != null) {
                strLJJ = C418540GMn.LJJ(effect);
            } else {
                strLJJ = null;
            }
            String aiEntrance = editPageSlideEffectMobModel.getAiEntrance();
            AICreationEditModel aiCreationEditModel3 = editPageSlideEffectMobModel.getAiCreationEditModel();
            if (aiCreationEditModel3 != null) {
                publishModelId = aiCreationEditModel3.getPublishModelId();
            } else {
                publishModelId = null;
            }
            AICreationEditModel aiCreationEditModel4 = editPageSlideEffectMobModel.getAiCreationEditModel();
            if (aiCreationEditModel4 != null) {
                modelIdList = aiCreationEditModel4.getModelIdList();
            }
            AICreationEditModel aiCreationEditModel5 = editPageSlideEffectMobModel.getAiCreationEditModel();
            if (aiCreationEditModel5 != null && (fusionToolsData4 = aiCreationEditModel5.getFusionToolsData()) != null && (highlightUgcPrompts = fusionToolsData4.getHighlightUgcPrompts()) != null) {
                size = highlightUgcPrompts.size();
            } else {
                size = 0;
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Map.Entry entry : ((LinkedHashMap) LIZLLL(editPageSlideEffectMobModel)).entrySet()) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
            AICreationEditModel aiCreationEditModel6 = editPageSlideEffectMobModel.getAiCreationEditModel();
            if (aiCreationEditModel6 != null && (fusionToolsData3 = aiCreationEditModel6.getFusionToolsData()) != null && (refImageResources = fusionToolsData3.getRefImageResources()) != null && refImageResources.isEmpty()) {
                z3 = true;
            } else {
                z3 = false;
            }
            String str = "0";
            if (z3) {
                obj = "0";
            } else {
                obj = ProfileManager.VERSION;
            }
            linkedHashMap.put("is_reference", obj);
            AICreationEditModel aiCreationEditModel7 = editPageSlideEffectMobModel.getAiCreationEditModel();
            if (aiCreationEditModel7 != null && (fusionToolsData2 = aiCreationEditModel7.getFusionToolsData()) != null) {
                if (!Intrinsics.areEqual(fusionToolsData2.isHelperWrite(), Boolean.TRUE)) {
                    obj4 = "0";
                } else {
                    obj4 = ProfileManager.VERSION;
                }
                linkedHashMap.put("is_help_write", obj4);
            }
            AICreationEditModel aiCreationEditModel8 = editPageSlideEffectMobModel.getAiCreationEditModel();
            if (aiCreationEditModel8 != null && (fusionToolsData = aiCreationEditModel8.getFusionToolsData()) != null) {
                if (!Intrinsics.areEqual(fusionToolsData.getNeedIntentDetect(), Boolean.TRUE) || !StringExtKt.isNotNullOrEmpty(fusionToolsData.getIntentWorkFlow())) {
                    obj3 = "0";
                } else {
                    obj3 = ProfileManager.VERSION;
                }
                linkedHashMap.put("is_modify", obj3);
            }
            if (!StringExtKt.isNotNullOrEmpty(C0GJP.LIZIZ())) {
                obj2 = "0";
            } else {
                obj2 = ProfileManager.VERSION;
            }
            linkedHashMap.put("is_have_role", obj2);
            if (z) {
                str = ProfileManager.VERSION;
            }
            linkedHashMap.put("is_success", str);
            iAIGCMobServiceLJJLIIIJJIZ.LJIIIZ(shootWay, enterFrom, strLJJ, Boolean.valueOf(z2), aiEntrance, modelIdList, numValueOf, publishModelId, size, linkedHashMap);
        }
    }
}
