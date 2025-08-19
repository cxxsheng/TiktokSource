package X;

import android.util.SparseArray;
import java.lang.ref.WeakReference;
import java.util.ArrayList;

/* renamed from: X.10gF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19349610gF {
    public volatile ArrayList<Integer> LIZ = new ArrayList<>();
    public volatile ArrayList<Integer> LIZIZ = new ArrayList<>();
    public volatile SparseArray<WeakReference<C19349510gE>> LIZJ = new SparseArray<>();
    public volatile SparseArray<WeakReference<C19349510gE>> LIZLLL = new SparseArray<>();
    public final int LJ = 1;

    public final void LIZ() {
        if (this.LIZLLL != null && this.LIZLLL.size() > 0) {
            int iKeyAt = this.LIZLLL.keyAt(0);
            WeakReference<C19349510gE> weakReference = this.LIZLLL.get(iKeyAt);
            if (weakReference != null && weakReference.get() != null) {
                if (this.LIZ.size() != 0) {
                    weakReference.get().getClass();
                    return;
                }
                weakReference.get().getClass();
                this.LIZLLL.remove(iKeyAt);
                this.LIZJ.put(iKeyAt, weakReference);
                weakReference.get().LIZJ(weakReference.get());
                return;
            }
            this.LIZLLL.remove(iKeyAt);
            LIZ();
        }
    }

    public final synchronized void LIZIZ(C19349510gE c19349510gE) {
        WeakReference<C19349510gE> weakReference;
        if (c19349510gE == null) {
            return;
        }
        Enum r3 = c19349510gE.a;
        if (this.LIZJ.get(r3.ordinal()) != null) {
            weakReference = this.LIZJ.get(r3.ordinal());
            this.LIZJ.remove(r3.ordinal());
        } else {
            if (this.LIZLLL.get(r3.ordinal()) != null) {
                weakReference = this.LIZLLL.get(r3.ordinal());
                this.LIZLLL.remove(r3.ordinal());
            }
            LIZ();
        }
        if (weakReference != null && weakReference.get() != null) {
            weakReference.get().getClass();
        }
        LIZ();
    }

    public final synchronized void LIZJ(C19349510gE c19349510gE) {
        WeakReference<C19349510gE> weakReference = new WeakReference<>(c19349510gE);
        if (this.LIZ.size() > 0) {
            if (c19349510gE.d) {
                c19349510gE.LIZIZ(this.LIZ);
                this.LIZLLL.put(c19349510gE.a.ordinal(), weakReference);
            }
            return;
        }
        for (int i = 0; i < this.LIZJ.size(); i++) {
            WeakReference<C19349510gE> weakReferenceValueAt = this.LIZJ.valueAt(i);
            if (weakReferenceValueAt != null && weakReferenceValueAt.get() == null) {
                this.LIZJ.removeAt(i);
            }
        }
        if (this.LIZLLL.size() != 0) {
            WeakReference<C19349510gE> weakReferenceValueAt2 = this.LIZLLL.valueAt(0);
            if (weakReferenceValueAt2.get() != null && c19349510gE.a.ordinal() < weakReferenceValueAt2.get().a.ordinal()) {
                if (c19349510gE.d) {
                    c19349510gE.LIZIZ(null);
                    this.LIZLLL.put(c19349510gE.a.ordinal(), weakReference);
                }
                return;
            }
        }
        if (this.LIZJ.size() + 1 <= this.LJ) {
            this.LIZJ.put(c19349510gE.a.ordinal(), weakReference);
            c19349510gE.LIZJ(c19349510gE);
            return;
        }
        if (c19349510gE.d) {
            this.LIZLLL.put(c19349510gE.a.ordinal(), weakReference);
            ArrayList arrayList = new ArrayList();
            for (int i2 = 0; i2 < this.LIZJ.size(); i2++) {
                arrayList.add(Integer.valueOf(this.LIZJ.keyAt(i2)));
            }
            c19349510gE.LIZ(arrayList);
        }
    }
}
