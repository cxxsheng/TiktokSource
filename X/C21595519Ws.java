package X;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.common.util.concurrent.ListenableFuture;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.national_task_impl.retrofit.LightMissionNetApi;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.19Ws, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21595519Ws implements C19X2, ByteXGenericLifecycleObserver {
    public Float a;
    public Float b;
    public final TransmitHandler c;
    public boolean d;
    public final long e;
    public boolean f;
    public C19X3 g;
    public final RunnableC21595319Wq h;

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
    }

    public final void LIZ() {
        QmiHandler.removeCallbacks2(this.c, this.h);
        this.c.postDelayed(this.h, this.e);
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [X.19Wq] */
    public C21595519Ws(int i) {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "MissionCheckIdlePresenter_<init>_handler");
        this.c = transmitHandler;
        this.e = i * 1000;
        this.h = new Runnable() { // from class: X.19Wq
            public CallbackRunnable _d_p;

            /* JADX WARN: Type inference failed for: r4v0, types: [X.19Ww] */
            /* JADX WARN: Type inference failed for: r5v0, types: [X.19Wz] */
            @Override // java.lang.Runnable
            public final void run() throws NumberFormatException {
                final String str;
                final int i2;
                String str2;
                String str3;
                if (C21595419Wr.LJFF.get() == 0) {
                    this.a.LIZ();
                    return;
                }
                LightMissionNetApi.LightMissionApi lightMissionApi = LightMissionNetApi.LIZ;
                C21596019Wx c21596019Wx = C21595419Wr.LIZ;
                if (c21596019Wx != null) {
                    str = c21596019Wx.LIZ;
                } else {
                    str = null;
                }
                final String str4 = "";
                if (str == null) {
                    str = "";
                }
                C1801670wsM c1801670wsMLIZJ = C21595419Wr.LIZJ();
                if (c1801670wsMLIZJ != null && (str3 = c1801670wsMLIZJ.LIZIZ) != null) {
                    str4 = str3;
                }
                C1801670wsM c1801670wsMLIZJ2 = C21595419Wr.LIZJ();
                if (c1801670wsMLIZJ2 != null && (str2 = c1801670wsMLIZJ2.LIZ) != null) {
                    i2 = Integer.parseInt(str2);
                } else {
                    i2 = 0;
                }
                final C21595519Ws c21595519Ws = this.a;
                final ?? r4 = new Runnable() { // from class: X.19Ww
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        C21595519Ws c21595519Ws2 = c21595519Ws;
                        C19X3 c19x3 = c21595519Ws2.g;
                        if (c19x3 != null) {
                            Intrinsics.checkNotNull(c19x3);
                            if (c19x3.LIZ() > 0) {
                                c21595519Ws.d = true;
                                C21594919Wm.LIZ();
                                return;
                            } else {
                                c21595519Ws.LIZ();
                                return;
                            }
                        }
                        c21595519Ws2.d = true;
                        C21594919Wm.LIZ();
                    }
                };
                final ?? r5 = new Runnable() { // from class: X.19Wz
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        c21595519Ws.LIZ();
                    }
                };
                Task.callInBackground(new Callable() { // from class: X.19EA
                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        ListenableFuture<C19EB> listenableFutureCheckIdle;
                        C19EB c19eb;
                        try {
                            LightMissionNetApi.LightMissionApi lightMissionApi2 = LightMissionNetApi.LIZ;
                            if (lightMissionApi2 != null && (listenableFutureCheckIdle = lightMissionApi2.checkIdle(str, str4, i2)) != null && (c19eb = listenableFutureCheckIdle.get()) != null) {
                                Runnable runnable = r4;
                                Runnable runnable2 = r5;
                                Integer numLIZIZ = c19eb.LIZIZ();
                                if (numLIZIZ != null && numLIZIZ.intValue() == 0 && Intrinsics.areEqual(c19eb.LIZ(), Boolean.TRUE)) {
                                    if (runnable != null) {
                                        runnable.run();
                                        return c19eb;
                                    }
                                    return c19eb;
                                }
                                if (runnable2 != null) {
                                    runnable2.run();
                                    return c19eb;
                                }
                                return c19eb;
                            }
                            return null;
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.nat7.retrofit.LightMissionNetApi$checkIdle$1", "cal", "java/lang/Throwable", ProfileManager.VERSION);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                            return Unit.INSTANCE;
                        }
                    }
                });
            }
        };
    }

    @Override // X.C19X2
    public void onDispatchTouchEvent(C19X1 ev) {
        float fFloatValue;
        C19X3 c19x3;
        Intrinsics.checkNotNullParameter(ev, "ev");
        int i = ev.LIZ;
        if (i != 0) {
            if (i == 1) {
                float f = ev.LIZIZ;
                float f2 = ev.LIZJ;
                float fFloatValue2 = 0.0f;
                if (this.f) {
                    Float f3 = this.b;
                    if (f3 != null) {
                        fFloatValue2 = f3.floatValue();
                    }
                    if (Math.abs(f2 - fFloatValue2) <= 50.0f) {
                        return;
                    }
                } else {
                    Float f4 = this.b;
                    if (f4 != null) {
                        fFloatValue = f4.floatValue();
                    } else {
                        fFloatValue = 0.0f;
                    }
                    if (Math.abs(f2 - fFloatValue) <= 50.0f) {
                        Float f5 = this.a;
                        if (f5 != null) {
                            fFloatValue2 = f5.floatValue();
                        }
                        if (Math.abs(f - fFloatValue2) <= 50.0f) {
                            return;
                        }
                    }
                }
                if (this.d && ((c19x3 = this.g) == null || !c19x3.isPaused())) {
                    this.d = false;
                    C21594919Wm.LIZJ();
                }
                LIZ();
                return;
            }
            return;
        }
        this.a = Float.valueOf(ev.LIZIZ);
        this.b = Float.valueOf(ev.LIZJ);
    }
}
