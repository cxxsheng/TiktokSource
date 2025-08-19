package X;

import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableSet;
import com.google.common.collect.RegularImmutableSet;
import java.util.Arrays;
import java.util.Iterator;

/* renamed from: X.186E, reason: invalid class name */
/* loaded from: classes39.dex */
public class C186E<E> extends C186G<E> {
    public Object[] LIZLLL;
    public int LJ;

    public C186E() {
        super(4);
    }

    public ImmutableSet<E> LJFF() {
        ImmutableSet<E> immutableSetConstruct;
        Object[] objArrCopyOf;
        int i = this.LIZIZ;
        if (i != 0) {
            if (i != 1) {
                if (this.LIZLLL != null && ImmutableSet.chooseTableSize(i) == this.LIZLLL.length) {
                    if (ImmutableSet.shouldTrim(this.LIZIZ, this.LIZ.length)) {
                        objArrCopyOf = Arrays.copyOf(this.LIZ, this.LIZIZ);
                    } else {
                        objArrCopyOf = this.LIZ;
                    }
                    immutableSetConstruct = new RegularImmutableSet<>(objArrCopyOf, this.LJ, this.LIZLLL, r6.length - 1, this.LIZIZ);
                } else {
                    immutableSetConstruct = ImmutableSet.construct(this.LIZIZ, this.LIZ);
                    this.LIZIZ = immutableSetConstruct.size();
                }
                this.LIZJ = true;
                this.LIZLLL = null;
                return immutableSetConstruct;
            }
            return ImmutableSet.of(this.LIZ[0]);
        }
        return ImmutableSet.of();
    }

    public C186E(int i) {
        super(i);
        this.LIZLLL = new Object[ImmutableSet.chooseTableSize(i)];
    }

    public C186E<E> LJ(Iterator<? extends E> it) {
        Preconditions.checkNotNull(it);
        while (it.hasNext()) {
            LIZLLL(it.next());
        }
        return this;
    }

    public C186E<E> LIZLLL(E e) {
        Preconditions.checkNotNull(e);
        if (this.LIZLLL != null) {
            int iChooseTableSize = ImmutableSet.chooseTableSize(this.LIZIZ);
            Object[] objArr = this.LIZLLL;
            if (iChooseTableSize <= objArr.length) {
                int length = objArr.length - 1;
                int iHashCode = e.hashCode();
                int iLIZIZ = C186R.LIZIZ(iHashCode);
                while (true) {
                    int i = iLIZIZ & length;
                    Object[] objArr2 = this.LIZLLL;
                    Object obj = objArr2[i];
                    if (obj == null) {
                        objArr2[i] = e;
                        this.LJ += iHashCode;
                        LIZIZ(e);
                        break;
                    }
                    if (obj.equals(e)) {
                        break;
                    }
                    iLIZIZ = i + 1;
                }
                return this;
            }
        }
        this.LIZLLL = null;
        LIZIZ(e);
        return this;
    }
}
