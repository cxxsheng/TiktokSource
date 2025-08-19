package com.bytedance.android.ec.model.clientai;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes45.dex */
public final class SimpleFeatureDefinition {
    public static Object[] LIZ() {
        return new Object[]{null, null, Boolean.FALSE};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SimpleFeatureDefinition)) {
            return false;
        }
        obj.getClass();
        return CheckNpe.checkEqual(LIZ(), LIZ());
    }

    public final boolean getDump() {
        return false;
    }

    public final String getFeatureName() {
        return null;
    }

    public final SimpleFeatureReturnType getType() {
        return null;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SimpleFeatureDefinition:%s,%s,%s", LIZ());
    }
}
