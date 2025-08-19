package X;

/* renamed from: X.0uxI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1727850uxI {
    public static int LIZ = -1;
    public static boolean LIZIZ;

    /* JADX WARN: Removed duplicated region for block: B:12:0x002b  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0037 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:46:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ(androidx.fragment.app.FragmentActivity r8, androidx.fragment.app.Fragment r9, boolean r10) {
        /*
            java.lang.String r0 = "fragment"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            java.lang.String r1 = "ChatRoomFragmentUtil"
            java.lang.String r0 = "hideFragmentIfAvailable"
            com.ss.android.ugc.aweme.im.service.utils.IMLog.e(r1, r0)
            r3 = 0
            if (r8 == 0) goto L19
            androidx.fragment.app.FragmentManager r0 = r8.getSupportFragmentManager()
            if (r0 == 0) goto L19
            androidx.fragment.app.FragmentTransaction r3 = r0.beginTransaction()
        L19:
            if (r10 == 0) goto Lae
            if (r3 == 0) goto L31
            r1 = 2130772674(0x7f0102c2, float:1.7148473E38)
            r0 = 2130772683(0x7f0102cb, float:1.7148491E38)
            r3.setCustomAnimations(r1, r0)
        L26:
            r3.remove(r9)
        L29:
            if (r10 != 0) goto L31
            if (r3 == 0) goto L30
            r3.commitAllowingStateLoss()
        L30:
            return
        L31:
            java.lang.String r7 = "c.s.a.u.aw.i.ut.cha9"
            java.lang.String r6 = "1"
            if (r3 == 0) goto L46
            r3.commitNowAllowingStateLoss()     // Catch: java.lang.IllegalStateException -> L3b
            goto L46
        L3b:
            r2 = move-exception
            java.lang.String r1 = "hifrifava"
            java.lang.String r0 = "java/lang/IllegalStateException"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r2, r7, r1, r0, r6)
            r3.commitAllowingStateLoss()
        L46:
            boolean r0 = r9 instanceof X.C1738310vEA
            if (r0 == 0) goto L30
            com.ss.android.ugc.aweme.im.business.chat.root.RipsChatRoomFragment r9 = (com.ss.android.ugc.aweme.im.business.chat.root.RipsChatRoomFragment) r9
            com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo r0 = r9.getSessionInfo()
            int r2 = r0.getEnterFrom()
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "enterFrom="
            r1.append(r0)
            r1.append(r2)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            com.ss.android.ugc.aweme.im.service.utils.IMLog.i(r0)
            r0 = 3
            if (r2 != r0) goto L30
            if (r8 == 0) goto Ld4
            android.view.Window r0 = r8.getWindow()
            if (r0 == 0) goto Ld4
            android.view.View r1 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(r0)
            if (r1 == 0) goto Ld4
            com.im.platform.PlatformAbility r0 = com.im.platform.PlatformAbility.LIZIZ
            X.0yXr r0 = r0.getAwemeMain()
            r0.k0()
            r0 = 2131389700(0x7f0a6d04, float:1.839995E38)
            android.view.View r3 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r1, r0)
            if (r3 == 0) goto Ld4
            com.bytedance.ies.ugc.aha.util.AhaUtil$Companion r0 = com.bytedance.ies.ugc.aha.util.AhaUtil.Companion
            r0.getClass()
            java.lang.String r0 = "context"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            int r0 = com.bytedance.common.utility.UIUtils.getScreenWidth(r8)
            float r1 = (float) r0
            r0 = 2
            float[] r2 = new float[r0]
            float r1 = -r1
            r0 = 1048576000(0x3e800000, float:0.25)
            float r1 = r1 * r0
            r5 = 0
            r2[r5] = r1
            r0 = 0
            r4 = 1
            r2[r4] = r0
            java.lang.String r0 = "translationX"
            android.animation.ObjectAnimator r3 = android.animation.ObjectAnimator.ofFloat(r3, r0, r2)
            goto Lb2
        Lae:
            if (r3 == 0) goto L29
            goto L26
        Lb2:
            android.content.res.Resources r1 = r8.getResources()     // Catch: android.content.res.Resources.NotFoundException -> Lbf
            r0 = 2131427359(0x7f0b001f, float:1.8476332E38)
            int r0 = r1.getInteger(r0)     // Catch: android.content.res.Resources.NotFoundException -> Lbf
            long r0 = (long) r0     // Catch: android.content.res.Resources.NotFoundException -> Lbf
            goto Lcd
        Lbf:
            r2 = move-exception
            java.lang.String r1 = "android/content/res/Resources$NotFoundException"
            java.lang.String r0 = "plpop1enani1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r2, r7, r0, r1, r6)
            r0 = 4
            X.C559630LqQ.LJI(r2, r5, r4, r0)
            r0 = 300(0x12c, double:1.48E-321)
        Lcd:
            r3.setDuration(r0)
            r3.start()
            return
        Ld4:
            java.lang.String r0 = "mainPageView null"
            com.ss.android.ugc.aweme.im.service.utils.IMLog.LIZJ(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1727850uxI.LIZ(androidx.fragment.app.FragmentActivity, androidx.fragment.app.Fragment, boolean):void");
    }
}
