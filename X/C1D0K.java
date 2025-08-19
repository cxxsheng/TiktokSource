package X;

import android.graphics.Rect;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1D0K, reason: invalid class name */
/* loaded from: classes44.dex */
public final class C1D0K implements C1D0J {
    public final int LIZ;
    public final C2253371D1o LIZIZ = new InterfaceC2253461D1x() { // from class: X.1D1o
        @Override // X.InterfaceC2253461D1x
        public final void LIZIZ(C2253301D1h uiConfig, int i, Rect targetRect) {
            Intrinsics.checkNotNullParameter(uiConfig, "uiConfig");
            Intrinsics.checkNotNullParameter(targetRect, "targetRect");
        }

        @Override // X.InterfaceC2253461D1x
        public final int LIZ(C2253301D1h uiConfig, int i) {
            Intrinsics.checkNotNullParameter(uiConfig, "uiConfig");
            return uiConfig.LIZIZ;
        }
    };

    @Override // X.C1D0J
    public final int LIZ() {
        return 1;
    }

    @Override // X.C1D0J
    public final int LIZIZ() {
        return 1;
    }

    @Override // X.C1D0J
    public final String getTag() {
        return "year";
    }

    @Override // X.C1D0J
    public final InterfaceC2253461D1x LIZJ() {
        return this.LIZIZ;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.1D1o] */
    public C1D0K(int i) {
        this.LIZ = i;
    }
}
