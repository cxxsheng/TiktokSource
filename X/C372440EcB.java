package X;

import Y.AObjectS490S0100000_8;
import androidx.compose.runtime.DerivedSnapshotState;
import androidx.compose.runtime.ParcelableSnapshotMutableState;
import androidx.compose.ui.graphics.painter.Painter;
import io.github.alexzhirkevich.compottie.LottiePainter;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0EcB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C372440EcB extends Painter {
    public final Function0<LottiePainter> f;
    public final ParcelableSnapshotMutableState g;
    public final ParcelableSnapshotMutableState h;
    public final DerivedSnapshotState i;

    @Override // androidx.compose.ui.graphics.painter.Painter
    public final long LJII() {
        return ((C387000Ezf) this.i.getValue()).LIZ;
    }

    @Override // androidx.compose.ui.graphics.painter.Painter
    public final boolean LJ(C0FD9 c0fd9) {
        this.h.setValue(c0fd9);
        return true;
    }

    @Override // androidx.compose.ui.graphics.painter.Painter
    public final boolean LIZ(float f) {
        this.g.setValue(Float.valueOf(f));
        return true;
    }

    public C372440EcB(AObjectS490S0100000_8 painter) {
        Intrinsics.checkNotNullParameter(painter, "painter");
        this.f = painter;
        Float fValueOf = Float.valueOf(1.0f);
        C388910F6o.LJIILIIL();
        this.g = C388910F6o.LJ(fValueOf, C385960Exz.LIZ);
        C388910F6o.LJIILIIL();
        this.h = C388910F6o.LJ(null, C385960Exz.LIZ);
        this.i = C388910F6o.LIZJ(new AObjectS490S0100000_8(this, 34));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.compose.ui.graphics.painter.Painter
    public final void LJIIIIZZ(InterfaceC388360F4l interfaceC388360F4l) {
        Intrinsics.checkNotNullParameter(interfaceC388360F4l, "<this>");
        LottiePainter lottiePainterInvoke = this.f.invoke();
        if (lottiePainterInvoke != null) {
            lottiePainterInvoke.LJI(interfaceC388360F4l, interfaceC388360F4l.LIZIZ(), ((Number) this.g.getValue()).floatValue(), (C0FD9) this.h.getValue());
        }
    }
}
