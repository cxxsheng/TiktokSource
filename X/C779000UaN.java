package X;

import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0UaN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C779000UaN {
    public final Room LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C779000UaN) && Intrinsics.areEqual(this.LIZ, ((C779000UaN) obj).LIZ);
    }

    public final int hashCode() {
        Room room = this.LIZ;
        if (room == null) {
            return 0;
        }
        return room.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LiveRoomEnterEvent(room=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C779000UaN(Room room) {
        this.LIZ = room;
    }
}
