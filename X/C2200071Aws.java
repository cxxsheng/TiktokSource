package X;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.View;
import android.view.ViewTreeObserver;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.lancet.JatoBoostLancet;
import com.ss.android.ugc.aweme.simradar.lancet.AudioManagerLancet;
import com.ss.android.ugc.aweme.simradar.lancet.LocationManagerLancet;
import com.ss.android.ugc.aweme.video.experiment.PlayerJatoHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import com.ss.android.ugc.tools.CukaieManifest;
import com.ss.android.vesdk.VEEditor;
import com.ss.android.vesdk.VEException;

/* renamed from: X.1Aws, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2200071Aws implements ByteXGenericLifecycleObserver {
    public final Context a;
    public C2200061Awr b;
    public final C0S1H c;
    public boolean d;
    public boolean e;
    public boolean f;
    public boolean g;
    public boolean h;
    public boolean i;
    public InterfaceC2200091Awu k;
    public boolean j = true;
    public VEEditor.VEState l = VEEditor.VEState.STARTED;

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_DESTROY) {
            onDestroy();
        } else if (event == Lifecycle.Event.ON_PAUSE) {
            onPause();
        } else if (event == Lifecycle.Event.ON_RESUME) {
            onResume();
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_PAUSE)
    public void onPause() {
        this.l = this.c.getState();
        if (!this.e && !this.f) {
            LIZIZ();
        }
        this.j = false;
    }

    public final void LIZ() {
        InterfaceC2200091Awu interfaceC2200091Awu = this.k;
        if (interfaceC2200091Awu != null && interfaceC2200091Awu.LJLZ()) {
            return;
        }
        VEEditor.VEState vEState = VEEditor.VEState.STARTED;
        this.l = vEState;
        if (!this.d) {
            try {
                if (this.c.getState() != vEState) {
                    this.c.play();
                }
                Object obj = this.a;
                if (obj instanceof InterfaceC2200101Awv) {
                    ((InterfaceC2200101Awv) obj).LJLJLJ();
                }
            } catch (Exception e) {
                CukaieManifest.LJFF().e(e.toString());
            }
        }
    }

    public final void LIZIZ() {
        InterfaceC2200091Awu interfaceC2200091Awu = this.k;
        if ((interfaceC2200091Awu == null || !interfaceC2200091Awu.LJIILLIIL()) && !this.d) {
            try {
                if (this.c.getState() != VEEditor.VEState.PAUSED) {
                    this.c.pause();
                }
                Object obj = this.a;
                if (obj instanceof InterfaceC2200101Awv) {
                    ((InterfaceC2200101Awv) obj).w1();
                }
            } catch (VEException e) {
                if (e.getRetCd() != -105) {
                    throw e;
                }
            }
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
    public void onResume() {
        VEEditor.VEState vEState;
        if (this.i && !this.e && !this.f && !this.g && (((vEState = this.l) != VEEditor.VEState.PAUSED && vEState != VEEditor.VEState.COMPLETED && vEState != VEEditor.VEState.SEEKING) || this.h)) {
            LIZ();
        }
        this.j = true;
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public void onDestroy() {
        if (this.b != null) {
            try {
                InterfaceC699930RQu interfaceC699930RQuLJFF = CukaieManifest.LJFF();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Unregister Receiver ");
                sb.append(this.a);
                sb.append(" ");
                sb.append(this.b);
                interfaceC699930RQuLJFF.i(StringBuilderCache.release(sb));
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_unregisterReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_unregisterReceiver(this.a, this.b);
                this.b = null;
            } catch (Exception e) {
                CukaieManifest.LJFF().e(e.toString());
            }
        } else {
            CukaieManifest.LJFF().e("Receiver not registered");
        }
        this.j = false;
    }

    public final void LIZJ(boolean z, boolean z2) {
        boolean z3 = this.d;
        if (z3 != z) {
            if (z3) {
                if (!z2) {
                    this.c.play();
                }
                Object obj = this.a;
                if (obj instanceof C0SBC) {
                    ((C0SBC) obj).J();
                }
            } else {
                this.c.pause();
            }
            this.d = z;
        }
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [X.1Awr] */
    public C2200071Aws(Context context, SurfaceView surfaceView, final LifecycleOwner lifecycleOwner, C0S1H c0s1h, boolean z) {
        this.h = z;
        this.a = context;
        this.c = c0s1h;
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.intent.action.SCREEN_OFF");
        this.b = new BroadcastReceiver() { // from class: X.1Awr
            public AsyncContext _async_context;

            @Override // android.content.BroadcastReceiver
            public final void onReceive(Context context2, Intent intent) {
                boolean zReplay = CallbackContextCarrier.replay(this._async_context);
                try {
                    LIZ(intent);
                } finally {
                    CallbackContextCarrier.restore(zReplay);
                }
            }

            public final void LIZ(Intent intent) {
                AudioManagerLancet.dealWithVolumeChangedActionReceive(intent);
                LocationManagerLancet.dealWithLocationEnableChanged(intent);
                if (!AppMonitor.INSTANCE.isAppBackground() && intent != null && !JatoBoostLancet.ignoreActionList.contains(intent.getAction()) && JatoBoostLancet.isEnable("onBroadcastReceiverReceive")) {
                    PlayerJatoHelper.onReceiverReceive();
                }
                if (intent.getAction().equals("android.intent.action.SCREEN_OFF")) {
                    C2200071Aws c2200071Aws = this.LIZ;
                    if (!c2200071Aws.e && !c2200071Aws.f) {
                        c2200071Aws.l = c2200071Aws.c.getState();
                        this.LIZ.LIZIZ();
                    }
                }
            }
        };
        int i = Build.VERSION.SDK_INT;
        Object parent = surfaceView.getParent();
        if (parent != null) {
            ((View) parent).getViewTreeObserver().addOnWindowFocusChangeListener(new ViewTreeObserver.OnWindowFocusChangeListener() { // from class: X.1Awt
                @Override // android.view.ViewTreeObserver.OnWindowFocusChangeListener
                public final void onWindowFocusChanged(boolean z2) {
                    if (z2 && lifecycleOwner.getLifecycle().getCurrentState().isAtLeast(Lifecycle.State.RESUMED)) {
                        C2200071Aws c2200071Aws = this.b;
                        if (!c2200071Aws.e) {
                            VEEditor.VEState vEState = c2200071Aws.l;
                            if ((vEState != VEEditor.VEState.PAUSED && vEState != VEEditor.VEState.COMPLETED && vEState != VEEditor.VEState.SEEKING) || c2200071Aws.h) {
                                InterfaceC2200091Awu interfaceC2200091Awu = c2200071Aws.k;
                                if (interfaceC2200091Awu != null && interfaceC2200091Awu.LJJZZI()) {
                                    return;
                                }
                                this.b.LIZ();
                            }
                        }
                    }
                }
            });
        }
        if (i >= 34) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_registerReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver(context, this.b, intentFilter, 4);
        } else {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ReceiverTarget34Lancet_registerReceiver_com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_registerReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver(context, this.b, intentFilter);
        }
        InterfaceC699930RQu interfaceC699930RQuLJFF = CukaieManifest.LJFF();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Register Receiver ");
        sb.append(context);
        sb.append(" ");
        sb.append(this.b);
        interfaceC699930RQuLJFF.i(StringBuilderCache.release(sb));
        SurfaceHolder holder = surfaceView.getHolder();
        SurfaceHolder.Callback2 callback2 = new SurfaceHolder.Callback2() { // from class: X.0XM3
            public AsyncContext _async_context;

            @Override // android.view.SurfaceHolder.Callback
            public final void surfaceChanged(SurfaceHolder surfaceHolder, int i2, int i3, int i4) {
            }

            @Override // android.view.SurfaceHolder.Callback
            public final void surfaceCreated(SurfaceHolder surfaceHolder) {
                CallbackContextCarrier.restore(CallbackContextCarrier.replay(this._async_context));
            }

            @Override // android.view.SurfaceHolder.Callback
            public final void surfaceDestroyed(SurfaceHolder surfaceHolder) {
            }

            @Override // android.view.SurfaceHolder.Callback2
            public final void surfaceRedrawNeeded(SurfaceHolder surfaceHolder) {
            }
        };
        CallbackContextCarrier.captureAndSet(callback2);
        holder.addCallback(callback2);
        lifecycleOwner.getLifecycle().addObserver(this);
    }
}
