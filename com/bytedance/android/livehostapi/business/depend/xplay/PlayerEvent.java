package com.bytedance.android.livehostapi.business.depend.xplay;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes25.dex */
public final class PlayerEvent {
    public final int LIZ;
    public final JSONObject LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof PlayerEvent) {
            return CheckNpe.checkEqual(((PlayerEvent) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("PlayerEvent:%s,%s", LIZ());
    }

    public final int getCode() {
        return this.LIZ;
    }

    public final JSONObject getData() {
        return this.LIZIZ;
    }

    public PlayerEvent(int i, JSONObject data) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.LIZ = i;
        this.LIZIZ = data;
    }
}
