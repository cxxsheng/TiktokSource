package X;

import Y.AObjectS825S0100000_17;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.effectmanager.common.task.ExceptionResult;
import com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectChannelListener;
import com.ss.android.ugc.effectmanager.effect.model.EffectChannelResponse;
import com.ss.android.ugc.tools.CukaieManifest;

/* renamed from: X.0T37, reason: invalid class name */
/* loaded from: classes10.dex */
public class C0T37 implements IFetchEffectChannelListener {
    public final /* synthetic */ boolean LIZ;
    public final /* synthetic */ C0T36 LIZIZ;

    @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectChannelListener
    public final void onFail(ExceptionResult exceptionResult) {
        InterfaceC699930RQu interfaceC699930RQuLJFF = CukaieManifest.LJFF();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("EditStickerFontStyleManager:prefetch: ");
        sb.append(exceptionResult.getMsg());
        interfaceC699930RQuLJFF.e(StringBuilderCache.release(sb));
    }

    @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
    public final void onSuccess(EffectChannelResponse effectChannelResponse) {
        C1371370lgK.LIZIZ(effectChannelResponse.getAllCategoryEffects(), C0T3F.LIZIZ, C0T3F.LIZ, new AObjectS825S0100000_17(this, 0));
        if (this.LIZ) {
            this.LIZIZ.LIZ();
        }
    }

    public C0T37(C0T36 c0t36, boolean z) {
        this.LIZIZ = c0t36;
        this.LIZ = z;
    }
}
