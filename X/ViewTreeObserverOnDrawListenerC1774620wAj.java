package X;

import android.view.View;
import android.view.ViewTreeObserver;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0wAj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class ViewTreeObserverOnDrawListenerC1774620wAj implements ViewTreeObserver.OnDrawListener {
    public static final /* synthetic */ int e = 0;
    public final View a;
    public final Function0<Unit> b;
    public boolean c;
    public final TransmitHandler d;

    @Override // android.view.ViewTreeObserver.OnDrawListener
    public final void onDraw() {
        if (this.c) {
            return;
        }
        this.c = true;
        this.b.invoke();
        this.d.post(new Runnable() { // from class: X.0wAk
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                if (this.a.a.getViewTreeObserver().isAlive()) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnDrawListener(this.a.a.getViewTreeObserver(), this.a);
                }
            }
        });
    }

    public ViewTreeObserverOnDrawListenerC1774620wAj(View view, Function0<Unit> onUIFirstFrameListener) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(onUIFirstFrameListener, "onUIFirstFrameListener");
        this.a = view;
        this.b = onUIFirstFrameListener;
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "UIFirstFrameListener_<init>_handler");
        this.d = transmitHandler;
    }
}
