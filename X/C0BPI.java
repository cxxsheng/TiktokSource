package X;

import android.view.View;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0BPI, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0BPI<T extends View> extends C0BPH<T> {
    public final int LIZIZ;
    public int LIZJ;
    public int LIZLLL;

    @Override // X.C0BPH
    public final T LIZIZ() {
        T t2 = (T) super.LIZIZ();
        if (t2 != null) {
            this.LIZJ++;
        }
        return t2;
    }

    public final boolean LIZJ() {
        int i = this.LIZJ - this.LIZLLL;
        if (i <= 0) {
            i = 0;
        }
        if (this.LIZ.size() + i >= this.LIZIZ) {
            return false;
        }
        return true;
    }

    public C0BPI(int i) {
        this.LIZIZ = i;
    }

    @Override // X.C0BPH
    public final void LIZ(T recycled) {
        Intrinsics.checkNotNullParameter(recycled, "recycled");
        super.LIZ(recycled);
        this.LIZLLL++;
    }
}
