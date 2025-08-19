package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01Yk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C394301Yk {
    public final List<String> LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C394301Yk) && Intrinsics.areEqual(this.LIZ, ((C394301Yk) obj).LIZ);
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
        sb.append("CircleGroupChangeEvent(conversationIdList=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C394301Yk() {
        this(null);
    }

    public C394301Yk(List<String> list) {
        this.LIZ = list;
    }
}
