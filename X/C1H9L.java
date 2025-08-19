package X;

/* renamed from: X.1H9L, reason: invalid class name */
/* loaded from: classes48.dex */
public final class C1H9L {
    public Object[] LIZ;
    public int LIZIZ;

    public final void LIZ(Object obj) {
        int i = this.LIZIZ;
        Object[] objArr = this.LIZ;
        if (objArr == null) {
            objArr = new Object[16];
            this.LIZ = objArr;
        } else if (i == objArr.length) {
            Object[] objArr2 = new Object[(i >> 2) + i];
            System.arraycopy(objArr, 0, objArr2, 0, i);
            this.LIZ = objArr2;
            objArr = objArr2;
        }
        objArr[i] = obj;
        this.LIZIZ = i + 1;
    }
}
