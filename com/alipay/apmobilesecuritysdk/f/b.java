package com.alipay.apmobilesecuritysdk.f;

import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.util.LinkedList;

/* loaded from: classes3.dex */
public final class b {
    public static b a = new b();
    public Thread b = null;
    public LinkedList<Runnable> c = new LinkedList<>();

    public static b a() {
        return a;
    }

    public static /* synthetic */ Thread b(b bVar) {
        bVar.b = null;
        return null;
    }

    public final synchronized void a(Runnable runnable) {
        this.c.add(runnable);
        if (this.b == null) {
            TransmitThread transmitThread = new TransmitThread(new c(this));
            this.b = transmitThread;
            ThreadMethodProxy.start(transmitThread);
        }
    }
}
