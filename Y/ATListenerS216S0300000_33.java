package Y;

import X.C1075400dyx;
import X.C2355051H0q;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.ies.ugc.aweme.photos.detail.flow.page.pinch.PinchFixedPresenter;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes28.dex */
public class ATListenerS216S0300000_33 implements View.OnTouchListener {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;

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

    public static final boolean onTouch$0(ATListenerS216S0300000_33 aTListenerS216S0300000_33, View view, MotionEvent motionEvent) {
        ((C2355051H0q) aTListenerS216S0300000_33.l0).LIZJ(motionEvent);
        if (!((C1075400dyx) aTListenerS216S0300000_33.l1).B) {
            ((ArrayList) aTListenerS216S0300000_33.l2).add(MotionEvent.obtain(motionEvent));
        }
        C1075400dyx c1075400dyx = (C1075400dyx) aTListenerS216S0300000_33.l1;
        if (!c1075400dyx.B) {
            ViewGroup viewGroup = c1075400dyx.l;
            if (viewGroup != null) {
                viewGroup.dispatchTouchEvent(motionEvent);
            }
        } else {
            if (!((ArrayList) aTListenerS216S0300000_33.l2).isEmpty()) {
                ArrayList arrayList = (ArrayList) aTListenerS216S0300000_33.l2;
                C1075400dyx c1075400dyx2 = (C1075400dyx) aTListenerS216S0300000_33.l1;
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    MotionEvent motionEvent2 = (MotionEvent) it.next();
                    View view2 = c1075400dyx2.f7779m;
                    if (view2 != null) {
                        view2.dispatchTouchEvent(motionEvent2);
                    }
                    motionEvent2.recycle();
                }
                ((ArrayList) aTListenerS216S0300000_33.l2).clear();
            }
            View view3 = ((C1075400dyx) aTListenerS216S0300000_33.l1).f7779m;
            if (view3 != null) {
                view3.dispatchTouchEvent(motionEvent);
            }
        }
        if (motionEvent.getAction() == 3 || motionEvent.getAction() == 1) {
            Iterator it2 = ((ArrayList) aTListenerS216S0300000_33.l2).iterator();
            while (it2.hasNext()) {
                ((MotionEvent) it2.next()).recycle();
            }
            ((ArrayList) aTListenerS216S0300000_33.l2).clear();
        }
        return true;
    }

    public static final boolean onTouch$1(ATListenerS216S0300000_33 aTListenerS216S0300000_33, View view, MotionEvent motionEvent) {
        ((C2355051H0q) aTListenerS216S0300000_33.l0).LIZJ(motionEvent);
        if (!((PinchFixedPresenter) aTListenerS216S0300000_33.l1).B) {
            ((ArrayList) aTListenerS216S0300000_33.l2).add(MotionEvent.obtain(motionEvent));
        }
        PinchFixedPresenter pinchFixedPresenter = (PinchFixedPresenter) aTListenerS216S0300000_33.l1;
        if (!pinchFixedPresenter.B) {
            ViewGroup viewGroup = pinchFixedPresenter.l;
            if (viewGroup != null) {
                viewGroup.dispatchTouchEvent(motionEvent);
            }
        } else {
            if (!((ArrayList) aTListenerS216S0300000_33.l2).isEmpty()) {
                ((PinchFixedPresenter) aTListenerS216S0300000_33.l1).LJJJJIZL().QM(true);
                ArrayList arrayList = (ArrayList) aTListenerS216S0300000_33.l2;
                PinchFixedPresenter pinchFixedPresenter2 = (PinchFixedPresenter) aTListenerS216S0300000_33.l1;
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    MotionEvent motionEvent2 = (MotionEvent) it.next();
                    View view2 = pinchFixedPresenter2.f7779m;
                    if (view2 != null) {
                        view2.dispatchTouchEvent(motionEvent2);
                    }
                    motionEvent2.recycle();
                }
                ((ArrayList) aTListenerS216S0300000_33.l2).clear();
            }
            View view3 = ((PinchFixedPresenter) aTListenerS216S0300000_33.l1).f7779m;
            if (view3 != null) {
                view3.dispatchTouchEvent(motionEvent);
            }
        }
        if (motionEvent.getAction() == 3 || motionEvent.getAction() == 1) {
            Iterator it2 = ((ArrayList) aTListenerS216S0300000_33.l2).iterator();
            while (it2.hasNext()) {
                ((MotionEvent) it2.next()).recycle();
            }
            ((ArrayList) aTListenerS216S0300000_33.l2).clear();
            ((PinchFixedPresenter) aTListenerS216S0300000_33.l1).f7781J = false;
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ATListenerS216S0300000_33(Object obj, C2355051H0q c2355051H0q, PinchFixedPresenter pinchFixedPresenter, ArrayList<MotionEvent> arrayList) {
        this.$t = arrayList;
        this.l0 = obj;
        this.l1 = c2355051H0q;
        this.l2 = pinchFixedPresenter;
    }
}
