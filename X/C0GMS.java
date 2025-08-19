package X;

import android.os.Parcelable;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.aigc.AigcUgcFusionCreationToolThemeStyleColorEnable;
import com.ss.android.ugc.aweme.aigc.AigcUgcFusionMainConfig;
import com.ss.android.ugc.aweme.aigc.model.AICreationCheckResult;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AiPortraitModelListResponse;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AIGCMobData;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AIGCUGCLORAData;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AIGCUgcFusionToolsData;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModel;
import com.ss.android.ugc.aweme.shortvideo.model.AICreationRetryContext;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.io.Serializable;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0GMS, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C0GMS extends C0GL4<Unit> {
    public static final /* synthetic */ int LIZLLL = 0;
    public final C0GMU LIZIZ;
    public final ShortVideoContext LIZJ;

    static {
        new C0GMT();
    }

    public final void LIZ() {
        boolean zIsNightMode;
        String shootWay;
        String shootEnterFrom;
        Integer numValueOf;
        String aiTabName;
        String strLJIIJ;
        String aigcCreateWay;
        EditReportModel editReportModel;
        EditReportModel editReportModel2;
        if (AigcUgcFusionMainConfig.LIZ() && AigcUgcFusionCreationToolThemeStyleColorEnable.LIZ()) {
            zIsNightMode = TiktokSkinHelper.isNightMode();
        } else {
            zIsNightMode = true;
        }
        SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(this.LIZ.LIZ, "//tools/ai_creation/ugc_fusion_tools");
        AIGCUgcFusionToolsData fusionToolsData = this.LIZ.LIZJ.getFusionToolsData();
        String aiCreatePage = null;
        if (!(fusionToolsData instanceof Parcelable)) {
            fusionToolsData = null;
        }
        smartRouteBuildRoute.withParam("aigc_ugc_fusion_tools_data", (Parcelable) fusionToolsData);
        AICreationCheckResult aICreationCheckResult = this.LIZIZ.LIZ;
        if (!(aICreationCheckResult instanceof Parcelable)) {
            aICreationCheckResult = null;
        }
        smartRouteBuildRoute.withParam("aigc_ugc_fusion_tools_album_check_res", (Parcelable) aICreationCheckResult);
        smartRouteBuildRoute.withParam("key_short_video_context", this.LIZJ);
        Effect effect = this.LIZ.LIZJ.getEffect();
        if (!(effect instanceof Parcelable)) {
            effect = null;
        }
        smartRouteBuildRoute.withParam("ai_creation_queue_effect", (Parcelable) effect);
        AiPortraitModelListResponse multiPortraitModel = this.LIZ.LIZJ.getMultiPortraitModel();
        if (!(multiPortraitModel instanceof Parcelable)) {
            multiPortraitModel = null;
        }
        smartRouteBuildRoute.withParam("ai_creation_multi_lora_portrait_data", (Parcelable) multiPortraitModel);
        AICreationRetryContext loraRetryContext = this.LIZ.LIZJ.getLoraRetryContext();
        if (!(loraRetryContext instanceof Serializable)) {
            loraRetryContext = null;
        }
        smartRouteBuildRoute.withParam("retry_context", (Serializable) loraRetryContext);
        smartRouteBuildRoute.withParam("enter_from", this.LIZ.LJI);
        ShortVideoContext shortVideoContext = this.LIZJ;
        if (shortVideoContext != null && (editReportModel2 = shortVideoContext.getEditReportModel()) != null) {
            shootWay = editReportModel2.getShootWay();
        } else {
            shootWay = null;
        }
        smartRouteBuildRoute.withParam("shoot_way", shootWay);
        ShortVideoContext shortVideoContext2 = this.LIZJ;
        if (shortVideoContext2 != null && (editReportModel = shortVideoContext2.getEditReportModel()) != null) {
            shootEnterFrom = editReportModel.getShootEnterFrom();
        } else {
            shootEnterFrom = null;
        }
        smartRouteBuildRoute.withParam("shoot_enter_from", shootEnterFrom);
        ShortVideoContext shortVideoContext3 = this.LIZJ;
        if (shortVideoContext3 != null) {
            numValueOf = Integer.valueOf(shortVideoContext3.x2);
        } else {
            numValueOf = null;
        }
        smartRouteBuildRoute.withParam("shoot_mode", numValueOf);
        smartRouteBuildRoute.withParam("creation_id", this.LIZ.LIZLLL);
        AIGCUGCLORAData ugcLoraData = this.LIZ.LIZJ.getUgcLoraData();
        if (ugcLoraData != null) {
            aiTabName = ugcLoraData.getAiTabName();
        } else {
            aiTabName = null;
        }
        smartRouteBuildRoute.withParam("ai_creation_queue_tab_name", aiTabName);
        Effect effect2 = this.LIZ.LIZJ.getEffect();
        if (effect2 == null || (strLJIIJ = C418540GMn.LJIIJ(effect2)) == null) {
            strLJIIJ = "lora_ai_ugc";
        }
        smartRouteBuildRoute.withParam("aigc_type", strLJIIJ);
        AIGCMobData aigcMobData = this.LIZ.LIZJ.getAigcMobData();
        if (aigcMobData != null) {
            aiCreatePage = aigcMobData.getAiCreatePage();
        }
        smartRouteBuildRoute.withParam("ai_create_page", aiCreatePage);
        AICreationRetryContext loraRetryContext2 = this.LIZ.LIZJ.getLoraRetryContext();
        if (loraRetryContext2 == null || (aigcCreateWay = loraRetryContext2.getAigcCreateWay()) == null) {
            aigcCreateWay = this.LIZ.LIZJ.getAigcCreateWay();
        }
        smartRouteBuildRoute.withParam("aigc_create_way", aigcCreateWay);
        smartRouteBuildRoute.withParam("aigc_ugc_fusion_tools_generate_type", this.LIZ.LIZJ.getAigcGenerateResourceType());
        smartRouteBuildRoute.withParam("force_dark", zIsNightMode);
        smartRouteBuildRoute.open();
    }

    public /* synthetic */ C0GMS(C0GL0 c0gl0) {
        this(c0gl0, new C0GMU(null));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0GMS(C0GL0 commonData, C0GMU bizData) {
        super(commonData);
        Intrinsics.checkNotNullParameter(commonData, "commonData");
        Intrinsics.checkNotNullParameter(bizData, "bizData");
        this.LIZIZ = bizData;
        this.LIZJ = commonData.LIZIZ;
    }
}
