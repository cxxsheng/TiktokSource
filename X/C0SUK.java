package X;

import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0SUK, reason: invalid class name */
/* loaded from: classes10.dex */
public final class C0SUK implements View.OnTouchListener {
    public final Function0<Unit> a;
    public final C0SUJ b;
    public final int c;
    public final TransmitHandler d;
    public final long e;
    public final C0SUL f;
    public float g;
    public float h;
    public boolean i;
    public boolean j;
    public float k;
    public float l;

    /* renamed from: m, reason: collision with root package name */
    public float f2192m;
    public float n;
    public final int o;

    /* JADX WARN: Type inference failed for: r0v9, types: [X.0SUL] */
    public C0SUK(Function0 clickListener, C0SU9 dragListener) {
        Intrinsics.checkNotNullParameter(clickListener, "clickListener");
        Intrinsics.checkNotNullParameter(dragListener, "dragListener");
        this.a = clickListener;
        this.b = dragListener;
        this.c = ViewConfiguration.get(C0SYK.LIZ()).getScaledTouchSlop();
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "OnTrackTouchListener_<init>_handler");
        this.d = transmitHandler;
        this.e = ViewConfiguration.getLongPressTimeout();
        this.f = new Runnable() { // from class: X.0SUL
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C0SUK c0suk = this.a;
                c0suk.j = true;
                c0suk.b.LIZIZ(c0suk.g, c0suk.h);
            }
        };
        this.g = -1.0f;
        this.h = -1.0f;
        this.k = -1.0f;
        this.l = -1.0f;
        this.f2192m = -1.0f;
        this.n = -1.0f;
        this.o = C0SW1.LIZJ(C0SYK.LIZ());
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        boolean z;
        int left = 0;
        boolean z2 = false;
        if (motionEvent == null) {
            return false;
        }
        int action = motionEvent.getAction();
        if (action != 0) {
            if (action != 1) {
                if (action != 2) {
                    if (action == 3) {
                        if (this.j) {
                            this.j = false;
                        }
                        if (this.i) {
                            this.i = false;
                        } else {
                            QmiHandler.removeCallbacks2(this.d, this.f);
                            return true;
                        }
                    }
                } else {
                    float rawX = motionEvent.getRawX() - this.f2192m;
                    float rawY = motionEvent.getRawY() - this.n;
                    this.f2192m = motionEvent.getRawX();
                    this.n = motionEvent.getRawY();
                    float rawX2 = motionEvent.getRawX() - this.k;
                    float rawY2 = motionEvent.getRawY() - this.l;
                    if (this.j) {
                        C0SUJ c0suj = this.b;
                        float rawX3 = motionEvent.getRawX();
                        float f = C726000STb.LIZIZ;
                        if (rawX3 - f < 0.0f) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (motionEvent.getRawX() + f > this.o) {
                            z2 = true;
                        }
                        c0suj.LIZJ(rawX, rawY, z, z2);
                        return true;
                    }
                    if (!this.i) {
                        int i = this.c;
                        if (i * i <= (rawX2 * rawX2) + (rawY2 * rawY2)) {
                            QmiHandler.removeCallbacks2(this.d, this.f);
                            this.i = true;
                            return true;
                        }
                    }
                }
                return true;
            }
            if (this.j) {
                this.b.LIZ();
                this.j = false;
            } else if (!this.i) {
                QmiHandler.removeCallbacks2(this.d, this.f);
                this.a.invoke();
            }
            this.i = false;
            return true;
        }
        float x = motionEvent.getX();
        if (view != null) {
            left = view.getLeft();
        }
        this.g = x + left;
        this.h = motionEvent.getY();
        this.k = motionEvent.getRawX();
        this.l = motionEvent.getRawY();
        this.f2192m = motionEvent.getRawX();
        this.n = motionEvent.getRawY();
        System.currentTimeMillis();
        this.d.postDelayed(this.f, this.e);
        return true;
    }
}
