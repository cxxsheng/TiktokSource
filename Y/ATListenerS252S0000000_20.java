package Y;

import android.view.MotionEvent;
import android.view.View;
import com.bytedance.android.ec.window.base.shop.WindowTabKitToggleBottomSheetDialog;
import com.bytedance.android.shopping.store.tabkit.container.TabKitToggleBottomSheetDialog;
import com.bytedance.kmp.touch_infra.commonsubscibe.platform.landscape.base.SideSheetDialog;

/* loaded from: classes14.dex */
public class ATListenerS252S0000000_20 implements View.OnTouchListener {
    public final int $t;

    public static final boolean onTouch$0(ATListenerS252S0000000_20 aTListenerS252S0000000_20, View view, MotionEvent motionEvent) {
        return WindowTabKitToggleBottomSheetDialog.lambda$wrapInBottomSheet$1(view, motionEvent);
    }

    public static final boolean onTouch$1(ATListenerS252S0000000_20 aTListenerS252S0000000_20, View view, MotionEvent motionEvent) {
        return TabKitToggleBottomSheetDialog.lambda$wrapInBottomSheet$1(view, motionEvent);
    }

    public static final boolean onTouch$2(ATListenerS252S0000000_20 aTListenerS252S0000000_20, View view, MotionEvent motionEvent) {
        return true;
    }

    public static final boolean onTouch$3(ATListenerS252S0000000_20 aTListenerS252S0000000_20, View view, MotionEvent motionEvent) {
        return true;
    }

    public static final boolean onTouch$5(ATListenerS252S0000000_20 aTListenerS252S0000000_20, View view, MotionEvent motionEvent) {
        return true;
    }

    public static final boolean onTouch$6(ATListenerS252S0000000_20 aTListenerS252S0000000_20, View view, MotionEvent motionEvent) {
        return SideSheetDialog.wrapInSideSheet$lambda$1(view, motionEvent);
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
            default:
                return false;
        }
    }

    public ATListenerS252S0000000_20(int i) {
        this.$t = i;
    }

    public static final boolean onTouch$4(ATListenerS252S0000000_20 aTListenerS252S0000000_20, View view, MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if ((action != 0 && action != 1) || view.hasFocus()) {
            return false;
        }
        view.requestFocus();
        return false;
    }
}
