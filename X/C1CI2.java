package X;

/* renamed from: X.1CI2, reason: invalid class name */
/* loaded from: classes43.dex */
public abstract class C1CI2 extends C1CI4 {
    public C1CI0[] LIZ;
    public String LIZIZ;
    public final int LIZJ;

    public C1CI2() {
    }

    public C1CI0[] getPathData() {
        return this.LIZ;
    }

    public String getPathName() {
        return this.LIZIZ;
    }

    public C1CI2(C1CI2 c1ci2) {
        this.LIZIZ = c1ci2.LIZIZ;
        this.LIZJ = c1ci2.LIZJ;
        this.LIZ = C2232161CHz.LJ(c1ci2.LIZ);
    }

    public void setPathData(C1CI0[] c1ci0Arr) {
        if (!C2232161CHz.LIZ(this.LIZ, c1ci0Arr)) {
            this.LIZ = C2232161CHz.LJ(c1ci0Arr);
            return;
        }
        C1CI0[] c1ci0Arr2 = this.LIZ;
        for (int i = 0; i < c1ci0Arr.length; i++) {
            c1ci0Arr2[i].LIZ = c1ci0Arr[i].LIZ;
            int i2 = 0;
            while (true) {
                float[] fArr = c1ci0Arr[i].LIZIZ;
                if (i2 < fArr.length) {
                    c1ci0Arr2[i].LIZIZ[i2] = fArr[i2];
                    i2++;
                }
            }
        }
    }
}
