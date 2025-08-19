package X;

import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0RuC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C714850RuC implements InterfaceC714860RuD {
    public final /* synthetic */ C714770Ru4 LIZ;
    public final /* synthetic */ InterfaceC714860RuD LIZIZ;

    @Override // X.InterfaceC714860RuD
    public final void onLoadFailed() {
        this.LIZIZ.onLoadFailed();
    }

    @Override // X.InterfaceC714860RuD
    public final void onLoading() {
        this.LIZIZ.onLoading();
    }

    @Override // X.InterfaceC714860RuD
    public final void LIZ(List<? extends Effect> effects) {
        Intrinsics.checkNotNullParameter(effects, "effects");
        ((ArrayList) this.LIZ.LIZIZ).addAll(effects);
        this.LIZIZ.LIZ(this.LIZ.LIZIZ);
    }

    public C714850RuC(C714770Ru4 c714770Ru4, C714790Ru6 c714790Ru6) {
        this.LIZ = c714770Ru4;
        this.LIZIZ = c714790Ru6;
    }
}
