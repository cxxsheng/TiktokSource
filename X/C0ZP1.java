package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ZP1, reason: invalid class name */
/* loaded from: classes16.dex */
public final class C0ZP1 {
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0ZP1)) {
            return false;
        }
        obj.getClass();
        if (!Intrinsics.areEqual((Object) null, (Object) null)) {
            return false;
        }
        obj.getClass();
        obj.getClass();
        return true;
    }

    public final int hashCode() {
        return 39584;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DataCenterCommonFields(room=");
        sb.append((Object) null);
        sb.append(", isPortrait=");
        sb.append(false);
        sb.append(", isAnchor=");
        sb.append(false);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }
}
