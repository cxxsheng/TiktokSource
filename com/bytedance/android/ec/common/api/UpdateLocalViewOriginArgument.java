package com.bytedance.android.ec.common.api;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class UpdateLocalViewOriginArgument {
    public final String LIZ;
    public final boolean LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Boolean.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof UpdateLocalViewOriginArgument) {
            return CheckNpe.checkEqual(((UpdateLocalViewOriginArgument) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("UpdateLocalViewOriginArgument:%s,%s", LIZ());
    }

    public final String getId() {
        return this.LIZ;
    }

    public final boolean isProductId() {
        return this.LIZIZ;
    }

    public UpdateLocalViewOriginArgument(String id, boolean z) {
        Intrinsics.checkNotNullParameter(id, "id");
        this.LIZ = id;
        this.LIZIZ = z;
    }
}
