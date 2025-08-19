package Y;

import X.C0J23;
import X.C0J5F;
import X.C0JHA;
import X.C0JK8;
import X.C496460JSf;
import android.view.MotionEvent;
import android.view.View;
import com.minigame.merge.miniapp.game.PlayableMiniGameService;
import com.minigame.merge.miniapp.game.directplay.MiniGameView;

/* loaded from: classes4.dex */
public class ATListenerS619S0100000_11 implements View.OnTouchListener {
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
            case 3:
                return onTouch$3(this, view, motionEvent);
            default:
                return false;
        }
    }

    public ATListenerS619S0100000_11(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final boolean onTouch$0(ATListenerS619S0100000_11 aTListenerS619S0100000_11, View view, MotionEvent motionEvent) {
        C0JK8 c0jk8 = ((PlayableMiniGameService) aTListenerS619S0100000_11.l0).fullGameEntryView;
        if (c0jk8 != null) {
            c0jk8.D1();
            return false;
        }
        return false;
    }

    public static final boolean onTouch$2(ATListenerS619S0100000_11 aTListenerS619S0100000_11, View view, MotionEvent motionEvent) {
        C0JHA c0jha = (C0JHA) aTListenerS619S0100000_11.l0;
        if (c0jha.d) {
            C496460JSf.LIZ(c0jha);
            return false;
        }
        return false;
    }

    public static final boolean onTouch$1(ATListenerS619S0100000_11 aTListenerS619S0100000_11, View view, MotionEvent motionEvent) {
        if (!((MiniGameView) aTListenerS619S0100000_11.l0).getRootLayout().LJFF() && C0J5F.LIZ(((MiniGameView) aTListenerS619S0100000_11.l0).getAppContext().getAppInfo().getAppId())) {
            return true;
        }
        return false;
    }

    public static final boolean onTouch$3(ATListenerS619S0100000_11 aTListenerS619S0100000_11, View view, MotionEvent motionEvent) {
        if (!((C0J23) aTListenerS619S0100000_11.l0).mRootLayout.LJFF() && C0J5F.LIZ(((C0J23) aTListenerS619S0100000_11.l0).getMiniAppContext().e.getAppId())) {
            return true;
        }
        return false;
    }
}
