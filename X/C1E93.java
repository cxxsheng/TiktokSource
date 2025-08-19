package X;

/* renamed from: X.1E93, reason: invalid class name */
/* loaded from: classes46.dex */
public final class C1E93 {
    /* JADX WARN: Removed duplicated region for block: B:69:0x00a8 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0097 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static X.C2280891E9k LIZ(android.content.Context r6, androidx.fragment.app.Fragment r7, boolean r8, boolean r9) {
        /*
            int r2 = r7.getNextTransition()
            if (r9 == 0) goto L33
            if (r8 == 0) goto L2e
            int r3 = r7.getPopEnterAnim()
        Lc:
            r5 = 0
            r7.setAnimations(r5, r5, r5, r5)
            android.view.ViewGroup r0 = r7.mContainer
            r4 = 0
            if (r0 == 0) goto L23
            r1 = 2131413003(0x7f0ac80b, float:1.8447215E38)
            java.lang.Object r0 = r0.getTag(r1)
            if (r0 == 0) goto L23
            android.view.ViewGroup r0 = r7.mContainer
            r0.setTag(r1, r4)
        L23:
            android.view.ViewGroup r0 = r7.mContainer
            if (r0 == 0) goto L3f
            android.animation.LayoutTransition r0 = r0.getLayoutTransition()
            if (r0 == 0) goto L3f
            return r4
        L2e:
            int r3 = r7.getPopExitAnim()
            goto Lc
        L33:
            if (r8 == 0) goto L3a
            int r3 = r7.getEnterAnim()
            goto Lc
        L3a:
            int r3 = r7.getExitAnim()
            goto Lc
        L3f:
            android.view.animation.Animation r1 = r7.onCreateAnimation(r2, r8, r3)
            if (r1 == 0) goto L4b
            X.1E9k r0 = new X.1E9k
            r0.<init>(r1)
            return r0
        L4b:
            android.animation.Animator r1 = r7.onCreateAnimator(r2, r8, r3)
            if (r1 == 0) goto L57
            X.1E9k r0 = new X.1E9k
            r0.<init>(r1)
            return r0
        L57:
            if (r3 != 0) goto L68
            if (r2 == 0) goto Lc4
            r0 = 4097(0x1001, float:5.741E-42)
            if (r2 == r0) goto L8d
            r0 = 4099(0x1003, float:5.744E-42)
            if (r2 == r0) goto L83
            r0 = 8194(0x2002, float:1.1482E-41)
            if (r2 == r0) goto L79
            r3 = -1
        L68:
            android.content.res.Resources r0 = r6.getResources()
            java.lang.String r1 = r0.getResourceTypeName(r3)
            java.lang.String r0 = "anim"
            boolean r2 = r0.equals(r1)
            if (r2 == 0) goto La8
            goto L97
        L79:
            if (r8 == 0) goto L7f
            r3 = 2130837511(0x7f020007, float:1.7279978E38)
            goto L68
        L7f:
            r3 = 2130837512(0x7f020008, float:1.727998E38)
            goto L68
        L83:
            if (r8 == 0) goto L89
            r3 = 2130837513(0x7f020009, float:1.7279982E38)
            goto L68
        L89:
            r3 = 2130837530(0x7f02001a, float:1.7280017E38)
            goto L68
        L8d:
            if (r8 == 0) goto L93
            r3 = 2130837531(0x7f02001b, float:1.7280019E38)
            goto L68
        L93:
            r3 = 2130837532(0x7f02001c, float:1.728002E38)
            goto L68
        L97:
            android.view.animation.Animation r1 = android.view.animation.AnimationUtils.loadAnimation(r6, r3)     // Catch: java.lang.RuntimeException -> La3 android.content.res.Resources.NotFoundException -> La6
            if (r1 == 0) goto Lc4
            X.1E9k r0 = new X.1E9k     // Catch: java.lang.RuntimeException -> La3 android.content.res.Resources.NotFoundException -> La6
            r0.<init>(r1)     // Catch: java.lang.RuntimeException -> La3 android.content.res.Resources.NotFoundException -> La6
            return r0
        La3:
            if (r5 != 0) goto Lc4
            goto La8
        La6:
            r0 = move-exception
            throw r0
        La8:
            android.animation.Animator r1 = android.animation.AnimatorInflater.loadAnimator(r6, r3)     // Catch: java.lang.RuntimeException -> Lb4
            if (r1 == 0) goto Lc4
            X.1E9k r0 = new X.1E9k     // Catch: java.lang.RuntimeException -> Lb4
            r0.<init>(r1)     // Catch: java.lang.RuntimeException -> Lb4
            return r0
        Lb4:
            r0 = move-exception
            if (r2 != 0) goto Lc3
            android.view.animation.Animation r1 = android.view.animation.AnimationUtils.loadAnimation(r6, r3)
            if (r1 == 0) goto Lc4
            X.1E9k r0 = new X.1E9k
            r0.<init>(r1)
            return r0
        Lc3:
            throw r0
        Lc4:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1E93.LIZ(android.content.Context, androidx.fragment.app.Fragment, boolean, boolean):X.1E9k");
    }
}
