package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1HJ9, reason: invalid class name */
/* loaded from: classes48.dex */
public final class C1HJ9 {
    public final InterfaceC884120YfX LIZ;

    public final void LIZIZ() {
        this.LIZ.scrollToPositionWithOffset(0, 0);
    }

    public C1HJ9(InterfaceC884120YfX scrollView) {
        Intrinsics.checkNotNullParameter(scrollView, "scrollView");
        this.LIZ = scrollView;
    }

    public final void LIZ(final C1HJN listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.LIZ.LJIIIIZZ(new C900590ZEo(listener) { // from class: X.1HJO
            public final C1HJV b;

            @Override // X.C900590ZEo, X.C0ZFA
            public final void onScrollStateChanged(int i) {
                this.b.LIZIZ();
            }

            {
                Intrinsics.checkNotNullParameter(listener, "listener");
                this.b = listener;
            }

            @Override // X.C900590ZEo, X.C0ZFA
            public final void LIZIZ(int i, int i2) {
                this.b.onScrolled(i2);
            }
        });
    }
}
