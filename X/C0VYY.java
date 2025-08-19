package X;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import org.json.JSONObject;

/* renamed from: X.0VYY, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0VYY {
    public static JSONObject LIZ = null;
    public static String LIZIZ = "<default>";
    public static volatile boolean LIZJ = false;
    public static volatile boolean LIZLLL = LIZJ;
    public static boolean LJ = false;
    public static boolean LJFF = false;
    public static boolean LJI = false;
    public static volatile boolean LJII = false;
    public static int LJIIIIZZ = 1000;
    public static boolean LJIIIZ = false;
    public static boolean LJIIJ = false;
    public static boolean LJIIJJI = false;
    public static boolean LJIIL = false;
    public static boolean LJIILIIL = true;
    public static final C444940HQb LJIILJJIL;
    public static final C444940HQb LJIILL;
    public static final C444940HQb LJIILLIIL;
    public static final C444940HQb LJIIZILJ;
    public static final C444940HQb LJIJ;
    public static final C444940HQb LJIJI;
    public static final C444940HQb LJIJJ;
    public static boolean LJIJJLI;
    public static final C444940HQb LJIL;
    public static final C444940HQb LJJ;
    public static final C444940HQb LJJI;
    public static final C444940HQb LJJIFFI;
    public static final C444940HQb LJJII;
    public static final C444940HQb LJJIII;
    public static final C444940HQb LJJIIJ;
    public static final C444940HQb LJJIIJZLJL;
    public static boolean LJJIIZ;
    public static boolean LJJIIZI;
    public static boolean LJJIJ;
    public static final C0VZ0 LJJIJIIJI;
    public static volatile C0VZ0 LJJIJIIJIL;
    public static final C444940HQb LJJIJIL;
    public static final C444940HQb LJJIJL;
    public static final C444940HQb LJJIJLIJ;
    public static final C444940HQb LJJIL;

    static {
        HashSet hashSet = new HashSet(Arrays.asList("/passport/account/info/v2/", "/passport/token/beat/v2/"));
        LJIILJJIL = new C444940HQb(hashSet, true);
        LJIILL = new C444940HQb(null, false);
        LJIILLIIL = new C444940HQb(null, true);
        LJIIZILJ = new C444940HQb(null, false);
        LJIJ = new C444940HQb(null, true);
        LJIJI = new C444940HQb(null, true);
        LJIJJ = new C444940HQb(null, false);
        LJIJJLI = false;
        LJIL = new C444940HQb(hashSet, true);
        LJJ = new C444940HQb(null, false);
        LJJI = new C444940HQb(null, true);
        LJJIFFI = new C444940HQb(null, false);
        LJJII = new C444940HQb(hashSet, true);
        LJJIII = new C444940HQb(null, false);
        LJJIIJ = new C444940HQb(null, true);
        LJJIIJZLJL = new C444940HQb(null, false);
        LJJIIZ = false;
        LJJIIZI = false;
        LJJIJ = false;
        C0VZ0 c0vz0 = new C0VZ0();
        LJJIJIIJI = c0vz0;
        LJJIJIIJIL = c0vz0;
        LJJIJIL = new C444940HQb(hashSet, true);
        LJJIJL = new C444940HQb(null, false);
        LJJIJLIJ = new C444940HQb(null, true);
        LJJIL = new C444940HQb(null, false);
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x020f  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0218  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0221  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x022a  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0233  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x023e A[PHI: r9
      0x023e: PHI (r9v1 boolean) = (r9v0 boolean), (r9v13 boolean) binds: [B:40:0x023b, B:19:0x0204] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0242 A[PHI: r9 r10
      0x0242: PHI (r9v2 boolean) = (r9v1 boolean), (r9v12 boolean) binds: [B:43:0x023f, B:22:0x020d] A[DONT_GENERATE, DONT_INLINE]
      0x0242: PHI (r10v1 boolean) = (r10v0 boolean), (r10v11 boolean) binds: [B:43:0x023f, B:22:0x020d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0246 A[PHI: r9 r10 r11
      0x0246: PHI (r9v3 boolean) = (r9v2 boolean), (r9v11 boolean) binds: [B:46:0x0243, B:25:0x0216] A[DONT_GENERATE, DONT_INLINE]
      0x0246: PHI (r10v2 boolean) = (r10v1 boolean), (r10v10 boolean) binds: [B:46:0x0243, B:25:0x0216] A[DONT_GENERATE, DONT_INLINE]
      0x0246: PHI (r11v1 boolean) = (r11v0 boolean), (r11v9 boolean) binds: [B:46:0x0243, B:25:0x0216] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x024a A[PHI: r9 r10 r11 r12
      0x024a: PHI (r9v4 boolean) = (r9v3 boolean), (r9v10 boolean) binds: [B:49:0x0247, B:28:0x021f] A[DONT_GENERATE, DONT_INLINE]
      0x024a: PHI (r10v3 boolean) = (r10v2 boolean), (r10v9 boolean) binds: [B:49:0x0247, B:28:0x021f] A[DONT_GENERATE, DONT_INLINE]
      0x024a: PHI (r11v2 boolean) = (r11v1 boolean), (r11v8 boolean) binds: [B:49:0x0247, B:28:0x021f] A[DONT_GENERATE, DONT_INLINE]
      0x024a: PHI (r12v1 boolean) = (r12v0 boolean), (r12v7 boolean) binds: [B:49:0x0247, B:28:0x021f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:54:0x024e A[PHI: r9 r10 r11 r12 r13
      0x024e: PHI (r9v5 boolean) = (r9v4 boolean), (r9v9 boolean) binds: [B:52:0x024b, B:31:0x0228] A[DONT_GENERATE, DONT_INLINE]
      0x024e: PHI (r10v4 boolean) = (r10v3 boolean), (r10v8 boolean) binds: [B:52:0x024b, B:31:0x0228] A[DONT_GENERATE, DONT_INLINE]
      0x024e: PHI (r11v3 boolean) = (r11v2 boolean), (r11v7 boolean) binds: [B:52:0x024b, B:31:0x0228] A[DONT_GENERATE, DONT_INLINE]
      0x024e: PHI (r12v2 boolean) = (r12v1 boolean), (r12v6 boolean) binds: [B:52:0x024b, B:31:0x0228] A[DONT_GENERATE, DONT_INLINE]
      0x024e: PHI (r13v1 boolean) = (r13v0 boolean), (r13v5 boolean) binds: [B:52:0x024b, B:31:0x0228] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0252 A[PHI: r9 r10 r11 r12 r13 r14
      0x0252: PHI (r9v6 boolean) = (r9v5 boolean), (r9v8 boolean) binds: [B:55:0x024f, B:34:0x0231] A[DONT_GENERATE, DONT_INLINE]
      0x0252: PHI (r10v5 boolean) = (r10v4 boolean), (r10v7 boolean) binds: [B:55:0x024f, B:34:0x0231] A[DONT_GENERATE, DONT_INLINE]
      0x0252: PHI (r11v4 boolean) = (r11v3 boolean), (r11v6 boolean) binds: [B:55:0x024f, B:34:0x0231] A[DONT_GENERATE, DONT_INLINE]
      0x0252: PHI (r12v3 boolean) = (r12v2 boolean), (r12v5 boolean) binds: [B:55:0x024f, B:34:0x0231] A[DONT_GENERATE, DONT_INLINE]
      0x0252: PHI (r13v2 boolean) = (r13v1 boolean), (r13v4 boolean) binds: [B:55:0x024f, B:34:0x0231] A[DONT_GENERATE, DONT_INLINE]
      0x0252: PHI (r14v1 boolean) = (r14v0 boolean), (r14v3 boolean) binds: [B:55:0x024f, B:34:0x0231] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean LIZ() {
        /*
            Method dump skipped, instructions count: 737
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0VYY.LIZ():boolean");
    }

    public static int LIZIZ(String str) {
        boolean z;
        LIZ();
        if (LJIJJLI) {
            boolean zLIZJ = LIZJ(str, LJIL, LJJ, LJJI, LJJIFFI);
            if (LIZJ(str, LJJII, LJJIII, LJJIIJ, LJJIIJZLJL)) {
                z = true;
            } else {
                z = false;
            }
            if (zLIZJ) {
                if (!z) {
                    return 1;
                }
                return 3;
            }
            if (z) {
                return 2;
            }
        } else if (LIZJ(str, LJIILJJIL, LJIILL, LJIILLIIL, LJIIZILJ)) {
            return 3;
        }
        return 0;
    }

    public static boolean LIZJ(String str, C444940HQb c444940HQb, C444940HQb c444940HQb2, C444940HQb c444940HQb3, C444940HQb c444940HQb4) {
        if (c444940HQb3.LIZJ.contains(str)) {
            return false;
        }
        Iterator<String> it = c444940HQb4.LIZJ.iterator();
        while (it.hasNext()) {
            if (str.startsWith(it.next())) {
                return false;
            }
        }
        if (c444940HQb.LIZJ.contains(str)) {
            return true;
        }
        Iterator<String> it2 = c444940HQb2.LIZJ.iterator();
        while (it2.hasNext()) {
            if (str.startsWith(it2.next())) {
                return true;
            }
        }
        return false;
    }
}
