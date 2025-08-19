package X;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* renamed from: X.0PsT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C662820PsT<T> {
    public final ArrayList<T> LIZ;
    public int LIZIZ;
    public int LIZJ;
    public final int LIZLLL;

    public final void LIZIZ() {
        Collections.fill(this.LIZ, null);
        this.LIZIZ = -1;
        this.LIZJ = 0;
    }

    public final List<T> LIZJ() {
        ArrayList arrayList = new ArrayList();
        int i = this.LIZIZ;
        if (i < 0) {
            return arrayList;
        }
        do {
            T t2 = this.LIZ.get(i);
            if (t2 != null) {
                arrayList.add(t2);
            }
            i = (i + 1) % this.LIZLLL;
        } while (i != this.LIZJ);
        return arrayList;
    }

    public C662820PsT(int i) {
        this.LIZLLL = i;
        ArrayList<T> arrayList = new ArrayList<>(i);
        for (int i2 = 0; i2 < i; i2++) {
            arrayList.add(null);
        }
        this.LIZ = arrayList;
        this.LIZIZ = -1;
    }

    public final void LIZ(T t2) {
        int i = this.LIZJ;
        int i2 = this.LIZIZ;
        if (i == i2) {
            this.LIZIZ = (i2 + 1) % this.LIZLLL;
        }
        if (this.LIZIZ == -1) {
            this.LIZIZ = i;
        }
        this.LIZ.set(i, t2);
        this.LIZJ = (this.LIZJ + 1) % this.LIZLLL;
    }
}
