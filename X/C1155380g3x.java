package X;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.lancet.JatoBoostLancet;
import com.ss.android.ugc.aweme.nonetopt.FeedNetworkStateManager;
import com.ss.android.ugc.aweme.simradar.lancet.AudioManagerLancet;
import com.ss.android.ugc.aweme.simradar.lancet.LocationManagerLancet;
import com.ss.android.ugc.aweme.video.experiment.PlayerJatoHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import java.lang.ref.WeakReference;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0g3x, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1155380g3x implements ByteXGenericLifecycleObserver {
    public final WeakReference<Context> a;
    public final IntentFilter b;
    public Runnable c;
    public Runnable d;
    public final C810850Vke e;

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_CREATE) {
            onHostCreate();
        } else if (event == Lifecycle.Event.ON_DESTROY) {
            onHostDestroy();
        } else if (event == Lifecycle.Event.ON_START) {
            onHostStart();
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_CREATE)
    public final void onHostCreate() {
        Context context;
        if (C1155400g3z.LIZ() && (context = this.a.get()) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ReceiverTarget34Lancet_registerReceiver_com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_registerReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver(context, this.e, this.b);
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_START)
    public final void onHostStart() {
        if (!C1155400g3z.LIZ()) {
            return;
        }
        C1234050i6q.LIZ.getClass();
        LIZ();
        FeedNetworkStateManager.LIZ.getClass();
        FeedNetworkStateManager.LJI();
    }

    public final void LIZ() {
        Runnable runnable;
        Runnable runnable2;
        C1234050i6q.LIZ.getClass();
        if (C1234050i6q.LJ()) {
            if (C1234050i6q.LJFF() && (runnable2 = this.c) != null) {
                runnable2.run();
                return;
            }
            return;
        }
        if (!C1234050i6q.LIZLLL() || !C1234050i6q.LIZJ() || (runnable = this.d) == null) {
            return;
        }
        runnable.run();
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public final void onHostDestroy() {
        if (!C1155400g3z.LIZ()) {
            return;
        }
        try {
            Context context = this.a.get();
            if (context != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_unregisterReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_unregisterReceiver(context, this.e);
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.non2.non3", "unr1netbro1rec4", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [X.0Vke] */
    public C1155380g3x(Context context, Runnable runnable, Runnable runnable2) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = new WeakReference<>(context);
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.net.conn.CONNECTIVITY_CHANGE");
        this.b = intentFilter;
        this.c = runnable;
        this.d = runnable2;
        new AtomicLong(1000L);
        this.e = new BroadcastReceiver() { // from class: X.0Vke
            public AsyncContext _async_context;

            @Override // android.content.BroadcastReceiver
            public final void onReceive(Context context2, Intent intent) {
                boolean zReplay = CallbackContextCarrier.replay(this._async_context);
                try {
                    LIZ(context2, intent);
                } finally {
                    CallbackContextCarrier.restore(zReplay);
                }
            }

            public final void LIZ(Context context2, Intent intent) {
                AudioManagerLancet.dealWithVolumeChangedActionReceive(intent);
                LocationManagerLancet.dealWithLocationEnableChanged(intent);
                if (!AppMonitor.INSTANCE.isAppBackground() && intent != null && !JatoBoostLancet.ignoreActionList.contains(intent.getAction()) && JatoBoostLancet.isEnable("onBroadcastReceiverReceive")) {
                    PlayerJatoHelper.onReceiverReceive();
                }
                Intrinsics.checkNotNullParameter(context2, "context");
                Intrinsics.checkNotNullParameter(intent, "intent");
                final C1155380g3x c1155380g3x = this.LIZ;
                ThreadUtils.LIZJ(1000L, new Runnable() { // from class: X.0g3y
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        FeedNetworkStateManager.LIZ.getClass();
                        if (FeedNetworkStateManager.LJ()) {
                            C1234050i6q.LIZ.getClass();
                        }
                        if (C1155400g3z.LIZ()) {
                            if (FeedNetworkStateManager.LJ()) {
                                C1234050i6q.LIZ.getClass();
                            } else if (FeedNetworkStateManager.LIZ()) {
                                C1234050i6q c1234050i6q = C1234050i6q.LIZ;
                                FeedNetworkStateManager.LJ();
                                c1234050i6q.getClass();
                            }
                            FeedNetworkStateManager.LJI();
                        }
                        if (FeedNetworkStateManager.LJ()) {
                            c1155380g3x.LIZ();
                        }
                    }
                });
            }
        };
    }
}
