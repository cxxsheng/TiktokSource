package androidx.compose.ui.graphics.vector;

import X.C0FB5;
import X.C0FB6;
import X.C0FD8;
import X.C385960Exz;
import X.C387000Ezf;
import X.C388910F6o;
import X.InterfaceC388360F4l;
import androidx.compose.runtime.ParcelableSnapshotMutableState;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS304S0000000_8;
import kotlin.jvm.internal.ALambdaS892S0100000_8;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes54.dex */
public final class VectorComponent extends C0FB6 {
    public final GroupComponent LIZIZ;
    public String LIZJ;
    public boolean LIZLLL;
    public final C0FB5 LJ;
    public Function0<Unit> LJFF;
    public final ParcelableSnapshotMutableState LJI;
    public C0FD8 LJII;
    public final ParcelableSnapshotMutableState LJIIIIZZ;
    public long LJIIIZ;
    public float LJIIJ;
    public float LJIIJJI;
    public final Function1<InterfaceC388360F4l, Unit> LJIIL;

    /* JADX WARN: Multi-variable type inference failed */
    public final String toString() {
        String str = "Params: \tname: " + this.LIZJ + "\n\tviewportWidth: " + C387000Ezf.LIZLLL(((C387000Ezf) this.LJIIIIZZ.getValue()).LIZ) + "\n\tviewportHeight: " + C387000Ezf.LIZIZ(((C387000Ezf) this.LJIIIIZZ.getValue()).LIZ) + "\n";
        Intrinsics.checkNotNullExpressionValue(str, "StringBuilder().apply(builderAction).toString()");
        return str;
    }

    @Override // X.C0FB6
    public final void LIZ(InterfaceC388360F4l interfaceC388360F4l) {
        LJ(interfaceC388360F4l, 1.0f, null);
    }

    public VectorComponent(GroupComponent groupComponent) {
        this.LIZIZ = groupComponent;
        groupComponent.LJIIIIZZ = new ALambdaS892S0100000_8(this, 60);
        this.LIZJ = "";
        this.LIZLLL = true;
        this.LJ = new C0FB5();
        this.LJFF = AFLambdaS304S0000000_8.get$arr$(21);
        C388910F6o.LJIILIIL();
        this.LJI = C388910F6o.LJ(null, C385960Exz.LIZ);
        C387000Ezf c387000Ezf = new C387000Ezf(C387000Ezf.LIZIZ);
        C388910F6o.LJIILIIL();
        this.LJIIIIZZ = C388910F6o.LJ(c387000Ezf, C385960Exz.LIZ);
        this.LJIIIZ = C387000Ezf.LIZJ;
        this.LJIIJ = 1.0f;
        this.LJIIJJI = 1.0f;
        this.LJIIL = new ALambdaS892S0100000_8(this, 61);
    }

    /* JADX WARN: Code restructure failed: missing block: B:39:0x0092, code lost:
    
        if (r2 != android.graphics.Bitmap.Config.HARDWARE) goto L54;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x016c  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0192  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJ(X.InterfaceC388360F4l r28, float r29, X.C0FD9 r30) {
        /*
            Method dump skipped, instructions count: 422
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.graphics.vector.VectorComponent.LJ(X.0F4l, float, X.0FD9):void");
    }
}
