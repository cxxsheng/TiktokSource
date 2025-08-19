package com.bytedance.android.ec.opt.asynctask;

import X.AbstractC347450Dcy;
import X.InterfaceC347460Dcz;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public class MustBeExecutedPolicy extends AbstractC347450Dcy {
    public boolean LIZIZ;
    public final HeavyPolicy LIZJ;
    public final HighFreqPolicy LIZLLL;

    @Override // X.InterfaceC347460Dcz
    public String name() {
        return "mustBeExecuted";
    }

    public final HeavyPolicy heavy() {
        this.LIZIZ = true;
        return this.LIZJ;
    }

    @Override // X.AbstractC347450Dcy, X.InterfaceC347460Dcz
    public final AbstractC347450Dcy LIZ() {
        if (this.LIZIZ) {
            return this.LIZJ;
        }
        return this.LIZLLL;
    }

    public final HighFreqPolicy highFreq(Object obj) {
        this.LIZIZ = false;
        if (obj != null) {
            HighFreqPolicy highFreqPolicy = this.LIZLLL;
            highFreqPolicy.getClass();
            highFreqPolicy.LIZIZ = obj;
        }
        return this.LIZLLL;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MustBeExecutedPolicy(InterfaceC347460Dcz parent) {
        super(parent);
        Intrinsics.checkNotNullParameter(parent, "parent");
        this.LIZJ = new HeavyPolicy(this);
        this.LIZLLL = new HighFreqPolicy(this);
    }
}
