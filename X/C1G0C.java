package X;

import android.os.Looper;
import android.webkit.WebView;
import com.GlobalProxyLancet;
import com.bytedance.android.anniex.base.container.IContainer;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Iterator;
import java.util.concurrent.ConcurrentLinkedQueue;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1G0C, reason: invalid class name */
/* loaded from: classes47.dex */
public final class C1G0C implements InterfaceC1526260pi9 {
    public final String LIZ;
    public AbstractC1535220pwb LIZIZ;
    public IContainer LIZJ;
    public volatile boolean LIZLLL;
    public final ConcurrentLinkedQueue<Runnable> LJ;
    public final TransmitHandler LJFF;

    public final void LIZIZ(Runnable runnable) {
        synchronized (this) {
            if (this.LIZLLL) {
                runnable.run();
            } else {
                this.LJ.add(runnable);
            }
        }
    }

    public C1G0C(String schema) {
        Intrinsics.checkNotNullParameter(schema, "schema");
        this.LIZ = schema;
        this.LJ = new ConcurrentLinkedQueue<>();
        Looper looperMyLooper = Looper.myLooper();
        TransmitHandler transmitHandler = new TransmitHandler(looperMyLooper == null ? GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper() : looperMyLooper);
        QmiHandler.setName2(transmitHandler, "AnnieXStickWebLifeCycleWrapper_<init>_handler");
        this.LJFF = transmitHandler;
    }

    @Override // com.bytedance.android.anniex.web.api.IAnnieXWebLifecycle
    public final void onLoadStart(final String str, WebView webView) {
        LIZIZ(new Runnable() { // from class: X.1G0E
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C1G0C c1g0c = this.a;
                IContainer iContainer = c1g0c.LIZJ;
                if (iContainer != null) {
                    String str2 = str;
                    AbstractC1535220pwb abstractC1535220pwb = c1g0c.LIZIZ;
                    if (abstractC1535220pwb != null) {
                        if (str2 == null) {
                            str2 = c1g0c.LIZ;
                        }
                        abstractC1535220pwb.LJII(str2, iContainer);
                    }
                }
            }
        });
    }

    @Override // com.bytedance.android.anniex.web.api.IAnnieXWebLifecycle
    public final void onLoadUriSuccess(final String str, WebView webView) {
        LIZIZ(new Runnable() { // from class: X.1G0F
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C1G0C c1g0c = this.a;
                IContainer iContainer = c1g0c.LIZJ;
                if (iContainer != null) {
                    String str2 = str;
                    AbstractC1535220pwb abstractC1535220pwb = c1g0c.LIZIZ;
                    if (abstractC1535220pwb != null) {
                        if (str2 == null) {
                            str2 = c1g0c.LIZ;
                        }
                        abstractC1535220pwb.LJIIIIZZ(str2, iContainer);
                    }
                }
            }
        });
    }

    @Override // com.bytedance.android.anniex.web.api.IAnnieXWebLifecycle
    public final void onRuntimeReady(final String str, WebView webView) {
        LIZIZ(new Runnable() { // from class: X.1G0G
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C1G0C c1g0c = this.a;
                IContainer iContainer = c1g0c.LIZJ;
                if (iContainer != null) {
                    String str2 = str;
                    AbstractC1535220pwb abstractC1535220pwb = c1g0c.LIZIZ;
                    if (abstractC1535220pwb != null) {
                        if (str2 == null) {
                            str2 = c1g0c.LIZ;
                        }
                        abstractC1535220pwb.LJIIJ(str2, iContainer);
                    }
                }
            }
        });
    }

    @Override // X.InterfaceC1526260pi9
    public final void LIZ(IContainer iContainer, C1535150pwU lifecycle) {
        Intrinsics.checkNotNullParameter(iContainer, "iContainer");
        Intrinsics.checkNotNullParameter(lifecycle, "lifecycle");
        this.LIZIZ = lifecycle;
        this.LIZJ = iContainer;
        synchronized (this) {
            this.LIZLLL = true;
            Iterator<Runnable> it = this.LJ.iterator();
            while (it.hasNext()) {
                Runnable next = it.next();
                if (Intrinsics.areEqual(this.LJFF.getLooper(), Looper.myLooper())) {
                    next.run();
                } else {
                    this.LJFF.post(next);
                }
            }
            this.LJ.clear();
        }
    }

    @Override // com.bytedance.android.anniex.web.api.IAnnieXWebLifecycle
    public final void onLoadFail(final String str, WebView webView, final Throwable e) {
        Intrinsics.checkNotNullParameter(e, "e");
        LIZIZ(new Runnable() { // from class: X.1G0D
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C1G0C c1g0c = this.a;
                IContainer iContainer = c1g0c.LIZJ;
                if (iContainer != null) {
                    String str2 = str;
                    Throwable th = e;
                    AbstractC1535220pwb abstractC1535220pwb = c1g0c.LIZIZ;
                    if (abstractC1535220pwb != null) {
                        if (str2 == null) {
                            str2 = c1g0c.LIZ;
                        }
                        abstractC1535220pwb.LJI(str2, iContainer, th);
                    }
                }
            }
        });
    }

    @Override // com.bytedance.android.anniex.web.api.IAnnieXWebLifecycle
    public final void onViewDestroy(final String str, WebView webView, Throwable th) {
        LIZIZ(new Runnable() { // from class: X.1G0H
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C1G0C c1g0c = this.a;
                AbstractC1535220pwb abstractC1535220pwb = c1g0c.LIZIZ;
                if (abstractC1535220pwb != null) {
                    String str2 = str;
                    if (str2 == null) {
                        str2 = c1g0c.LIZ;
                    }
                    abstractC1535220pwb.LJIIIZ(str2);
                }
            }
        });
    }
}
