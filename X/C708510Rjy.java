package X;

import com.ss.android.ugc.effectmanager.common.task.ExceptionResult;
import com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectChannelListener;
import com.ss.android.ugc.effectmanager.effect.model.EffectChannelResponse;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Rjy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C708510Rjy implements IFetchEffectChannelListener {
    public final /* synthetic */ C708450Rjs LIZ;

    public C708510Rjy(C708450Rjs c708450Rjs) {
        this.LIZ = c708450Rjs;
    }

    @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
    public final void onSuccess(EffectChannelResponse effectChannelResponse) {
        EffectChannelResponse response = effectChannelResponse;
        Intrinsics.checkNotNullParameter(response, "response");
        this.LIZ.LIZIZ(response);
    }

    @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectChannelListener
    public final void onFail(ExceptionResult e) {
        Intrinsics.checkNotNullParameter(e, "e");
        long jLIZ = this.LIZ.LIZJ.LIZ("fetch mv panel list", "failed.");
        C708160RjP c708160RjP = this.LIZ.LIZ.LIZ;
        if (c708160RjP != null) {
            c708160RjP.LIZ = (int) jLIZ;
            c708160RjP.LJIIIZ = e.getMsg();
        }
        C708410Rjo c708410Rjo = this.LIZ.LIZ;
        C708160RjP c708160RjP2 = c708410Rjo.LIZ;
        if (c708160RjP2 != null) {
            c708160RjP2.LJIIIIZZ = 1;
        }
        InterfaceC708570Rk4 interfaceC708570Rk4 = c708410Rjo.LIZJ;
        if (interfaceC708570Rk4 != null) {
            interfaceC708570Rk4.onFailed();
        }
    }
}
