package Y;

import X.C1EF8;
import X.C1EF9;
import android.view.MotionEvent;
import android.view.View;
import com.ss.android.ugc.aweme.bottomsheet.dialogfragment.WebBottomSheetDialogFragment;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes46.dex */
public class ATListenerS68S0110000_49 implements View.OnTouchListener {
    public final int $t;
    public Object l0;
    public boolean z1;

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

    public ATListenerS68S0110000_49(C1EF8 c1ef8, int i) {
        this.$t = i;
        this.l0 = c1ef8;
        this.z1 = c1ef8.getBehavior().LIZJ();
    }

    public ATListenerS68S0110000_49(C1EF9 c1ef9, int i) {
        this.$t = i;
        this.l0 = c1ef9;
        this.z1 = c1ef9.getBehavior().LIZJ();
    }

    public ATListenerS68S0110000_49(WebBottomSheetDialogFragment webBottomSheetDialogFragment, int i) {
        this.$t = i;
        this.l0 = webBottomSheetDialogFragment;
        this.z1 = webBottomSheetDialogFragment.getBehavior().LIZJ();
    }

    public static final boolean onTouch$0(ATListenerS68S0110000_49 aTListenerS68S0110000_49, View v, MotionEvent event) {
        Intrinsics.checkNotNullParameter(v, "v");
        Intrinsics.checkNotNullParameter(event, "event");
        int action = event.getAction();
        if (action != 0) {
            if (action != 1 && action != 3) {
                return true;
            }
            ((WebBottomSheetDialogFragment) aTListenerS68S0110000_49.l0).getBehavior().LLJLLIL(aTListenerS68S0110000_49.z1);
            return true;
        }
        aTListenerS68S0110000_49.z1 = ((WebBottomSheetDialogFragment) aTListenerS68S0110000_49.l0).getBehavior().LIZJ();
        ((WebBottomSheetDialogFragment) aTListenerS68S0110000_49.l0).getBehavior().LLJLLIL(true);
        return true;
    }

    public static final boolean onTouch$1(ATListenerS68S0110000_49 aTListenerS68S0110000_49, View v, MotionEvent event) {
        Intrinsics.checkNotNullParameter(v, "v");
        Intrinsics.checkNotNullParameter(event, "event");
        int action = event.getAction();
        if (action != 0) {
            if (action != 1 && action != 3) {
                return false;
            }
            ((C1EF9) aTListenerS68S0110000_49.l0).getBehavior().LLJLLIL(aTListenerS68S0110000_49.z1);
            return false;
        }
        aTListenerS68S0110000_49.z1 = ((C1EF9) aTListenerS68S0110000_49.l0).getBehavior().LIZJ();
        ((C1EF9) aTListenerS68S0110000_49.l0).getBehavior().LLJLLIL(true);
        return false;
    }

    public static final boolean onTouch$2(ATListenerS68S0110000_49 aTListenerS68S0110000_49, View v, MotionEvent event) {
        Intrinsics.checkNotNullParameter(v, "v");
        Intrinsics.checkNotNullParameter(event, "event");
        int action = event.getAction();
        if (action != 0) {
            if (action != 1 && action != 3) {
                return false;
            }
            ((C1EF8) aTListenerS68S0110000_49.l0).getBehavior().LLJLLIL(aTListenerS68S0110000_49.z1);
            return false;
        }
        aTListenerS68S0110000_49.z1 = ((C1EF8) aTListenerS68S0110000_49.l0).getBehavior().LIZJ();
        ((C1EF8) aTListenerS68S0110000_49.l0).getBehavior().LLJLLIL(true);
        return false;
    }
}
