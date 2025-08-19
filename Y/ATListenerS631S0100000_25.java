package Y;

import android.view.MotionEvent;
import android.view.View;
import android.widget.EditText;
import com.bytedance.android.live.vip.view.VipEmojiTemplatePanel;
import com.ss.android.ugc.pendant_base.playlet_incentive.GoldFlameDialog;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public class ATListenerS631S0100000_25 implements View.OnTouchListener {
    public final int $t;
    public Object l0;

    public static final /* synthetic */ boolean onTouch$1(ATListenerS631S0100000_25 aTListenerS631S0100000_25, View view, MotionEvent motionEvent) {
        return ((Boolean) ((Function2) aTListenerS631S0100000_25.l0).invoke(view, motionEvent)).booleanValue();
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

    public ATListenerS631S0100000_25(Function2 function, int i) {
        this.$t = i;
        Intrinsics.checkNotNullParameter(function, "function");
        this.l0 = function;
    }

    public ATListenerS631S0100000_25(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final boolean onTouch$0(ATListenerS631S0100000_25 aTListenerS631S0100000_25, View view, MotionEvent motionEvent) {
        EditText editText;
        if (motionEvent.getAction() == 0 && (editText = ((VipEmojiTemplatePanel) aTListenerS631S0100000_25.l0).emojiEditText) != null) {
            editText.requestFocus();
            return false;
        }
        return false;
    }

    public static final boolean onTouch$2(ATListenerS631S0100000_25 aTListenerS631S0100000_25, View view, MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action != 0) {
            if (action == 2) {
                float rawX = motionEvent.getRawX();
                GoldFlameDialog goldFlameDialog = (GoldFlameDialog) aTListenerS631S0100000_25.l0;
                if (rawX - goldFlameDialog.startX > goldFlameDialog.swipeThreshold) {
                    Function0<Unit> onAnimationEnd = goldFlameDialog.getOnAnimationEnd();
                    if (onAnimationEnd != null) {
                        onAnimationEnd.invoke();
                    }
                    ((GoldFlameDialog) aTListenerS631S0100000_25.l0).safeDismiss();
                    return true;
                }
                return false;
            }
            return false;
        }
        ((GoldFlameDialog) aTListenerS631S0100000_25.l0).startX = motionEvent.getRawX();
        return true;
    }
}
