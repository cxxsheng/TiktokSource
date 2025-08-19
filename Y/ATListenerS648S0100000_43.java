package Y;

import X.C176O;
import X.C176P;
import X.C179A;
import android.view.MotionEvent;
import android.view.View;
import android.widget.EditText;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public class ATListenerS648S0100000_43 implements View.OnTouchListener {
    public final int $t;
    public Object l0;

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

    public ATListenerS648S0100000_43(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final boolean onTouch$0(ATListenerS648S0100000_43 aTListenerS648S0100000_43, View view, MotionEvent motionEvent) {
        C176P c176p = (C176P) aTListenerS648S0100000_43.l0;
        if (motionEvent.getAction() == 0 || motionEvent.getAction() == 2) {
            C176O c176oVV = c176p.vV();
            c176oVV.getClass();
            c176oVV.C = "draw";
            return false;
        }
        return false;
    }

    public static final boolean onTouch$2(ATListenerS648S0100000_43 aTListenerS648S0100000_43, View view, MotionEvent motionEvent) {
        C176P c176p = (C176P) aTListenerS648S0100000_43.l0;
        if (motionEvent.getAction() == 0) {
            c176p.vV().w = false;
            C176O c176oVV = c176p.vV();
            c176oVV.getClass();
            c176oVV.C = "click";
        }
        return false;
    }

    public static final boolean onTouch$1(ATListenerS648S0100000_43 aTListenerS648S0100000_43, View view, MotionEvent motionEvent) {
        C179A c179a = (C179A) aTListenerS648S0100000_43.l0;
        if (motionEvent != null && motionEvent.getAction() == 1) {
            c179a.Jg();
            c179a.a.LJII();
            EditText editText = c179a.i;
            if (editText == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mSearchEt");
                editText = null;
            }
            editText.setCursorVisible(true);
        }
        return false;
    }
}
