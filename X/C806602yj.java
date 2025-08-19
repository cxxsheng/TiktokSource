package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.02yj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C806602yj {
    public final List<String> LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C806602yj) && Intrinsics.areEqual(this.LIZ, ((C806602yj) obj).LIZ);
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
        sb.append("PrivacyControlEvent(illegalAidList=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C806602yj() {
        this(null);
    }

    public C806602yj(List<String> list) {
        this.LIZ = list;
    }
}
