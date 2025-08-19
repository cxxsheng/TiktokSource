package com.bytedance.android.ec.hybrid.list.entity;

import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class ECHybridListLynxItemConfigVO implements Cloneable {
    public String a;
    public double b;
    public boolean c;
    public HashMap<String, String> d;

    public final void setFixedHeight(double d) {
    }

    public final HashMap<String, String> getExtra() {
        return this.d;
    }

    public final boolean getFormModifiable() {
        return this.c;
    }

    public final double getPredictHeight() {
        return this.b;
    }

    /* renamed from: LIZ, reason: merged with bridge method [inline-methods] */
    public final ECHybridListLynxItemConfigVO clone() {
        Object objClone = super.clone();
        Intrinsics.checkNotNull(objClone, "null cannot be cast to non-null type com.bytedance.android.ec.hybrid.list.entity.ECHybridListLynxItemConfigVO");
        return (ECHybridListLynxItemConfigVO) objClone;
    }

    public final void setLynxSchema(String str) {
        this.a = str;
    }

    public final void setPredictHeight(double d) {
        this.b = d;
    }
}
