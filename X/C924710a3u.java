package X;

import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0a3u, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C924710a3u {
    public final Room LIZ;
    public boolean LIZIZ;
    public boolean LIZJ;
    public boolean LIZLLL;
    public Integer LJ;
    public Integer LJFF;

    public C924710a3u() {
        this(null, 63);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C924710a3u)) {
            return false;
        }
        C924710a3u c924710a3u = (C924710a3u) obj;
        return Intrinsics.areEqual(this.LIZ, c924710a3u.LIZ) && this.LIZIZ == c924710a3u.LIZIZ && this.LIZJ == c924710a3u.LIZJ && this.LIZLLL == c924710a3u.LIZLLL && Intrinsics.areEqual(this.LJ, c924710a3u.LJ) && Intrinsics.areEqual(this.LJFF, c924710a3u.LJFF);
    }

    public final int hashCode() {
        Room room = this.LIZ;
        int iHashCode = (((((((room == null ? 0 : room.hashCode()) * 31) + (this.LIZIZ ? 1231 : 1237)) * 31) + (this.LIZJ ? 1231 : 1237)) * 31) + (this.LIZLLL ? 1231 : 1237)) * 31;
        Integer num = this.LJ;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.LJFF;
        return iHashCode2 + (num2 != null ? num2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("WidgetState(room=");
        sb.append(this.LIZ);
        sb.append(", isPreviewing=");
        sb.append(this.LIZIZ);
        sb.append(", isSelected=");
        sb.append(this.LIZJ);
        sb.append(", isPaused=");
        sb.append(this.LIZLLL);
        sb.append(", pauseMode=");
        sb.append(this.LJ);
        sb.append(", pauseFromType=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C924710a3u(Room room, int i) {
        this.LIZ = (i & 1) != 0 ? null : room;
        this.LIZIZ = false;
        this.LIZJ = false;
        this.LIZLLL = false;
        this.LJ = null;
        this.LJFF = null;
    }
}
