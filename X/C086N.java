package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.086N, reason: invalid class name */
/* loaded from: classes45.dex */
public final class C086N extends AbstractC727990SaI {
    public C086N() {
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C086N)) {
            return false;
        }
        obj.getClass();
        return Intrinsics.areEqual((Object) null, (Object) null) && Intrinsics.areEqual((Object) null, (Object) null);
    }

    public final int hashCode() {
        throw null;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AddStickerFailedEvent(index=");
        sb.append(0);
        sb.append(", path=");
        sb.append((String) null);
        sb.append(", extra=");
        sb.append((String) null);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }
}
