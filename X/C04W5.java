package X;

import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.04W5, reason: invalid class name */
/* loaded from: classes23.dex */
public final class C04W5 {
    public final Room LIZ;
    public final Map<String, String> LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C04W5)) {
            return false;
        }
        C04W5 c04w5 = (C04W5) obj;
        return Intrinsics.areEqual(this.LIZ, c04w5.LIZ) && Intrinsics.areEqual(this.LIZIZ, c04w5.LIZIZ);
    }

    public final int hashCode() {
        Room room = this.LIZ;
        int iHashCode = (room == null ? 0 : room.hashCode()) * 31;
        Map<String, String> map = this.LIZIZ;
        return iHashCode + (map != null ? map.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("OpenParams(room=");
        sb.append(this.LIZ);
        sb.append(", liveGlobalParams=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C04W5(Room room, Map<String, String> map) {
        this.LIZ = room;
        this.LIZIZ = map;
    }
}
