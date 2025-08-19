package X;

import android.content.Context;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import com.ss.android.SimpleOnGestureListenerProxy;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0k4M, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1309390k4M extends SimpleOnGestureListenerProxy {
    public boolean a;
    public final ArrayList<C0BE5> b;
    public InterfaceC1309380k4L c;
    public final int d;
    public boolean e;

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onDown(MotionEvent e) {
        Intrinsics.checkNotNullParameter(e, "e");
        return true;
    }

    public C1309390k4M(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.b = new ArrayList<>();
        this.d = ViewConfiguration.get(context).getScaledTouchSlop();
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
    public final boolean onDoubleTap(MotionEvent e) {
        Intrinsics.checkNotNullParameter(e, "e");
        this.e = true;
        InterfaceC1309380k4L interfaceC1309380k4L = this.c;
        if (interfaceC1309380k4L != null) {
            interfaceC1309380k4L.LIZIZ(e);
            return true;
        }
        return super.onDoubleTap(e);
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onSingleTapUp(MotionEvent e) {
        Intrinsics.checkNotNullParameter(e, "e");
        ThreadUtils.LIZJ(300L, new Runnable() { // from class: X.0k4N
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C1309390k4M c1309390k4M = this.a;
                if (!c1309390k4M.e) {
                    InterfaceC1309380k4L interfaceC1309380k4L = c1309390k4M.c;
                    if (interfaceC1309380k4L != null) {
                        interfaceC1309380k4L.LJI();
                        return;
                    }
                    return;
                }
                c1309390k4M.e = false;
            }
        });
        return true;
    }

    @Override // com.ss.android.SimpleOnGestureListenerProxy, android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onScroll(MotionEvent motionEvent, MotionEvent event, float f, float f2) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (motionEvent != null && Math.abs(motionEvent.getX() - event.getX()) > this.d && Math.abs(motionEvent.getX() - event.getX()) / Math.abs(motionEvent.getY() - event.getY()) > 2.0f) {
            InterfaceC1309380k4L interfaceC1309380k4L = this.c;
            if (interfaceC1309380k4L != null) {
                interfaceC1309380k4L.LIZLLL(motionEvent, event, f);
            }
            if (!this.a) {
                Iterator<C0BE5> it = this.b.iterator();
                while (it.hasNext()) {
                    it.next().LIZ();
                }
            }
            this.a = true;
            return true;
        }
        return false;
    }
}
