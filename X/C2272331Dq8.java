package X;

import java.util.Iterator;

/* renamed from: X.1Dq8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public class C2272331Dq8 implements Iterator<C2272311Dq6> {
    public int a;
    public final /* synthetic */ C2272321Dq7 b;

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (this.a < this.b.a) {
            return true;
        }
        return false;
    }

    @Override // java.util.Iterator
    public final C2272311Dq6 next() {
        C2272321Dq7 c2272321Dq7 = this.b;
        String[] strArr = c2272321Dq7.c;
        int i = this.a;
        String str = strArr[i];
        String str2 = c2272321Dq7.b[i];
        if (str == null) {
            str = "";
        }
        C2272311Dq6 c2272311Dq6 = new C2272311Dq6(str2, str, c2272321Dq7);
        this.a++;
        return c2272311Dq6;
    }

    @Override // java.util.Iterator
    public final void remove() {
        C2272321Dq7 c2272321Dq7 = this.b;
        int i = this.a - 1;
        this.a = i;
        int i2 = c2272321Dq7.a;
        if (i >= i2) {
            throw new IllegalArgumentException("Must be false");
        }
        int i3 = (i2 - i) - 1;
        if (i3 > 0) {
            String[] strArr = c2272321Dq7.b;
            int i4 = i + 1;
            System.arraycopy(strArr, i4, strArr, i, i3);
            String[] strArr2 = c2272321Dq7.c;
            System.arraycopy(strArr2, i4, strArr2, i, i3);
        }
        int i5 = c2272321Dq7.a - 1;
        c2272321Dq7.a = i5;
        c2272321Dq7.b[i5] = null;
        c2272321Dq7.c[i5] = null;
    }

    public C2272331Dq8(C2272321Dq7 c2272321Dq7) {
        this.b = c2272321Dq7;
    }
}
