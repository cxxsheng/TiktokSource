package X;

import com.google.common.base.Preconditions;
import java.util.Arrays;

/* renamed from: X.186G, reason: invalid class name */
/* loaded from: classes39.dex */
public abstract class C186G<E> extends C185G<E> {
    public Object[] LIZ;
    public int LIZIZ;
    public boolean LIZJ;

    public C186G(int i) {
        C185E.LIZIZ(i, "initialCapacity");
        this.LIZ = new Object[i];
        this.LIZIZ = 0;
    }

    public final void LIZIZ(Object obj) {
        Preconditions.checkNotNull(obj);
        LIZJ(this.LIZIZ + 1);
        Object[] objArr = this.LIZ;
        int i = this.LIZIZ;
        this.LIZIZ = i + 1;
        objArr[i] = obj;
    }

    public final void LIZJ(int i) {
        Object[] objArr = this.LIZ;
        if (objArr.length < i) {
            this.LIZ = Arrays.copyOf(objArr, C185G.LIZ(objArr.length, i));
            this.LIZJ = false;
        } else {
            if (!this.LIZJ) {
                return;
            }
            this.LIZ = (Object[]) objArr.clone();
            this.LIZJ = false;
        }
    }
}
