package X;

import android.graphics.Bitmap;

/* renamed from: X.0wGF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1778040wGF {
    public static Bitmap LIZIZ;
    public static final Bitmap.Config LIZ = Bitmap.Config.ARGB_8888;
    public static final float LIZJ = 0.1f;

    /* JADX WARN: Removed duplicated region for block: B:18:0x0067 A[PHI: r4 r5
      0x0067: PHI (r4v1 boolean) = (r4v2 boolean), (r4v3 boolean) binds: [B:17:0x0065, B:15:0x0051] A[DONT_GENERATE, DONT_INLINE]
      0x0067: PHI (r5v0 android.graphics.Bitmap) = (r5v2 android.graphics.Bitmap), (r5v3 android.graphics.Bitmap) binds: [B:17:0x0065, B:15:0x0051] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00a0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static X.C1778050wGG LIZ(android.view.View r8) {
        /*
            java.lang.String r0 = "view"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            X.0wGG r3 = new X.0wGG
            r3.<init>()
            int r0 = r8.getWidth()
            float r0 = (float) r0
            float r6 = X.C1778040wGF.LIZJ
            float r0 = r0 * r6
            r1 = 1056964608(0x3f000000, float:0.5)
            float r0 = r0 + r1
            int r7 = (int) r0
            int r0 = r8.getHeight()
            float r0 = (float) r0
            float r0 = r0 * r6
            float r0 = r0 + r1
            int r2 = (int) r0
            if (r7 <= 0) goto L23
            if (r2 > 0) goto L2b
        L23:
            int r7 = r8.getWidth()
            int r2 = r8.getHeight()
        L2b:
            android.graphics.Bitmap r0 = X.C1778040wGF.LIZIZ
            if (r0 == 0) goto La0
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            boolean r0 = r0.isRecycled()
            if (r0 != 0) goto La0
            android.graphics.Bitmap r0 = X.C1778040wGF.LIZIZ
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            int r0 = r0.getWidth()
            if (r0 != r7) goto La0
            android.graphics.Bitmap r0 = X.C1778040wGF.LIZIZ
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            int r0 = r0.getHeight()
            if (r0 != r2) goto La0
            android.graphics.Bitmap r5 = X.C1778040wGF.LIZIZ
            r4 = 0
            if (r5 != 0) goto L67
        L53:
            android.content.Context r0 = r8.getContext()
            android.content.res.Resources r0 = r0.getResources()
            android.util.DisplayMetrics r1 = r0.getDisplayMetrics()
            android.graphics.Bitmap$Config r0 = X.C1778040wGF.LIZ
            android.graphics.Bitmap r5 = android.graphics.Bitmap.createBitmap(r1, r7, r2, r0)
            if (r5 == 0) goto L9d
        L67:
            android.graphics.Canvas r2 = new android.graphics.Canvas
            r2.<init>(r5)
            r2.scale(r6, r6)
            r8.computeScroll()
            int r0 = r8.getScrollX()
            float r0 = (float) r0
            float r1 = -r0
            int r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(r8)
            float r0 = (float) r0
            float r0 = -r0
            r2.translate(r1, r0)
            r8.draw(r2)
            if (r4 == 0) goto L9b
            android.graphics.Bitmap r0 = X.C1778040wGF.LIZIZ
            if (r0 == 0) goto L9b
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            boolean r0 = r0.isRecycled()
            if (r0 != 0) goto L9b
            android.graphics.Bitmap r0 = X.C1778040wGF.LIZIZ
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            r0.recycle()
        L9b:
            X.C1778040wGF.LIZIZ = r5
        L9d:
            r3.LIZ = r5
            return r3
        La0:
            r4 = 1
            goto L53
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1778040wGF.LIZ(android.view.View):X.0wGG");
    }
}
