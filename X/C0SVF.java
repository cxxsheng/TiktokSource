package X;

import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.android.editor.track.fuctiontrack.TrackGroup$setupHolderTouchHandler$dragListener$1;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0SVF, reason: invalid class name */
/* loaded from: classes10.dex */
public final class C0SVF implements View.OnTouchListener {
    public final C0SVI a;
    public final Function1<Float, Unit> b;
    public final int c;
    public final TransmitHandler d;
    public final long e;
    public final C0SVH f;
    public final C0SVG g;
    public float h;
    public float i;
    public boolean j;
    public boolean k;
    public float l;

    /* JADX WARN: Type inference failed for: r0v9, types: [X.0SVH] */
    public C0SVF(TrackGroup$setupHolderTouchHandler$dragListener$1 dragListener, Function1 clickListener) {
        Intrinsics.checkNotNullParameter(dragListener, "dragListener");
        Intrinsics.checkNotNullParameter(clickListener, "clickListener");
        this.a = dragListener;
        this.b = clickListener;
        this.c = ViewConfiguration.get(C0SYK.LIZ()).getScaledTouchSlop();
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "TrackTouchHelper_<init>_handler");
        this.d = transmitHandler;
        this.e = ViewConfiguration.getLongPressTimeout();
        this.f = new Runnable() { // from class: X.0SVH
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C0SVF c0svf = this.a;
                c0svf.k = true;
                c0svf.a.LIZIZ();
            }
        };
        this.g = new C0SVG(this);
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        if (motionEvent == null) {
            return false;
        }
        int action = motionEvent.getAction();
        if (action != 0) {
            if (action != 1) {
                if (action != 2) {
                    if (action == 3) {
                        if (this.k) {
                            this.a.LIZ();
                            this.k = false;
                        }
                        if (this.j) {
                            this.j = false;
                        } else {
                            QmiHandler.removeCallbacks2(this.d, this.f);
                            return true;
                        }
                    }
                    return true;
                }
                float rawX = motionEvent.getRawX() - this.h;
                float rawY = motionEvent.getRawY() - this.i;
                if (this.k) {
                    C0SVI c0svi = this.a;
                    float rawX2 = motionEvent.getRawX();
                    float x = motionEvent.getX();
                    motionEvent.getRawY();
                    c0svi.LIZJ(rawX2, x, rawX, rawY);
                }
                if (!this.j) {
                    int i = this.c;
                    if (i * i <= (rawX * rawX) + (rawY * rawY)) {
                        QmiHandler.removeCallbacks2(this.d, this.f);
                        this.j = true;
                    }
                }
                this.h = motionEvent.getRawX();
                this.i = motionEvent.getRawY();
                return true;
            }
            if (this.k) {
                this.a.LIZ();
                this.k = false;
            } else if (!this.j) {
                QmiHandler.removeCallbacks2(this.d, this.f);
                this.l = motionEvent.getX();
                this.g.run();
            }
            System.currentTimeMillis();
            this.j = false;
            return true;
        }
        this.h = motionEvent.getRawX();
        this.i = motionEvent.getRawY();
        System.currentTimeMillis();
        this.d.postDelayed(this.f, this.e);
        return true;
    }
}
