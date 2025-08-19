package X;

import com.bytedance.ies.abmock.SettingsManager;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1AnS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2194231AnS {
    public static final HashMap<String, String> LIZ(C1920200zxX c1920200zxX) {
        int i;
        String str;
        HashMap<String, String> map = new HashMap<>();
        if (c1920200zxX != null && (!LIZIZ(c1920200zxX))) {
            i = c1920200zxX.LIZ;
        } else {
            i = -1;
        }
        map.put("risk_result", String.valueOf(i));
        if (c1920200zxX == null || !(!LIZIZ(c1920200zxX)) || (str = c1920200zxX.LIZIZ) == null) {
            str = "";
        }
        map.put("log_id", str);
        return map;
    }

    public static final boolean LIZIZ(C1920200zxX c1920200zxX) {
        Intrinsics.checkNotNullParameter(c1920200zxX, "<this>");
        if (c1920200zxX.LIZ == -1) {
            return true;
        }
        long jCurrentTimeMillis = System.currentTimeMillis() - c1920200zxX.LIZJ;
        C2194251AnU c2194251AnU = (C2194251AnU) SettingsManager.getInstance().getValueSafely("music_risk_info_config", C2194251AnU.class, null);
        if (c2194251AnU == null) {
            c2194251AnU = C2194241AnT.LIZ;
        }
        if (jCurrentTimeMillis >= c2194251AnU.LIZ() * 1000) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x001d A[PHI: r4
      0x001d: PHI (r4v1 int) = (r4v0 int), (r4v3 int), (r4v3 int) binds: [B:15:0x0034, B:8:0x0017, B:10:0x001b] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.util.HashMap<java.lang.String, java.lang.String> LIZJ(java.util.HashMap<java.lang.String, java.lang.String> r5, X.C1920200zxX r6) {
        /*
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            if (r6 == 0) goto L33
            boolean r0 = LIZIZ(r6)
            r0 = r0 ^ 1
            if (r0 == 0) goto L33
            int r4 = r6.LIZ
        L11:
            boolean r0 = LIZIZ(r6)
            r0 = r0 ^ 1
            if (r0 == 0) goto L1d
            java.lang.String r3 = r6.LIZIZ
            if (r3 != 0) goto L1f
        L1d:
            java.lang.String r3 = ""
        L1f:
            java.util.HashMap r2 = new java.util.HashMap
            r2.<init>(r5)
            java.lang.String r1 = "risk_result"
            java.lang.String r0 = java.lang.String.valueOf(r4)
            r2.put(r1, r0)
            java.lang.String r0 = "log_id"
            r2.put(r0, r3)
            return r2
        L33:
            r4 = -1
            if (r6 == 0) goto L1d
            goto L11
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2194231AnS.LIZJ(java.util.HashMap, X.0zxX):java.util.HashMap");
    }
}
