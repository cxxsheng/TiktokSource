package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17Ub, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21079017Ub extends AbstractC21080217Un {
    public final C21073517Ry LIZ;
    public final C21072517Ro LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C21079017Ub)) {
            return false;
        }
        C21079017Ub c21079017Ub = (C21079017Ub) obj;
        return Intrinsics.areEqual(this.LIZ, c21079017Ub.LIZ) && Intrinsics.areEqual(this.LIZIZ, c21079017Ub.LIZIZ);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        C21072517Ro c21072517Ro = this.LIZIZ;
        return iHashCode + (c21072517Ro == null ? 0 : c21072517Ro.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Reject(rejectInfo=");
        sb.append(this.LIZ);
        sb.append(", info=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C21079017Ub(C21072517Ro c21072517Ro, C21073517Ry rejectInfo) {
        Intrinsics.checkNotNullParameter(rejectInfo, "rejectInfo");
        this.LIZ = rejectInfo;
        this.LIZIZ = c21072517Ro;
    }
}
