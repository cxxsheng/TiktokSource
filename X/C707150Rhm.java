package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.property.WeakNetworkRecordEffectLoadConfig;
import com.ss.android.ugc.aweme.utils.ThreadExtensionKt;
import com.ss.android.ugc.effectmanager.common.task.ExceptionResult;
import com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.tools.CukaieManifest;
import kotlin.jvm.internal.ALambdaS541S0200000_16;
import kotlin.jvm.internal.ALambdaS840S0100000_9;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Rhm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C707150Rhm implements IFetchEffectListener {
    public final /* synthetic */ C707140Rhl LIZ;
    public final /* synthetic */ Effect LIZIZ;

    @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener
    public final void onStart(Effect effect) {
        String name;
        InterfaceC699930RQu interfaceC699930RQuLJFF = CukaieManifest.LJFF();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Effect, preload onStart: ");
        if (effect != null) {
            name = effect.getName();
        } else {
            name = null;
        }
        sb.append(name);
        interfaceC699930RQuLJFF.d(StringBuilderCache.release(sb));
    }

    @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
    public final void onSuccess(Effect effect) {
        String name;
        Effect effect2 = effect;
        C707140Rhl c707140Rhl = this.LIZ;
        if (c707140Rhl.LJIILIIL.LIZ.LJIIJJI) {
            ThreadExtensionKt.LIZIZ(new ALambdaS541S0200000_16(c707140Rhl, this.LIZIZ, 97));
        }
        if (effect2 != null && WeakNetworkRecordEffectLoadConfig.LIZ().isEffectUseLocalCustomCachePreload()) {
            ThreadExtensionKt.LIZIZ(new ALambdaS840S0100000_9(effect2, 263));
        }
        this.LIZ.LJIILJJIL.onEffectDownloadFinish(this.LIZIZ);
        InterfaceC699930RQu interfaceC699930RQuLJFF = CukaieManifest.LJFF();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Effect, preload on Success ");
        if (effect2 != null) {
            name = effect2.getName();
        } else {
            name = null;
        }
        sb.append(name);
        interfaceC699930RQuLJFF.d(StringBuilderCache.release(sb));
    }

    public C707150Rhm(C707140Rhl c707140Rhl, Effect effect) {
        this.LIZ = c707140Rhl;
        this.LIZIZ = effect;
    }

    @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener
    public final void onFail(Effect effect, ExceptionResult e) {
        String name;
        Intrinsics.checkNotNullParameter(e, "e");
        InterfaceC699930RQu interfaceC699930RQuLJFF = CukaieManifest.LJFF();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Effect, preload onFail: ");
        if (effect != null) {
            name = effect.getName();
        } else {
            name = null;
        }
        sb.append(name);
        sb.append("  ");
        sb.append(e.getMsg());
        interfaceC699930RQuLJFF.d(StringBuilderCache.release(sb));
    }
}
