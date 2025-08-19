package com.alibaba.a.a;

import com.alibaba.a.b.d.s;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* loaded from: classes41.dex */
public class j implements Runnable {
    public static boolean a = false;
    public static long b = 300000;
    public static j c;
    public CallbackRunnable _d_p;

    public static void a() {
        if (a) {
            return;
        }
        com.alibaba.a.b.d.i.a("CleanTask", "init TimeoutEventManager");
        c = new j();
        s.a().a(5, c, b);
        a = true;
    }

    public static void b() {
        s.a().a(5);
        a = false;
        c = null;
    }

    @Override // java.lang.Runnable
    public void run() {
        com.alibaba.a.b.d.i.a("CleanTask", "clean TimeoutEvent");
        com.alibaba.a.a.a.e.a().b();
        s.a().a(5, c, b);
    }
}
