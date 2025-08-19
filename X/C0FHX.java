package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0FHX, reason: invalid class name */
/* loaded from: classes54.dex */
public final class C0FHX {
    public final C391920FId LIZ;

    public final int hashCode() {
        int iHashCode;
        C391920FId c391920FId = this.LIZ;
        if (c391920FId != null) {
            iHashCode = c391920FId.hashCode();
        } else {
            iHashCode = 0;
        }
        return 0 + iHashCode;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PlatformTextStyle(spanStyle=");
        sb.append((Object) null);
        sb.append(", paragraphSyle=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0FHX(C391920FId c391920FId) {
        this.LIZ = c391920FId;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0FHX)) {
            return false;
        }
        C0FHX c0fhx = (C0FHX) obj;
        if (!Intrinsics.areEqual(this.LIZ, c0fhx.LIZ)) {
            return false;
        }
        c0fhx.getClass();
        if (Intrinsics.areEqual((Object) null, (Object) null)) {
            return true;
        }
        return false;
    }
}
