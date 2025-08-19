package X;

import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0HJV, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0HJV implements ByteXGenericLifecycleObserver {
    public final FragmentActivity a;
    public final Function1<Boolean, Unit> b;
    public boolean c;
    public final C0H0Y d;

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_DESTROY) {
            onDestroy();
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public final void onDestroy() {
        GlobalProxyLancet.com_bytedance_sysoptimizer_ReceiverRegisterLancet_unregisterReceiver(this.a, this.d);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C0HJV(FragmentActivity activity, Function1<? super Boolean, Unit> headPhoneStateListener) throws Exception {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(headPhoneStateListener, "headPhoneStateListener");
        this.a = activity;
        this.b = headPhoneStateListener;
        C0H0Y c0h0y = new C0H0Y(this);
        this.d = c0h0y;
        GlobalProxyLancet.com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver(activity, c0h0y, c0h0y.LIZ);
        activity.getLifecycle().addObserver(this);
    }
}
