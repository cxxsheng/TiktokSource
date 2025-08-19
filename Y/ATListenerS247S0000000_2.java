package Y;

import android.view.MotionEvent;
import android.view.View;
import com.ss.android.ugc.aweme.commerce.sdk.mall.halfmall.HalfMallToggleBottomSheetDialog;

/* loaded from: classes23.dex */
public class ATListenerS247S0000000_2 implements View.OnTouchListener {
    public final int $t;

    public static final boolean onTouch$0(ATListenerS247S0000000_2 aTListenerS247S0000000_2, View view, MotionEvent motionEvent) {
        return true;
    }

    public static final boolean onTouch$1(ATListenerS247S0000000_2 aTListenerS247S0000000_2, View view, MotionEvent motionEvent) {
        return true;
    }

    public static final boolean onTouch$2(ATListenerS247S0000000_2 aTListenerS247S0000000_2, View view, MotionEvent motionEvent) {
        return true;
    }

    public static final boolean onTouch$3(ATListenerS247S0000000_2 aTListenerS247S0000000_2, View view, MotionEvent motionEvent) {
        return HalfMallToggleBottomSheetDialog.lambda$wrapInBottomSheet$1(view, motionEvent);
    }

    public static final boolean onTouch$4(ATListenerS247S0000000_2 aTListenerS247S0000000_2, View view, MotionEvent motionEvent) {
        return true;
    }

    public static final boolean onTouch$5(ATListenerS247S0000000_2 aTListenerS247S0000000_2, View view, MotionEvent motionEvent) {
        return true;
    }

    public static final boolean onTouch$7(ATListenerS247S0000000_2 aTListenerS247S0000000_2, View view, MotionEvent motionEvent) {
        return true;
    }

    public static final boolean onTouch$8(ATListenerS247S0000000_2 aTListenerS247S0000000_2, View view, MotionEvent motionEvent) {
        return true;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        switch (this.$t) {
            case 0:
                return onTouch$0(this, view, motionEvent);
            case 1:
                return onTouch$1(this, view, motionEvent);
            case 2:
                return onTouch$2(this, view, motionEvent);
            case 3:
                return onTouch$3(this, view, motionEvent);
            case 4:
                return onTouch$4(this, view, motionEvent);
            case 5:
                return onTouch$5(this, view, motionEvent);
            case 6:
                return onTouch$6(this, view, motionEvent);
            case 7:
                return onTouch$7(this, view, motionEvent);
            case 8:
                return onTouch$8(this, view, motionEvent);
            default:
                return false;
        }
    }

    public ATListenerS247S0000000_2(int i) {
        this.$t = i;
    }

    public static final boolean onTouch$6(ATListenerS247S0000000_2 aTListenerS247S0000000_2, View view, MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action != 0) {
            if (action != 1 && action != 3) {
                return false;
            }
            view.setAlpha(1.0f);
            return false;
        }
        view.setAlpha(0.5f);
        return false;
    }
}
