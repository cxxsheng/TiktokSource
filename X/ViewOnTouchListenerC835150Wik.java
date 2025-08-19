package X;

import android.os.Looper;
import android.os.Message;
import android.view.MotionEvent;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS318S0000000_20;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Wik, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class ViewOnTouchListenerC835150Wik implements View.OnTouchListener {
    public MotionEvent a;
    public boolean b;
    public final Lazy c = LazyKt__LazyJVMKt.lazy(AFLambdaS318S0000000_20.get$arr$(173));
    public final HandlerC835140Wij d;

    public ViewOnTouchListenerC835150Wik() {
        final Looper looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper();
        TransmitHandler transmitHandler = new TransmitHandler(looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper) { // from class: X.0Wij
            @Override // android.os.Handler
            public final void handleMessage(Message msg) {
                try {
                    StackCarrier.replay(msg);
                    Intrinsics.checkNotNullParameter(msg, "msg");
                    if (msg.what == 1) {
                        Object obj = msg.obj;
                        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type android.view.View");
                        ((View) obj).getParent().requestDisallowInterceptTouchEvent(true);
                        this.r.b = true;
                    }
                } finally {
                    StackCarrier.restore();
                }
            }
        };
        QmiHandler.setName2(transmitHandler, "HomepageLongPressGestureHandler_<init>_mainHandler");
        this.d = (HandlerC835140Wij) transmitHandler;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        if (motionEvent == null) {
            return true;
        }
        int action = motionEvent.getAction();
        if (action != 0) {
            if (action != 1 && (action == 2 || action != 3)) {
                return true;
            }
            QmiHandler.removeMessages2(this.d, 1);
            this.b = false;
            return true;
        }
        MotionEvent motionEvent2 = this.a;
        if (motionEvent2 != null) {
            motionEvent2.recycle();
        }
        this.a = MotionEvent.obtain(motionEvent);
        HandlerC835140Wij handlerC835140Wij = this.d;
        handlerC835140Wij.sendMessageDelayed(handlerC835140Wij.obtainMessage(1, view), ((Number) this.c.getValue()).longValue());
        return true;
    }
}
