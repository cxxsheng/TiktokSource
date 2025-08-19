package X;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.IntentFilter;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.target.adapt.TargetSdkAdaptKt;
import com.ss.android.ugc.tools.CukaieManifest;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS841S0100000_10;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0HJY, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0HJY implements ByteXGenericLifecycleObserver {
    public final Context a;
    public final LifecycleOwner b;
    public final InterfaceC438330H0q c;
    public final Lazy d;
    public boolean e;

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_RESUME) {
            onResume();
        } else if (event == Lifecycle.Event.ON_PAUSE) {
            onPause();
        } else if (event == Lifecycle.Event.ON_DESTROY) {
            onDestroy();
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_PAUSE)
    public final void onPause() {
        this.e = false;
        this.c.LIZIZ();
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
    public final void onResume() {
        this.e = true;
        this.c.LIZ();
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public final void onDestroy() {
        try {
            CukaieManifest.LJFF().i("Unregister Receiver " + this.a + ' ' + ((BroadcastReceiver) this.d.getValue()));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_unregisterReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_unregisterReceiver(this.a, (BroadcastReceiver) this.d.getValue());
            this.b.getLifecycle().removeObserver(this);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.inf.co.inf124", "odes", "java/lang/Exception", ProfileManager.VERSION);
            CukaieManifest.LJFF().e(e.toString());
        }
        this.e = false;
    }

    public C0HJY(Context context, LifecycleOwner lifecycleOwner, C767160TwN arbiter) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(arbiter, "arbiter");
        this.a = context;
        this.b = lifecycleOwner;
        this.c = arbiter;
        Lazy lazy = LazyKt__LazyJVMKt.lazy(new ALambdaS841S0100000_10(this, 129));
        this.d = lazy;
        if (TargetSdkAdaptKt.needAdaptToTarget34()) {
            BroadcastReceiver broadcastReceiver = (BroadcastReceiver) lazy.getValue();
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.intent.action.SCREEN_OFF");
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_registerReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver(context, broadcastReceiver, intentFilter, 2);
        } else {
            BroadcastReceiver broadcastReceiver2 = (BroadcastReceiver) lazy.getValue();
            IntentFilter intentFilter2 = new IntentFilter();
            intentFilter2.addAction("android.intent.action.SCREEN_OFF");
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ReceiverTarget34Lancet_registerReceiver_com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_registerReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver(context, broadcastReceiver2, intentFilter2);
        }
        lifecycleOwner.getLifecycle().addObserver(this);
    }
}
