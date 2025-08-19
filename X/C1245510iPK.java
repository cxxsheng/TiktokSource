package X;

import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

/* renamed from: X.0iPK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1245510iPK {
    public boolean LIZ;
    public final int LIZIZ;
    public final C1245510iPK LIZJ;
    public List<C1245510iPK> LIZLLL;
    public int LJ;
    public boolean LJFF;

    public C1245510iPK() {
        throw null;
    }

    public final C1245510iPK LIZ(int i) {
        Object next;
        if (this.LJFF) {
            return this;
        }
        Iterator<T> it = this.LIZLLL.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (((C1245510iPK) next).LIZIZ == i) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        C1245510iPK c1245510iPK = (C1245510iPK) next;
        if (c1245510iPK != null) {
            return c1245510iPK;
        }
        C1245510iPK c1245510iPK2 = new C1245510iPK(i, this);
        c1245510iPK2.LIZ = false;
        this.LIZLLL.add(c1245510iPK2);
        this.LJ++;
        return c1245510iPK2;
    }

    public C1245510iPK(int i, C1245510iPK c1245510iPK) {
        LinkedList linkedList = new LinkedList();
        this.LIZIZ = i;
        this.LIZJ = c1245510iPK;
        this.LIZLLL = linkedList;
        this.LJ = 0;
        this.LJFF = false;
        this.LIZ = true;
    }

    public static C1245510iPK LIZIZ(C1245510iPK c1245510iPK, int i) {
        Object next;
        Iterator<T> it = c1245510iPK.LIZLLL.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (((C1245510iPK) next).LIZIZ == i) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        C1245510iPK c1245510iPK2 = (C1245510iPK) next;
        if (c1245510iPK2 != null) {
            c1245510iPK.LIZLLL.remove(c1245510iPK2);
            c1245510iPK.LJ -= c1245510iPK2.LJ + 1;
            return c1245510iPK2;
        }
        Iterator<T> it2 = c1245510iPK.LIZLLL.iterator();
        while (it2.hasNext()) {
            C1245510iPK c1245510iPKLIZIZ = LIZIZ((C1245510iPK) it2.next(), i);
            if (c1245510iPKLIZIZ != null) {
                c1245510iPK.LJ -= c1245510iPKLIZIZ.LJ + 1;
                return c1245510iPKLIZIZ;
            }
        }
        return null;
    }
}
