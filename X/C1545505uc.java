package X;

import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.05uc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1545505uc {
    public final int LIZ;
    public final Room LIZIZ;
    public final String LIZJ;
    public final C1771506py LIZLLL;
    public final boolean LJ;
    public C1585380rFV LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1545505uc)) {
            return false;
        }
        C1545505uc c1545505uc = (C1545505uc) obj;
        return this.LIZ == c1545505uc.LIZ && Intrinsics.areEqual(this.LIZIZ, c1545505uc.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1545505uc.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1545505uc.LIZLLL) && this.LJ == c1545505uc.LJ;
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        Room room = this.LIZIZ;
        int iHashCode = (i + (room == null ? 0 : room.hashCode())) * 31;
        String str = this.LIZJ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        C1771506py c1771506py = this.LIZLLL;
        return ((iHashCode2 + (c1771506py != null ? c1771506py.hashCode() : 0)) * 31) + (this.LJ ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DislikeMenuEvent(type=");
        sb.append(this.LIZ);
        sb.append(", room=");
        sb.append(this.LIZIZ);
        sb.append(", enterFrom=");
        sb.append(this.LIZJ);
        sb.append(", shareFansHelper=");
        sb.append(this.LIZLLL);
        sb.append(", fromLongPress=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1545505uc(int i, Room room, String str, C1771506py c1771506py, boolean z, int i2) {
        c1771506py = (i2 & 8) != 0 ? null : c1771506py;
        z = (i2 & 16) != 0 ? false : z;
        this.LIZ = i;
        this.LIZIZ = room;
        this.LIZJ = str;
        this.LIZLLL = c1771506py;
        this.LJ = z;
    }
}
