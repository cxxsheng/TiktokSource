package X;

/* renamed from: X.0LBS, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C0LBS {
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0056, code lost:
    
        return true;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean LIZ(float r13, int r14, java.lang.String r15) {
        /*
            java.lang.String r0 = "filePath"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r15, r0)
            android.graphics.Bitmap r8 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile(r15)
            r12 = 0
            if (r8 == 0) goto L57
            boolean r0 = r8.isRecycled()
            if (r0 != 0) goto L57
            int r7 = r8.getWidth()
            int r6 = r8.getHeight()
            long r2 = (long) r7
            long r0 = (long) r6
            long r2 = r2 * r0
            r4 = 0
            int r0 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r0 == 0) goto L57
            r10 = 0
        L24:
            if (r10 >= r6) goto L4f
            r9 = 0
        L27:
            if (r9 >= r7) goto L4c
            int r11 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_getPixel(r8, r9, r10)
            int r1 = android.graphics.Color.red(r11)
            int r0 = android.graphics.Color.green(r11)
            int r1 = r1 + r0
            int r0 = android.graphics.Color.blue(r11)
            int r1 = r1 + r0
            int r0 = r1 / 3
            if (r0 > r14) goto L42
            r0 = 1
            long r4 = r4 + r0
        L42:
            float r1 = (float) r4
            float r0 = (float) r2
            float r1 = r1 / r0
            int r0 = (r1 > r13 ? 1 : (r1 == r13 ? 0 : -1))
            if (r0 >= 0) goto L56
            int r9 = r9 + 1
            goto L27
        L4c:
            int r10 = r10 + 1
            goto L24
        L4f:
            float r1 = (float) r4
            float r0 = (float) r2
            float r1 = r1 / r0
            int r0 = (r1 > r13 ? 1 : (r1 == r13 ? 0 : -1))
            if (r0 < 0) goto L57
        L56:
            r12 = 1
        L57:
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0LBS.LIZ(float, int, java.lang.String):boolean");
    }
}
