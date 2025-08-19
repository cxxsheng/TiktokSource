package X;

import android.graphics.Rect;
import android.view.TouchDelegate;
import android.view.View;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.0hxz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1228560hxz extends TouchDelegate {
    public final List<C1228650hy8> LIZ;
    public C1228650hy8 LIZIZ;

    public C1228560hxz(View view) {
        super(new Rect(), view);
        this.LIZ = new ArrayList();
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x0014, code lost:
    
        if (r2 != 3) goto L9;
     */
    @Override // android.view.TouchDelegate
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onTouchEvent(android.view.MotionEvent r6) {
        /*
            r5 = this;
            java.lang.String r0 = "event"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            int r2 = r6.getAction()
            r4 = 0
            r3 = 1
            r1 = 0
            if (r2 == 0) goto L28
            if (r2 == r3) goto L17
            r0 = 2
            if (r2 == r0) goto L1c
            r0 = 3
            if (r2 == r0) goto L17
        L16:
            return r4
        L17:
            X.0hy8 r0 = r5.LIZIZ
            r5.LIZIZ = r1
            goto L1e
        L1c:
            X.0hy8 r0 = r5.LIZIZ
        L1e:
            if (r0 == 0) goto L16
            boolean r0 = r0.onTouchEvent(r6)
            if (r0 == 0) goto L16
            r4 = 1
            return r4
        L28:
            r2 = 0
        L29:
            java.util.List<X.0hy8> r0 = r5.LIZ
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            int r0 = r0.size()
            if (r2 >= r0) goto L16
            java.util.List<X.0hy8> r0 = r5.LIZ
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            java.lang.Object r1 = r0.get(r2)
            X.0hy8 r1 = (X.C1228650hy8) r1
            boolean r0 = r1.onTouchEvent(r6)
            if (r0 == 0) goto L46
            r5.LIZIZ = r1
            return r3
        L46:
            int r2 = r2 + 1
            goto L29
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1228560hxz.onTouchEvent(android.view.MotionEvent):boolean");
    }
}
