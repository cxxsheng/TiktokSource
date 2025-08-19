package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.ss.android.ugc.aweme.aicreation.AICreationTaskInfo;
import com.ss.android.ugc.aweme.aicreation.AiGenerationTaskMediaEnum;
import com.ss.android.ugc.aweme.aicreation.ProcessType;
import com.ss.android.ugc.aweme.aigc.AIGCResourceMapKey;
import com.ss.android.ugc.aweme.aigc.LocalAigcProcessResponse;
import com.ss.android.ugc.aweme.aigc.LocalAigcResource;
import com.ss.android.ugc.aweme.aigc.model.AigcProcessResponseJson;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AigcMediaEnum;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AigcProcessResponse;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AigcProcessTaskInfoResponse;
import com.ss.android.ugc.aweme.port.in.common.model.AIGCServerResultFormat;
import com.ss.android.ugc.aweme.port.in.common.model.AigcQueryResponseJson;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AigcMedia;
import com.ss.android.ugc.aweme.shortvideo.editmodel.SaveLocalMedias;
import com.ss.android.ugc.aweme.shortvideo.editmodel.UGCFusionAIIntentExtra;
import com.ss.android.ugc.aweme.shortvideo.editmodel.UGCFusionPostProcessResource;
import com.ss.android.ugc.aweme.shortvideo.editmodel.UGCFusionResultAlgorithmLabel;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0GFf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C416640GFf implements C0GJ3 {
    public final AICreationTaskInfo LIZ;
    public final LocalAigcProcessResponse LIZIZ;
    public AiGenerationTaskMediaEnum LIZJ;

    @Override // X.C0GJ3
    public final AICreationTaskInfo LJI() {
        return this.LIZ;
    }

    @Override // X.C0GJ3
    public final ProcessType processType() {
        return ProcessType.MULTI_MODE;
    }

    @Override // X.C0GJ3
    public final Effect LIZ() {
        return this.LIZIZ.getPreloadPostFirstProcessEffect();
    }

    @Override // X.C0GJ3
    public final String LIZLLL() {
        return this.LIZIZ.getDownloadStaticFirstFramePath();
    }

    @Override // X.C0GJ3
    public final String LJFF() {
        return this.LIZIZ.getPublishLoraPicPath();
    }

    @Override // X.C0GJ3
    public final Effect LJIIIIZZ() {
        return this.LIZIZ.getDownloadUgcEffect();
    }

    @Override // X.C0GJ3
    public final String LIZIZ() {
        LocalAigcResource localAigcResource;
        List<LocalAigcResource> list = this.LIZIZ.getDownloadResourceMap().get(AIGCResourceMapKey.COVER_IMAGES);
        if (list != null && (localAigcResource = (LocalAigcResource) CollectionsKt___CollectionsKt.firstOrNull((List) list)) != null) {
            return localAigcResource.getPath();
        }
        return null;
    }

    @Override // X.C0GJ3
    public final UGCFusionResultAlgorithmLabel LIZJ() {
        AigcQueryResponseJson aigcQueryResponseJsonLJ;
        UGCFusionAIIntentExtra aiIntentExtra;
        AigcProcessTaskInfoResponse queryResponse = this.LIZIZ.getQueryResponse();
        if (queryResponse != null && (aigcQueryResponseJsonLJ = C416880GGd.LJ(queryResponse)) != null && (aiIntentExtra = aigcQueryResponseJsonLJ.getAiIntentExtra()) != null) {
            return aiIntentExtra.getAlgorithmLabel();
        }
        return null;
    }

    @Override // X.C0GJ3
    public final List<AigcMedia> LJIIJJI() {
        Map<String, List<AigcMedia>> mapLJIIIIZZ = C0GHQ.LJIIIIZZ(this.LIZIZ.getDownloadResourceMap());
        Intrinsics.checkNotNullParameter(mapLJIIIIZZ, "<this>");
        return CollectionsKt__IterablesKt.flatten(((LinkedHashMap) mapLJIIIIZZ).values());
    }

    @Override // X.C0GJ3
    public final boolean LJIIL() {
        Boolean needMultiSlotTemplate;
        AigcQueryResponseJson aigcQueryResponseJsonLJ;
        AigcProcessTaskInfoResponse queryResponse = this.LIZIZ.getQueryResponse();
        if (queryResponse != null && (aigcQueryResponseJsonLJ = C416880GGd.LJ(queryResponse)) != null) {
            needMultiSlotTemplate = aigcQueryResponseJsonLJ.getNeedMultiSlotTemplate();
        } else {
            needMultiSlotTemplate = null;
        }
        return C098S.LIZIZ(needMultiSlotTemplate);
    }

    @Override // X.C0GJ3
    public final List<UGCFusionPostProcessResource> LJ() {
        AigcQueryResponseJson aigcQueryResponseJsonLJ;
        String postProcessIdList;
        Object[] objArr;
        AigcProcessTaskInfoResponse queryResponse = this.LIZIZ.getQueryResponse();
        if (queryResponse == null || (aigcQueryResponseJsonLJ = C416880GGd.LJ(queryResponse)) == null || (postProcessIdList = aigcQueryResponseJsonLJ.getPostProcessIdList()) == null || (objArr = (Object[]) GsonProtectorUtils.fromJson(C2317371Fga.LIZIZ, postProcessIdList, UGCFusionPostProcessResource[].class)) == null) {
            return null;
        }
        return ArraysKt___ArraysKt.toList(objArr);
    }

    @Override // X.C0GJ3
    public final String LJII() {
        AigcProcessResponseJson aigcProcessResponseJsonLIZJ;
        AigcQueryResponseJson aigcQueryResponseJsonLJ;
        String effectExtra;
        AigcProcessTaskInfoResponse queryResponse = this.LIZIZ.getQueryResponse();
        if (queryResponse == null || (aigcQueryResponseJsonLJ = C416880GGd.LJ(queryResponse)) == null || (effectExtra = aigcQueryResponseJsonLJ.getEffectExtra()) == null) {
            AigcProcessResponse response = this.LIZIZ.getResponse();
            if (response != null && (aigcProcessResponseJsonLIZJ = C416880GGd.LIZJ(response)) != null) {
                return aigcProcessResponseJsonLIZJ.getEffectExtra();
            }
            return null;
        }
        return effectExtra;
    }

    @Override // X.C0GJ3
    public final String LJIIIZ() {
        AigcProcessResponseJson aigcProcessResponseJsonLIZJ;
        AigcQueryResponseJson aigcQueryResponseJsonLJ;
        String output;
        AigcProcessTaskInfoResponse queryResponse = this.LIZIZ.getQueryResponse();
        if (queryResponse == null || (aigcQueryResponseJsonLJ = C416880GGd.LJ(queryResponse)) == null || (output = aigcQueryResponseJsonLJ.getOutput()) == null) {
            AigcProcessResponse response = this.LIZIZ.getResponse();
            if (response != null && (aigcProcessResponseJsonLIZJ = C416880GGd.LIZJ(response)) != null) {
                return aigcProcessResponseJsonLIZJ.getOutput();
            }
            return null;
        }
        return output;
    }

    @Override // X.C0GJ3
    public final List<String> LJIILIIL() {
        List<LocalAigcResource> list = this.LIZIZ.getDownloadResourceMap().get(AIGCResourceMapKey.WATERMARK_IMAGES);
        if (list != null) {
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                String path = ((LocalAigcResource) it.next()).getPath();
                if (path == null) {
                    path = "";
                }
                arrayList.add(path);
            }
            return arrayList;
        }
        return CollectionsKt__CollectionsKt.emptyList();
    }

    @Override // X.C0GJ3
    public final AiGenerationTaskMediaEnum getMediaType() {
        AiGenerationTaskMediaEnum aiGenerationTaskMediaEnumLIZLLL;
        if (this.LIZJ == null) {
            AIGCServerResultFormat aIGCServerResultFormatLIZ = C0GHQ.LIZ(C0GHQ.LJIIIIZZ(this.LIZIZ.getDownloadResourceMap()));
            if (aIGCServerResultFormatLIZ == null || (aiGenerationTaskMediaEnumLIZLLL = C0GHQ.LIZLLL(aIGCServerResultFormatLIZ)) == null) {
                aiGenerationTaskMediaEnumLIZLLL = AiGenerationTaskMediaEnum.AiGenerationTaskMediaImage;
            }
            this.LIZJ = aiGenerationTaskMediaEnumLIZLLL;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("get mediaType: ");
        sb.append(this.LIZJ);
        C417920GKd.LIZLLL(StringBuilderCache.release(sb));
        AiGenerationTaskMediaEnum aiGenerationTaskMediaEnum = this.LIZJ;
        Intrinsics.checkNotNull(aiGenerationTaskMediaEnum);
        return aiGenerationTaskMediaEnum;
    }

    @Override // X.C0GJ3
    public final SaveLocalMedias LJIIJ() {
        ArrayList arrayList;
        ArrayList arrayList2;
        ArrayList arrayList3 = null;
        ArrayList arrayList4 = null;
        SaveLocalMedias saveLocalMedias = new SaveLocalMedias(null, null, null, null);
        List<LocalAigcResource> list = this.LIZIZ.getDownloadResourceMap().get(AIGCResourceMapKey.WATERMARK_IMAGES);
        if (list != null) {
            arrayList4 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                String path = ((LocalAigcResource) it.next()).getPath();
                if (path == null) {
                    path = "";
                }
                arrayList4.add(path);
            }
        }
        saveLocalMedias.setImagePaths(arrayList4);
        List<LocalAigcResource> list2 = this.LIZIZ.getDownloadResourceMap().get(AIGCResourceMapKey.WATERMARK_VIDEOS);
        if (list2 != null) {
            arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
            Iterator<T> it2 = list2.iterator();
            while (it2.hasNext()) {
                String path2 = ((LocalAigcResource) it2.next()).getPath();
                if (path2 == null) {
                    path2 = "";
                }
                arrayList.add(path2);
            }
        } else {
            arrayList = null;
        }
        saveLocalMedias.setVideoPaths(arrayList);
        List<LocalAigcResource> list3 = this.LIZIZ.getDownloadResourceMap().get(AIGCResourceMapKey.WATERMARK_LIVEPHOTOS);
        if (list3 != null) {
            ArrayList arrayList5 = new ArrayList();
            for (Object obj : list3) {
                if (((LocalAigcResource) obj).getMediaType() == AigcMediaEnum.AigcMediaImage) {
                    arrayList5.add(obj);
                }
            }
            arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList5, 10));
            Iterator it3 = arrayList5.iterator();
            while (it3.hasNext()) {
                String path3 = ((LocalAigcResource) it3.next()).getPath();
                if (path3 == null) {
                    path3 = "";
                }
                arrayList2.add(path3);
            }
        } else {
            arrayList2 = null;
        }
        saveLocalMedias.setLivePhotoImagePaths(arrayList2);
        List<LocalAigcResource> list4 = this.LIZIZ.getDownloadResourceMap().get(AIGCResourceMapKey.WATERMARK_LIVEPHOTOS);
        if (list4 != null) {
            ArrayList arrayList6 = new ArrayList();
            for (Object obj2 : list4) {
                if (((LocalAigcResource) obj2).getMediaType() == AigcMediaEnum.AigcMediaVideo) {
                    arrayList6.add(obj2);
                }
            }
            arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList6, 10));
            Iterator it4 = arrayList6.iterator();
            while (it4.hasNext()) {
                String path4 = ((LocalAigcResource) it4.next()).getPath();
                if (path4 == null) {
                    path4 = "";
                }
                arrayList3.add(path4);
            }
        }
        saveLocalMedias.setLivePhotoVideoPaths(arrayList3);
        return saveLocalMedias;
    }

    public C416640GFf(AICreationTaskInfo taskInfo, LocalAigcProcessResponse result) {
        Intrinsics.checkNotNullParameter(taskInfo, "taskInfo");
        Intrinsics.checkNotNullParameter(result, "result");
        this.LIZ = taskInfo;
        this.LIZIZ = result;
    }
}
