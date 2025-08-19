package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.ugc.android.cachalot.core.model.UpdateType;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Z6b, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C898380Z6b {
    public final UpdateType LIZ;
    public final Integer LIZIZ;
    public final Integer LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C898380Z6b)) {
            return false;
        }
        C898380Z6b c898380Z6b = (C898380Z6b) obj;
        return this.LIZ == c898380Z6b.LIZ && Intrinsics.areEqual(this.LIZIZ, c898380Z6b.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c898380Z6b.LIZJ);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        Integer num = this.LIZIZ;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.LIZJ;
        return iHashCode2 + (num2 != null ? num2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("UpdateOperation(type=");
        sb.append(this.LIZ);
        sb.append(", index=");
        sb.append(this.LIZIZ);
        sb.append(", count=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public /* synthetic */ C898380Z6b(UpdateType updateType) {
        this(updateType, null, 1);
    }

    public C898380Z6b(UpdateType type, Integer num, Integer num2) {
        Intrinsics.checkNotNullParameter(type, "type");
        this.LIZ = type;
        this.LIZIZ = num;
        this.LIZJ = num2;
        if (num == null || num2 == null) {
            this.LIZ = UpdateType.NOTIFY_ALL;
        }
    }
}
