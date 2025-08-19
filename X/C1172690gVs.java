package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0gVs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1172690gVs {
    public final String LIZ;
    public final Object LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1172690gVs)) {
            return false;
        }
        C1172690gVs c1172690gVs = (C1172690gVs) obj;
        return Intrinsics.areEqual(this.LIZ, c1172690gVs.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1172690gVs.LIZIZ);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        Object obj = this.LIZIZ;
        return iHashCode + (obj == null ? 0 : obj.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ActionCombination(actionName=");
        sb.append(this.LIZ);
        sb.append(", value=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1172690gVs(String actionName, Object obj) {
        Intrinsics.checkNotNullParameter(actionName, "actionName");
        this.LIZ = actionName;
        this.LIZIZ = obj;
    }
}
