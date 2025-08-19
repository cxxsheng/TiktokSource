package X;

import com.ss.android.ugc.aweme.aigc_kmp.server.model.LoraUgcPrompt;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AIGCUgcFusionToolsData;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.util.List;

/* renamed from: X.0GMH, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C0GMH {
    public static AIGCUgcFusionToolsData LIZ(Effect effect, List list) {
        AIGCUgcFusionToolsData.ContentType contentType;
        AIGCUgcFusionToolsData.Flow flow = null;
        if (effect == null || !C418540GMn.LJJJJL(effect)) {
            return null;
        }
        if (!C418540GMn.LJJIJLIJ(effect) && !C418540GMn.LJJJIL(effect)) {
            flow = AIGCUgcFusionToolsData.Flow.TO_ALBUM_THEN_LOADING;
        }
        AIGCUgcFusionToolsData.Flow flow2 = flow;
        String effectId = effect.getEffectId();
        if (!C418540GMn.LJJIJLIJ(effect) && !C418540GMn.LJJJIL(effect)) {
            contentType = AIGCUgcFusionToolsData.ContentType.Medias;
        } else {
            contentType = AIGCUgcFusionToolsData.ContentType.Portrait;
        }
        LoraUgcPrompt loraUgcPromptLJJIIZI = C418540GMn.LJJIIZI(effect);
        if (loraUgcPromptLJJIIZI == null) {
            loraUgcPromptLJJIIZI = C418540GMn.LJJLI(effect);
        }
        return new AIGCUgcFusionToolsData(false, flow2, Boolean.FALSE, contentType, loraUgcPromptLJJIIZI, list, effectId, null, null, null, null, null, null, null, null, C418540GMn.LJJJLIIL(effect), null, null, null);
    }
}
