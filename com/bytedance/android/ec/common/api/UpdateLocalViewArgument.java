package com.bytedance.android.ec.common.api;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public final class UpdateLocalViewArgument {
    public final int position;
    public final UpdateLocalViewType type;

    private Object[] getObjects() {
        return new Object[]{Integer.valueOf(this.position), this.type};
    }

    public final UpdateLocalViewArgument copy(int i, UpdateLocalViewType type) {
        Intrinsics.checkNotNullParameter(type, "type");
        return new UpdateLocalViewArgument(i, type);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof UpdateLocalViewArgument) {
            return CheckNpe.checkEqual(((UpdateLocalViewArgument) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("UpdateLocalViewArgument:%s,%s", getObjects());
    }

    public final int getPosition() {
        return this.position;
    }

    public final UpdateLocalViewType getType() {
        return this.type;
    }

    public UpdateLocalViewArgument(int i, UpdateLocalViewType type) {
        Intrinsics.checkNotNullParameter(type, "type");
        this.position = i;
        this.type = type;
    }
}
