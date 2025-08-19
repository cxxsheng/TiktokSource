package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.08VJ, reason: invalid class name */
/* loaded from: classes45.dex */
public final class C08VJ {
    public final String LIZ;
    public final Function0<Unit> LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C08VJ)) {
            return false;
        }
        C08VJ c08vj = (C08VJ) obj;
        return Intrinsics.areEqual(this.LIZ, c08vj.LIZ) && Intrinsics.areEqual(this.LIZIZ, c08vj.LIZIZ);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        Function0<Unit> function0 = this.LIZIZ;
        return iHashCode + (function0 == null ? 0 : function0.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FeedActionSheetItem(description=");
        sb.append(this.LIZ);
        sb.append(", callback=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C08VJ(String description, Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(description, "description");
        this.LIZ = description;
        this.LIZIZ = function0;
    }
}
