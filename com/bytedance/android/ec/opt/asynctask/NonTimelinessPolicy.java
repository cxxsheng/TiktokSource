package com.bytedance.android.ec.opt.asynctask;

import X.AbstractC347450Dcy;
import X.InterfaceC347460Dcz;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class NonTimelinessPolicy extends AbstractC347450Dcy implements IReady {
    public boolean LIZIZ;
    public final MustBeExecutedPolicy LIZJ;

    @Override // X.InterfaceC347460Dcz
    public final String name() {
        return "nonTimeliness";
    }

    @Override // X.AbstractC347450Dcy, X.InterfaceC347460Dcz
    public final AbstractC347450Dcy LIZ() {
        if (this.LIZIZ) {
            return this.LIZJ;
        }
        return this;
    }

    public final MustBeExecutedPolicy mustBeExecuted() {
        this.LIZIZ = true;
        return this.LIZJ;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NonTimelinessPolicy(InterfaceC347460Dcz parent) {
        super(parent);
        Intrinsics.checkNotNullParameter(parent, "parent");
        this.LIZJ = new MustBeExecutedPolicy(this);
    }
}
