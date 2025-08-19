package X;

import android.graphics.Rect;
import android.view.TouchDelegate;
import android.view.View;
import android.view.ViewConfiguration;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0WlL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public class C836760WlL extends TouchDelegate {
    public final View LIZ;
    public final Rect LIZIZ;
    public final Rect LIZJ;
    public boolean LIZLLL;
    public final int LJ;

    /* JADX WARN: Removed duplicated region for block: B:23:0x003e  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0064  */
    @Override // android.view.TouchDelegate
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean onTouchEvent(android.view.MotionEvent r8) {
        /*
            r7 = this;
            java.lang.String r0 = "event"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            float r0 = r8.getX()
            int r6 = (int) r0
            float r0 = r8.getY()
            int r5 = (int) r0
            int r4 = r8.getActionMasked()
            r2 = 2
            r3 = 0
            r1 = 1
            if (r4 == 0) goto L26
            if (r4 == r1) goto L58
            if (r4 == r2) goto L58
            r0 = 3
            if (r4 == r0) goto L36
            r0 = 5
            if (r4 == r0) goto L58
            r0 = 6
            if (r4 == r0) goto L58
        L25:
            return r3
        L26:
            android.graphics.Rect r0 = r7.LIZIZ
            if (r0 == 0) goto L34
            boolean r0 = r0.contains(r6, r5)
            if (r0 != r1) goto L34
            r0 = 1
        L31:
            r7.LIZLLL = r0
            goto L3a
        L34:
            r0 = 0
            goto L31
        L36:
            boolean r0 = r7.LIZLLL
            r7.LIZLLL = r3
        L3a:
            if (r0 == 0) goto L25
            if (r1 == 0) goto L64
        L3e:
            android.view.View r0 = r7.LIZ
            int r0 = r0.getWidth()
            int r0 = r0 / r2
            float r1 = (float) r0
            android.view.View r0 = r7.LIZ
            int r0 = r0.getHeight()
            int r0 = r0 / r2
            float r0 = (float) r0
            r8.setLocation(r1, r0)
        L51:
            android.view.View r0 = r7.LIZ
            boolean r3 = r0.dispatchTouchEvent(r8)
            return r3
        L58:
            boolean r0 = r7.LIZLLL
            if (r0 == 0) goto L25
            android.graphics.Rect r0 = r7.LIZJ
            boolean r0 = r0.contains(r6, r5)
            if (r0 != 0) goto L3e
        L64:
            int r0 = r7.LJ
            int r0 = r0 * 2
            float r0 = (float) r0
            float r0 = -r0
            r8.setLocation(r0, r0)
            goto L51
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C836760WlL.onTouchEvent(android.view.MotionEvent):boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C836760WlL(Rect rect, View delegateView) {
        super(rect, delegateView);
        Intrinsics.checkNotNullParameter(delegateView, "delegateView");
        this.LIZIZ = rect;
        int scaledTouchSlop = ViewConfiguration.get(delegateView.getContext()).getScaledTouchSlop();
        this.LJ = scaledTouchSlop;
        Rect rect2 = new Rect(rect);
        this.LIZJ = rect2;
        int i = -scaledTouchSlop;
        rect2.inset(i, i);
        this.LIZ = delegateView;
    }
}
