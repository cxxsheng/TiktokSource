package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.084c, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C20991084c {
    public final String LIZ;
    public final Object LIZIZ;

    public /* synthetic */ C20991084c() {
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C20991084c)) {
            return false;
        }
        C20991084c c20991084c = (C20991084c) obj;
        return Intrinsics.areEqual(this.LIZ, c20991084c.LIZ) && Intrinsics.areEqual(this.LIZIZ, c20991084c.LIZIZ);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        Object obj = this.LIZIZ;
        return iHashCode + (obj == null ? 0 : obj.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VideoOperationEvent(type=");
        sb.append(this.LIZ);
        sb.append(", data=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C20991084c(String type, Object obj) {
        Intrinsics.checkNotNullParameter(type, "type");
        this.LIZ = type;
        this.LIZIZ = obj;
    }
}
