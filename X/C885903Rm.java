package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.03Rm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C885903Rm<Value> {
    public final String LIZ;
    public final Value LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C885903Rm)) {
            return false;
        }
        C885903Rm c885903Rm = (C885903Rm) obj;
        return Intrinsics.areEqual(this.LIZ, c885903Rm.LIZ) && Intrinsics.areEqual(this.LIZIZ, c885903Rm.LIZIZ);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        Value value = this.LIZIZ;
        return iHashCode + (value == null ? 0 : value.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Feature(featureKey=");
        sb.append(this.LIZ);
        sb.append(", featureValue=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C885903Rm(String featureKey, Value value) {
        Intrinsics.checkNotNullParameter(featureKey, "featureKey");
        this.LIZ = featureKey;
        this.LIZIZ = value;
    }
}
