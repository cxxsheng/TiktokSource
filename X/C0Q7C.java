package X;

import android.graphics.Path;
import android.util.SparseArray;

/* renamed from: X.0Q7C, reason: invalid class name */
/* loaded from: classes8.dex */
public abstract class C0Q7C {
    public final SparseArray<Path> LIZ = new SparseArray<>();

    public abstract Path LIZIZ(int i, int i2, int i3);

    public abstract Path LIZJ(float f, float f2, int i);

    public final Path LIZ(float f, float f2, int i) {
        if (this.LIZ.get(i) == null) {
            this.LIZ.put(i, LIZJ(f, f2, i));
        }
        Path path = this.LIZ.get(i);
        if (path == null) {
            return new Path();
        }
        return path;
    }
}
