package X;

import java.util.ArrayList;

/* renamed from: X.1H8w, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public class C2357191H8w {
    public final int a;
    public Object[] b;
    public Object[] c;
    public volatile int d;
    public int e;

    public final String toString() {
        int i = this.a;
        int i2 = this.d;
        ArrayList arrayList = new ArrayList(i2 + 1);
        Object[] objArr = this.b;
        int i3 = 0;
        int i4 = 0;
        while (i3 < i2) {
            arrayList.add(objArr[i4]);
            i3++;
            i4++;
            if (i4 == i) {
                objArr = (Object[]) objArr[i];
                i4 = 0;
            }
        }
        return arrayList.toString();
    }

    public C2357191H8w(int i) {
        this.a = i;
    }

    public final void LIZ(Object obj) {
        if (this.d == 0) {
            Object[] objArr = new Object[this.a + 1];
            this.b = objArr;
            this.c = objArr;
            objArr[0] = obj;
            this.e = 1;
            this.d = 1;
            return;
        }
        int i = this.e;
        int i2 = this.a;
        if (i == i2) {
            Object[] objArr2 = new Object[i2 + 1];
            objArr2[0] = obj;
            this.c[i2] = objArr2;
            this.c = objArr2;
            this.e = 1;
            this.d++;
            return;
        }
        this.c[i] = obj;
        this.e = i + 1;
        this.d++;
    }
}
