package X;

import java.lang.ref.SoftReference;

/* renamed from: X.19uc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public abstract class AbstractC21731919uc implements InterfaceC21731819ub {
    public static boolean LJFF = true;
    public int LIZ;
    public String LIZIZ;
    public String LIZJ;
    public Class LIZLLL;
    public C21732019ud LJ;

    public abstract String LIZ();

    public final String toString() {
        C21732319ug c21732319ug = C21732319ug.LJFF;
        return LIZIZ();
    }

    public final String LIZIZ() {
        String strLIZ;
        C21732319ug c21732319ug = C21732319ug.LJFF;
        if (LJFF) {
            C21732019ud c21732019ud = this.LJ;
            if (c21732019ud == null) {
                try {
                    this.LJ = new C21732019ud();
                } catch (Throwable unused) {
                    LJFF = false;
                }
            } else {
                int i = c21732319ug.LJ;
                String[] strArr = (String[]) c21732019ud.LIZ.get();
                if (strArr != null) {
                    strLIZ = strArr[i];
                }
            }
            strLIZ = null;
        } else {
            strLIZ = null;
        }
        if (strLIZ == null) {
            strLIZ = LIZ();
        }
        if (LJFF) {
            C21732019ud c21732019ud2 = this.LJ;
            int i2 = c21732319ug.LJ;
            Object[] objArr = (Object[]) c21732019ud2.LIZ.get();
            Object[] objArr2 = objArr;
            if (objArr == null) {
                String[] strArr2 = new String[3];
                c21732019ud2.LIZ = new SoftReference(strArr2);
                objArr2 = strArr2;
            }
            objArr2[i2] = strLIZ;
        }
        return strLIZ;
    }

    public AbstractC21731919uc(String str, int i, Class cls) {
        this.LIZ = i;
        this.LIZIZ = str;
        this.LIZLLL = cls;
    }
}
