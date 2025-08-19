package X;

import com.google.common.collect.ImmutableList;

/* renamed from: X.186K, reason: invalid class name */
/* loaded from: classes39.dex */
public class C186K<E> extends C186L<E> {
    public final ImmutableList<E> c;

    @Override // X.C186L
    public final E LIZ(int i) {
        return this.c.get(i);
    }

    public C186K(ImmutableList<E> immutableList, int i) {
        super(immutableList.size(), i);
        this.c = immutableList;
    }
}
