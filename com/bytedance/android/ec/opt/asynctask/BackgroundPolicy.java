package com.bytedance.android.ec.opt.asynctask;

import X.AbstractC347450Dcy;
import X.InterfaceC347460Dcz;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class BackgroundPolicy extends AbstractC347450Dcy implements IReady {
    @Override // X.InterfaceC347460Dcz
    public final String name() {
        return "background";
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BackgroundPolicy(InterfaceC347460Dcz parent) {
        super(parent);
        Intrinsics.checkNotNullParameter(parent, "parent");
    }
}
