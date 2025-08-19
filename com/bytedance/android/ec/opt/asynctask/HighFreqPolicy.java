package com.bytedance.android.ec.opt.asynctask;

import X.AbstractC347440Dcx;
import X.InterfaceC347460Dcz;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class HighFreqPolicy extends AbstractC347440Dcx implements IReady {
    @Override // X.InterfaceC347460Dcz
    public final String name() {
        return "highFreq";
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HighFreqPolicy(InterfaceC347460Dcz parent) {
        super(parent);
        Intrinsics.checkNotNullParameter(parent, "parent");
    }
}
