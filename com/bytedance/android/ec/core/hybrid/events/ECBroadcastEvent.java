package com.bytedance.android.ec.core.hybrid.events;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class ECBroadcastEvent {
    public final String LIZ;
    public final JSONObject LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ECBroadcastEvent) {
            return CheckNpe.checkEqual(((ECBroadcastEvent) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ECBroadcastEvent:%s,%s", LIZ());
    }

    public final JSONObject getData() {
        return this.LIZIZ;
    }

    public final String getName() {
        return this.LIZ;
    }

    public ECBroadcastEvent(String name, JSONObject data) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(data, "data");
        this.LIZ = name;
        this.LIZIZ = data;
    }
}
