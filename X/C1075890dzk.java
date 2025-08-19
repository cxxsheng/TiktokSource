package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dzk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1075890dzk {
    public final String LIZ;
    public final Object LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1075890dzk)) {
            return false;
        }
        C1075890dzk c1075890dzk = (C1075890dzk) obj;
        return Intrinsics.areEqual(this.LIZ, c1075890dzk.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1075890dzk.LIZIZ);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        Object obj = this.LIZIZ;
        return iHashCode + (obj == null ? 0 : obj.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("StoryEvent(type=");
        sb.append(this.LIZ);
        sb.append(", params=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    static {
        new Object() { // from class: X.0dzl
        };
    }

    public C1075890dzk(String type, Object obj) {
        Intrinsics.checkNotNullParameter(type, "type");
        this.LIZ = type;
        this.LIZIZ = obj;
    }
}
