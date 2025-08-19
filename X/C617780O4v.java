package X;

/* renamed from: X.0O4v, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C617780O4v {
    /* JADX WARN: Removed duplicated region for block: B:26:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0089 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean LIZ(android.graphics.Rect r10, android.view.View r11) {
        /*
            java.util.LinkedList r6 = new java.util.LinkedList
            r6.<init>()
            r6.add(r11)
        L8:
            boolean r0 = r6.isEmpty()
            r4 = 0
            java.lang.String r5 = "Helios-Log-Detection-Task"
            if (r0 != 0) goto Le6
            java.lang.Object r7 = r6.removeFirst()
            android.view.View r7 = (android.view.View) r7
            java.lang.String r0 = "currentView"
            kotlin.jvm.internal.Intrinsics.checkExpressionValueIsNotNull(r7, r0)
            r9 = 1
            r0 = 2
            int[] r0 = new int[r0]     // Catch: java.lang.Throwable -> Lc0
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(r7, r0)     // Catch: java.lang.Throwable -> Lc0
            r8 = r0[r4]     // Catch: java.lang.Throwable -> Lc0
            r3 = r0[r9]     // Catch: java.lang.Throwable -> Lc0
            int r2 = r7.getWidth()     // Catch: java.lang.Throwable -> Lc0
            int r2 = r2 + r8
            int r1 = r7.getHeight()     // Catch: java.lang.Throwable -> Lc0
            int r1 = r1 + r3
            int r0 = r10.left     // Catch: java.lang.Throwable -> Lc0
            if (r8 > r0) goto Lba
            int r0 = r10.right     // Catch: java.lang.Throwable -> Lc0
            if (r2 < r0) goto Lba
            int r0 = r10.top     // Catch: java.lang.Throwable -> Lc0
            if (r3 > r0) goto Lba
            int r0 = r10.bottom     // Catch: java.lang.Throwable -> Lc0
            if (r1 < r0) goto Lba
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()     // Catch: java.lang.Throwable -> Lc0
            java.lang.String r0 = "---------isCover: topView="
            r1.append(r0)     // Catch: java.lang.Throwable -> Lc0
            r1.append(r7)     // Catch: java.lang.Throwable -> Lc0
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)     // Catch: java.lang.Throwable -> Lc0
            X.C1247770iSy.LIZIZ(r5, r0)     // Catch: java.lang.Throwable -> Lc0
            float r1 = r7.getAlpha()
            r0 = 0
            int r0 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
            if (r0 == 0) goto L8f
            android.graphics.drawable.Drawable r0 = r7.getBackground()
            if (r0 == 0) goto L8f
            android.graphics.drawable.Drawable r1 = r7.getBackground()
            java.lang.String r0 = "view.background"
            kotlin.jvm.internal.Intrinsics.checkExpressionValueIsNotNull(r1, r0)
            int r1 = r1.getOpacity()
            r0 = -2
            if (r1 == r0) goto L8f
            r2 = 0
        L74:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "---------isTransparent="
            r1.append(r0)
            r1.append(r2)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            X.C1247770iSy.LIZIZ(r5, r0)
            if (r2 != 0) goto L91
            java.lang.String r0 = "------------------------Cover detect------------------------"
            X.C1247770iSy.LIZIZ(r5, r0)
            return r9
        L8f:
            r2 = 1
            goto L74
        L91:
            boolean r0 = r7 instanceof android.view.ViewGroup
            if (r0 == 0) goto L8
            android.view.ViewGroup r7 = (android.view.ViewGroup) r7
            int r3 = r7.getChildCount()
        L9b:
            if (r4 >= r3) goto L8
            android.view.View r2 = r7.getChildAt(r4)
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "---------addView="
            r1.append(r0)
            r1.append(r2)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            X.C1247770iSy.LIZIZ(r5, r0)
            r6.add(r2)
            int r4 = r4 + 1
            goto L9b
        Lba:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> Lc0
            kotlin.Result.m1866constructorimpl(r0)     // Catch: java.lang.Throwable -> Lc0
            goto Ld3
        Lc0:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Throwable"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.b.hel2.sd.an.FragmentCoverDetector"
            java.lang.String r0 = "iscov"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
            java.lang.Object r0 = kotlin.ResultKt.createFailure(r4)
            kotlin.Result.m1866constructorimpl(r0)
        Ld3:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r0 = "---------not Cover: topView="
            r1.<init>(r0)
            r1.append(r7)
            java.lang.String r0 = r1.toString()
            X.C1247770iSy.LIZIZ(r5, r0)
            goto L8
        Le6:
            java.lang.String r0 = "------------------------NotCover------------------------"
            X.C1247770iSy.LIZIZ(r5, r0)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C617780O4v.LIZ(android.graphics.Rect, android.view.View):boolean");
    }
}
