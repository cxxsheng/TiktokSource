package X;

import android.content.Context;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.aigc.model.AICreationLoraCustomBusinessReEnterOriginalParams;
import com.ss.android.ugc.aweme.aigc.model.AiProfileModelResponse;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AiPortraitModelListResponse;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.LoraUgcPrompt;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AIGCMobData;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AIGCUGCLORAData;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AIGCUgcFusionToolsData;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AigcMedia;
import com.ss.android.ugc.aweme.shortvideo.model.AICreationModel;
import com.ss.android.ugc.aweme.shortvideo.model.AICreationRetryContext;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0GL0, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C0GL0 {
    public static final /* synthetic */ int LJII = 0;
    public final Context LIZ;
    public final ShortVideoContext LIZIZ;
    public final AICreationModel LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final boolean LJFF;
    public final String LJI;

    static {
        new C0GL2();
    }

    public static C0GL0 LIZ(Context context, ShortVideoContext shortVideoContext, AICreationModel aiCreationModel, String creationId, String str, boolean z, String str2) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(aiCreationModel, "aiCreationModel");
        Intrinsics.checkNotNullParameter(creationId, "creationId");
        return new C0GL0(context, shortVideoContext, aiCreationModel, creationId, str, z, str2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0GL0)) {
            return false;
        }
        C0GL0 c0gl0 = (C0GL0) obj;
        return Intrinsics.areEqual(this.LIZ, c0gl0.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0gl0.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c0gl0.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c0gl0.LIZLLL) && Intrinsics.areEqual(this.LJ, c0gl0.LJ) && this.LJFF == c0gl0.LJFF && Intrinsics.areEqual(this.LJI, c0gl0.LJI);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        ShortVideoContext shortVideoContext = this.LIZIZ;
        int iHashCode2 = (((((iHashCode + (shortVideoContext == null ? 0 : shortVideoContext.hashCode())) * 31) + this.LIZJ.hashCode()) * 31) + this.LIZLLL.hashCode()) * 31;
        String str = this.LJ;
        int iHashCode3 = (((iHashCode2 + (str == null ? 0 : str.hashCode())) * 31) + (this.LJFF ? 1231 : 1237)) * 31;
        String str2 = this.LJI;
        return iHashCode3 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AIGCJumperCommonData(context=");
        sb.append(this.LIZ);
        sb.append(", shortVideoContext=");
        sb.append(this.LIZIZ);
        sb.append(", aiCreationModel=");
        sb.append(this.LIZJ);
        sb.append(", creationId=");
        sb.append(this.LIZLLL);
        sb.append(", styleId=");
        sb.append(this.LJ);
        sb.append(", needCustomKeywords=");
        sb.append(this.LJFF);
        sb.append(", forceEnterFrom=");
        sb.append(this.LJI);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public /* synthetic */ C0GL0(Context context, ShortVideoContext shortVideoContext, AICreationModel aICreationModel, String str, boolean z, int i) {
        this(context, shortVideoContext, aICreationModel, str, null, (i & 32) != 0 ? false : z, null);
    }

    public C0GL0(Context context, ShortVideoContext shortVideoContext, AICreationModel aiCreationModel, String creationId, String str, boolean z, String str2) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(aiCreationModel, "aiCreationModel");
        Intrinsics.checkNotNullParameter(creationId, "creationId");
        this.LIZ = context;
        this.LIZIZ = shortVideoContext;
        this.LIZJ = aiCreationModel;
        this.LIZLLL = creationId;
        this.LJ = str;
        this.LJFF = z;
        this.LJI = str2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static C0GL0 LIZJ(C0GL0 c0gl0, String str, Effect effect, String str2, String str3, LoraUgcPrompt loraUgcPrompt, String str4, List list, String str5, AiProfileModelResponse aiProfileModelResponse, AiPortraitModelListResponse aiPortraitModelListResponse, AIGCUgcFusionToolsData aIGCUgcFusionToolsData, boolean z, String str6, int i, int i2) {
        Context context;
        ShortVideoContext shortVideoContext;
        boolean zIsAICreationProp;
        List<String> keyword;
        String coverPath;
        List<AigcMedia> aigcInputResource;
        Boolean boolIsLoraUGC;
        Boolean needGenerateSticker;
        String lokiParamStr;
        Boolean fromCustomKeywords;
        Boolean hasRole;
        String aigcGeneratedMode;
        AICreationLoraCustomBusinessReEnterOriginalParams originalParams;
        String presetMusic;
        String aiEntrance;
        String aigcCreateWay;
        AIGCMobData aigcMobData;
        String referenceImageInfoString;
        List<String> modelIdList;
        Map<String, String> extra;
        String fromPropId;
        String aiCreationEnterFrom;
        String str7;
        AIGCUGCLORAData ugcLoraData;
        AIGCUGCLORAData ugcLoraData2;
        AIGCUGCLORAData ugcLoraData3;
        AIGCUGCLORAData ugcLoraData4;
        AIGCUGCLORAData ugcLoraData5;
        AIGCUGCLORAData ugcLoraData6;
        AIGCUGCLORAData ugcLoraData7;
        String str8 = str6;
        boolean z2 = z;
        AiProfileModelResponse loraModel = aiProfileModelResponse;
        Effect effect2 = effect;
        List refImageResources = list;
        String aiTabName = str4;
        AiPortraitModelListResponse multiPortraitModel = aiPortraitModelListResponse;
        AIGCUgcFusionToolsData fusionToolsData = aIGCUgcFusionToolsData;
        String effectList = str2;
        LoraUgcPrompt ugcPrompts = loraUgcPrompt;
        String aiType = str3;
        String aigcGenerateResourceType = str5;
        String str9 = str;
        AICreationRetryContext loraRetryContext = null;
        if ((i & 1) != 0) {
            context = c0gl0.LIZ;
        } else {
            context = null;
        }
        if ((i & 2) != 0) {
            shortVideoContext = c0gl0.LIZIZ;
        } else {
            shortVideoContext = null;
        }
        if ((i & 4) != 0) {
            str9 = c0gl0.LJ;
        }
        if ((i & 8) != 0) {
            zIsAICreationProp = c0gl0.LIZJ.isAICreationProp();
        } else {
            zIsAICreationProp = false;
        }
        if ((i & 16) != 0) {
            effect2 = c0gl0.LIZJ.getEffect();
        }
        if ((i & 32) != 0) {
            effectList = c0gl0.LIZJ.getEffectList();
        }
        if ((i & 64) != 0) {
            keyword = c0gl0.LIZJ.getKeyword();
        } else {
            keyword = null;
        }
        if ((i & 128) != 0) {
            aiType = c0gl0.LIZJ.getAiType();
        }
        if ((i & 256) != 0) {
            coverPath = c0gl0.LIZJ.getCoverPath();
        } else {
            coverPath = null;
        }
        if ((i & 512) != 0) {
            aigcInputResource = c0gl0.LIZJ.getAigcInputResource();
        } else {
            aigcInputResource = null;
        }
        if ((i & 1024) != 0 && (ugcLoraData7 = c0gl0.LIZJ.getUgcLoraData()) != null) {
            boolIsLoraUGC = ugcLoraData7.isLoraUGC();
        } else {
            boolIsLoraUGC = null;
        }
        if ((i & 2048) != 0 && (ugcLoraData6 = c0gl0.LIZJ.getUgcLoraData()) != null) {
            needGenerateSticker = ugcLoraData6.getNeedGenerateSticker();
        } else {
            needGenerateSticker = null;
        }
        if ((i & 4096) != 0) {
            AIGCUGCLORAData ugcLoraData8 = c0gl0.LIZJ.getUgcLoraData();
            if (ugcLoraData8 != null) {
                ugcPrompts = ugcLoraData8.getUgcPrompts();
            } else {
                ugcPrompts = null;
            }
        }
        if ((i & 8192) != 0) {
            AIGCUGCLORAData ugcLoraData9 = c0gl0.LIZJ.getUgcLoraData();
            if (ugcLoraData9 != null) {
                aiTabName = ugcLoraData9.getAiTabName();
            } else {
                aiTabName = null;
            }
        }
        if ((i & 16384) != 0 && (ugcLoraData5 = c0gl0.LIZJ.getUgcLoraData()) != null) {
            lokiParamStr = ugcLoraData5.getLokiParamStr();
        } else {
            lokiParamStr = null;
        }
        if ((32768 & i) != 0 && (ugcLoraData4 = c0gl0.LIZJ.getUgcLoraData()) != null) {
            fromCustomKeywords = ugcLoraData4.getFromCustomKeywords();
        } else {
            fromCustomKeywords = null;
        }
        if ((65536 & i) != 0 && (ugcLoraData3 = c0gl0.LIZJ.getUgcLoraData()) != null) {
            hasRole = ugcLoraData3.getHasRole();
        } else {
            hasRole = null;
        }
        if ((131072 & i) != 0 && (ugcLoraData2 = c0gl0.LIZJ.getUgcLoraData()) != null) {
            aigcGeneratedMode = ugcLoraData2.getAigcGeneratedMode();
        } else {
            aigcGeneratedMode = null;
        }
        if ((262144 & i) != 0) {
            AIGCUGCLORAData ugcLoraData10 = c0gl0.LIZJ.getUgcLoraData();
            if (ugcLoraData10 != null) {
                refImageResources = ugcLoraData10.getRefImageResources();
            } else {
                refImageResources = null;
            }
        }
        if ((524288 & i) != 0 && (ugcLoraData = c0gl0.LIZJ.getUgcLoraData()) != null) {
            originalParams = ugcLoraData.getOriginalParams();
        } else {
            originalParams = null;
        }
        if ((1048576 & i) != 0) {
            presetMusic = c0gl0.LIZJ.getPresetMusic();
        } else {
            presetMusic = null;
        }
        if ((2097152 & i) != 0) {
            aiEntrance = c0gl0.LIZJ.getAiEntrance();
        } else {
            aiEntrance = null;
        }
        if ((4194304 & i) != 0) {
            aigcCreateWay = c0gl0.LIZJ.getAigcCreateWay();
        } else {
            aigcCreateWay = null;
        }
        if ((8388608 & i) != 0) {
            aigcMobData = c0gl0.LIZJ.getAigcMobData();
        } else {
            aigcMobData = null;
        }
        if ((16777216 & i) != 0) {
            referenceImageInfoString = c0gl0.LIZJ.getReferenceImageInfoString();
        } else {
            referenceImageInfoString = null;
        }
        if ((33554432 & i) != 0) {
            aigcGenerateResourceType = c0gl0.LIZJ.getAigcGenerateResourceType();
        }
        if ((67108864 & i) != 0) {
            modelIdList = c0gl0.LIZJ.getModelIdList();
        } else {
            modelIdList = null;
        }
        if ((134217728 & i) != 0) {
            extra = c0gl0.LIZJ.getExtra();
        } else {
            extra = null;
        }
        if ((268435456 & i) != 0) {
            fromPropId = c0gl0.LIZJ.getFromPropId();
        } else {
            fromPropId = null;
        }
        if ((536870912 & i) != 0) {
            aiCreationEnterFrom = c0gl0.LIZJ.getAiCreationEnterFrom();
        } else {
            aiCreationEnterFrom = null;
        }
        if ((1073741824 & i) != 0) {
            loraModel = c0gl0.LIZJ.getLoraModel();
        }
        if ((i & Integer.MIN_VALUE) != 0) {
            str7 = c0gl0.LIZLLL;
        } else {
            str7 = null;
        }
        if ((i2 & 1) != 0) {
            multiPortraitModel = c0gl0.LIZJ.getMultiPortraitModel();
        }
        if ((i2 & 2) != 0) {
            loraRetryContext = c0gl0.LIZJ.getLoraRetryContext();
        }
        if ((i2 & 4) != 0) {
            fusionToolsData = c0gl0.LIZJ.getFusionToolsData();
        }
        if ((i2 & 8) != 0) {
            z2 = c0gl0.LJFF;
        }
        if ((i2 & 16) != 0) {
            str8 = c0gl0.LJI;
        }
        c0gl0.getClass();
        Context context2 = context;
        Intrinsics.checkNotNullParameter(context2, "context");
        String stickerId = effectList;
        Intrinsics.checkNotNullParameter(stickerId, "stickerId");
        List<String> keyword2 = keyword;
        Intrinsics.checkNotNullParameter(keyword2, "keyword");
        String creationId = str7;
        Intrinsics.checkNotNullParameter(creationId, "creationId");
        AICreationModel aICreationModel = c0gl0.LIZJ;
        AIGCUGCLORAData ugcLoraData11 = aICreationModel.getUgcLoraData();
        if (ugcLoraData11 == null) {
            ugcLoraData11 = new AIGCUGCLORAData(null, null, null, null, null, null, null, null, null, null, null, null, null, null, -1, null, null, null, null, null, null, null, null, null, null, null, null, null);
        }
        return LIZ(context, shortVideoContext, aICreationModel.copy(zIsAICreationProp, effect2, effectList, keyword, aICreationModel.effectString, aigcCreateWay, fromPropId, aiCreationEnterFrom, presetMusic, aICreationModel.suiteEffectId, aigcMobData, aiType, aICreationModel.rawMediaList, coverPath, extra, aICreationModel.aigcFromGroupId, aICreationModel.fromScenario, ugcLoraData11.copy(boolIsLoraUGC, needGenerateSticker, ugcPrompts, ugcLoraData11.queueBackground, ugcLoraData11.draftCover, ugcLoraData11.hasTriggeredAutoMusic, ugcLoraData11.isCreateRole, ugcLoraData11.inputWordCount, ugcLoraData11.keywordCount, aigcGeneratedMode, aiTabName, ugcLoraData11.originalPropId, lokiParamStr, ugcLoraData11.originalImagePath, ugcLoraData11.modelUserType, ugcLoraData11.postProcessEffect, ugcLoraData11.hasAppliedPostProcessEffect, fromCustomKeywords, ugcLoraData11.originalUgcPrompts, hasRole, ugcLoraData11.postResultPath, ugcLoraData11.postWatermarkResultPath, refImageResources, originalParams, ugcLoraData11.postFirstFramePath, ugcLoraData11.postProcessEffectUuid, ugcLoraData11.postProcessEffectRenderCacheString, ugcLoraData11.isPostProcessEffectExtraValid), aiEntrance, loraModel, multiPortraitModel, aICreationModel.aigcRecordParams, aICreationModel.loraPortraitPic, aICreationModel.aiCreationQueueInfo, aICreationModel.newPipelineData, aigcInputResource, aICreationModel.forceDurationMS, referenceImageInfoString, aICreationModel.initInsertTopMusic, modelIdList, aICreationModel.backupEffect, aICreationModel.aigcGeneratedMode, aICreationModel.publishModelId, aICreationModel.publishModelPicPath, aICreationModel.infiniAvatarList, aigcGenerateResourceType, aICreationModel.retryScene, loraRetryContext, aICreationModel.aigcGenerateLivePhotoList, aICreationModel.unifyLoadingCover, fusionToolsData), str7, str9, z2, str8);
    }
}
