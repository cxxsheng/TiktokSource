package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0UbG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C779550UbG {
    public final String LIZ;
    public final Long LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C779550UbG)) {
            return false;
        }
        C779550UbG c779550UbG = (C779550UbG) obj;
        return Intrinsics.areEqual(this.LIZ, c779550UbG.LIZ) && Intrinsics.areEqual(this.LIZIZ, c779550UbG.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Long l = this.LIZIZ;
        return iHashCode + (l != null ? l.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ParticipantItem(uid=");
        sb.append(this.LIZ);
        sb.append(", roomId=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C779550UbG(String str, Long l) {
        this.LIZ = str;
        this.LIZIZ = l;
    }
}
