package com.bytedance.android.gamecp.download.applink;

/* loaded from: classes35.dex */
public final class MarketOnlineStatusChecker {
    public static final String LIZ = MarketOnlineStatusChecker.class.getSimpleName();
    public static int LIZIZ = 0;

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:12:0x001f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean LIZ(int r6) {
        /*
            int r0 = com.bytedance.android.gamecp.download.applink.MarketOnlineStatusChecker.LIZIZ
            r2 = 15
            r5 = 0
            r4 = 1
            if (r0 == 0) goto L10
            if (r0 != r2) goto Lb
            return r4
        Lb:
            r6 = r6 & r0
            if (r6 != r0) goto Lf
            r5 = 1
        Lf:
            return r5
        L10:
            java.lang.String r3 = com.ss.android.socialbase.appdownloader.util.RomUtils.getName()
            r3.getClass()
            int r0 = r3.hashCode()
            r1 = 2
            switch(r0) {
                case 2132284: goto L76;
                case 2366768: goto L69;
                case 2634924: goto L5d;
                case 1547013345: goto L50;
                default: goto L1f;
            }
        L1f:
            boolean r0 = com.ss.android.socialbase.appdownloader.util.RomUtils.isOppo()
            if (r0 == 0) goto L4d
            com.bytedance.android.gamecp.download.applink.MarketOnlineStatusChecker.LIZIZ = r1
        L27:
            java.lang.String r3 = com.bytedance.android.gamecp.download.applink.MarketOnlineStatusChecker.LIZ
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "当前的应用商店标识为:"
            r1.append(r0)
            int r0 = com.bytedance.android.gamecp.download.applink.MarketOnlineStatusChecker.LIZIZ
            r1.append(r0)
            java.lang.String r0 = ",打包传递的上架标识为:"
            r1.append(r0)
            r1.append(r6)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r0 = "isApkInMarket"
            X.C11W1.LJ(r3, r0, r1)
            int r0 = com.bytedance.android.gamecp.download.applink.MarketOnlineStatusChecker.LIZIZ
            if (r0 != r2) goto L81
            return r4
        L4d:
            com.bytedance.android.gamecp.download.applink.MarketOnlineStatusChecker.LIZIZ = r2
            goto L27
        L50:
            java.lang.String r0 = "MAGICUI"
            boolean r0 = r3.equals(r0)
            if (r0 == 0) goto L1f
            r0 = 16
            com.bytedance.android.gamecp.download.applink.MarketOnlineStatusChecker.LIZIZ = r0
            goto L27
        L5d:
            java.lang.String r0 = "VIVO"
            boolean r0 = r3.equals(r0)
            if (r0 == 0) goto L1f
            r0 = 4
            com.bytedance.android.gamecp.download.applink.MarketOnlineStatusChecker.LIZIZ = r0
            goto L27
        L69:
            java.lang.String r0 = "MIUI"
            boolean r0 = r3.equals(r0)
            if (r0 == 0) goto L1f
            r0 = 8
            com.bytedance.android.gamecp.download.applink.MarketOnlineStatusChecker.LIZIZ = r0
            goto L27
        L76:
            java.lang.String r0 = "EMUI"
            boolean r0 = r3.equals(r0)
            if (r0 == 0) goto L1f
            com.bytedance.android.gamecp.download.applink.MarketOnlineStatusChecker.LIZIZ = r4
            goto L27
        L81:
            r6 = r6 & r0
            if (r6 != r0) goto L85
            r5 = 1
        L85:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.gamecp.download.applink.MarketOnlineStatusChecker.LIZ(int):boolean");
    }
}
