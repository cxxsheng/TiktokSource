package com.bytedance.android.ec.opt.asynctask;

import X.InterfaceC347460Dcz;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class TimelinessPolicy extends MustBeExecutedPolicy {
    @Override // com.bytedance.android.ec.opt.asynctask.MustBeExecutedPolicy, X.InterfaceC347460Dcz
    public final String name() {
        return "timeliness";
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TimelinessPolicy(InterfaceC347460Dcz parent) {
        super(parent);
        Intrinsics.checkNotNullParameter(parent, "parent");
    }
}
