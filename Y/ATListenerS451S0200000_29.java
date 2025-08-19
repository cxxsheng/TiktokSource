package Y;

import X.C1366810lYy;
import X.C1400380mR7;
import X.C1400400mR9;
import X.C424940Gef;
import android.animation.ArgbEvaluator;
import android.animation.ObjectAnimator;
import android.view.MotionEvent;
import android.view.View;
import android.widget.LinearLayout;
import androidx.core.view.ViewCompat;
import com.ss.android.ugc.aweme.filter.view.internal.filterbox.FilterBoxListView;

/* loaded from: classes24.dex */
public class ATListenerS451S0200000_29 implements View.OnTouchListener {
    public final int $t;
    public Object l0;
    public Object l1;

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        switch (this.$t) {
            case 0:
                return onTouch$0(this, view, motionEvent);
            case 1:
                return onTouch$1(this, view, motionEvent);
            case 2:
                return onTouch$2(this, view, motionEvent);
            default:
                return false;
        }
    }

    public ATListenerS451S0200000_29(Object obj, Object obj2, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
    }

    public static final boolean onTouch$1(ATListenerS451S0200000_29 aTListenerS451S0200000_29, View view, MotionEvent motionEvent) {
        C1366810lYy c1366810lYy = (C1366810lYy) aTListenerS451S0200000_29.l0;
        c1366810lYy.LJIILJJIL.LIZIZ((C424940Gef) aTListenerS451S0200000_29.l1, view, motionEvent);
        return false;
    }

    public static final boolean onTouch$2(ATListenerS451S0200000_29 aTListenerS451S0200000_29, View view, MotionEvent motionEvent) {
        ((C1400380mR7) aTListenerS451S0200000_29.l0).d0(((C1400400mR9) aTListenerS451S0200000_29.l1).g);
        return false;
    }

    public static final boolean onTouch$0(ATListenerS451S0200000_29 aTListenerS451S0200000_29, View view, MotionEvent motionEvent) {
        if (motionEvent.getAction() == 1) {
            ObjectAnimator objectAnimatorOfInt = ObjectAnimator.ofInt((LinearLayout) aTListenerS451S0200000_29.l0, "backgroundColor", ((FilterBoxListView.DetailAdapter.ViewHolder) aTListenerS451S0200000_29.l1).d, ViewCompat.MEASURED_SIZE_MASK);
            objectAnimatorOfInt.setDuration(500L);
            objectAnimatorOfInt.setEvaluator(new ArgbEvaluator());
            objectAnimatorOfInt.start();
        }
        return false;
    }
}
