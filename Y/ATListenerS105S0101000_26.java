package Y;

import X.AbstractC1172890gWC;
import android.view.MotionEvent;
import android.view.View;
import com.ss.android.ugc.aweme.search.vos.component.VosComponent;
import com.ss.android.ugc.aweme.search.vos.panel.FullPanel;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public class ATListenerS105S0101000_26 implements View.OnTouchListener {
    public final int $t;
    public int i1 = -1;
    public Object l0;

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        switch (this.$t) {
            case 0:
                return onTouch$0(this, view, motionEvent);
            case 1:
                return onTouch$1(this, view, motionEvent);
            default:
                return false;
        }
    }

    public ATListenerS105S0101000_26(AbstractC1172890gWC abstractC1172890gWC, int i) {
        this.$t = i;
        this.l0 = abstractC1172890gWC;
    }

    public ATListenerS105S0101000_26(VosComponent vosComponent, int i) {
        this.$t = i;
        this.l0 = vosComponent;
    }

    public final boolean LIZ$0(MotionEvent motionEvent, View view) {
        Boolean value = ((AbstractC1172890gWC) this.l0).LJIIJJI().u.getValue();
        Boolean bool = Boolean.TRUE;
        if (Intrinsics.areEqual(value, bool)) {
            if (((AbstractC1172890gWC) this.l0).LJII().onTouch(view, motionEvent)) {
                return true;
            }
            return false;
        }
        if (Intrinsics.areEqual(((AbstractC1172890gWC) this.l0).LJIIJJI().f12222t.getValue(), bool) && ((AbstractC1172890gWC) this.l0).LJ().onTouch(view, motionEvent)) {
            return true;
        }
        return false;
    }

    public final boolean LIZ$1(MotionEvent event, View v) {
        Boolean value = ((VosComponent) this.l0).LJII.f.getValue();
        Boolean bool = Boolean.TRUE;
        if (Intrinsics.areEqual(value, bool)) {
            FullPanel fullPanelLIZLLL = ((VosComponent) this.l0).LIZLLL();
            if (fullPanelLIZLLL != null) {
                Intrinsics.checkNotNullParameter(v, "v");
                Intrinsics.checkNotNullParameter(event, "event");
                if (event.getAction() == 0) {
                    fullPanelLIZLLL.LJIILIIL.f = event.getX();
                    fullPanelLIZLLL.LJIILIIL.g = event.getY();
                }
                if (fullPanelLIZLLL.LJIIL.onTouch(v, event) || fullPanelLIZLLL.LJIILIIL.onTouch(v, event)) {
                    return true;
                }
            }
        } else if (Intrinsics.areEqual(((VosComponent) this.l0).LJII.g.getValue(), bool) && ((VosComponent) this.l0).LJFF().onTouch(v, event)) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x002f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final boolean onTouch$0(Y.ATListenerS105S0101000_26 r3, android.view.View r4, android.view.MotionEvent r5) {
        /*
            java.lang.String r0 = "v"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            java.lang.String r0 = "event"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            int r1 = r5.getActionMasked()
            if (r1 == 0) goto L44
            r0 = 1
            r2 = -1
            if (r1 == r0) goto L2f
            r0 = 2
            if (r1 == r0) goto L1c
            r0 = 6
            if (r1 == r0) goto L2f
        L1a:
            r1 = 0
        L1b:
            return r1
        L1c:
            int r1 = r3.i1
            if (r1 == r2) goto L1a
            int r0 = r5.getActionIndex()
            int r0 = r5.getPointerId(r0)
            if (r1 != r0) goto L1a
            boolean r1 = r3.LIZ$0(r5, r4)
            return r1
        L2f:
            int r1 = r3.i1
            if (r1 == r2) goto L1a
            int r0 = r5.getActionIndex()
            int r0 = r5.getPointerId(r0)
            if (r1 != r0) goto L1a
            boolean r1 = r3.LIZ$0(r5, r4)
            r3.i1 = r2
            return r1
        L44:
            boolean r1 = r3.LIZ$0(r5, r4)
            if (r1 == 0) goto L1b
            int r0 = r5.getActionIndex()
            int r0 = r5.getPointerId(r0)
            r3.i1 = r0
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ATListenerS105S0101000_26.onTouch$0(Y.ATListenerS105S0101000_26, android.view.View, android.view.MotionEvent):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x002f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final boolean onTouch$1(Y.ATListenerS105S0101000_26 r3, android.view.View r4, android.view.MotionEvent r5) {
        /*
            java.lang.String r0 = "v"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            java.lang.String r0 = "event"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            int r1 = r5.getActionMasked()
            if (r1 == 0) goto L44
            r0 = 1
            r2 = -1
            if (r1 == r0) goto L2f
            r0 = 2
            if (r1 == r0) goto L1c
            r0 = 6
            if (r1 == r0) goto L2f
        L1a:
            r1 = 0
        L1b:
            return r1
        L1c:
            int r1 = r3.i1
            if (r1 == r2) goto L1a
            int r0 = r5.getActionIndex()
            int r0 = r5.getPointerId(r0)
            if (r1 != r0) goto L1a
            boolean r1 = r3.LIZ$1(r5, r4)
            return r1
        L2f:
            int r1 = r3.i1
            if (r1 == r2) goto L1a
            int r0 = r5.getActionIndex()
            int r0 = r5.getPointerId(r0)
            if (r1 != r0) goto L1a
            boolean r1 = r3.LIZ$1(r5, r4)
            r3.i1 = r2
            return r1
        L44:
            boolean r1 = r3.LIZ$1(r5, r4)
            if (r1 == 0) goto L1b
            int r0 = r5.getActionIndex()
            int r0 = r5.getPointerId(r0)
            r3.i1 = r0
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ATListenerS105S0101000_26.onTouch$1(Y.ATListenerS105S0101000_26, android.view.View, android.view.MotionEvent):boolean");
    }
}
