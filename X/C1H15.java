package X;

import android.view.ScaleGestureDetector;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.android.live.platformplayer.layout.ILivePlayerPosition;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1H15, reason: invalid class name */
/* loaded from: classes48.dex */
public final class C1H15 implements ScaleGestureDetector.OnScaleGestureListener {
    public final View a;
    public final ViewGroup b;
    public final ILivePlayerPosition c;
    public float d;
    public float e;
    public boolean f;
    public final float g;
    public final float h;
    public boolean i;
    public boolean j;

    @Override // android.view.ScaleGestureDetector.OnScaleGestureListener
    public final boolean onScaleBegin(ScaleGestureDetector detector) {
        Intrinsics.checkNotNullParameter(detector, "detector");
        return true;
    }

    @Override // android.view.ScaleGestureDetector.OnScaleGestureListener
    public final void onScaleEnd(ScaleGestureDetector detector) {
        Intrinsics.checkNotNullParameter(detector, "detector");
        this.e = this.d;
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x0089 A[Catch: Exception -> 0x00c3, TryCatch #0 {Exception -> 0x00c3, blocks: (B:31:0x0085, B:33:0x0089, B:35:0x0091, B:37:0x00a2, B:39:0x00b3), top: B:44:0x0085 }] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00b3 A[Catch: Exception -> 0x00c3, TryCatch #0 {Exception -> 0x00c3, blocks: (B:31:0x0085, B:33:0x0089, B:35:0x0091, B:37:0x00a2, B:39:0x00b3), top: B:44:0x0085 }] */
    @Override // android.view.ScaleGestureDetector.OnScaleGestureListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onScale(android.view.ScaleGestureDetector r7) {
        /*
            r6 = this;
            java.lang.String r0 = "detector"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            boolean r0 = r6.i
            r2 = 1065353216(0x3f800000, float:1.0)
            r5 = 0
            r4 = 1
            if (r0 == 0) goto L15
            float r0 = r7.getScaleFactor()
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 > 0) goto L21
        L15:
            boolean r0 = r6.j
            if (r0 == 0) goto L55
            float r0 = r7.getScaleFactor()
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 >= 0) goto L55
        L21:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "onScale called, return; max is "
            r1.append(r0)
            boolean r0 = r6.i
            if (r0 == 0) goto L53
            float r0 = r7.getScaleFactor()
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 <= 0) goto L53
            r0 = 1
        L37:
            r1.append(r0)
            java.lang.String r0 = ", min is "
            r1.append(r0)
            boolean r0 = r6.j
            if (r0 == 0) goto L4c
            float r0 = r7.getScaleFactor()
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 >= 0) goto L4c
            r5 = 1
        L4c:
            r1.append(r5)
            com.bytedance.memoryx.StringBuilderCache.release(r1)
            return r4
        L53:
            r0 = 0
            goto L37
        L55:
            float r1 = r6.e
            float r0 = r7.getScaleFactor()
            float r1 = r1 * r0
            r6.d = r1
            float r3 = X.C1875507Gc.LIZ()
            float r2 = r6.d
            float r1 = r6.g
            float r1 = r1 * r3
            int r0 = (r2 > r1 ? 1 : (r2 == r1 ? 0 : -1))
            if (r0 <= 0) goto L73
            r6.d = r1
            r6.i = r4
            r6.j = r5
        L71:
            r5 = 1
            goto L85
        L73:
            float r1 = r6.h
            float r1 = r1 * r3
            int r0 = (r2 > r1 ? 1 : (r2 == r1 ? 0 : -1))
            if (r0 >= 0) goto L81
            r6.d = r1
            r6.i = r5
            r6.j = r4
            goto L71
        L81:
            r6.i = r5
            r6.j = r5
        L85:
            int r0 = X.C1875507Gc.LIZ     // Catch: java.lang.Exception -> Lc3
            if (r0 != r4) goto Lb3
            float r2 = X.C1875507Gc.LIZ()     // Catch: java.lang.Exception -> Lc3
            boolean r0 = X.C1875507Gc.LIZIZ     // Catch: java.lang.Exception -> Lc3
            if (r0 == 0) goto La2
            float r0 = r6.d     // Catch: java.lang.Exception -> Lc3
            java.lang.Float r1 = java.lang.Float.valueOf(r0)     // Catch: java.lang.Exception -> Lc3
            float r0 = r6.d     // Catch: java.lang.Exception -> Lc3
            float r0 = r0 / r2
            java.lang.Float r0 = java.lang.Float.valueOf(r0)     // Catch: java.lang.Exception -> Lc3
            r6.LIZ(r1, r0)     // Catch: java.lang.Exception -> Lc3
            return r5
        La2:
            float r0 = r6.d     // Catch: java.lang.Exception -> Lc3
            float r0 = r0 / r2
            java.lang.Float r1 = java.lang.Float.valueOf(r0)     // Catch: java.lang.Exception -> Lc3
            float r0 = r6.d     // Catch: java.lang.Exception -> Lc3
            java.lang.Float r0 = java.lang.Float.valueOf(r0)     // Catch: java.lang.Exception -> Lc3
            r6.LIZ(r1, r0)     // Catch: java.lang.Exception -> Lc3
            return r5
        Lb3:
            float r0 = r6.d     // Catch: java.lang.Exception -> Lc3
            java.lang.Float r1 = java.lang.Float.valueOf(r0)     // Catch: java.lang.Exception -> Lc3
            float r0 = r6.d     // Catch: java.lang.Exception -> Lc3
            java.lang.Float r0 = java.lang.Float.valueOf(r0)     // Catch: java.lang.Exception -> Lc3
            r6.LIZ(r1, r0)     // Catch: java.lang.Exception -> Lc3
            return r5
        Lc3:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Exception"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.b.a.li.ch.ui.lan47.ges.sca56"
            java.lang.String r0 = "hsca1act"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1H15.onScale(android.view.ScaleGestureDetector):boolean");
    }

    public final void LIZ(Float f, Float f2) {
        if (f != null) {
            this.a.setScaleX(f.floatValue());
        }
        if (f2 != null) {
            this.a.setScaleY(f2.floatValue());
        }
        ILivePlayerPosition iLivePlayerPosition = this.c;
        if (iLivePlayerPosition != null) {
            if (f != null) {
                iLivePlayerPosition.setScaleX(f.floatValue());
            }
            if (f2 != null) {
                iLivePlayerPosition.setScaleY(f2.floatValue());
            }
        }
    }

    public C1H15(View targetView, ViewGroup viewGroup, ILivePlayerPosition iLivePlayerPosition) {
        Intrinsics.checkNotNullParameter(targetView, "targetView");
        Intrinsics.checkNotNullParameter(viewGroup, "viewGroup");
        this.a = targetView;
        this.b = viewGroup;
        this.c = iLivePlayerPosition;
        this.d = 1.0f;
        this.e = 1.0f;
        this.g = 5.0f;
        this.h = 1.0f;
        this.j = true;
    }
}
