package Y;

import android.view.MotionEvent;
import android.view.View;
import com.bytedance.android.shopping.anchorv3.compat.ToggleBottomSheetDialog;

/* loaded from: classes53.dex */
public class ATListenerS249S0000000_7 implements View.OnTouchListener {
    public final int $t;

    public static final boolean onTouch$0(ATListenerS249S0000000_7 aTListenerS249S0000000_7, View view, MotionEvent motionEvent) {
        return ToggleBottomSheetDialog.lambda$configDialog$1(view, motionEvent);
    }

    public static final boolean onTouch$1(ATListenerS249S0000000_7 aTListenerS249S0000000_7, View view, MotionEvent motionEvent) {
        return com.bytedance.android.shopping.inflow.compat.ToggleBottomSheetDialog.lambda$wrapInBottomSheet$1(view, motionEvent);
    }

    public static final boolean onTouch$2(ATListenerS249S0000000_7 aTListenerS249S0000000_7, View view, MotionEvent motionEvent) {
        return com.ss.android.ugc.aweme.commerce.sdk.togglebottomsheet.ToggleBottomSheetDialog.lambda$wrapInBottomSheet$1(view, motionEvent);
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
            default:
                return false;
        }
    }

    public ATListenerS249S0000000_7(int i) {
        this.$t = i;
    }
}
