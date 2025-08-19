package X;

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.locks.ReentrantLock;

/* renamed from: X.1Hx4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public class C2378551Hx4 {
    public final ReentrantLock LIZ = new ReentrantLock();
    public final ArrayList<C2378541Hx3> LIZIZ = new ArrayList<>();
    public long LIZJ = 0;

    public final long LIZIZ() {
        this.LIZ.lock();
        long size = this.LIZIZ.size();
        this.LIZ.unlock();
        return size;
    }

    public final ArrayList<C2378541Hx3> LJIIIIZZ() {
        try {
            this.LIZ.lock();
            ArrayList<C2378541Hx3> arrayList = new ArrayList<>();
            arrayList.addAll(this.LIZIZ);
            return arrayList;
        } finally {
            this.LIZ.unlock();
        }
    }

    public final C2378541Hx3 LJ() {
        this.LIZ.lock();
        if (this.LIZIZ.size() == 0) {
            this.LIZ.unlock();
            return null;
        }
        C2378541Hx3 c2378541Hx3 = this.LIZIZ.get(r1.size() - 1);
        this.LIZIZ.remove(c2378541Hx3);
        this.LIZ.unlock();
        return c2378541Hx3;
    }

    public final boolean LIZ(String str) {
        int i = 0;
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        Boolean bool = Boolean.FALSE;
        this.LIZ.lock();
        while (true) {
            if (i >= this.LIZIZ.size()) {
                break;
            }
            if (this.LIZIZ.get(i).LJ(str) != null) {
                bool = Boolean.TRUE;
                break;
            }
            i++;
        }
        this.LIZ.unlock();
        return bool.booleanValue();
    }

    public final C2378541Hx3 LIZLLL(String str) {
        C2378541Hx3 c2378541Hx3 = null;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        this.LIZ.lock();
        int i = 0;
        while (true) {
            if (i >= this.LIZIZ.size()) {
                break;
            }
            C2378541Hx3 c2378541Hx32 = this.LIZIZ.get(i);
            if (c2378541Hx32.LJ(str) != null) {
                c2378541Hx3 = c2378541Hx32;
                break;
            }
            i++;
        }
        this.LIZ.unlock();
        return c2378541Hx3;
    }

    public final C2378541Hx3 LJFF(String str) {
        C2378541Hx3 c2378541Hx3 = null;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        this.LIZ.lock();
        int i = 0;
        while (true) {
            if (i >= this.LIZIZ.size()) {
                break;
            }
            C2378541Hx3 c2378541Hx32 = this.LIZIZ.get(i);
            if (c2378541Hx32.LJ(str) != null) {
                c2378541Hx3 = c2378541Hx32;
                this.LIZIZ.remove(c2378541Hx3);
                break;
            }
            i++;
        }
        this.LIZ.unlock();
        return c2378541Hx3;
    }

    public final void LJI(C2378541Hx3 c2378541Hx3) {
        if (!TextUtils.isEmpty(c2378541Hx3.LIZ) && LJII(c2378541Hx3.LIZ) != null) {
            return;
        }
        Iterator it = ((CopyOnWriteArrayList) c2378541Hx3.LJIL).iterator();
        while (it.hasNext() && LJFF(((C2378591Hx8) it.next()).LIZ) == null) {
        }
    }

    public final C2378541Hx3 LJII(String str) {
        C2378541Hx3 c2378541Hx3 = null;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        this.LIZ.lock();
        int i = 0;
        while (true) {
            if (i >= this.LIZIZ.size()) {
                break;
            }
            C2378541Hx3 c2378541Hx32 = this.LIZIZ.get(i);
            if (!TextUtils.isEmpty(c2378541Hx32.LIZ) && c2378541Hx32.LIZ.equals(str)) {
                c2378541Hx3 = c2378541Hx32;
                this.LIZIZ.remove(c2378541Hx3);
                break;
            }
            i++;
        }
        this.LIZ.unlock();
        return c2378541Hx3;
    }

    public final boolean LIZJ(C2378541Hx3 c2378541Hx3) {
        Boolean boolValueOf;
        Boolean bool;
        boolean z = false;
        if (c2378541Hx3 == null || ((CopyOnWriteArrayList) c2378541Hx3.LJIL).size() == 0) {
            return false;
        }
        this.LIZ.lock();
        if (this.LIZJ >= 1) {
            if (this.LIZIZ.size() >= this.LIZJ) {
                z = true;
            }
            boolValueOf = Boolean.valueOf(z);
        } else {
            boolValueOf = Boolean.FALSE;
        }
        if (boolValueOf.booleanValue()) {
            bool = Boolean.FALSE;
        } else {
            this.LIZIZ.add(c2378541Hx3);
            bool = Boolean.TRUE;
        }
        this.LIZ.unlock();
        return bool.booleanValue();
    }
}
