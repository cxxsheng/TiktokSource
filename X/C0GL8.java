package X;

import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.aicreation.lora.model.AICreationLoraCustomBusinessParams;
import com.ss.android.ugc.aweme.aigc.model.AiProfileModelResponse;
import com.ss.android.ugc.aweme.aigc.model.AigcRefImageResource;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.LoraUgcPrompt;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AIGCMobData;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AIGCUGCLORAData;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModel;
import com.ss.android.ugc.aweme.shortvideo.model.AICreationRetryContext;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0GL8, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C0GL8 extends C0GL4<Unit> {
    public final C2075607xv LIZIZ;
    public final ShortVideoContext LIZJ;

    public final void LIZ() {
        LoraUgcPrompt ugcPrompts;
        boolean zAreEqual;
        List<AigcRefImageResource> refImageResources;
        String aigcCreateWay;
        String shootWay;
        String shootEnterFrom;
        Integer numValueOf;
        String aiTabName;
        String strLJIIJ;
        EditReportModel editReportModel;
        EditReportModel editReportModel2;
        AiProfileModelResponse loraModel = this.LIZ.LIZJ.getLoraModel();
        AIGCUGCLORAData ugcLoraData = this.LIZ.LIZJ.getUgcLoraData();
        String aiCreatePage = null;
        if (ugcLoraData != null) {
            ugcPrompts = ugcLoraData.getUgcPrompts();
        } else {
            ugcPrompts = null;
        }
        AIGCUGCLORAData ugcLoraData2 = this.LIZ.LIZJ.getUgcLoraData();
        if (ugcLoraData2 != null) {
            zAreEqual = Intrinsics.areEqual(ugcLoraData2.getNeedGenerateSticker(), Boolean.TRUE);
        } else {
            zAreEqual = false;
        }
        C0GL0 c0gl0 = this.LIZ;
        boolean z = c0gl0.LJFF;
        Effect effect = c0gl0.LIZJ.getEffect();
        AIGCUGCLORAData ugcLoraData3 = this.LIZ.LIZJ.getUgcLoraData();
        if (ugcLoraData3 != null) {
            refImageResources = ugcLoraData3.getRefImageResources();
        } else {
            refImageResources = null;
        }
        AICreationLoraCustomBusinessParams aICreationLoraCustomBusinessParams = new AICreationLoraCustomBusinessParams(loraModel, ugcPrompts, refImageResources, zAreEqual, z, effect, null, false, null, this.LIZ.LIZJ.getMultiPortraitModel(), null, this.LIZ.LIZJ.getLoraRetryContext(), this.LIZ.LIZJ.getAigcGenerateResourceType(), 1408);
        SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(this.LIZ.LIZ, "//tools/ai_creation/add/lora/custom");
        smartRouteBuildRoute.withParam("is_internal", true);
        smartRouteBuildRoute.withParam("type", "lora_custom");
        Integer num = this.LIZIZ.LIZ;
        if (num != null) {
            smartRouteBuildRoute.withParam("top_margin", num.intValue());
        }
        AICreationRetryContext loraRetryContext = this.LIZ.LIZJ.getLoraRetryContext();
        if (loraRetryContext == null || (aigcCreateWay = loraRetryContext.getAigcCreateWay()) == null) {
            aigcCreateWay = this.LIZ.LIZJ.getAigcCreateWay();
        }
        smartRouteBuildRoute.withParam("aigc_create_way", aigcCreateWay);
        smartRouteBuildRoute.withParam("lora_custom_params", aICreationLoraCustomBusinessParams);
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
        smartRouteBuildRoute.withParam("key_short_video_context", this.LIZJ);
        AIGCUGCLORAData ugcLoraData4 = this.LIZ.LIZJ.getUgcLoraData();
        if (ugcLoraData4 != null) {
            aiTabName = ugcLoraData4.getAiTabName();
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
        smartRouteBuildRoute.open();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0GL8(C0GL0 commonData, C2075607xv bizData) {
        super(commonData);
        Intrinsics.checkNotNullParameter(commonData, "commonData");
        Intrinsics.checkNotNullParameter(bizData, "bizData");
        this.LIZIZ = bizData;
        this.LIZJ = commonData.LIZIZ;
    }
}
