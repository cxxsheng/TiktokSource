package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.02uP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C779802uP {
    public final List<Integer> LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C779802uP) && Intrinsics.areEqual(this.LIZ, ((C779802uP) obj).LIZ);
    }

    public final int hashCode() {
        List<Integer> list = this.LIZ;
        if (list == null) {
            return 0;
        }
        return list.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CommonDialogTechParams(exclusiveCard=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C779802uP() {
        this(null);
    }

    public C779802uP(List<Integer> list) {
        this.LIZ = list;
    }
}
