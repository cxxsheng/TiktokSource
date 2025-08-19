package X;

import android.graphics.Rect;
import android.view.TouchDelegate;
import android.view.View;
import android.view.ViewConfiguration;
import androidx.appcompat.widget.SearchView;

/* renamed from: X.0zR2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public class C1900050zR2 extends TouchDelegate {
    public final View LIZ;
    public final Rect LIZIZ;
    public final Rect LIZJ;
    public final Rect LIZLLL;
    public final int LJ;
    public boolean LJFF;

    /* JADX WARN: Removed duplicated region for block: B:20:0x0051  */
    @Override // android.view.TouchDelegate
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onTouchEvent(android.view.MotionEvent r8) {
        /*
            r7 = this;
            float r0 = r8.getX()
            int r4 = (int) r0
            float r0 = r8.getY()
            int r3 = (int) r0
            int r6 = r8.getAction()
            r2 = 2
            r5 = 0
            r1 = 1
            if (r6 == 0) goto L5f
            if (r6 == r1) goto L45
            if (r6 == r2) goto L45
            r0 = 3
            if (r6 != r0) goto L44
            boolean r1 = r7.LJFF
            r7.LJFF = r5
            r0 = 1
            if (r1 == 0) goto L44
            if (r0 == 0) goto L51
        L23:
            android.graphics.Rect r0 = r7.LIZJ
            boolean r0 = r0.contains(r4, r3)
            if (r0 != 0) goto L51
            android.view.View r0 = r7.LIZ
            int r0 = r0.getWidth()
            int r0 = r0 / r2
            float r1 = (float) r0
            android.view.View r0 = r7.LIZ
            int r0 = r0.getHeight()
            int r0 = r0 / r2
            float r0 = (float) r0
            r8.setLocation(r1, r0)
        L3e:
            android.view.View r0 = r7.LIZ
            boolean r5 = r0.dispatchTouchEvent(r8)
        L44:
            return r5
        L45:
            boolean r0 = r7.LJFF
            if (r0 == 0) goto L44
            android.graphics.Rect r0 = r7.LIZLLL
            boolean r0 = r0.contains(r4, r3)
            if (r0 != 0) goto L23
        L51:
            android.graphics.Rect r2 = r7.LIZJ
            int r0 = r2.left
            int r4 = r4 - r0
            float r1 = (float) r4
            int r0 = r2.top
            int r3 = r3 - r0
            float r0 = (float) r3
            r8.setLocation(r1, r0)
            goto L3e
        L5f:
            android.graphics.Rect r0 = r7.LIZIZ
            boolean r0 = r0.contains(r4, r3)
            if (r0 == 0) goto L44
            r7.LJFF = r1
            goto L23
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1900050zR2.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public C1900050zR2(Rect rect, Rect rect2, SearchView.SearchAutoComplete searchAutoComplete) {
        super(rect, searchAutoComplete);
        int scaledTouchSlop = ViewConfiguration.get(searchAutoComplete.getContext()).getScaledTouchSlop();
        this.LJ = scaledTouchSlop;
        Rect rect3 = new Rect();
        this.LIZIZ = rect3;
        Rect rect4 = new Rect();
        this.LIZLLL = rect4;
        Rect rect5 = new Rect();
        this.LIZJ = rect5;
        rect3.set(rect);
        rect4.set(rect);
        int i = -scaledTouchSlop;
        rect4.inset(i, i);
        rect5.set(rect2);
        this.LIZ = searchAutoComplete;
    }
}
