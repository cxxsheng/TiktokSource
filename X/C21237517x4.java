package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17x4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21237517x4 extends AbstractC21237917x8 {
    public final C2479009gn LIZ;
    public final C2518909nE LIZIZ;
    public Long LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C21237517x4)) {
            return false;
        }
        C21237517x4 c21237517x4 = (C21237517x4) obj;
        return Intrinsics.areEqual(this.LIZ, c21237517x4.LIZ) && Intrinsics.areEqual(this.LIZIZ, c21237517x4.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c21237517x4.LIZJ);
    }

    public final int hashCode() {
        int iHashCode = ((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31;
        Long l = this.LIZJ;
        return iHashCode + (l == null ? 0 : l.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("InvitingState(switch=");
        sb.append(this.LIZ);
        sb.append(", inviteItem=");
        sb.append(this.LIZIZ);
        sb.append(", userId=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C21237517x4(C2479009gn c2479009gn, C2518909nE inviteItem) {
        Intrinsics.checkNotNullParameter(c2479009gn, "switch");
        Intrinsics.checkNotNullParameter(inviteItem, "inviteItem");
        this.LIZ = c2479009gn;
        this.LIZIZ = inviteItem;
        this.LIZJ = 0L;
    }
}
