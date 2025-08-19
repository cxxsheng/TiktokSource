package Y;

import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import com.ss.android.ugc.aweme.filter.view.api.FilterCompareBtnEvent;
import com.ss.android.ugc.aweme.filter.view.internal.main.FilterView;

/* loaded from: classes13.dex */
public class ATListenerS625S0100000_19 implements View.OnTouchListener {
    public final int $t;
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

    public ATListenerS625S0100000_19(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final boolean onTouch$0(ATListenerS625S0100000_19 aTListenerS625S0100000_19, View view, MotionEvent motionEvent) {
        return ((GestureDetector) aTListenerS625S0100000_19.l0).onTouchEvent(motionEvent);
    }

    public static final boolean onTouch$1(ATListenerS625S0100000_19 aTListenerS625S0100000_19, View view, MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action != 0) {
            if (action != 1 && action != 3) {
                return true;
            }
            ((FilterView) aTListenerS625S0100000_19.l0).LJIJI.onNext(FilterCompareBtnEvent.TOUCHING_END);
            return true;
        }
        ((FilterView) aTListenerS625S0100000_19.l0).LJIJI.onNext(FilterCompareBtnEvent.TOUCHING);
        return true;
    }
}
