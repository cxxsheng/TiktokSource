package X;

import com.google.common.base.Preconditions;
import com.google.common.math.IntMath;
import java.math.RoundingMode;
import java.util.AbstractList;
import java.util.List;

/* renamed from: X.185k, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public class C212697185k<T> extends AbstractList<List<T>> {
    public final List<T> a;
    public final int b;

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean isEmpty() {
        return this.a.isEmpty();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return IntMath.LIZ(this.a.size(), this.b, RoundingMode.CEILING);
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i) {
        Preconditions.checkElementIndex(i, size());
        int i2 = this.b;
        int i3 = i * i2;
        return this.a.subList(i3, Math.min(i2 + i3, this.a.size()));
    }

    public C212697185k(List<T> list, int i) {
        this.a = list;
        this.b = i;
    }
}
