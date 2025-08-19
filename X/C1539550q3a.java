package X;

import android.content.Context;
import android.os.Looper;
import com.GlobalProxyLancet;
import com.bytedance.android.anniex.ui.AnnieXLynxView;
import com.bytedance.android.anniex.ui.IAnnieXLifeCycle;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.lynx.tasm.LynxError;
import com.lynx.tasm.LynxPerfMetric;
import com.lynx.tasm.LynxViewClient;
import com.lynx.tasm.TemplateBundle;
import com.lynx.tasm.behavior.ImageInterceptor;
import com.lynx.tasm.event.LynxEventDetail;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.ref.WeakReference;
import java.util.Map;
import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;
import javax.xml.transform.Transformer;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0q3a, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1539550q3a extends C1539480q3T {
    public WeakReference<IAnnieXLifeCycle> f;
    public WeakReference<AnnieXLynxView> g;
    public volatile boolean h;
    public final Queue<C1539580q3d> i;

    @Override // X.C1539480q3T, com.lynx.tasm.LynxViewClientGroup, com.lynx.tasm.LynxViewClient
    public final void onDataUpdated() {
        LJIL(new Runnable() { // from class: X.0q3m
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                super/*X.0q3T*/.onDataUpdated();
            }
        });
    }

    @Override // X.C1539480q3T, com.lynx.tasm.LynxViewClientGroup, com.lynx.tasm.LynxViewClient
    public final void onDestroy() {
        LJIL(new Runnable() { // from class: X.0q3n
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                super/*X.0q3T*/.onDestroy();
            }
        });
    }

    @Override // X.C1539480q3T, com.lynx.tasm.LynxViewClientGroup, com.lynx.tasm.LynxViewClient
    public final void onFirstScreen() {
        LJIL(new Runnable() { // from class: X.0q3o
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                super/*X.0q3T*/.onFirstScreen();
            }
        });
    }

    @Override // X.C1539480q3T, com.lynx.tasm.LynxViewClientGroup, com.lynx.tasm.LynxViewClient
    public final void onLoadSuccess() {
        LJIL(new Runnable() { // from class: X.0q3q
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                super/*X.0q3T*/.onLoadSuccess();
            }
        });
    }

    @Override // X.C1539480q3T, com.lynx.tasm.LynxViewClientGroup, com.lynx.tasm.LynxViewClient
    public final void onPageUpdate() {
        LJIL(new Runnable() { // from class: X.0q3t
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                super/*X.0q3T*/.onPageUpdate();
            }
        });
    }

    @Override // X.C1539480q3T, com.lynx.tasm.LynxViewClientGroup, com.lynx.tasm.LynxViewClient
    public final void onRuntimeReady() {
        LJIL(new Runnable() { // from class: X.0q3v
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                super/*X.0q3T*/.onRuntimeReady();
            }
        });
    }

    public final void LJIJJ() {
        synchronized (this) {
            this.h = false;
            while (!((ConcurrentLinkedQueue) this.i).isEmpty()) {
                C1539580q3d c1539580q3d = (C1539580q3d) ((ConcurrentLinkedQueue) this.i).poll();
                if (c1539580q3d != null) {
                    if (Intrinsics.areEqual(c1539580q3d.LIZ.getLooper(), Looper.myLooper())) {
                        c1539580q3d.LIZIZ.run();
                    } else {
                        c1539580q3d.LIZ.post(c1539580q3d.LIZIZ);
                    }
                }
            }
        }
    }

    @Override // X.C1539480q3T, com.lynx.tasm.LynxViewClientGroup, com.lynx.tasm.LynxViewClient
    public final void onFirstLoadPerfReady(final LynxPerfMetric lynxPerfMetric) {
        LJIL(new Runnable() { // from class: X.0q3f
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                super/*X.0q3T*/.onFirstLoadPerfReady(lynxPerfMetric);
            }
        });
    }

    @Override // X.C1539480q3T, com.lynx.tasm.LynxViewClientGroup, com.lynx.tasm.LynxViewClient
    public final void onLoadFailed(final String str) {
        LJIL(new Runnable() { // from class: X.0q3p
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                super/*X.0q3T*/.onLoadFailed(str);
            }
        });
    }

    @Override // X.C1539480q3T, com.lynx.tasm.LynxViewClientGroup, com.lynx.tasm.LynxViewClient
    public void onLynxEvent(final LynxEventDetail lynxEventDetail) {
        LJIL(new Runnable() { // from class: X.0q3g
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                super/*X.0q3T*/.onLynxEvent(lynxEventDetail);
            }
        });
    }

    @Override // X.C1539480q3T, com.lynx.tasm.LynxViewClientGroup, com.lynx.tasm.LynxViewClient
    public final void onPageStart(final String str) {
        LJIL(new Runnable() { // from class: X.0q3s
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                super/*X.0q3T*/.onPageStart(str);
            }
        });
    }

    @Override // X.C1539480q3T, com.lynx.tasm.LynxViewClientGroup, com.lynx.tasm.LynxViewClient
    public final void onReceivedError(final String str) {
        LJIL(new Runnable() { // from class: X.0q3u
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                super/*X.0q3T*/.onReceivedError(str);
            }
        });
    }

    @Override // X.C1539480q3T, com.lynx.tasm.LynxViewClientGroup, com.lynx.tasm.LynxViewClient
    public final void onScrollStart(final LynxViewClient.ScrollInfo scrollInfo) {
        LJIL(new Runnable() { // from class: X.0q3i
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                super/*X.0q3T*/.onScrollStart(scrollInfo);
            }
        });
    }

    @Override // X.C1539480q3T, com.lynx.tasm.LynxViewClientGroup, com.lynx.tasm.LynxViewClient
    public final void onScrollStop(final LynxViewClient.ScrollInfo scrollInfo) {
        LJIL(new Runnable() { // from class: X.0q3j
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                super/*X.0q3T*/.onScrollStop(scrollInfo);
            }
        });
    }

    @Override // X.C1539480q3T, com.lynx.tasm.LynxViewClientGroup, com.lynx.tasm.LynxViewClient
    public final void onTemplateBundleReady(final TemplateBundle bundle) {
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        LJIL(new Runnable() { // from class: X.0q3k
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                super/*X.0q3T*/.onTemplateBundleReady(bundle);
            }
        });
    }

    @Override // X.C1539480q3T, com.lynx.tasm.LynxViewClientGroup, com.lynx.tasm.LynxViewClient
    public final void onTimingSetup(final Map<String, Object> map) {
        LJIL(new Runnable() { // from class: X.0q3c
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                super/*X.0q3T*/.onTimingSetup(map);
            }
        });
    }

    @Override // X.C1539480q3T, com.lynx.tasm.LynxViewClientGroup, com.lynx.tasm.LynxViewClient
    public final void onUpdatePerfReady(final LynxPerfMetric lynxPerfMetric) {
        LJIL(new Runnable() { // from class: X.0q3l
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                super/*X.0q3T*/.onUpdatePerfReady(lynxPerfMetric);
            }
        });
    }

    @Override // X.C1539480q3T, com.lynx.tasm.LynxViewClientGroup, com.lynx.tasm.LynxViewClient, com.lynx.tasm.LynxBackgroundRuntimeClient
    public final void onReceivedError(final LynxError lynxError) {
        LJIL(new Runnable() { // from class: X.0q3h
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                super/*X.0q3T*/.onReceivedError(lynxError);
            }
        });
    }

    public final void LJIL(Runnable runnable) {
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        if (this.h) {
            synchronized (this) {
                if (this.h) {
                    Looper looperMyLooper = Looper.myLooper();
                    if (looperMyLooper == null) {
                        looperMyLooper = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper();
                    }
                    TransmitHandler transmitHandler = new TransmitHandler(looperMyLooper);
                    QmiHandler.setName2(transmitHandler, "AnnieXDefaultLynxEngineClient_postClientEvent_handler");
                    ((ConcurrentLinkedQueue) this.i).add(new C1539580q3d(transmitHandler, runnable));
                    return;
                }
            }
        }
        runnable.run();
    }

    public final void LJIJJLI(final String resFrom, final boolean z) {
        Intrinsics.checkNotNullParameter(resFrom, "resFrom");
        LJIL(new Runnable() { // from class: X.0pkf
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                IAnnieXLifeCycle iAnnieXLifeCycle;
                WeakReference<IAnnieXLifeCycle> weakReference = this.a.f;
                if (weakReference != null && (iAnnieXLifeCycle = weakReference.get()) != null) {
                    iAnnieXLifeCycle.onTemplateReady(resFrom, z);
                }
            }
        });
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1539550q3a(String bid, String sessionId) {
        super(null, sessionId, bid);
        Intrinsics.checkNotNullParameter(bid, "bid");
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        this.i = new ConcurrentLinkedQueue();
    }

    @Override // X.C1539480q3T, com.lynx.tasm.LynxViewClientGroup, com.lynx.tasm.LynxViewClient, com.lynx.tasm.LynxBackgroundRuntimeClient
    public final void onModuleMethodInvoked(final String str, final String str2, final int i) {
        LJIL(new Runnable() { // from class: X.0q3r
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                super/*X.0q3T*/.onModuleMethodInvoked(str, str2, i);
            }
        });
    }

    @Override // X.C1539480q3T, com.lynx.tasm.LynxViewClientGroup, com.lynx.tasm.LynxViewClient
    public final void onTimingUpdate(final Map<String, Object> map, final Map<String, Long> map2, final String str) {
        LJIL(new Runnable() { // from class: X.0q3b
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                super/*X.0q3T*/.onTimingUpdate(map, map2, str);
            }
        });
    }

    @Override // X.C1539480q3T, com.lynx.tasm.LynxViewClientGroup, com.lynx.tasm.LynxViewClient, com.lynx.tasm.behavior.ImageInterceptor
    public final void loadImage(final Context context, final String str, final String str2, final float f, final float f2, final Transformer transformer, final ImageInterceptor.CompletionHandler handler) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(handler, "handler");
        LJIL(new Runnable() { // from class: X.0q3e
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                super/*X.0q3T*/.loadImage(context, str, str2, f, f2, transformer, handler);
            }
        });
    }
}
