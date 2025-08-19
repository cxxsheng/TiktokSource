package X;

/* renamed from: X.13MB, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C13MB {
    /* JADX WARN: Code restructure failed: missing block: B:37:0x00bc, code lost:
    
        r4 = new kotlin.Pair<>(2, r3.getProductName().toString());
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x00cf, code lost:
    
        r4 = new kotlin.Pair<>(4, r3.getProductName().toString());
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.util.HashMap<java.lang.String, java.lang.Object> LIZ(android.content.Context r11) {
        /*
            java.lang.String r0 = "context"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r0)
            java.util.HashMap r2 = new java.util.HashMap
            r2.<init>()
            long r3 = java.lang.System.currentTimeMillis()
            long r0 = X.C13MC.LIZIZ
            long r3 = r3 - r0
            long r5 = java.lang.Math.abs(r3)
            r3 = 15000(0x3a98, double:7.411E-320)
            int r0 = (r5 > r3 ? 1 : (r5 == r3 ? 0 : -1))
            if (r0 <= 0) goto L53
            android.app.Application r1 = X.C20059413Tx.LIZ
            android.media.AudioManager r0 = X.C13MC.LIZ
            if (r0 != 0) goto L38
            java.lang.String r0 = "audio"
            java.lang.Object r0 = r1.getSystemService(r0)     // Catch: java.lang.Exception -> L2c
            android.media.AudioManager r0 = (android.media.AudioManager) r0     // Catch: java.lang.Exception -> L2c
            X.C13MC.LIZ = r0     // Catch: java.lang.Exception -> L2c
            goto L38
        L2c:
            r5 = move-exception
            java.lang.String r4 = "c.s.a.u.aw.lis1.v2.uti.AudioUtil"
            java.lang.String r3 = "issernu"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r5, r4, r3, r1, r0)
        L38:
            android.media.AudioManager r1 = X.C13MC.LIZ
            r10 = 0
            if (r1 != 0) goto Led
            r0 = 1
        L3e:
            r8 = 0
            r9 = 3
            if (r0 == 0) goto L7b
            kotlin.Pair r4 = new kotlin.Pair
            java.lang.Integer r0 = java.lang.Integer.valueOf(r9)
            r4.<init>(r0, r8)
        L4b:
            X.C13MC.LIZJ = r4
            long r0 = java.lang.System.currentTimeMillis()
            X.C13MC.LIZIZ = r0
        L53:
            kotlin.Pair<java.lang.Integer, java.lang.String> r3 = X.C13MC.LIZJ
            java.lang.Object r1 = r3.getFirst()
            java.lang.String r0 = "audio_route"
            r2.put(r0, r1)
            java.lang.Object r0 = r3.getSecond()
            if (r0 == 0) goto L6d
            java.lang.String r1 = "audio_route_product_name"
            java.lang.Object r0 = r3.getSecond()
            r2.put(r1, r0)
        L6d:
            boolean r0 = com.ss.android.ugc.aweme.audio.AudioUtils.isMusicMuted(r11)
            java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
            java.lang.String r0 = "is_mute"
            r2.put(r0, r1)
            return r2
        L7b:
            r7 = 2
            android.media.AudioDeviceInfo[] r6 = r1.getDevices(r7)
            if (r6 != 0) goto L8c
            kotlin.Pair r4 = new kotlin.Pair
            java.lang.Integer r0 = java.lang.Integer.valueOf(r9)
            r4.<init>(r0, r8)
            goto L4b
        L8c:
            int r5 = r6.length
            r4 = 0
        L8e:
            if (r4 >= r5) goto Le2
            r3 = r6[r4]
            int r1 = r3.getType()
            r0 = 4
            if (r1 == r9) goto Lcf
            if (r1 == r0) goto Lcf
            r0 = 22
            if (r1 != r0) goto Lb2
            kotlin.Pair r4 = new kotlin.Pair
            r0 = 5
            java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
            java.lang.CharSequence r0 = r3.getProductName()
            java.lang.String r0 = r0.toString()
            r4.<init>(r1, r0)
            goto L4b
        Lb2:
            r0 = 7
            if (r1 == r0) goto Lbc
            r0 = 8
            if (r1 == r0) goto Lbc
            int r4 = r4 + 1
            goto L8e
        Lbc:
            kotlin.Pair r4 = new kotlin.Pair
            java.lang.Integer r1 = java.lang.Integer.valueOf(r7)
            java.lang.CharSequence r0 = r3.getProductName()
            java.lang.String r0 = r0.toString()
            r4.<init>(r1, r0)
            goto L4b
        Lcf:
            kotlin.Pair r4 = new kotlin.Pair
            java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
            java.lang.CharSequence r0 = r3.getProductName()
            java.lang.String r0 = r0.toString()
            r4.<init>(r1, r0)
            goto L4b
        Le2:
            kotlin.Pair r4 = new kotlin.Pair
            java.lang.Integer r0 = java.lang.Integer.valueOf(r10)
            r4.<init>(r0, r8)
            goto L4b
        Led:
            r0 = 0
            goto L3e
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C13MB.LIZ(android.content.Context):java.util.HashMap");
    }
}
