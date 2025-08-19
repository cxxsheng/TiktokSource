package X;

import android.view.MotionEvent;
import android.view.View;

/* renamed from: X.0hGa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public abstract class AbstractViewOnTouchListenerC1201650hGa implements View.OnTouchListener {
    public long a;
    public boolean b;
    public int c = -1;

    public abstract void LIZ(MotionEvent motionEvent);

    public abstract void LIZIZ(MotionEvent motionEvent);

    public abstract void LIZJ(MotionEvent motionEvent);

    public abstract void LIZLLL(MotionEvent motionEvent);

    public void LJ() {
        this.b = false;
        this.c = -1;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x001d  */
    @Override // android.view.View.OnTouchListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onTouch(android.view.View r4, android.view.MotionEvent r5) {
        /*
            r3 = this;
            java.lang.String r0 = "v"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            java.lang.String r0 = "event"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            int r1 = r5.getActionMasked()
            r2 = 1
            if (r1 == 0) goto L3e
            if (r1 == r2) goto L1d
            r0 = 2
            if (r1 == r0) goto L3a
            r0 = 3
            if (r1 == r0) goto L33
            r0 = 6
            if (r1 == r0) goto L1d
        L1c:
            return r2
        L1d:
            int r1 = r3.c
            r0 = -1
            if (r1 == r0) goto L1c
            int r0 = r5.getActionIndex()
            int r0 = r5.getPointerId(r0)
            if (r1 != r0) goto L1c
            r3.LIZLLL(r5)
            r3.LJ()
            return r2
        L33:
            r3.LIZ(r5)
            r3.LJ()
            return r2
        L3a:
            r3.LIZJ(r5)
            return r2
        L3e:
            long r0 = java.lang.System.currentTimeMillis()
            r3.a = r0
            r3.b = r2
            int r0 = r5.getActionIndex()
            int r0 = r5.getPointerId(r0)
            r3.c = r0
            r3.LIZIZ(r5)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: X.AbstractViewOnTouchListenerC1201650hGa.onTouch(android.view.View, android.view.MotionEvent):boolean");
    }
}
