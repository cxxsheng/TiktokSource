package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.08Bx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2119408Bx {
    public final String LIZ;
    public final Long LIZIZ;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PlayRecord(id=");
        sb.append(this.LIZ);
        sb.append(", startTime=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C2119408Bx() {
        this(null, null);
    }

    public final int hashCode() {
        String str = this.LIZ;
        if (str != null) {
            return str.hashCode();
        }
        return 0;
    }

    public final boolean equals(Object obj) {
        Class<?> cls;
        if (this == obj) {
            return true;
        }
        if (obj != null) {
            cls = obj.getClass();
        } else {
            cls = null;
        }
        if (!Intrinsics.areEqual(C2119408Bx.class, cls)) {
            return false;
        }
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.ss.android.ugc.aweme.feed.api.recent_gids.PlayRecord");
        if (Intrinsics.areEqual(this.LIZ, ((C2119408Bx) obj).LIZ)) {
            return true;
        }
        return false;
    }

    public C2119408Bx(String str, Long l) {
        this.LIZ = str;
        this.LIZIZ = l;
    }
}
