package X;

/* renamed from: X.0H6V, reason: invalid class name */
/* loaded from: classes3.dex */
public class C0H6V {
    public final String LIZ;
    public final String LIZIZ;

    /* JADX WARN: Removed duplicated region for block: B:18:0x0036  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String LIZ() {
        /*
            r6 = this;
            java.lang.String r5 = ""
            java.lang.String r4 = r6.LIZ     // Catch: java.lang.Exception -> L81
            int r3 = r4.hashCode()     // Catch: java.lang.Exception -> L81
            r0 = 3117372(0x2f913c, float:4.368369E-39)
            r1 = 2
            r2 = 1
            if (r3 == r0) goto L2c
            r0 = 3351856(0x332530, float:4.69695E-39)
            if (r3 == r0) goto L22
            r0 = 949547143(0x3898f087, float:7.2927265E-5)
            if (r3 != r0) goto L36
            java.lang.String r0 = "coloros"
            boolean r0 = r4.equals(r0)     // Catch: java.lang.Exception -> L81
            if (r0 == 0) goto L36
            goto L38
        L22:
            java.lang.String r0 = "miui"
            boolean r0 = r4.equals(r0)     // Catch: java.lang.Exception -> L81
            if (r0 == 0) goto L36
            r0 = 1
            goto L39
        L2c:
            java.lang.String r0 = "emui"
            boolean r0 = r4.equals(r0)     // Catch: java.lang.Exception -> L81
            if (r0 == 0) goto L36
            r0 = 2
            goto L39
        L36:
            r0 = -1
            goto L39
        L38:
            r0 = 0
        L39:
            if (r0 == 0) goto L6e
            if (r0 == r2) goto L5b
            if (r0 == r1) goto L40
            return r5
        L40:
            java.lang.String r1 = r6.LIZIZ     // Catch: java.lang.Exception -> L81
            java.lang.String r0 = "EmotionUI_\\d+(.\\d+)*"
            java.lang.String r2 = X.C440360H8l.LJIIIIZZ(r1, r0)     // Catch: java.lang.Exception -> L81
            boolean r0 = android.text.TextUtils.isEmpty(r2)     // Catch: java.lang.Exception -> L81
            if (r0 != 0) goto L5a
            int r1 = r2.length()     // Catch: java.lang.Exception -> L81
            r0 = 10
            if (r1 <= r0) goto L5a
            java.lang.String r5 = r2.substring(r0)     // Catch: java.lang.Exception -> L81
        L5a:
            return r5
        L5b:
            java.lang.String r1 = r6.LIZIZ     // Catch: java.lang.Exception -> L81
            java.lang.String r0 = "V\\d+(.\\d+)*"
            java.lang.String r1 = X.C440360H8l.LJIIIIZZ(r1, r0)     // Catch: java.lang.Exception -> L81
            boolean r0 = android.text.TextUtils.isEmpty(r1)     // Catch: java.lang.Exception -> L81
            if (r0 != 0) goto L6d
            java.lang.String r5 = r1.substring(r2)     // Catch: java.lang.Exception -> L81
        L6d:
            return r5
        L6e:
            java.lang.String r1 = r6.LIZIZ     // Catch: java.lang.Exception -> L81
            java.lang.String r0 = "V\\d+\\.\\d+\\.\\d+"
            java.lang.String r1 = X.C440360H8l.LJIIIIZZ(r1, r0)     // Catch: java.lang.Exception -> L81
            boolean r0 = android.text.TextUtils.isEmpty(r1)     // Catch: java.lang.Exception -> L81
            if (r0 != 0) goto L80
            java.lang.String r5 = r1.substring(r2)     // Catch: java.lang.Exception -> L81
        L80:
            return r5
        L81:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Exception"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.b.a.ug.leg.sho2.rom3"
            java.lang.String r0 = "getSpecificVersion"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0H6V.LIZ():java.lang.String");
    }

    public C0H6V(String str, String str2) {
        this.LIZ = str;
        this.LIZIZ = str2;
    }
}
