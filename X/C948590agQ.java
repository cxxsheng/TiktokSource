package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0agQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C948590agQ {
    public final Boolean LIZ;
    public final C950540ajZ LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C948590agQ)) {
            return false;
        }
        C948590agQ c948590agQ = (C948590agQ) obj;
        return Intrinsics.areEqual(this.LIZ, c948590agQ.LIZ) && Intrinsics.areEqual(this.LIZIZ, c948590agQ.LIZIZ);
    }

    public final int hashCode() {
        Boolean bool = this.LIZ;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        C950540ajZ c950540ajZ = this.LIZIZ;
        return iHashCode + (c950540ajZ != null ? c950540ajZ.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CommunityLiveAppointmentStatus(appointmentStatus=");
        sb.append(this.LIZ);
        sb.append(", appointmentInfo=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C948590agQ(Boolean bool, C950540ajZ c950540ajZ) {
        this.LIZ = bool;
        this.LIZIZ = c950540ajZ;
    }
}
