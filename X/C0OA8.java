package X;

import android.graphics.Bitmap;
import java.util.ArrayList;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: X.0OA8, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0OA8 {
    public static final ConcurrentHashMap<Integer, ArrayList<Bitmap>> LIZ = new ConcurrentHashMap<>();

    /* JADX WARN: Removed duplicated region for block: B:14:0x0045 A[Catch: all -> 0x005b, TryCatch #2 {, blocks: (B:8:0x001d, B:10:0x0023, B:12:0x0034, B:14:0x0045, B:16:0x0053), top: B:46:0x001d }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static android.graphics.Bitmap LIZ(com.airbnb.lottie.LottieDrawable r9, android.graphics.Bitmap.Config r10, android.util.DisplayMetrics r11) {
        /*
            int r7 = r9.layoutWidth
            int r6 = r9.layoutHeight
            r0 = 0
            if (r7 <= 0) goto La8
            if (r6 <= 0) goto La8
            int r8 = r9.hashCode()
            java.util.concurrent.ConcurrentHashMap<java.lang.Integer, java.util.ArrayList<android.graphics.Bitmap>> r5 = X.C0OA8.LIZ
            java.lang.Integer r1 = java.lang.Integer.valueOf(r8)
            java.lang.Object r3 = r5.get(r1)
            java.util.ArrayList r3 = (java.util.ArrayList) r3
            r4 = 0
            if (r3 == 0) goto L5f
            monitor-enter(r3)
            int r1 = r3.size()     // Catch: java.lang.Throwable -> L5b
            if (r1 <= 0) goto L5e
            java.lang.Object r2 = r3.get(r4)     // Catch: java.lang.Throwable -> L5b
            java.lang.String r1 = "cacheTmp[0]"
            kotlin.jvm.internal.Intrinsics.checkExpressionValueIsNotNull(r2, r1)     // Catch: java.lang.Throwable -> L5b
            android.graphics.Bitmap r2 = (android.graphics.Bitmap) r2     // Catch: java.lang.Throwable -> L5b
            int r1 = r2.getWidth()     // Catch: java.lang.Throwable -> L5b
            if (r1 != r7) goto L45
            java.lang.Object r2 = r3.get(r4)     // Catch: java.lang.Throwable -> L5b
            java.lang.String r1 = "cacheTmp[0]"
            kotlin.jvm.internal.Intrinsics.checkExpressionValueIsNotNull(r2, r1)     // Catch: java.lang.Throwable -> L5b
            android.graphics.Bitmap r2 = (android.graphics.Bitmap) r2     // Catch: java.lang.Throwable -> L5b
            int r1 = r2.getHeight()     // Catch: java.lang.Throwable -> L5b
            if (r1 == r6) goto L5e
        L45:
            int r2 = r9.hashCode()     // Catch: java.lang.Throwable -> L5b
            java.lang.Integer r1 = java.lang.Integer.valueOf(r2)     // Catch: java.lang.Throwable -> L5b
            java.lang.Object r1 = r5.get(r1)     // Catch: java.lang.Throwable -> L5b
            if (r1 == 0) goto L5e
            java.lang.Integer r1 = java.lang.Integer.valueOf(r2)     // Catch: java.lang.Throwable -> L5b
            r5.remove(r1)     // Catch: java.lang.Throwable -> L5b
            goto L5e
        L5b:
            r0 = move-exception
            monitor-exit(r3)
            throw r0
        L5e:
            monitor-exit(r3)
        L5f:
            java.lang.Integer r1 = java.lang.Integer.valueOf(r8)
            java.lang.Object r1 = r5.get(r1)
            if (r1 != 0) goto L8a
            java.util.ArrayList r3 = new java.util.ArrayList
            r1 = 2
            r3.<init>(r1)
            java.lang.Integer r1 = java.lang.Integer.valueOf(r8)
            r5.put(r1, r3)
            android.graphics.Bitmap r2 = android.graphics.Bitmap.createBitmap(r11, r7, r6, r10)
            android.graphics.Bitmap r1 = android.graphics.Bitmap.createBitmap(r11, r7, r6, r10)
            monitor-enter(r3)
            r3.add(r2)     // Catch: java.lang.Throwable -> L86
            r3.add(r1)     // Catch: java.lang.Throwable -> L86
            goto L89
        L86:
            r0 = move-exception
            monitor-exit(r3)
            throw r0
        L89:
            monitor-exit(r3)
        L8a:
            java.lang.Integer r1 = java.lang.Integer.valueOf(r8)
            java.lang.Object r2 = r5.get(r1)
            java.util.ArrayList r2 = (java.util.ArrayList) r2
            if (r2 == 0) goto La8
            monitor-enter(r2)
            int r1 = r2.size()     // Catch: java.lang.Throwable -> La5
            if (r1 == 0) goto La3
            java.lang.Object r0 = r2.remove(r4)     // Catch: java.lang.Throwable -> La5
            android.graphics.Bitmap r0 = (android.graphics.Bitmap) r0     // Catch: java.lang.Throwable -> La5
        La3:
            monitor-exit(r2)
            return r0
        La5:
            r0 = move-exception
            monitor-exit(r2)
            throw r0
        La8:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0OA8.LIZ(com.airbnb.lottie.LottieDrawable, android.graphics.Bitmap$Config, android.util.DisplayMetrics):android.graphics.Bitmap");
    }
}
