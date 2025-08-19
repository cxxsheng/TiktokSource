package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AIGCUgcFusionToolsData;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AigcUgcFusionPreloadPostFirstProcessEffect;
import com.ss.android.ugc.aweme.sticker.template.GenericTemplate;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0GJI, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C0GJI {
    public static final Effect LIZ(AIGCUgcFusionToolsData aIGCUgcFusionToolsData) {
        String type;
        String type2;
        String templateStr;
        Intrinsics.checkNotNullParameter(aIGCUgcFusionToolsData, "<this>");
        Effect preloadPostFirstProcessEffect = aIGCUgcFusionToolsData.getPreloadPostFirstProcessEffect();
        if (preloadPostFirstProcessEffect != null) {
            return preloadPostFirstProcessEffect;
        }
        AigcUgcFusionPreloadPostFirstProcessEffect aigcUgcFusionPreloadPostFirstProcessEffect = aIGCUgcFusionToolsData.getAigcUgcFusionPreloadPostFirstProcessEffect();
        if (aigcUgcFusionPreloadPostFirstProcessEffect != null) {
            type = aigcUgcFusionPreloadPostFirstProcessEffect.getType();
        } else {
            type = null;
        }
        if (Intrinsics.areEqual(type, "effect")) {
            return aigcUgcFusionPreloadPostFirstProcessEffect.getEffectModel();
        }
        if (aigcUgcFusionPreloadPostFirstProcessEffect != null) {
            type2 = aigcUgcFusionPreloadPostFirstProcessEffect.getType();
        } else {
            type2 = null;
        }
        if (Intrinsics.areEqual(type2, "tmpl") && (templateStr = aigcUgcFusionPreloadPostFirstProcessEffect.getTemplateStr()) != null && templateStr.length() != 0) {
            try {
                return (Effect) GsonUtil.fromJson(aigcUgcFusionPreloadPostFirstProcessEffect.getTemplateStr(), GenericTemplate.class);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.t.inf.ef.ai.ugcFusion.CKTemplatePreloadKt", "getPreloadPostFirstEffect", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
        }
        return null;
    }

    public static final void LIZIZ(AIGCUgcFusionToolsData aIGCUgcFusionToolsData, Effect effect) {
        AigcUgcFusionPreloadPostFirstProcessEffect aigcUgcFusionPreloadPostFirstProcessEffect;
        Intrinsics.checkNotNullParameter(aIGCUgcFusionToolsData, "<this>");
        Intrinsics.checkNotNullParameter(effect, "effect");
        if (effect instanceof GenericTemplate) {
            aigcUgcFusionPreloadPostFirstProcessEffect = new AigcUgcFusionPreloadPostFirstProcessEffect("tmpl", GsonUtil.toJson(effect), null);
        } else {
            aigcUgcFusionPreloadPostFirstProcessEffect = new AigcUgcFusionPreloadPostFirstProcessEffect("effect", null, effect);
        }
        aIGCUgcFusionToolsData.setAigcUgcFusionPreloadPostFirstProcessEffect(aigcUgcFusionPreloadPostFirstProcessEffect);
    }
}
