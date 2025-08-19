package androidx.compose.ui.graphics.vector;

import X.C0F07;
import X.C0FD9;
import X.C385960Exz;
import X.C387000Ezf;
import X.C388910F6o;
import X.C389950FAo;
import X.InterfaceC388360F4l;
import androidx.compose.runtime.ParcelableSnapshotMutableIntState;
import androidx.compose.runtime.ParcelableSnapshotMutableState;
import androidx.compose.ui.graphics.painter.Painter;
import androidx.compose.ui.unit.LayoutDirection;
import kotlin.jvm.internal.ALambdaS839S0100000_8;

/* loaded from: classes54.dex */
public final class VectorPainter extends Painter {
    public final ParcelableSnapshotMutableState f;
    public final ParcelableSnapshotMutableState g;
    public final VectorComponent h;
    public final ParcelableSnapshotMutableIntState i;
    public float j;
    public C0FD9 k;
    public int l;

    public VectorPainter() {
        this(new GroupComponent());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.compose.ui.graphics.painter.Painter
    public final long LJII() {
        return ((C387000Ezf) this.f.getValue()).LIZ;
    }

    @Override // androidx.compose.ui.graphics.painter.Painter
    public final boolean LIZ(float f) {
        this.j = f;
        return true;
    }

    @Override // androidx.compose.ui.graphics.painter.Painter
    public final boolean LJ(C0FD9 c0fd9) {
        this.k = c0fd9;
        return true;
    }

    public VectorPainter(GroupComponent groupComponent) {
        C387000Ezf c387000Ezf = new C387000Ezf(C387000Ezf.LIZIZ);
        C388910F6o.LJIILIIL();
        this.f = C388910F6o.LJ(c387000Ezf, C385960Exz.LIZ);
        Boolean bool = Boolean.FALSE;
        C388910F6o.LJIILIIL();
        this.g = C388910F6o.LJ(bool, C385960Exz.LIZ);
        VectorComponent vectorComponent = new VectorComponent(groupComponent);
        vectorComponent.LJFF = new ALambdaS839S0100000_8(this, 40);
        this.h = vectorComponent;
        this.i = C0F07.LIZ(0);
        this.j = 1.0f;
        this.l = -1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.compose.ui.graphics.painter.Painter
    public final void LJIIIIZZ(InterfaceC388360F4l interfaceC388360F4l) {
        VectorComponent vectorComponent = this.h;
        C0FD9 c0fd9 = this.k;
        if (c0fd9 == null) {
            c0fd9 = (C0FD9) vectorComponent.LJI.getValue();
        }
        if (((Boolean) this.g.getValue()).booleanValue() && interfaceC388360F4l.getLayoutDirection() == LayoutDirection.Rtl) {
            long jLJJLJLI = interfaceC388360F4l.LJJLJLI();
            C389950FAo c389950FAoLJJIJ = interfaceC388360F4l.LJJIJ();
            long jLIZIZ = c389950FAoLJJIJ.LIZIZ();
            c389950FAoLJJIJ.getCanvas().save();
            c389950FAoLJJIJ.LIZ.LIZLLL(-1.0f, 1.0f, jLJJLJLI);
            vectorComponent.LJ(interfaceC388360F4l, this.j, c0fd9);
            c389950FAoLJJIJ.getCanvas().restore();
            c389950FAoLJJIJ.LIZ(jLIZIZ);
        } else {
            vectorComponent.LJ(interfaceC388360F4l, this.j, c0fd9);
        }
        this.l = this.i.LJFF();
    }
}
