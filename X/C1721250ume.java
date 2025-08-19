package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ume, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1721250ume {
    public final Long LIZ;
    public final boolean LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1721250ume)) {
            return false;
        }
        C1721250ume c1721250ume = (C1721250ume) obj;
        return Intrinsics.areEqual(this.LIZ, c1721250ume.LIZ) && this.LIZIZ == c1721250ume.LIZIZ;
    }

    public final int hashCode() {
        Long l = this.LIZ;
        return ((l == null ? 0 : l.hashCode()) * 31) + (this.LIZIZ ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ActiveStatusEvent(lastActiveTime=");
        sb.append(this.LIZ);
        sb.append(", animate=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1721250ume(Long l, boolean z) {
        this.LIZ = l;
        this.LIZIZ = z;
    }
}
