package X;

import com.ss.android.ugc.aweme.shortvideo.edit.audioeffect.AudioEffectManager;
import com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectChannelListener;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.effectmanager.effect.model.EffectCategoryResponse;
import com.ss.android.ugc.effectmanager.effect.model.EffectChannelResponse;
import java.util.List;
import kotlin.Lazy;

/* renamed from: X.0SK7, reason: invalid class name */
/* loaded from: classes10.dex */
public final class C0SK7 implements IFetchEffectChannelListener {
    public final /* synthetic */ C0SK9 LIZ;

    public C0SK7(C0SK9 c0sk9) {
        this.LIZ = c0sk9;
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x000d  */
    @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectChannelListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onFail(com.ss.android.ugc.effectmanager.common.task.ExceptionResult r3) {
        /*
            r2 = this;
            X.0SK9 r1 = r2.LIZ
            if (r3 == 0) goto Ld
            r3.getErrorCode()
            java.lang.String r0 = r3.getMsg()
            if (r0 != 0) goto Lf
        Ld:
            java.lang.String r0 = ""
        Lf:
            r1.LIZIZ(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0SK7.onFail(com.ss.android.ugc.effectmanager.common.task.ExceptionResult):void");
    }

    @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
    public final void onSuccess(EffectChannelResponse effectChannelResponse) {
        List<EffectCategoryResponse> categoryResponseList;
        List<Effect> allCategoryEffects;
        EffectChannelResponse effectChannelResponse2 = effectChannelResponse;
        C0SK9 c0sk9 = this.LIZ;
        List<Effect> allCategoryEffects2 = null;
        if (effectChannelResponse2 != null) {
            categoryResponseList = effectChannelResponse2.getCategoryResponseList();
            allCategoryEffects2 = effectChannelResponse2.getAllCategoryEffects();
        } else {
            categoryResponseList = null;
        }
        c0sk9.LIZ(categoryResponseList, allCategoryEffects2);
        if (effectChannelResponse2 != null && (allCategoryEffects = effectChannelResponse2.getAllCategoryEffects()) != null) {
            for (Effect effect : allCategoryEffects) {
                Lazy<AudioEffectManager> lazy = AudioEffectManager.LIZ;
                C0GU1 c0gu1LIZIZ = C0SK6.LIZIZ();
                if (c0gu1LIZIZ != null) {
                    c0gu1LIZIZ.LJIIL(effect);
                }
            }
        }
    }
}
