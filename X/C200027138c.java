package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Map;

/* renamed from: X.138c, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C200027138c {
    public static boolean LIZ;

    public static String LIZ(Map<String, Float> map) {
        if (map != null) {
            try {
                if (!map.isEmpty()) {
                    Map.Entry<String, Float> entry = null;
                    for (Map.Entry<String, Float> entry2 : map.entrySet()) {
                        if (entry2 != null && (entry == null || entry.getValue().floatValue() < entry2.getValue().floatValue())) {
                            entry = entry2;
                        }
                    }
                    if (entry != null) {
                        return entry.getKey();
                    }
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.har2.se.HARUtils", "getMaxScoreStatus", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        return "0";
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:4:0x0012 A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static int LIZIZ(java.lang.String r9) {
        /*
            r9.getClass()
            int r0 = r9.hashCode()
            r8 = 6
            r7 = 5
            r6 = 4
            r5 = 3
            r4 = 2
            r3 = 1
            r2 = 0
            r1 = -1
            switch(r0) {
                case 49: goto L5e;
                case 50: goto L55;
                case 51: goto L4c;
                case 52: goto L43;
                case 53: goto L3a;
                case 54: goto L31;
                case 1444: goto L28;
                case 1445: goto L1e;
                case 56601: goto L13;
                default: goto L12;
            }
        L12:
            return r2
        L13:
            java.lang.String r0 = "999"
            boolean r0 = r9.equals(r0)
            if (r0 == 0) goto L12
            r0 = 999(0x3e7, float:1.4E-42)
            return r0
        L1e:
            java.lang.String r0 = "-2"
            boolean r0 = r9.equals(r0)
            if (r0 == 0) goto L12
            r0 = -2
            return r0
        L28:
            java.lang.String r0 = "-1"
            boolean r0 = r9.equals(r0)
            if (r0 == 0) goto L12
            return r1
        L31:
            java.lang.String r0 = "6"
            boolean r0 = r9.equals(r0)
            if (r0 == 0) goto L12
            return r8
        L3a:
            java.lang.String r0 = "5"
            boolean r0 = r9.equals(r0)
            if (r0 == 0) goto L12
            return r7
        L43:
            java.lang.String r0 = "4"
            boolean r0 = r9.equals(r0)
            if (r0 == 0) goto L12
            return r6
        L4c:
            java.lang.String r0 = "3"
            boolean r0 = r9.equals(r0)
            if (r0 == 0) goto L12
            return r5
        L55:
            java.lang.String r0 = "2"
            boolean r0 = r9.equals(r0)
            if (r0 == 0) goto L12
            return r4
        L5e:
            java.lang.String r0 = "1"
            boolean r0 = r9.equals(r0)
            if (r0 == 0) goto L12
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C200027138c.LIZIZ(java.lang.String):int");
    }

    public static String LIZJ(String str) {
        str.getClass();
        switch (str.hashCode()) {
            case 49:
                if (!str.equals(ProfileManager.VERSION)) {
                    return "static";
                }
                return "bycar";
            case 50:
                if (!str.equals("2")) {
                    return "static";
                }
                return "walking";
            case 51:
                if (!str.equals("3")) {
                    return "static";
                }
                return "lying";
            case 52:
                if (!str.equals("4")) {
                    return "static";
                }
                return "subway";
            case 53:
                if (!str.equals("5")) {
                    return "static";
                }
                return "driving";
            case 54:
                if (!str.equals("6")) {
                    return "static";
                }
                return "support";
            case 1444:
                if (!str.equals(GeckoXAdapter.INVALID_BUCKET_ID)) {
                    return "static";
                }
                return "disable";
            case 1445:
                if (!str.equals("-2")) {
                    return "static";
                }
                return "error";
            case 56601:
                if (!str.equals("999")) {
                    return "static";
                }
                return "unknown";
            default:
                return "static";
        }
    }
}
