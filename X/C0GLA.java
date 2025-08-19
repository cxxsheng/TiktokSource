package X;

import com.ss.android.ugc.aweme.aicreation.lora.model.AICreationLoraCreatePortraitOnly;
import com.ss.android.ugc.aweme.aicreation.lora.model.AICreationLoraCustomBusinessParams;
import com.ss.android.ugc.aweme.aigc.model.AigcRefImageResource;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.LoraUgcPrompt;
import com.ss.android.ugc.aweme.services.external.IAIGCLoraService;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AIGCUGCLORAData;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModel;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0GLA, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C0GLA extends C0GL4<Unit> {
    public final void LIZ() {
        LoraUgcPrompt ugcPrompts;
        boolean zAreEqual;
        String strLJIIJ;
        String shootWay;
        EditReportModel editReportModel;
        String strLJIIJ2;
        AIGCUGCLORAData ugcLoraData = this.LIZ.LIZJ.getUgcLoraData();
        List<AigcRefImageResource> refImageResources = null;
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
        }
        AICreationLoraCustomBusinessParams aICreationLoraCustomBusinessParams = new AICreationLoraCustomBusinessParams(null, ugcPrompts, refImageResources, zAreEqual, z, effect, null, false, null, this.LIZ.LIZJ.getMultiPortraitModel(), null, this.LIZ.LIZJ.getLoraRetryContext(), this.LIZ.LIZJ.getAigcGenerateResourceType(), 1408);
        String str = "lora_ai_ugc";
        if (this.LIZ.LJFF) {
            C0GL0 c0gl02 = this.LIZ;
            Effect effect2 = c0gl02.LIZJ.getEffect();
            if (effect2 != null && (strLJIIJ2 = C418540GMn.LJIIJ(effect2)) != null) {
                str = strLJIIJ2;
            }
            C0GL0 c0gl0LIZJ = C0GL0.LIZJ(c0gl02, null, null, null, str, null, null, null, null, null, null, null, false, null, -133, 31);
            ShortVideoContext shortVideoContext = this.LIZ.LIZIZ;
            if (shortVideoContext == null || (editReportModel = shortVideoContext.getEditReportModel()) == null || (shootWay = editReportModel.getShootWay()) == null) {
                shootWay = "";
            }
            new C0GMO(c0gl0LIZJ, new C0GMP(new AICreationLoraCreatePortraitOnly(false, shootWay, (String) null, (String) null, (String) null, (IAIGCLoraService.Business) null, 120), 0, "create_role", aICreationLoraCustomBusinessParams, false, 18)).LIZ();
            return;
        }
        C0GL0 c0gl03 = this.LIZ;
        Effect effect3 = c0gl03.LIZJ.getEffect();
        if (effect3 != null && (strLJIIJ = C418540GMn.LJIIJ(effect3)) != null) {
            str = strLJIIJ;
        }
        new C0GLB(C0GL0.LIZJ(c0gl03, null, null, null, str, null, null, null, null, null, null, null, false, null, -133, 31), new C0GLF("create_role", aICreationLoraCustomBusinessParams)).LIZ();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0GLA(C0GL0 commonData) {
        super(commonData);
        C0GLK bizData = C0GLJ.LIZ;
        Intrinsics.checkNotNullParameter(commonData, "commonData");
        Intrinsics.checkNotNullParameter(bizData, "bizData");
    }
}
