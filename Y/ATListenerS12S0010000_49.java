package Y;

import android.view.MotionEvent;
import android.view.View;
import com.bytedance.ies.xelement.viewpager.childitem.LynxFoldSlotDrag;

/* loaded from: classes46.dex */
public class ATListenerS12S0010000_49 implements View.OnTouchListener {
    public final int $t;
    public boolean z0;

    public static final boolean onTouch$1(ATListenerS12S0010000_49 aTListenerS12S0010000_49, View view, MotionEvent motionEvent) {
        return LynxFoldSlotDrag.m564setEnableScroll$lambda0(aTListenerS12S0010000_49.z0, view, motionEvent);
    }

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

    public ATListenerS12S0010000_49(boolean z, int i) {
        this.$t = i;
        if (i != 0) {
            this.z0 = z;
        } else {
            this.z0 = z;
        }
    }

    public static final boolean onTouch$0(ATListenerS12S0010000_49 aTListenerS12S0010000_49, View view, MotionEvent motionEvent) {
        return !aTListenerS12S0010000_49.z0;
    }
}
