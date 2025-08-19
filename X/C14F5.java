package X;

import android.util.SparseIntArray;
import kotlin.jvm.JvmStatic;
import org.json.JSONException;

/* renamed from: X.14F5, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C14F5 {
    public static final SparseIntArray LIZ;

    static {
        new C14F5();
        LIZ = new SparseIntArray();
    }

    @JvmStatic
    public static final String LIZ(int i) {
        if (!C1289380jY5.LIZIZ.LIZ().booleanValue()) {
            return null;
        }
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    return null;
                }
                return "fav";
            }
            return "dongtai";
        }
        return "post";
    }

    @JvmStatic
    public static final void LIZJ(int i, boolean z) throws JSONException {
        String str;
        String strLIZ = LIZ(i);
        if (strLIZ != null) {
            if (z) {
                str = "personal_profile";
            } else {
                str = "profile";
            }
            C1289380jY5.LJFF(1, str, strLIZ, null);
        }
    }

    @JvmStatic
    public static final void LIZLLL(int i, boolean z) {
        String str;
        String strLIZ = LIZ(i);
        if (strLIZ != null) {
            if (z) {
                str = "personal_profile";
            } else {
                str = "profile";
            }
            C1289380jY5.LJI(str, strLIZ, null);
        }
    }

    @JvmStatic
    public static final void LJ(int i, boolean z) {
        SparseIntArray sparseIntArray;
        int iIndexOfKey;
        if (i != 0 && i != 1 && i != 2) {
            return;
        }
        if ((z && -1 == (i = i | 16)) || (iIndexOfKey = (sparseIntArray = LIZ).indexOfKey(i)) < 0) {
            return;
        }
        sparseIntArray.removeAt(iIndexOfKey);
    }

    @JvmStatic
    public static final void LIZIZ(int i, int i2, boolean z) {
        String str;
        String strLIZ = LIZ(i);
        if (strLIZ != null) {
            if (z) {
                str = "personal_profile";
            } else {
                str = "profile";
            }
            C1289380jY5.LIZIZ(i2, str, strLIZ, null);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x000f  */
    @kotlin.jvm.JvmStatic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void LJFF(int r4, int r5, boolean r6) {
        /*
            java.lang.String r3 = LIZ(r4)
            if (r3 == 0) goto L17
            r2 = 1
            r1 = -1
            if (r4 == 0) goto L1b
            if (r4 == r2) goto L1b
            r0 = 2
            if (r4 == r0) goto L1b
        Lf:
            r2 = 0
        L10:
            if (r6 == 0) goto L18
            java.lang.String r0 = "personal_profile"
        L14:
            X.C1289380jY5.LJIIJJI(r2, r5, r0, r3)
        L17:
            return
        L18:
            java.lang.String r0 = "profile"
            goto L14
        L1b:
            if (r6 == 0) goto L21
            r4 = r4 | 16
            if (r1 == r4) goto Lf
        L21:
            android.util.SparseIntArray r1 = X.C14F5.LIZ
            int r0 = r1.indexOfKey(r4)
            if (r0 >= 0) goto Lf
            r1.put(r4, r2)
            goto L10
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C14F5.LJFF(int, int, boolean):void");
    }
}
