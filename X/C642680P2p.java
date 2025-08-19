package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0P2p, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C642680P2p {
    public final String LIZ;
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C642680P2p)) {
            return false;
        }
        C642680P2p c642680P2p = (C642680P2p) obj;
        return Intrinsics.areEqual(this.LIZ, c642680P2p.LIZ) && Intrinsics.areEqual(this.LIZIZ, c642680P2p.LIZIZ);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        String str = this.LIZIZ;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ForwardRoomInfo(roomId=");
        sb.append(this.LIZ);
        sb.append(", rtcExtInfo=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C642680P2p(String roomId, String str) {
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        this.LIZ = roomId;
        this.LIZIZ = str;
    }
}
