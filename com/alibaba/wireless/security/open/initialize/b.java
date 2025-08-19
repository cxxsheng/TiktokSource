package com.alibaba.wireless.security.open.initialize;

import android.content.Context;
import com.GlobalProxyLancet;
import com.alibaba.wireless.security.framework.ISGPluginManager;
import com.alibaba.wireless.security.framework.d;
import com.alibaba.wireless.security.open.SecException;
import com.alibaba.wireless.security.open.initialize.IInitializeComponent;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* loaded from: classes41.dex */
public class b {
    public boolean a;
    public Set<IInitializeComponent.IInitFinishListener> b;
    public Object c;
    public String d;
    public ISGPluginManager e;

    public b() {
        this.b = new HashSet();
        this.c = new Object();
        this.d = null;
        this.e = null;
        this.a = false;
    }

    public b(String str) {
        this.b = new HashSet();
        this.c = new Object();
        this.e = null;
        this.a = false;
        this.d = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b() {
        synchronized (this.c) {
            Iterator<IInitializeComponent.IInitFinishListener> it = this.b.iterator();
            while (it.hasNext()) {
                it.next().onSuccess();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c() {
        synchronized (this.c) {
            Iterator<IInitializeComponent.IInitFinishListener> it = this.b.iterator();
            while (it.hasNext()) {
                it.next().onError();
            }
        }
    }

    public synchronized int a(Context context, String str, boolean z, boolean z2) {
        if (!this.a) {
            if (context == null) {
                throw new SecException(101);
            }
            long jB = com.alibaba.wireless.security.framework.utils.a.b();
            d dVar = new d();
            dVar.a(context, this.d, str, z, new Object[0]);
            dVar.getPluginInfo(dVar.getMainPluginName());
            com.alibaba.wireless.security.framework.utils.a.a("main", "getInstance", "", jB);
            this.e = dVar;
            this.a = true;
        }
        return !this.a ? 1 : 0;
    }

    public ISGPluginManager a() {
        return this.e;
    }

    public void a(IInitializeComponent.IInitFinishListener iInitFinishListener) {
        if (iInitFinishListener != null) {
            synchronized (this.c) {
                this.b.add(iInitFinishListener);
            }
        }
    }

    public boolean a(Context context) {
        return true;
    }

    public void b(final Context context, final String str, final boolean z, final boolean z2) throws SecException {
        if (context == null) {
            throw new SecException(101);
        }
        ThreadMethodProxy.start(new TransmitThread(new Runnable() { // from class: com.alibaba.wireless.security.open.initialize.b.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                try {
                    b.this.a(context, str, z, z2);
                    b.this.b();
                } catch (SecException e) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    b.this.c();
                }
            }
        }));
    }

    public void b(IInitializeComponent.IInitFinishListener iInitFinishListener) {
        if (iInitFinishListener != null) {
            synchronized (this.c) {
                this.b.remove(iInitFinishListener);
            }
        }
    }
}
