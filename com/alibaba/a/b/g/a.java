package com.alibaba.a.b.g;

import com.alibaba.a.b.d.i;
import com.alibaba.a.b.d.s;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Random;

/* loaded from: classes41.dex */
public class a {
    public static a a = new a();
    public long b = com.alibaba.a.b.a.a.d();
    public boolean c = false;
    public int d;

    public static a a() {
        return a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public long e() {
        i.a("UploadEngine", "UTDC.bBackground:", Boolean.valueOf(com.alibaba.a.b.a.a), "AppInfoUtil.isForeground(UTDC.getContext()) ", Boolean.valueOf(com.alibaba.a.b.d.b.a(com.alibaba.a.b.a.c())));
        boolean z = !com.alibaba.a.b.d.b.a(com.alibaba.a.b.a.c());
        com.alibaba.a.b.a.a = z;
        com.alibaba.a.b.a.a.d();
        this.b = (z ? com.alibaba.a.b.a.a.e() : com.alibaba.a.b.a.a.d()) + this.d;
        if (com.alibaba.a.b.a.a.b()) {
            this.b = PageSessionHandleDelay.DEFAULT;
        }
        return this.b;
    }

    public synchronized void b() {
        this.c = true;
        if (s.a().b(2)) {
            s.a().a(2);
        }
        e();
        Random random = new Random();
        if (!b.c()) {
            s.a().a(2, new b() { // from class: com.alibaba.a.b.g.a.1
                public CallbackRunnable _d_p;

                @Override // com.alibaba.a.b.g.b
                public void a() {
                    if (a.this.c) {
                        com.alibaba.a.b.b.a.k();
                        a.this.e();
                        i.a("UploadTask", "mPeriod:", Long.valueOf(a.this.b));
                        if (s.a().b(2)) {
                            s.a().a(2);
                        }
                        if (b.c()) {
                            return;
                        }
                        s.a().a(2, this, a.this.b);
                    }
                }

                @Override // com.alibaba.a.b.g.b
                public void b() {
                    a.this.c();
                }
            }, random.nextInt((int) this.b));
        }
    }

    public void c() {
        this.d = this.d == 0 ? 7000 : 0;
    }

    public synchronized void d() {
        this.c = false;
        s.a().a(2);
    }
}
