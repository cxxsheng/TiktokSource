package X;

import java.util.List;
import kotlin.collections.AbstractList;

/* renamed from: X.181A, reason: invalid class name */
/* loaded from: classes39.dex */
public final class C181A<E> extends AbstractList<E> implements C0FR3<E> {
    public final C0FR3<E> a;
    public final int b;
    public final int c;

    @Override // kotlin.collections.AbstractList, kotlin.collections.AbstractCollection
    public final int getSize() {
        return this.c;
    }

    @Override // kotlin.collections.AbstractList, java.util.List
    public final E get(int i) {
        AnonymousClass1819.LIZ(i, this.c);
        return this.a.get(this.b + i);
    }

    @Override // kotlin.collections.AbstractList, java.util.List
    public final List subList(int i, int i2) {
        AnonymousClass1819.LIZJ(i, i2, this.c);
        C0FR3<E> c0fr3 = this.a;
        int i3 = this.b;
        return new C181A(c0fr3, i + i3, i3 + i2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C181A(C0FR3<? extends E> c0fr3, int i, int i2) {
        this.a = c0fr3;
        this.b = i;
        AnonymousClass1819.LIZJ(i, i2, c0fr3.size());
        this.c = i2 - i;
    }
}
