package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0Wjf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C835720Wjf {
    public static final C835720Wjf LIZ = new C835720Wjf();

    public static boolean LIZJ(String str) {
        if (str != null) {
            int iHashCode = str.hashCode();
            if (iHashCode != -2079908072) {
                if (iHashCode != -2079578164) {
                    if (iHashCode != -54130537 || !str.equals("sub_goods")) {
                        return false;
                    }
                    return true;
                }
                if (!str.equals("sub_text")) {
                    return false;
                }
                return true;
            }
            if (!str.equals("sub_icon")) {
                return false;
            }
            return true;
        }
        return false;
    }

    public static String LIZIZ(int i, String str) {
        String strRelease = "";
        if (str != null) {
            int i2 = 0;
            for (int i3 = 0; i3 < str.length(); i3++) {
                char cCharAt = str.charAt(i3);
                LIZ.getClass();
                int i4 = 1;
                if (19968 <= cCharAt && cCharAt < 40870) {
                    i4 = 2;
                }
                i2 += i4;
                if (i2 <= i) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(strRelease);
                    sb.append(cCharAt);
                    strRelease = StringBuilderCache.release(sb);
                } else {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(strRelease);
                    sb2.append("...");
                    return StringBuilderCache.release(sb2);
                }
            }
        }
        return strRelease;
    }

    /* JADX WARN: Removed duplicated region for block: B:56:0x00f5 A[Catch: Exception -> 0x0185, PHI: r5 r8
      0x00f5: PHI (r5v10 java.lang.String) = (r5v8 java.lang.String), (r5v11 java.lang.String) binds: [B:55:0x00f3, B:51:0x00ee] A[DONT_GENERATE, DONT_INLINE]
      0x00f5: PHI (r8v9 org.json.JSONObject) = (r8v7 org.json.JSONObject), (r8v11 org.json.JSONObject) binds: [B:55:0x00f3, B:51:0x00ee] A[DONT_GENERATE, DONT_INLINE], TryCatch #1 {Exception -> 0x0185, blocks: (B:41:0x00ca, B:43:0x00d2, B:45:0x00da, B:48:0x00e2, B:50:0x00e8, B:56:0x00f5, B:61:0x0103), top: B:73:0x00ca }] */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00fd A[PHI: r5
      0x00fd: PHI (r5v9 java.lang.String) = (r5v8 java.lang.String), (r5v10 java.lang.String) binds: [B:55:0x00f3, B:57:0x00fb] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static android.view.View LIZ(android.content.Context r14, java.lang.String r15) {
        /*
            Method dump skipped, instructions count: 394
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C835720Wjf.LIZ(android.content.Context, java.lang.String):android.view.View");
    }
}
