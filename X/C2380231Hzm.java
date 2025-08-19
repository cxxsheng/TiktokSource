package X;

import java.util.Iterator;

/* renamed from: X.1Hzm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2380231Hzm implements Iterator<C2380241Hzn> {
    public int a;
    public final /* synthetic */ C2380221Hzl b;

    @Override // java.util.Iterator
    public final boolean hasNext() {
        int i = this.a;
        if (i >= 0 && i < this.b.LIZJ) {
            return true;
        }
        return false;
    }

    @Override // java.util.Iterator
    public final C2380241Hzn next() {
        C2380221Hzl c2380221Hzl = this.b;
        int i = this.a;
        int i2 = c2380221Hzl.LIZIZ + i;
        C2380241Hzn[] c2380241HznArr = c2380221Hzl.LIZ;
        C2380241Hzn c2380241Hzn = c2380241HznArr[i2 % c2380241HznArr.length];
        if (c2380241Hzn != null) {
            this.a = i + 1;
        }
        return c2380241Hzn;
    }

    public C2380231Hzm(C2380221Hzl c2380221Hzl, int i) {
        this.b = c2380221Hzl;
        this.a = c2380221Hzl.LIZIZ(i);
    }
}
