package com.bytedance.android.ec.sdk.helper;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class ECLocalServiceKt {
    public static final void runLocal(Function0<Unit> job) {
        Intrinsics.checkNotNullParameter(job, "job");
        if (ECAppInfoService.INSTANCE.isLocalTest()) {
            job.invoke();
        }
    }
}
