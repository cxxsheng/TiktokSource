package X;

import android.content.Context;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0mSI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class ViewOnTouchListenerC1401110mSI implements View.OnTouchListener {
    public final View a;
    public final InterfaceC1401090mSG b;
    public final RunnableC1401130mSK c;
    public final long d;
    public final GestureDetector e;

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        return this.e.onTouchEvent(event);
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [X.0mSK] */
    public ViewOnTouchListenerC1401110mSI(View view, C1401070mSE c1401070mSE) {
        this.a = view;
        this.b = c1401070mSE;
        Context applicationContext = (view == null || (applicationContext = view.getContext()) == null) ? AppContextManager.INSTANCE.getApplicationContext() : applicationContext;
        this.c = new Runnable() { // from class: X.0mSK
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.getClass();
            }
        };
        this.d = ViewConfiguration.get(applicationContext).getScaledDoubleTapSlop();
        this.e = new GestureDetector(applicationContext, new GestureDetector.SimpleOnGestureListener() { // from class: X.0mSJ
            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
            public final boolean onDown(MotionEvent e) {
                Intrinsics.checkNotNullParameter(e, "e");
                return true;
            }

            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
            public final boolean onDoubleTap(MotionEvent e) {
                Intrinsics.checkNotNullParameter(e, "e");
                ViewOnTouchListenerC1401110mSI viewOnTouchListenerC1401110mSI = this.a;
                View view2 = viewOnTouchListenerC1401110mSI.a;
                if (view2 != null) {
                    TimonTransmit.android_view_View_removeCallbacks(view2, viewOnTouchListenerC1401110mSI.c);
                }
                InterfaceC1401090mSG interfaceC1401090mSG = this.a.b;
                if (interfaceC1401090mSG != null) {
                    interfaceC1401090mSG.LIZLLL();
                    return true;
                }
                return true;
            }

            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
            public final boolean onSingleTapUp(MotionEvent e) {
                Intrinsics.checkNotNullParameter(e, "e");
                ViewOnTouchListenerC1401110mSI viewOnTouchListenerC1401110mSI = this.a;
                View view2 = viewOnTouchListenerC1401110mSI.a;
                if (view2 != null) {
                    TimonTransmit.android_view_View_postDelayed(view2, viewOnTouchListenerC1401110mSI.c, viewOnTouchListenerC1401110mSI.d);
                    return true;
                }
                return true;
            }
        });
    }
}
