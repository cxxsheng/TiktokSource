package X;

import Y.AObjectS826S0100000_29;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.effectmanager.common.task.ExceptionResult;
import com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectChannelListener;
import com.ss.android.ugc.effectmanager.effect.model.EffectChannelResponse;
import com.ss.android.ugc.tools.CukaieManifest;

/* renamed from: X.0lgN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1371400lgN implements IFetchEffectChannelListener {
    public final /* synthetic */ InterfaceC1371420lgP LIZ;
    public final /* synthetic */ boolean LIZIZ = true;
    public final /* synthetic */ C0T36 LIZJ;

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
        C1371370lgK.LIZIZ(effectChannelResponse.getAllCategoryEffects(), C0T3F.LIZIZ, C0T3F.LIZ, new AObjectS826S0100000_29(this, 0));
        InterfaceC1371420lgP interfaceC1371420lgP = this.LIZ;
        if (interfaceC1371420lgP != null) {
            interfaceC1371420lgP.onSuccess();
        }
        if (this.LIZIZ) {
            this.LIZJ.LIZ();
        }
    }

    public C1371400lgN(C0T36 c0t36, C1371410lgO c1371410lgO) {
        this.LIZJ = c0t36;
        this.LIZ = c1371410lgO;
    }
}
