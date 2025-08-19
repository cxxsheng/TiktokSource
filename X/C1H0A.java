package X;

/* renamed from: X.1H0A, reason: invalid class name */
/* loaded from: classes48.dex */
public abstract class C1H0A implements C1H02 {
    public final int[] LIZ;
    public final /* synthetic */ C1H05 LIZIZ;

    public C1H0A(C1H05 c1h05, int[] iArr) {
        this.LIZIZ = c1h05;
        if (c1h05.j == 2) {
            int length = iArr.length;
            int[] iArr2 = new int[length + 2];
            int i = length - 1;
            System.arraycopy(iArr, 0, iArr2, 0, i);
            iArr2[i] = 12352;
            iArr2[length] = 4;
            iArr2[length + 1] = 12344;
            iArr = iArr2;
        }
        this.LIZ = iArr;
    }
}
