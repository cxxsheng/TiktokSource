package X;

import androidx.compose.runtime.LeftCompositionCancellationException;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;

/* renamed from: X.0Ewt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C385280Ewt implements InterfaceC2386311IMw {
    public final CoroutineScope a;

    @Override // X.InterfaceC2386311IMw
    public final void LIZLLL() {
    }

    @Override // X.InterfaceC2386311IMw
    public final void LIZIZ() {
        CoroutineScopeKt.cancel(this.a, new LeftCompositionCancellationException());
    }

    @Override // X.InterfaceC2386311IMw
    public final void LIZJ() {
        CoroutineScopeKt.cancel(this.a, new LeftCompositionCancellationException());
    }

    public C385280Ewt(CoroutineScope coroutineScope) {
        this.a = coroutineScope;
    }
}
