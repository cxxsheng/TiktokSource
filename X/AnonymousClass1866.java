package X;

import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableMultiset;
import com.google.common.collect.RegularImmutableMultiset;

/* renamed from: X.1866, reason: invalid class name */
/* loaded from: classes39.dex */
public class AnonymousClass1866<E> extends C185G<E> {
    public AnonymousClass1862<E> LIZ;
    public boolean LIZIZ;

    public ImmutableMultiset<E> LJFF() {
        if (this.LIZ.LIZJ == 0) {
            return ImmutableMultiset.of();
        }
        this.LIZIZ = true;
        return new RegularImmutableMultiset(this.LIZ);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* bridge */ /* synthetic */ C185G LIZIZ(Object obj) {
        LIZJ(obj);
        return this;
    }

    public AnonymousClass1866<E> LIZJ(E e) {
        LJ(1, e);
        return this;
    }

    public AnonymousClass1866(int i) {
        this.LIZ = new AnonymousClass1862<>(i);
    }

    public AnonymousClass1866<E> LIZLLL(E... eArr) {
        for (E e : eArr) {
            LIZIZ(e);
        }
        return this;
    }

    public AnonymousClass1866 LJ(int i, Object obj) {
        if (i == 0) {
            return this;
        }
        if (this.LIZIZ) {
            this.LIZ = new AnonymousClass1862<>(this.LIZ);
        }
        int i2 = 0;
        this.LIZIZ = false;
        Preconditions.checkNotNull(obj);
        AnonymousClass1862<E> anonymousClass1862 = this.LIZ;
        int iLIZJ = anonymousClass1862.LIZJ(obj);
        if (iLIZJ != -1) {
            i2 = anonymousClass1862.LIZIZ[iLIZJ];
        }
        anonymousClass1862.LJ(i + i2, obj);
        return this;
    }
}
