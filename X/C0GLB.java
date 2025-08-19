package X;

import android.content.Context;
import android.os.Parcelable;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.aicreation.lora.model.AICreationLoraCustomBusinessParams;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AIGCMobData;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AIGCUGCLORAData;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0GLB, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C0GLB extends C0GL4<Unit> {
    public final C0GLF LIZIZ;
    public final Context LIZJ;
    public final String LIZLLL;
    public final Effect LJ;
    public final String LJFF;
    public final ShortVideoContext LJI;
    public final String LJII;
    public final String LJIIIIZZ;
    public final String LJIIIZ;
    public final String LJIIJ;
    public final AIGCMobData LJIIJJI;

    public final void LIZ() {
        String aiCreatePage;
        SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(this.LIZJ, "//tools/ai_creation/add/lora");
        smartRouteBuildRoute.withParam("force_dark", true);
        smartRouteBuildRoute.withParam("ai_creation_queue_style_id", this.LIZLLL);
        smartRouteBuildRoute.withParam("ai_creation_queue_sticker_id", this.LJFF);
        smartRouteBuildRoute.withParam("ai_creation_queue_tab_name", this.LJII);
        smartRouteBuildRoute.withParam("ai_entrance", this.LJIIJ);
        AIGCMobData aIGCMobData = this.LJIIJJI;
        if (aIGCMobData != null) {
            aiCreatePage = aIGCMobData.getAiCreatePage();
        } else {
            aiCreatePage = null;
        }
        smartRouteBuildRoute.withParam("ai_create_page", aiCreatePage);
        smartRouteBuildRoute.withParam("aigc_type", this.LJIIIZ);
        smartRouteBuildRoute.withParam("ai_role_enter_method", this.LIZIZ.LIZ);
        Effect effect = this.LJ;
        if (effect != null) {
            smartRouteBuildRoute.withParam("ai_creation_queue_effect", (Parcelable) effect);
        }
        ShortVideoContext shortVideoContext = this.LJI;
        if (shortVideoContext != null) {
            smartRouteBuildRoute.withParam("key_short_video_context", shortVideoContext);
        }
        String str = this.LJIIIIZZ;
        if (str != null) {
            smartRouteBuildRoute.withParam("enter_from", str);
        }
        AICreationLoraCustomBusinessParams aICreationLoraCustomBusinessParams = this.LIZIZ.LIZIZ;
        if (aICreationLoraCustomBusinessParams != null) {
            Intrinsics.checkNotNull(aICreationLoraCustomBusinessParams, "null cannot be cast to non-null type android.os.Parcelable");
            smartRouteBuildRoute.withParam("lora_custom_params", aICreationLoraCustomBusinessParams);
        }
        smartRouteBuildRoute.open();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0GLB(C0GL0 commonData, C0GLF bizData) {
        String aiTabName;
        super(commonData);
        Intrinsics.checkNotNullParameter(commonData, "commonData");
        Intrinsics.checkNotNullParameter(bizData, "bizData");
        this.LIZIZ = bizData;
        this.LIZJ = commonData.LIZ;
        this.LIZLLL = commonData.LJ;
        this.LJ = commonData.LIZJ.getEffect();
        this.LJFF = commonData.LIZJ.getEffectList();
        this.LJI = commonData.LIZIZ;
        AIGCUGCLORAData ugcLoraData = commonData.LIZJ.getUgcLoraData();
        if (ugcLoraData != null) {
            aiTabName = ugcLoraData.getAiTabName();
        } else {
            aiTabName = null;
        }
        this.LJII = aiTabName;
        this.LJIIIIZZ = commonData.LJI;
        this.LJIIIZ = commonData.LIZJ.getAiType();
        this.LJIIJ = commonData.LIZJ.getAiEntrance();
        this.LJIIJJI = commonData.LIZJ.getAigcMobData();
    }
}
