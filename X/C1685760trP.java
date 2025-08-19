package X;

import android.view.MotionEvent;
import com.ss.android.ugc.aweme.o.oplayer.config.DClientConfig;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0trP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1685760trP extends AbstractC1685710trK implements C0LZ8 {
    @Override // X.C0LZ8
    public final void LJJJLZIJ() {
        LLJILJILJ().execCommand(C1685850trY.d);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1685760trP(DClientConfig clientConfig) {
        super(clientConfig);
        Intrinsics.checkNotNullParameter(clientConfig, "clientConfig");
    }

    @Override // X.C0LZ8
    public final void LJJJLL(boolean z) {
        LLJILJILJ().execCommand(new C1282350jMk(z));
    }

    @Override // X.C0LZ8
    public final void LJJLI(boolean z) {
        LLJILJILJ().execCommand(new C1282340jMj(z));
    }

    @Override // X.C0LZ8
    public final void LJLLI(MotionEvent touchEvent) {
        Intrinsics.checkNotNullParameter(touchEvent, "touchEvent");
        LLJILJILJ().execCommand(new C1685800trT(touchEvent));
    }

    @Override // X.C0LZ8
    public final void LJZL(C562590LvC callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        LLJILJILJ().execCommand(new C1685780trR(callback));
    }
}
