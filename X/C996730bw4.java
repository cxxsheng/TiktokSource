package X;

import android.content.Context;
import android.widget.FrameLayout;
import java.lang.ref.WeakReference;
import java.util.WeakHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bw4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C996730bw4 {
    public static C04EM LIZ(InterfaceC996750bw6 interfaceC996750bw6) {
        WeakReference<C04EM> weakReference = LIZIZ(interfaceC996750bw6).LIZIZ;
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }

    public static C996740bw5 LIZIZ(InterfaceC996750bw6 interfaceC996750bw6) {
        C996740bw5 c996740bw5;
        synchronized (interfaceC996750bw6) {
            WeakHashMap<InterfaceC996750bw6, C996740bw5> weakHashMap = C996800bwB.LIZ;
            c996740bw5 = weakHashMap.get(interfaceC996750bw6);
            if (c996740bw5 == null) {
                c996740bw5 = new C996740bw5(null);
                weakHashMap.put(interfaceC996750bw6, c996740bw5);
            }
        }
        return c996740bw5;
    }

    public static void LIZLLL(InterfaceC996750bw6 interfaceC996750bw6) {
        C04EM c04em;
        C996740bw5 c996740bw5LIZIZ = LIZIZ(interfaceC996750bw6);
        c996740bw5LIZIZ.LIZJ = false;
        c996740bw5LIZIZ.LIZLLL = false;
        WeakReference<C04EM> weakReference = c996740bw5LIZIZ.LIZIZ;
        if (weakReference != null && (c04em = weakReference.get()) != null) {
            c04em.setClickable(false);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0047 A[PHI: r1
      0x0047: PHI (r1v1 android.view.GestureDetector) = (r1v0 android.view.GestureDetector), (r1v5 android.view.GestureDetector) binds: [B:7:0x000f, B:21:0x0045] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0071  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean LJ(X.InterfaceC996750bw6 r9, android.view.MotionEvent r10) {
        /*
            r8 = 0
            if (r10 == 0) goto L89
            boolean r0 = X.C995620buH.LIZLLL()
            if (r0 == 0) goto L89
            X.0bw5 r5 = LIZIZ(r9)
            android.view.GestureDetector r1 = r5.LJ
            if (r1 != 0) goto L47
            X.0bw5 r7 = LIZIZ(r9)
            java.lang.ref.WeakReference<android.content.Context> r0 = r7.LIZ
            r6 = 0
            if (r0 == 0) goto L29
            java.lang.Object r2 = r0.get()
            android.content.Context r2 = (android.content.Context) r2
        L20:
            boolean r0 = X.C995620buH.LIZLLL()
            if (r0 == 0) goto L42
            if (r2 == 0) goto L42
            goto L2b
        L29:
            r2 = r6
            goto L20
        L2b:
            android.view.GestureDetector r1 = new android.view.GestureDetector     // Catch: java.lang.Throwable -> L36
            X.0bwA r0 = new X.0bwA     // Catch: java.lang.Throwable -> L36
            r0.<init>()     // Catch: java.lang.Throwable -> L36
            r1.<init>(r2, r0)     // Catch: java.lang.Throwable -> L36
            goto L43
        L36:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Throwable"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.b.lo.aw.groupon.bas1.ut.lyn80.ivi1"
            java.lang.String r0 = "ingesdet9"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
        L42:
            r1 = r6
        L43:
            r7.LJ = r1
            if (r1 == 0) goto L4a
        L47:
            r1.onTouchEvent(r10)
        L4a:
            boolean r0 = r5.LIZLLL
            if (r0 == 0) goto L89
            java.lang.ref.WeakReference<X.04EM> r0 = r5.LIZIZ
            r3 = 1
            if (r0 == 0) goto L89
            java.lang.Object r0 = r0.get()
            android.view.View r0 = (android.view.View) r0
            if (r0 == 0) goto L89
            int r0 = r0.getVisibility()
            if (r0 != 0) goto L89
            boolean r0 = X.C995620buH.LJIIIIZZ()
            if (r0 == 0) goto L71
            bytekn.foundation.logger.Log r2 = bytekn.foundation.logger.Log.INSTANCE
            java.lang.String r1 = "QLynxViewShot"
            java.lang.String r0 = "有蒙层拦截了滑动手势"
            r2.d(r1, r0)
            return r3
        L71:
            bytekn.foundation.logger.Log r2 = bytekn.foundation.logger.Log.INSTANCE
            java.lang.String r1 = "QLynxScreenShot"
            java.lang.String r0 = "隐藏蒙层"
            r2.d(r1, r0)
            java.lang.ref.WeakReference<X.04EM> r0 = r5.LIZIZ
            if (r0 == 0) goto L89
            java.lang.Object r0 = r0.get()
            android.view.View r0 = (android.view.View) r0
            if (r0 == 0) goto L89
            X.C996820bwD.LJFF(r0)
        L89:
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C996730bw4.LJ(X.0bw6, android.view.MotionEvent):boolean");
    }

    public static void LIZJ(InterfaceC996750bw6 interfaceC996750bw6, Context context, FrameLayout container) {
        C04EM c04em;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(container, "container");
        C996740bw5 c996740bw5LIZIZ = LIZIZ(interfaceC996750bw6);
        if (C995620buH.LIZLLL()) {
            c996740bw5LIZIZ.LIZ = new WeakReference<>(context);
            C04EM c04em2 = new C04EM(context);
            C996820bwD.LJFF(c04em2);
            WeakReference<C04EM> weakReference = c996740bw5LIZIZ.LIZIZ;
            if (weakReference != null && (c04em = weakReference.get()) != null) {
                c04em.setClickable(true);
            }
            container.addView(c04em2);
            c996740bw5LIZIZ.LIZIZ = new WeakReference<>(c04em2);
        }
    }
}
