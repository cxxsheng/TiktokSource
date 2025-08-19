package com.bytedance.android.live.room.incentiveinfo;

import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS330S0000000_32;

/* loaded from: classes27.dex */
public final class CarouselAnimController {
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS330S0000000_32.get$arr$(34));

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0032, code lost:
    
        if (r1 == null) goto L19;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ(final boolean r7, android.view.View r8, X.InterfaceC1605560rm3 r9, final X.C1605540rm1 r10) throws android.content.res.Resources.NotFoundException {
        /*
            if (r8 == 0) goto L64
            if (r9 == 0) goto L64
            r6 = -1
            java.lang.String r5 = "CarouselAnimController"
            java.lang.String r4 = "1"
            java.lang.String r3 = "ani1exe"
            java.lang.String r2 = "c.b.a.l.r.inc8.car13"
            if (r7 == 0) goto L21
            android.view.animation.Animation r1 = r9.LIZLLL()     // Catch: android.content.res.Resources.NotFoundException -> L40 java.lang.Exception -> L4c
            if (r1 != 0) goto L34
            android.content.Context r0 = r8.getContext()     // Catch: android.content.res.Resources.NotFoundException -> L40 java.lang.Exception -> L4c
            r9.LIZ()     // Catch: android.content.res.Resources.NotFoundException -> L40 java.lang.Exception -> L4c
            android.view.animation.Animation r1 = android.view.animation.AnimationUtils.loadAnimation(r0, r6)     // Catch: android.content.res.Resources.NotFoundException -> L40 java.lang.Exception -> L4c
            goto L32
        L21:
            android.view.animation.Animation r1 = r9.LIZJ()     // Catch: android.content.res.Resources.NotFoundException -> L40 java.lang.Exception -> L4c
            if (r1 != 0) goto L34
            android.content.Context r0 = r8.getContext()     // Catch: android.content.res.Resources.NotFoundException -> L40 java.lang.Exception -> L4c
            r9.LIZIZ()     // Catch: android.content.res.Resources.NotFoundException -> L40 java.lang.Exception -> L4c
            android.view.animation.Animation r1 = android.view.animation.AnimationUtils.loadAnimation(r0, r6)     // Catch: android.content.res.Resources.NotFoundException -> L40 java.lang.Exception -> L4c
        L32:
            if (r1 == 0) goto L55
        L34:
            X.0rm2 r0 = new X.0rm2
            r0.<init>()
            r1.setAnimationListener(r0)
            r8.startAnimation(r1)
            return
        L40:
            r1 = move-exception
            java.lang.String r0 = "android/content/res/Resources$NotFoundException"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, r2, r3, r0, r4)
            java.lang.String r0 = "解析动画文件出错"
            com.bytedance.android.live.core.log.ALogger.e(r5, r0)
            goto L55
        L4c:
            r1 = move-exception
            java.lang.String r0 = "java/lang/Exception"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, r2, r3, r0, r4)
            com.bytedance.android.live.core.log.ALogger.e(r5, r1)
        L55:
            if (r7 == 0) goto L5e
            r10.onEnterStart()
            r10.onEnterEnd()
            return
        L5e:
            r10.LIZ()
            r10.LIZIZ()
        L64:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.room.incentiveinfo.CarouselAnimController.LIZ(boolean, android.view.View, X.0rm3, X.0rm1):void");
    }
}
