package X;

import java.util.HashMap;

/* renamed from: X.0bDL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C969000bDL {
    public static boolean LIZ(HashMap map) throws NumberFormatException {
        String str;
        String str2;
        if (!C962640b35.LIZIZ) {
            return false;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (map != null && (str = (String) map.get("lastTimeClickSkylight")) != null) {
            long j = Long.parseLong(str);
            if (j > 0) {
                if (jCurrentTimeMillis - j >= C962640b35.LIZJ) {
                    return true;
                }
                if (C962640b35.LJ || (str2 = (String) map.get("isFoldSkylightInLastTime")) == null || !Boolean.parseBoolean(str2)) {
                    return false;
                }
                return true;
            }
        }
        return false;
    }
}
