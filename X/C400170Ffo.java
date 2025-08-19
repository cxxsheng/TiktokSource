package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Ffo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C400170Ffo {
    public final Long LIZ;
    public final String LIZIZ;

    public C400170Ffo() {
        this(0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C400170Ffo)) {
            return false;
        }
        C400170Ffo c400170Ffo = (C400170Ffo) obj;
        return Intrinsics.areEqual(this.LIZ, c400170Ffo.LIZ) && Intrinsics.areEqual(this.LIZIZ, c400170Ffo.LIZIZ);
    }

    public final int hashCode() {
        Long l = this.LIZ;
        int iHashCode = (l == null ? 0 : l.hashCode()) * 31;
        String str = this.LIZIZ;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GroupMemberTagCheckState(ownerId=");
        sb.append(this.LIZ);
        sb.append(", displayTag=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public /* synthetic */ C400170Ffo(int i) {
        this(0L, "");
    }

    public C400170Ffo(Long l, String str) {
        this.LIZ = l;
        this.LIZIZ = str;
    }
}
