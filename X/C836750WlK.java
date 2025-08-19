package X;

import android.graphics.Rect;
import android.view.MotionEvent;
import android.view.TouchDelegate;
import android.view.View;
import android.view.ViewConfiguration;
import androidx.recyclerview.widget.RecyclerView;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0WlK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C836750WlK extends TouchDelegate {
    public final Rect LIZ;
    public final View LIZIZ;
    public boolean LIZJ;

    @Override // android.view.TouchDelegate
    public final boolean onTouchExplorationHoverEvent(MotionEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0023, code lost:
    
        if (r2 != 6) goto L14;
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
            float r0 = r6.getX()
            int r4 = (int) r0
            float r0 = r6.getY()
            int r3 = (int) r0
            int r2 = r6.getActionMasked()
            r1 = 0
            if (r2 == 0) goto L29
            r0 = 1
            if (r2 == r0) goto L26
            r0 = 2
            if (r2 == r0) goto L26
            r0 = 3
            if (r2 == r0) goto L32
            r0 = 5
            if (r2 == r0) goto L26
            r0 = 6
            if (r2 == r0) goto L26
        L25:
            return r1
        L26:
            boolean r0 = r5.LIZJ
            goto L36
        L29:
            android.graphics.Rect r0 = r5.LIZ
            boolean r0 = r0.contains(r4, r3)
            r5.LIZJ = r0
            goto L36
        L32:
            boolean r0 = r5.LIZJ
            r5.LIZJ = r1
        L36:
            if (r0 == 0) goto L25
            float r2 = r6.getX()
            android.view.View r0 = r5.LIZIZ
            int r0 = r0.getLeft()
            float r0 = (float) r0
            float r2 = r2 - r0
            float r1 = r6.getY()
            android.view.View r0 = r5.LIZIZ
            int r0 = r0.getTop()
            float r0 = (float) r0
            float r1 = r1 - r0
            r6.setLocation(r2, r1)
            android.view.View r0 = r5.LIZIZ
            boolean r1 = r0.dispatchTouchEvent(r6)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C836750WlK.onTouchEvent(android.view.MotionEvent):boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C836750WlK(Rect bounds, RecyclerView target) {
        super(bounds, target);
        Intrinsics.checkNotNullParameter(bounds, "bounds");
        Intrinsics.checkNotNullParameter(target, "target");
        this.LIZ = bounds;
        this.LIZIZ = target;
        ViewConfiguration.get(target.getContext()).getScaledTouchSlop();
    }
}
