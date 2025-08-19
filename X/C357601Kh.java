package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01Kh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C357601Kh {
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C357601Kh)) {
            return false;
        }
        obj.getClass();
        return Intrinsics.areEqual((Object) null, (Object) null);
    }

    public final int hashCode() {
        throw null;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RecordSlideShowEvent(willStatus=");
        sb.append((Object) null);
        sb.append(", fetchStatus=");
        sb.append((Object) null);
        sb.append(", defaultChoose=");
        sb.append((Object) null);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }
}
