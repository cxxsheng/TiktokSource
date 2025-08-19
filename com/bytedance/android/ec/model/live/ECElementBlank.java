package com.bytedance.android.ec.model.live;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes51.dex */
public final class ECElementBlank {

    @SerializedName("width")
    public final int LIZ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ECElementBlank) {
            return CheckNpe.checkEqual(((ECElementBlank) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ECElementBlank:%s", LIZ());
    }

    public final int getWidth() {
        return this.LIZ;
    }

    public ECElementBlank() {
        this(0);
    }

    public ECElementBlank(int i) {
        this.LIZ = i;
    }
}
