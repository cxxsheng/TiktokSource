package X;

import android.content.Context;
import android.os.Parcelable;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.aicreation.lora.model.AICreationLoraCustomBusinessParams;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AIGCUGCLORAData;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0GMO, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C0GMO extends C0GL4<Unit> {
    public static final /* synthetic */ int LJIIJ = 0;
    public final C0GMP LIZIZ;
    public final Context LIZJ;
    public final Effect LIZLLL;
    public final String LJ;
    public final ShortVideoContext LJFF;
    public final String LJI;
    public final String LJII;
    public final String LJIIIIZZ;
    public final String LJIIIZ;

    static {
        new C0GMD();
    }

    public final void LIZ() {
        int i;
        SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(this.LIZJ, "//tools/ai_creation/add/lora");
        smartRouteBuildRoute.withParam("force_dark", this.LIZIZ.LJ);
        smartRouteBuildRoute.withParam("ai_creation_queue_sticker_id", this.LJ);
        smartRouteBuildRoute.withParam("create_portrait_only_data", this.LIZIZ.LIZ);
        Effect effect = this.LIZLLL;
        if (effect != null) {
            smartRouteBuildRoute.withParam("ai_creation_queue_effect", (Parcelable) effect);
        }
        ShortVideoContext shortVideoContext = this.LJFF;
        if (shortVideoContext != null) {
            smartRouteBuildRoute.withParam("key_short_video_context", shortVideoContext);
        }
        smartRouteBuildRoute.withParam("ai_creation_queue_tab_name", this.LJI);
        String str = this.LJII;
        if (str != null) {
            smartRouteBuildRoute.withParam("enter_from", str);
        }
        AICreationLoraCustomBusinessParams aICreationLoraCustomBusinessParams = this.LIZIZ.LIZLLL;
        if (aICreationLoraCustomBusinessParams != null) {
            Intrinsics.checkNotNull(aICreationLoraCustomBusinessParams, "null cannot be cast to non-null type android.os.Parcelable");
            smartRouteBuildRoute.withParam("lora_custom_params", aICreationLoraCustomBusinessParams);
        }
        smartRouteBuildRoute.withParam("ai_entrance", this.LJIIIZ);
        smartRouteBuildRoute.withParam("aigc_type", this.LJIIIIZZ);
        smartRouteBuildRoute.withParam("lora_ai_material_type", this.LIZIZ.LIZIZ);
        smartRouteBuildRoute.withParam("ai_role_enter_method", this.LIZIZ.LIZJ);
        if (this.LIZIZ.LIZ.a) {
            i = 103;
        } else {
            i = 104;
        }
        smartRouteBuildRoute.open(i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0GMO(C0GL0 commonData, C0GMP bizData) {
        String aiTabName;
        super(commonData);
        Intrinsics.checkNotNullParameter(commonData, "commonData");
        Intrinsics.checkNotNullParameter(bizData, "bizData");
        this.LIZIZ = bizData;
        this.LIZJ = commonData.LIZ;
        this.LIZLLL = commonData.LIZJ.getEffect();
        this.LJ = commonData.LIZJ.getEffectList();
        this.LJFF = commonData.LIZIZ;
        AIGCUGCLORAData ugcLoraData = commonData.LIZJ.getUgcLoraData();
        if (ugcLoraData != null) {
            aiTabName = ugcLoraData.getAiTabName();
        } else {
            aiTabName = null;
        }
        this.LJI = aiTabName;
        this.LJII = commonData.LJI;
        this.LJIIIIZZ = commonData.LIZJ.getAiType();
        this.LJIIIZ = commonData.LIZJ.getAiEntrance();
    }
}
