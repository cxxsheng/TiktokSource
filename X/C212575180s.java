package X;

import java.util.Comparator;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.markers.KMappedMarker;

/* renamed from: X.180s, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C212575180s<T> implements Iterable<T>, KMappedMarker {
    public final Comparator<? super T> a;
    public T[] b;
    public int c;

    @Override // java.lang.Iterable
    public final Iterator<T> iterator() {
        return new C212573180q(this);
    }

    public final T poll() {
        int i;
        T[] tArr = this.b;
        if (tArr == null || (i = this.c) == 0) {
            return null;
        }
        int i2 = i - 1;
        this.c = i2;
        T t2 = tArr[0];
        tArr[0] = tArr[i2];
        tArr[i2] = null;
        C212578180v.LIZ(tArr, this.a, 0, i2);
        return t2;
    }

    public C212575180s(Comparator<? super T> comparator) {
        Intrinsics.checkNotNullParameter(comparator, "comparator");
        this.a = comparator;
    }

    public final void LIZ(int i) {
        int i2;
        T[] tArr = this.b;
        if (tArr != null && (i2 = this.c) != 0) {
            int i3 = i2 - 1;
            this.c = i3;
            if (i3 == i) {
                tArr[i] = null;
                return;
            }
            tArr[i] = tArr[i3];
            tArr[i3] = null;
            C212578180v.LIZ(tArr, this.a, i, i3);
            C212578180v.LIZIZ(this.a, i, tArr);
        }
    }
}
