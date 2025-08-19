package com.bytedance.android.ec.core.hybrid.events;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes12.dex */
public final class DidApplyCouponEvent {
    public final JSONObject LIZ;

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("DidApplyCouponEvent:%s", this.LIZ);
    }

    public DidApplyCouponEvent(JSONObject params) {
        Intrinsics.checkNotNullParameter(params, "params");
        this.LIZ = params;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DidApplyCouponEvent)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((DidApplyCouponEvent) obj).LIZ}, new Object[]{this.LIZ});
    }
}
