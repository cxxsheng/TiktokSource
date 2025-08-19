package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0oYY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1481870oYY {
    public String LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C1481870oYY) && Intrinsics.areEqual(this.LIZ, ((C1481870oYY) obj).LIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PageOptContainer(pageOpt=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1481870oYY(String str) {
        this.LIZ = str;
    }
}
