package X;

import android.os.Message;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.collection.WeakContainer;
import com.bytedance.common.utility.collection.WeakHandler;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.image.BaseImageManager;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicLong;

/* renamed from: X.1H1u, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2355351H1u implements WeakHandler.IHandler {
    public static final C2355351H1u j = new C2355351H1u();
    public static final AtomicLong k = new AtomicLong();
    public long a;
    public WeakReference<BaseImageManager> e;
    public final WeakHandler g;
    public final WeakContainer<InterfaceC2355371H1w> h;
    public final RunnableC2355361H1v i;
    public final Object b = new Object();
    public int c = 0;
    public int d = 0;
    public final AtomicLong f = new AtomicLong(0);

    @Override // com.bytedance.common.utility.collection.WeakHandler.IHandler
    public final void handleMsg(Message message) {
    }

    /* JADX WARN: Type inference failed for: r0v6, types: [X.1H1v] */
    public C2355351H1u() {
        WeakHandler weakHandler = new WeakHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), this);
        QmiHandler.setName2(weakHandler, "ImageManagerCacheController_<init>_mHandler");
        this.g = weakHandler;
        this.h = new WeakContainer<>();
        this.i = new Runnable() { // from class: X.1H1v
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                BaseImageManager baseImageManager;
                C2355351H1u c2355351H1u = this.a;
                c2355351H1u.f.get();
                C2355351H1u.k.get();
                Iterator<InterfaceC2355371H1w> it = c2355351H1u.h.iterator();
                while (it.hasNext()) {
                    InterfaceC2355371H1w next = it.next();
                    if (next != null) {
                        next.LIZ();
                    }
                }
                synchronized (c2355351H1u.b) {
                    int i = c2355351H1u.c;
                    if (i != c2355351H1u.d) {
                        c2355351H1u.d = i;
                        WeakReference<BaseImageManager> weakReference = c2355351H1u.e;
                        if (weakReference != null && (baseImageManager = weakReference.get()) != null) {
                            ThreadMethodProxy.start(new C2355341H1t(c2355351H1u, baseImageManager));
                        }
                    }
                }
            }
        };
    }

    public final void LIZ(BaseImageManager baseImageManager) {
        boolean z;
        if (baseImageManager == null) {
            return;
        }
        synchronized (this.b) {
            int i = this.c;
            if (i > this.d) {
                z = true;
            } else {
                z = false;
            }
            this.c = i + 1;
            this.e = new WeakReference<>(baseImageManager);
            if (!z) {
                this.d = this.c;
                ThreadMethodProxy.start(new C2355341H1t(this, baseImageManager));
            }
        }
    }
}
