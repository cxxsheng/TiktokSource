package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0b51, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C963840b51 {
    public final String LIZ;
    public final Boolean LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C963840b51)) {
            return false;
        }
        C963840b51 c963840b51 = (C963840b51) obj;
        return Intrinsics.areEqual(this.LIZ, c963840b51.LIZ) && Intrinsics.areEqual(this.LIZIZ, c963840b51.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Boolean bool = this.LIZIZ;
        return iHashCode + (bool != null ? bool.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FirstRequestInfo(searchId=");
        sb.append(this.LIZ);
        sb.append(", isEmpty=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C963840b51() {
        this(null, Boolean.FALSE);
    }

    public C963840b51(String str, Boolean bool) {
        this.LIZ = str;
        this.LIZIZ = bool;
    }
}
