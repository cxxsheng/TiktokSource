package X;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.OnLifecycleEvent;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.im.business.readedpage.DataCenter;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uWA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public abstract class AbstractHandlerC1711030uWA extends TransmitHandler implements InterfaceC282500AvV {
    public final DataCenter r;

    @Override // X.InterfaceC282500AvV
    @OnLifecycleEvent(Lifecycle.Event.ON_CREATE)
    public void onCreate() {
        C1711020uW9.onCreate(this);
    }

    @Override // X.InterfaceC282500AvV
    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public void onDestroy() {
        C1711020uW9.onDestroy(this);
    }

    @Override // X.InterfaceC282500AvV
    @OnLifecycleEvent(Lifecycle.Event.ON_PAUSE)
    public void onPause() {
        C1711020uW9.onPause(this);
    }

    @Override // X.InterfaceC282500AvV
    @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
    public void onResume() {
        C1711020uW9.onResume(this);
    }

    @Override // X.InterfaceC282500AvV
    @OnLifecycleEvent(Lifecycle.Event.ON_START)
    public void onStart() {
        C1711020uW9.onStart(this);
    }

    @Override // X.InterfaceC282500AvV
    @OnLifecycleEvent(Lifecycle.Event.ON_STOP)
    public void onStop() {
        C1711020uW9.onStop(this);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractHandlerC1711030uWA(DataCenter dataCenter) {
        super(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        this.r = dataCenter;
    }
}
