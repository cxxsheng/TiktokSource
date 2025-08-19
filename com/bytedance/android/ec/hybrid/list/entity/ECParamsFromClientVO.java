package com.bytedance.android.ec.hybrid.list.entity;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class ECParamsFromClientVO implements Cloneable {
    public String a;
    public String b;

    public final String getClientKey() {
        return this.a;
    }

    public final String getReportKey() {
        return this.b;
    }

    /* renamed from: LIZ, reason: merged with bridge method [inline-methods] */
    public final ECParamsFromClientVO clone() throws CloneNotSupportedException {
        Object objClone = super.clone();
        Intrinsics.checkNotNull(objClone, "null cannot be cast to non-null type com.bytedance.android.ec.hybrid.list.entity.ECParamsFromClientVO");
        return (ECParamsFromClientVO) objClone;
    }
}
