package com.bytedance.android.ec.yata.store.core;

import X.C0E71;
import X.C0E7J;
import X.C1GO5;
import com.bytedance.android.ec.yata.common.biz.IYaTaInstance$initStoreStateSubscribe$1;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS838S0100000_7;

/* loaded from: classes53.dex */
public final class YataStore<TState> implements C0E71<TState> {
    public C0E7J LIZ = new C0E7J() { // from class: X.0E6q
        @Override // X.C0E7J
        public final C0E7G LIZ(C0E7G c0e7g) {
            C0E7G c0e7gLIZ;
            synchronized (this.LIZ) {
                c0e7gLIZ = this.LIZ.LIZJ.LIZJ().LIZ(c0e7g);
            }
            return c0e7gLIZ;
        }
    };
    public final Function0<TState> LIZIZ = new ALambdaS838S0100000_7((YataStore) this, 104);
    public final C0E71<TState> LIZJ;

    @Override // X.C0E71
    public final C0E7J LIZJ() {
        return this.LIZ;
    }

    @Override // X.C0E71
    public final Function0<TState> LJFF() {
        return this.LIZIZ;
    }

    @Override // X.C0E71
    public final void LJ(C0E7J c0e7j) {
        this.LIZ = c0e7j;
    }

    @Override // X.C0E71
    public final C1GO5 LIZLLL(IYaTaInstance$initStoreStateSubscribe$1 iYaTaInstance$initStoreStateSubscribe$1) {
        C1GO5 c1go5LIZLLL;
        synchronized (this) {
            c1go5LIZLLL = this.LIZJ.LIZLLL(iYaTaInstance$initStoreStateSubscribe$1);
        }
        return c1go5LIZLLL;
    }

    public YataStore(C0E71<TState> c0e71) {
        this.LIZJ = c0e71;
    }
}
