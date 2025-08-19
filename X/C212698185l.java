package X;

import com.google.common.base.Preconditions;
import java.util.Comparator;

/* renamed from: X.185l, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C212698185l<T> {
    public final int LIZ;
    public final Comparator<? super T> LIZIZ;
    public final T[] LIZJ;
    public int LIZLLL;
    public T LJ;

    public C212698185l(int i, Comparator comparator) {
        boolean z;
        Preconditions.checkNotNull(comparator, "comparator");
        this.LIZIZ = comparator;
        this.LIZ = i;
        if (i >= 0) {
            z = true;
        } else {
            z = false;
        }
        Preconditions.checkArgument(z, "k must be nonnegative, was %s", i);
        this.LIZJ = (T[]) new Object[i * 2];
        this.LIZLLL = 0;
        this.LJ = null;
    }
}
