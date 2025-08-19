package X;

import android.content.Context;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.cloudcontrol.library.utils.Worker;
import com.ss.android.ugc.aweme.experiment.HomeBottomTabLongPressExp;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Lazy;

/* renamed from: X.1BRb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class ViewOnTouchListenerC2209041BRb implements View.OnTouchListener {
    public GestureDetector a;
    public final C1BNO b;
    public final boolean c;
    public final int d;
    public C2209061BRd e;
    public C1BSB f;
    public final RunnableC2209051BRc g;

    /* JADX WARN: Type inference failed for: r0v8, types: [X.1BRc] */
    public ViewOnTouchListenerC2209041BRb(Context context, C1BPK c1bpk) {
        boolean z;
        C2209071BRe c2209071BRe = new C1BNO() { // from class: X.1BRe
            @Override // X.C1BNO
            public final boolean onIntercept() {
                return true;
            }
        };
        Lazy lazy = HomeBottomTabLongPressExp.LIZIZ;
        if (((C854360XWt) lazy.getValue()).LIZJ() != 500) {
            z = true;
        } else {
            z = false;
        }
        this.c = z;
        this.d = ((C854360XWt) lazy.getValue()).LIZJ();
        this.g = new Runnable() { // from class: X.1BRc
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C1BSB c1bsb = this.a.f;
                if (c1bsb != null) {
                    c1bsb.onLongPress();
                }
            }
        };
        this.c = true;
        this.d = 100;
        LIZ(context, c1bpk);
        this.b = c2209071BRe;
    }

    public final void LIZ(Context context, final C1BSB c1bsb) {
        this.f = c1bsb;
        GestureDetector.SimpleOnGestureListener simpleOnGestureListener = new GestureDetector.SimpleOnGestureListener() { // from class: X.1BSA
            public boolean a;

            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
            public final boolean onDoubleTap(MotionEvent motionEvent) {
                if (!this.a) {
                    c1bsb.LIZLLL();
                }
                return super.onDoubleTap(motionEvent);
            }

            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
            public final void onLongPress(MotionEvent motionEvent) {
                if (!this.c.c) {
                    c1bsb.onLongPress();
                    super.onLongPress(motionEvent);
                }
            }

            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
            public final boolean onSingleTapConfirmed(MotionEvent motionEvent) {
                if (!this.a) {
                    c1bsb.LIZ();
                }
                return super.onSingleTapConfirmed(motionEvent);
            }

            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
            public final boolean onSingleTapUp(MotionEvent motionEvent) {
                boolean zLIZJ = c1bsb.LIZJ();
                this.a = zLIZJ;
                if (zLIZJ) {
                    c1bsb.LIZ();
                    if (c1bsb.LIZIZ()) {
                        MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
                        motionEventObtain.setAction(3);
                        this.c.a.onTouchEvent(motionEventObtain);
                    }
                }
                return super.onSingleTapUp(motionEvent);
            }
        };
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "DoubleClickListener_initGestureDetector");
        this.a = new GestureDetector(context, simpleOnGestureListener, transmitHandler);
        if (this.c) {
            this.e = new C2209061BRd(this);
        }
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        GestureDetector gestureDetector = this.a;
        if (gestureDetector == null) {
            return false;
        }
        C1BNO c1bno = this.b;
        if (c1bno == null) {
            return gestureDetector.onTouchEvent(motionEvent);
        }
        boolean zOnIntercept = c1bno.onIntercept();
        if (zOnIntercept) {
            C2209061BRd c2209061BRd = this.e;
            if (c2209061BRd != null) {
                ViewOnTouchListenerC2209041BRb viewOnTouchListenerC2209041BRb = c2209061BRd.LIZ;
                viewOnTouchListenerC2209041BRb.getClass();
                if (motionEvent.getActionMasked() == 0) {
                    Worker.postMain(viewOnTouchListenerC2209041BRb.g, viewOnTouchListenerC2209041BRb.d);
                } else if (motionEvent.getActionMasked() == 1 || motionEvent.getActionMasked() == 3) {
                    Worker.cancelMain(viewOnTouchListenerC2209041BRb.g);
                }
                zOnIntercept = true;
            }
            this.a.onTouchEvent(motionEvent);
        }
        return zOnIntercept;
    }

    /* JADX WARN: Type inference failed for: r0v8, types: [X.1BRc] */
    public ViewOnTouchListenerC2209041BRb(Context context, C1BSB c1bsb, C1BNO c1bno) {
        boolean z;
        Lazy lazy = HomeBottomTabLongPressExp.LIZIZ;
        if (((C854360XWt) lazy.getValue()).LIZJ() != 500) {
            z = true;
        } else {
            z = false;
        }
        this.c = z;
        this.d = ((C854360XWt) lazy.getValue()).LIZJ();
        this.g = new Runnable() { // from class: X.1BRc
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C1BSB c1bsb2 = this.a.f;
                if (c1bsb2 != null) {
                    c1bsb2.onLongPress();
                }
            }
        };
        LIZ(context, c1bsb);
        this.b = c1bno;
    }
}
