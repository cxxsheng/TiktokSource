package X;

import android.app.Activity;
import android.os.Looper;
import android.os.Message;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import androidx.core.util.Pair;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;

/* renamed from: X.0vQD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class ViewOnTouchListenerC1745780vQD implements View.OnTouchListener {
    public float a;
    public float b;
    public final int c;
    public final int d;
    public final int e;
    public boolean f;
    public boolean g;
    public boolean h;
    public boolean i;
    public MotionEvent j;
    public MotionEvent k;
    public final HandlerC1745770vQC l;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ InterfaceC1745750vQA f3721m;

    public ViewOnTouchListenerC1745780vQD(Activity activity, InterfaceC1745750vQA interfaceC1745750vQA) {
        this.f3721m = interfaceC1745750vQA;
        int scaledDoubleTapSlop = ViewConfiguration.get(activity).getScaledDoubleTapSlop();
        int scaledTouchSlop = ViewConfiguration.get(activity).getScaledTouchSlop() * 3;
        this.c = scaledTouchSlop;
        this.d = scaledTouchSlop * scaledTouchSlop;
        this.e = scaledDoubleTapSlop * scaledDoubleTapSlop;
        this.i = false;
        final Looper looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper();
        TransmitHandler transmitHandler = new TransmitHandler(looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper) { // from class: X.0vQC
            @Override // android.os.Handler
            public final void handleMessage(Message message) {
                try {
                    StackCarrier.replay(message);
                    super.handleMessage(message);
                    int i = message.what;
                    if (i == 0) {
                        ViewOnTouchListenerC1745780vQD viewOnTouchListenerC1745780vQD = this.r;
                        viewOnTouchListenerC1745780vQD.f3721m.LIZIZ(viewOnTouchListenerC1745780vQD.j);
                    } else if (i == 1) {
                        ViewOnTouchListenerC1745780vQD viewOnTouchListenerC1745780vQD2 = this.r;
                        viewOnTouchListenerC1745780vQD2.i = true;
                        viewOnTouchListenerC1745780vQD2.f3721m.LIZ(viewOnTouchListenerC1745780vQD2.j);
                    }
                } finally {
                    StackCarrier.restore();
                }
            }
        };
        QmiHandler.setName2(transmitHandler, "CustomGestureDetector$1_<init>_handler");
        this.l = (HandlerC1745770vQC) transmitHandler;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action != 0) {
            if (action != 1) {
                if (action != 2) {
                    if (action == 3 && QmiHandler.hasMessages2(this.l, 1)) {
                        QmiHandler.removeMessages2(this.l, 1);
                    }
                } else {
                    int x = (int) (motionEvent.getX() - this.a);
                    int y = (int) (motionEvent.getY() - this.b);
                    int i = (x * x) + (y * y);
                    if (i > this.d || Math.abs(x) >= this.c) {
                        this.g = false;
                        QmiHandler.removeMessages2(this.l, 0);
                    }
                    if (i > this.e) {
                        this.f = false;
                    }
                    if (this.i) {
                        view.getParent().requestDisallowInterceptTouchEvent(true);
                        this.f3721m.onDeliverEvent(motionEvent);
                        return false;
                    }
                }
            } else {
                if (QmiHandler.hasMessages2(this.l, 1)) {
                    QmiHandler.removeMessages2(this.l, 1);
                }
                if (this.g) {
                    if (!this.h && this.j != null && !this.i) {
                        long eventTime = (CameraPositionSearchWaitTime.DEFAULT - motionEvent.getEventTime()) + this.j.getEventTime();
                        HandlerC1745770vQC handlerC1745770vQC = this.l;
                        handlerC1745770vQC.sendMessageDelayed(handlerC1745770vQC.obtainMessage(0, new Pair(Float.valueOf(this.a), Float.valueOf(this.b))), eventTime);
                    }
                    MotionEvent motionEvent2 = this.k;
                    if (motionEvent2 != null) {
                        motionEvent2.recycle();
                    }
                    this.k = MotionEvent.obtain(motionEvent);
                }
                if (this.i) {
                    this.f3721m.onDeliverEvent(motionEvent);
                    return false;
                }
            }
            return false;
        }
        if (QmiHandler.hasMessages2(this.l, 0)) {
            QmiHandler.removeMessages2(this.l, 0);
        }
        this.h = false;
        this.i = false;
        MotionEvent motionEvent3 = this.j;
        MotionEvent motionEvent4 = this.k;
        if (motionEvent3 != null && motionEvent4 != null && this.f) {
            long eventTime2 = motionEvent.getEventTime() - motionEvent4.getEventTime();
            if (eventTime2 <= CameraPositionSearchWaitTime.DEFAULT && eventTime2 >= 40) {
                int x2 = ((int) motionEvent3.getX()) - ((int) motionEvent.getX());
                int y2 = ((int) motionEvent3.getY()) - ((int) motionEvent.getY());
                if ((x2 * x2) + (y2 * y2) < this.e) {
                    this.h = true;
                    this.f3721m.onDoubleClick(this.j);
                }
            }
        }
        MotionEvent motionEvent5 = this.j;
        if (motionEvent5 != null) {
            motionEvent5.recycle();
        }
        this.j = MotionEvent.obtain(motionEvent);
        this.g = true;
        this.f = true;
        this.a = motionEvent.getX();
        this.b = motionEvent.getY();
        sendEmptyMessageDelayed(1, 500L);
        return false;
    }
}
