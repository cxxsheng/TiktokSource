package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01Kw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C359101Kw {
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C359101Kw)) {
            return false;
        }
        obj.getClass();
        return Intrinsics.areEqual((Object) null, (Object) null) && Intrinsics.areEqual((Object) null, (Object) null);
    }

    public final int hashCode() {
        return 1237;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CmtTimeTransform(commentItem=");
        sb.append((Object) null);
        sb.append(", customDiggDesc=");
        sb.append((Object) null);
        sb.append(", isShouldUpdateUi=");
        sb.append(false);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }
}
