package com.bytedance.android.ec.common.api.abilities;

import android.app.Activity;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes.dex */
public final class OrderRequired {
    public static Object[] LIZ() {
        return new Object[]{null, null, null};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OrderRequired)) {
            return false;
        }
        obj.getClass();
        return CheckNpe.checkEqual(LIZ(), LIZ());
    }

    public final Activity getActivity() {
        return null;
    }

    public final AnchorBuyNowData getAnchorBuyNowData() {
        return null;
    }

    public final String getOriginSchema() {
        return null;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("OrderRequired:%s,%s,%s", LIZ());
    }
}
