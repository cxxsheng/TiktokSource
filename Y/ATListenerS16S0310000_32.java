package Y;

import X.C1607920rpr;
import X.C1607930rps;
import X.C1607960rpv;
import X.C1607970rpw;
import X.InterfaceC1607890rpo;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import com.bytedance.android.livesdk.chatroom.msgboard.VSMsgBoardDress;

/* loaded from: classes27.dex */
public class ATListenerS16S0310000_32 implements View.OnTouchListener {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;
    public boolean z3;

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

    public static final boolean onTouch$0(ATListenerS16S0310000_32 aTListenerS16S0310000_32, View view, MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action != 0) {
            if (action != 1) {
                if (action == 3) {
                    view.setAlpha(1.0f);
                }
            } else {
                view.setAlpha(1.0f);
                if (motionEvent.getEventTime() - motionEvent.getDownTime() < ViewConfiguration.getLongPressTimeout()) {
                    if (!aTListenerS16S0310000_32.z3) {
                        ((C1607920rpr) aTListenerS16S0310000_32.l0).f = String.valueOf(((VSMsgBoardDress) aTListenerS16S0310000_32.l1).dressId);
                    }
                    ((C1607920rpr) aTListenerS16S0310000_32.l0).c.LJIIIIZZ((VSMsgBoardDress) aTListenerS16S0310000_32.l1);
                    ((C1607920rpr) aTListenerS16S0310000_32.l0).a.notifyDataSetChanged();
                    ((C1607920rpr) aTListenerS16S0310000_32.l0).LJIIIZ(300L, (C1607970rpw) aTListenerS16S0310000_32.l2, (VSMsgBoardDress) aTListenerS16S0310000_32.l1);
                    return true;
                }
            }
            return true;
        }
        view.setAlpha(0.8f);
        return true;
    }

    public static final boolean onTouch$1(ATListenerS16S0310000_32 aTListenerS16S0310000_32, View view, MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action != 0) {
            if (action != 1) {
                if (action == 3) {
                    view.setAlpha(1.0f);
                }
            } else {
                view.setAlpha(1.0f);
                if (motionEvent.getEventTime() - motionEvent.getDownTime() < ViewConfiguration.getLongPressTimeout()) {
                    if (!aTListenerS16S0310000_32.z3) {
                        ((C1607930rps) aTListenerS16S0310000_32.l0).g = String.valueOf(((VSMsgBoardDress) aTListenerS16S0310000_32.l1).dressId);
                    }
                    InterfaceC1607890rpo interfaceC1607890rpo = ((C1607930rps) aTListenerS16S0310000_32.l0).f;
                    if (interfaceC1607890rpo != null) {
                        interfaceC1607890rpo.LJII((VSMsgBoardDress) aTListenerS16S0310000_32.l1);
                    }
                    ((C1607930rps) aTListenerS16S0310000_32.l0).a.notifyDataSetChanged();
                    ((C1607930rps) aTListenerS16S0310000_32.l0).LJIIIZ(300L, (C1607960rpv) aTListenerS16S0310000_32.l2, (VSMsgBoardDress) aTListenerS16S0310000_32.l1);
                    return true;
                }
            }
            return true;
        }
        view.setAlpha(0.8f);
        return true;
    }

    public ATListenerS16S0310000_32(boolean z, Object obj, Object obj2, Object obj3, int i) {
        this.$t = i;
        this.z3 = z;
        this.l0 = obj;
        this.l1 = obj2;
        this.l2 = obj3;
    }
}
