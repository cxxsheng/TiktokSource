package X;

import android.os.Handler;
import android.os.Message;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.lang.ref.WeakReference;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.12h3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19864212h3 implements ByteXGenericLifecycleObserver {
    public final long a;
    public final Function0<Unit> b;
    public final WeakReference<InterfaceC2243381CkX> c;
    public final TransmitHandler d;

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
    }

    public C19864212h3(InterfaceC2243381CkX popView, long j, Function0<Unit> timeOutListener) {
        Intrinsics.checkNotNullParameter(popView, "popView");
        Intrinsics.checkNotNullParameter(timeOutListener, "timeOutListener");
        this.a = j;
        this.b = timeOutListener;
        this.c = new WeakReference<>(popView);
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), new Handler.Callback() { // from class: X.12h2
            @Override // android.os.Handler.Callback
            public final boolean handleMessage(Message it) {
                InterfaceC2243381CkX interfaceC2243381CkX;
                try {
                    StackCarrier.replay(it);
                    Intrinsics.checkNotNullParameter(it, "it");
                    if (it.what == 0 && (interfaceC2243381CkX = this.a.c.get()) != null) {
                        this.a.b.invoke();
                        interfaceC2243381CkX.dismissPopView();
                    }
                    StackCarrier.restore();
                    return true;
                } catch (Throwable th) {
                    StackCarrier.restore();
                    throw th;
                }
            }
        });
        QmiHandler.setName2(transmitHandler, "DialogShowTimeOutHandler_<init>_handler");
        this.d = transmitHandler;
    }
}
