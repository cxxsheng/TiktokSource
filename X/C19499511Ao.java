package X;

import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.11Ao, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19499511Ao {
    public final Room LIZ;
    public final C1758240vkJ LIZIZ;
    public final C19499611Ap LIZJ;

    public C19499511Ao() {
        this(null, null, 7);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C19499511Ao)) {
            return false;
        }
        C19499511Ao c19499511Ao = (C19499511Ao) obj;
        return Intrinsics.areEqual(this.LIZ, c19499511Ao.LIZ) && Intrinsics.areEqual(this.LIZIZ, c19499511Ao.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c19499511Ao.LIZJ);
    }

    public final int hashCode() {
        Room room = this.LIZ;
        int iHashCode = (room == null ? 0 : room.hashCode()) * 31;
        C1758240vkJ c1758240vkJ = this.LIZIZ;
        int iHashCode2 = (iHashCode + (c1758240vkJ == null ? 0 : c1758240vkJ.hashCode())) * 31;
        C19499611Ap c19499611Ap = this.LIZJ;
        return iHashCode2 + (c19499611Ap != null ? c19499611Ap.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DynamicLableConfig(room=");
        sb.append(this.LIZ);
        sb.append(", labelConfig=");
        sb.append(this.LIZIZ);
        sb.append(", defaultConfig=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C19499511Ao(Room room, C1758240vkJ c1758240vkJ, int i) {
        room = (i & 1) != 0 ? null : room;
        c1758240vkJ = (i & 2) != 0 ? null : c1758240vkJ;
        C19499611Ap c19499611Ap = (i & 4) != 0 ? new C19499611Ap(0) : null;
        this.LIZ = room;
        this.LIZIZ = c1758240vkJ;
        this.LIZJ = c19499611Ap;
    }
}
