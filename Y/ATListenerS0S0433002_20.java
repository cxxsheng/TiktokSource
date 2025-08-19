package Y;

import X.C835200Wip;
import X.InterfaceC835190Wio;
import X.InterfaceC835210Wiq;
import android.content.Context;
import android.os.Handler;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import androidx.core.util.Pair;
import com.bytedance.common.utility.collection.WeakHandler;
import com.bytedance.qmi.handler.base.QmiHandler;

/* loaded from: classes14.dex */
public class ATListenerS0S0433002_20 implements View.OnTouchListener {
    public final int $t;
    public float f10;
    public float f11;
    public int i7;
    public int i8;
    public int i9;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;
    public boolean z4;
    public boolean z5;
    public boolean z6;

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

    public static final boolean onTouch$0(ATListenerS0S0433002_20 aTListenerS0S0433002_20, View view, MotionEvent motionEvent) {
        InterfaceC835210Wiq interfaceC835210Wiq = (InterfaceC835210Wiq) aTListenerS0S0433002_20.l2;
        if (interfaceC835210Wiq != null) {
            interfaceC835210Wiq.LIZ();
        }
        int action = motionEvent.getAction();
        if (action != 0) {
            if (action != 1) {
                if (action == 2) {
                    int x = (int) (motionEvent.getX() - aTListenerS0S0433002_20.f10);
                    int y = (int) (motionEvent.getY() - aTListenerS0S0433002_20.f11);
                    int i = (x * x) + (y * y);
                    if (i > aTListenerS0S0433002_20.i8 || Math.abs(x) >= aTListenerS0S0433002_20.i7) {
                        aTListenerS0S0433002_20.z5 = false;
                        QmiHandler.removeMessages2((Handler) aTListenerS0S0433002_20.l3, 0);
                    }
                    if (i > aTListenerS0S0433002_20.i9) {
                        aTListenerS0S0433002_20.z4 = false;
                    }
                }
            } else if (aTListenerS0S0433002_20.z5) {
                if (!aTListenerS0S0433002_20.z6 && ((MotionEvent) aTListenerS0S0433002_20.l0) != null) {
                    Handler handler = (Handler) aTListenerS0S0433002_20.l3;
                    handler.sendMessageDelayed(handler.obtainMessage(0, new Pair(Float.valueOf(aTListenerS0S0433002_20.f10), Float.valueOf(aTListenerS0S0433002_20.f11))), (ViewConfiguration.getDoubleTapTimeout() - motionEvent.getEventTime()) + ((MotionEvent) aTListenerS0S0433002_20.l0).getEventTime());
                }
                MotionEvent motionEvent2 = (MotionEvent) aTListenerS0S0433002_20.l1;
                if (motionEvent2 != null) {
                    motionEvent2.recycle();
                }
                aTListenerS0S0433002_20.l1 = MotionEvent.obtain(motionEvent);
                return false;
            }
            return false;
        }
        if (QmiHandler.hasMessages2((Handler) aTListenerS0S0433002_20.l3, 0)) {
            QmiHandler.removeMessages2((Handler) aTListenerS0S0433002_20.l3, 0);
        }
        aTListenerS0S0433002_20.z6 = false;
        MotionEvent motionEvent3 = (MotionEvent) aTListenerS0S0433002_20.l0;
        MotionEvent motionEvent4 = (MotionEvent) aTListenerS0S0433002_20.l1;
        if (motionEvent3 != null && motionEvent4 != null && aTListenerS0S0433002_20.z4) {
            long eventTime = motionEvent.getEventTime() - motionEvent4.getEventTime();
            if (eventTime <= ViewConfiguration.getDoubleTapTimeout() && eventTime >= 40) {
                int x2 = ((int) motionEvent3.getX()) - ((int) motionEvent.getX());
                int y2 = ((int) motionEvent3.getY()) - ((int) motionEvent.getY());
                if ((x2 * x2) + (y2 * y2) < aTListenerS0S0433002_20.i9) {
                    aTListenerS0S0433002_20.z6 = true;
                    InterfaceC835210Wiq interfaceC835210Wiq2 = (InterfaceC835210Wiq) aTListenerS0S0433002_20.l2;
                    if (interfaceC835210Wiq2 != null) {
                        interfaceC835210Wiq2.LIZIZ((MotionEvent) aTListenerS0S0433002_20.l0, view);
                    }
                }
            }
        }
        MotionEvent motionEvent5 = (MotionEvent) aTListenerS0S0433002_20.l0;
        if (motionEvent5 != null) {
            motionEvent5.recycle();
        }
        aTListenerS0S0433002_20.l0 = MotionEvent.obtain(motionEvent);
        aTListenerS0S0433002_20.z5 = true;
        aTListenerS0S0433002_20.z4 = true;
        aTListenerS0S0433002_20.f10 = motionEvent.getX();
        aTListenerS0S0433002_20.f11 = motionEvent.getY();
        return false;
    }

    public static final boolean onTouch$1(ATListenerS0S0433002_20 aTListenerS0S0433002_20, View view, MotionEvent motionEvent) {
        InterfaceC835190Wio interfaceC835190Wio = (InterfaceC835190Wio) aTListenerS0S0433002_20.l2;
        if (interfaceC835190Wio != null) {
            interfaceC835190Wio.LIZ();
        }
        int action = motionEvent.getAction();
        if (action != 0) {
            if (action != 1) {
                if (action == 2) {
                    int x = (int) (motionEvent.getX() - aTListenerS0S0433002_20.f10);
                    int y = (int) (motionEvent.getY() - aTListenerS0S0433002_20.f11);
                    int i = (x * x) + (y * y);
                    if (i > aTListenerS0S0433002_20.i8 || Math.abs(x) >= aTListenerS0S0433002_20.i7) {
                        aTListenerS0S0433002_20.z5 = false;
                        QmiHandler.removeMessages2((Handler) aTListenerS0S0433002_20.l3, 0);
                    }
                    if (i > aTListenerS0S0433002_20.i9) {
                        aTListenerS0S0433002_20.z4 = false;
                    }
                }
            } else if (aTListenerS0S0433002_20.z5) {
                if (!aTListenerS0S0433002_20.z6 && ((MotionEvent) aTListenerS0S0433002_20.l0) != null) {
                    Handler handler = (Handler) aTListenerS0S0433002_20.l3;
                    handler.sendMessageDelayed(handler.obtainMessage(0, new Pair(Float.valueOf(aTListenerS0S0433002_20.f10), Float.valueOf(aTListenerS0S0433002_20.f11))), (ViewConfiguration.getDoubleTapTimeout() - motionEvent.getEventTime()) + ((MotionEvent) aTListenerS0S0433002_20.l0).getEventTime());
                }
                MotionEvent motionEvent2 = (MotionEvent) aTListenerS0S0433002_20.l1;
                if (motionEvent2 != null) {
                    motionEvent2.recycle();
                }
                aTListenerS0S0433002_20.l1 = MotionEvent.obtain(motionEvent);
                return false;
            }
            return false;
        }
        if (QmiHandler.hasMessages2((Handler) aTListenerS0S0433002_20.l3, 0)) {
            QmiHandler.removeMessages2((Handler) aTListenerS0S0433002_20.l3, 0);
        }
        aTListenerS0S0433002_20.z6 = false;
        MotionEvent motionEvent3 = (MotionEvent) aTListenerS0S0433002_20.l0;
        MotionEvent motionEvent4 = (MotionEvent) aTListenerS0S0433002_20.l1;
        if (motionEvent3 != null && motionEvent4 != null && aTListenerS0S0433002_20.z4) {
            long eventTime = motionEvent.getEventTime() - motionEvent4.getEventTime();
            if (eventTime <= ViewConfiguration.getDoubleTapTimeout() && eventTime >= 40) {
                int x2 = ((int) motionEvent3.getX()) - ((int) motionEvent.getX());
                int y2 = ((int) motionEvent3.getY()) - ((int) motionEvent.getY());
                if ((x2 * x2) + (y2 * y2) < aTListenerS0S0433002_20.i9) {
                    aTListenerS0S0433002_20.z6 = true;
                    InterfaceC835190Wio interfaceC835190Wio2 = (InterfaceC835190Wio) aTListenerS0S0433002_20.l2;
                    if (interfaceC835190Wio2 != null) {
                        interfaceC835190Wio2.LIZLLL();
                    }
                }
            }
        }
        MotionEvent motionEvent5 = (MotionEvent) aTListenerS0S0433002_20.l0;
        if (motionEvent5 != null) {
            motionEvent5.recycle();
        }
        aTListenerS0S0433002_20.l0 = MotionEvent.obtain(motionEvent);
        aTListenerS0S0433002_20.z5 = true;
        aTListenerS0S0433002_20.z4 = true;
        aTListenerS0S0433002_20.f10 = motionEvent.getX();
        aTListenerS0S0433002_20.f11 = motionEvent.getY();
        return false;
    }

    public ATListenerS0S0433002_20(Context context, WeakHandler weakHandler, InterfaceC835210Wiq interfaceC835210Wiq, int i) {
        this.$t = i;
        this.l2 = interfaceC835210Wiq;
        this.l3 = weakHandler;
        int scaledDoubleTapSlop = ViewConfiguration.get(context).getScaledDoubleTapSlop();
        int scaledTouchSlop = ViewConfiguration.get(context).getScaledTouchSlop() * 3;
        this.i7 = scaledTouchSlop;
        this.i8 = scaledTouchSlop * scaledTouchSlop;
        this.i9 = scaledDoubleTapSlop * scaledDoubleTapSlop;
    }

    public ATListenerS0S0433002_20(Context context, WeakHandler weakHandler, C835200Wip c835200Wip, int i) {
        this.$t = i;
        this.l2 = c835200Wip;
        this.l3 = weakHandler;
        int scaledDoubleTapSlop = ViewConfiguration.get(context).getScaledDoubleTapSlop();
        int scaledTouchSlop = ViewConfiguration.get(context).getScaledTouchSlop() * 3;
        this.i7 = scaledTouchSlop;
        this.i8 = scaledTouchSlop * scaledTouchSlop;
        this.i9 = scaledDoubleTapSlop * scaledDoubleTapSlop;
    }
}
