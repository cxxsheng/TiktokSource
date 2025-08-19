package X;

import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.back_ground_play.settings.BgPlayLeakOptConfig;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0HJW, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0HJW implements ByteXGenericLifecycleObserver {
    public final FragmentActivity a;
    public final Function1<Boolean, Unit> b;
    public boolean c;
    public boolean d;
    public final C0H0X e;

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_DESTROY) {
            onDestroy();
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public final void onDestroy() {
        LIZ();
    }

    public final void LIZ() {
        if (this.d) {
            return;
        }
        GlobalProxyLancet.com_bytedance_sysoptimizer_ReceiverRegisterLancet_unregisterReceiver(this.a, this.e);
        Lazy lazy = BgPlayLeakOptConfig.LIZ;
        if (((Boolean) BgPlayLeakOptConfig.LIZ.getValue()).booleanValue()) {
            this.a.getLifecycle().removeObserver(this);
        }
        this.d = true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C0HJW(FragmentActivity activity, Function1<? super Boolean, Unit> headPhoneStateListener) throws Exception {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(headPhoneStateListener, "headPhoneStateListener");
        this.a = activity;
        this.b = headPhoneStateListener;
        C0H0X c0h0x = new C0H0X(this);
        this.e = c0h0x;
        GlobalProxyLancet.com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver(activity, c0h0x, c0h0x.LIZ);
        this.d = false;
        activity.getLifecycle().addObserver(this);
    }
}
