package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07s8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2039707s8 {
    public final List<String> LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C2039707s8) && Intrinsics.areEqual(this.LIZ, ((C2039707s8) obj).LIZ);
    }

    public final int hashCode() {
        List<String> list = this.LIZ;
        if (list == null) {
            return 0;
        }
        return list.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SystemWait(waitText=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C2039707s8() {
        this(null);
    }

    public C2039707s8(List<String> list) {
        this.LIZ = list;
    }
}
