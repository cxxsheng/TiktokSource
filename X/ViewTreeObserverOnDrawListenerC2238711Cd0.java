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

/* renamed from: X.1Cd0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class ViewTreeObserverOnDrawListenerC2238711Cd0 implements ViewTreeObserver.OnDrawListener {
    public static final /* synthetic */ int e = 0;
    public final View a;
    public final Function0<Unit> b;
    public final TransmitHandler c;
    public boolean d;

    @Override // android.view.ViewTreeObserver.OnDrawListener
    public final void onDraw() {
        if (this.d) {
            return;
        }
        this.d = true;
        this.b.invoke();
        this.c.post(new Runnable() { // from class: X.1Cd1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                if (this.a.a.getViewTreeObserver().isAlive()) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnDrawListener(this.a.a.getViewTreeObserver(), this.a);
                }
            }
        });
    }

    public ViewTreeObserverOnDrawListenerC2238711Cd0(View view, Function0<Unit> onDrawCallback) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(onDrawCallback, "onDrawCallback");
        this.a = view;
        this.b = onDrawCallback;
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "NextDrawListener_<init>_handler");
        this.c = transmitHandler;
    }
}
