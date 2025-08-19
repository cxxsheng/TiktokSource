package com.bytedance.android.gamecp.download.utils;

import X.C11L7;
import X.C11ZL;
import X.C19550011Tz;
import X.InterfaceC19583511cs;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.ref.SoftReference;

/* loaded from: classes35.dex */
public final class Chain<P, R> implements Runnable {
    public CallbackRunnable _d_p;
    public P a = null;
    public R b;
    public final int c;
    public final SoftReference<InterfaceC19583511cs<P, R>> d;
    public Chain<?, P> e;
    public Chain<R, ?> f;

    public final void LIZ() {
        Chain<?, P> chain = this.e;
        if (chain != null) {
            chain.LIZ();
        } else {
            run();
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        Chain<?, P> chain;
        if (this.c == 0 && !C11ZL.LJJIII()) {
            C19550011Tz.LJIIIIZZ().LIZ.post(this);
            return;
        }
        if (this.c == 1 && C11ZL.LJJIII()) {
            C11L7.LIZ.LIZJ(this, false);
            return;
        }
        if (this.c == 2 && C11ZL.LJJIII()) {
            C11L7.LIZ.LIZLLL(this, false);
            return;
        }
        if (this.a == null && (chain = this.e) != null) {
            this.a = chain.b;
        }
        InterfaceC19583511cs<P, R> interfaceC19583511cs = this.d.get();
        if (interfaceC19583511cs == null) {
            return;
        }
        this.b = interfaceC19583511cs.run(this.a);
        Chain<R, ?> chain2 = this.f;
        if (chain2 != null) {
            chain2.run();
        }
    }

    public Chain(int i, InterfaceC19583511cs interfaceC19583511cs) {
        this.c = i;
        this.d = new SoftReference<>(interfaceC19583511cs);
    }
}
