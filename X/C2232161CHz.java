package X;

import android.graphics.Path;
import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.1CHz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2232161CHz {
    public static C1CI0[] LJ(C1CI0[] c1ci0Arr) {
        if (c1ci0Arr == null) {
            return null;
        }
        C1CI0[] c1ci0Arr2 = new C1CI0[c1ci0Arr.length];
        for (int i = 0; i < c1ci0Arr.length; i++) {
            c1ci0Arr2[i] = new C1CI0(c1ci0Arr[i]);
        }
        return c1ci0Arr2;
    }

    public static Path LIZLLL(String str) {
        Path path = new Path();
        C1CI0[] c1ci0ArrLIZJ = LIZJ(str);
        if (c1ci0ArrLIZJ != null) {
            try {
                C1CI0.LIZIZ(c1ci0ArrLIZJ, path);
                return path;
            } catch (RuntimeException e) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Error in parsing ");
                sb.append(str);
                throw new RuntimeException(StringBuilderCache.release(sb), e);
            }
        }
        return null;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00ab A[PHI: r16
      0x00ab: PHI (r16v5 boolean) = (r16v2 boolean), (r16v2 boolean), (r16v2 boolean), (r16v4 boolean) binds: [B:41:0x00a8, B:50:0x00bb, B:51:0x00bd, B:47:0x00b3] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00f0 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:83:0x00ae A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:87:0x00c3 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static X.C1CI0[] LIZJ(java.lang.String r16) {
        /*
            Method dump skipped, instructions count: 286
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2232161CHz.LIZJ(java.lang.String):X.1CI0[]");
    }

    public static float[] LIZIZ(float[] fArr, int i) {
        if (i >= 0) {
            float[] fArr2 = new float[i];
            System.arraycopy(fArr, 0, fArr2, 0, Math.min(i, fArr.length));
            return fArr2;
        }
        throw new IllegalArgumentException();
    }

    public static boolean LIZ(C1CI0[] c1ci0Arr, C1CI0[] c1ci0Arr2) {
        if (c1ci0Arr == null || c1ci0Arr2 == null || c1ci0Arr.length != c1ci0Arr2.length) {
            return false;
        }
        for (int i = 0; i < c1ci0Arr.length; i++) {
            C1CI0 c1ci0 = c1ci0Arr[i];
            char c = c1ci0.LIZ;
            C1CI0 c1ci02 = c1ci0Arr2[i];
            if (c != c1ci02.LIZ || c1ci0.LIZIZ.length != c1ci02.LIZIZ.length) {
                return false;
            }
        }
        return true;
    }
}
