package X;

import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.03mg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C986703mg {
    public final Room LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C986703mg) && Intrinsics.areEqual(this.LIZ, ((C986703mg) obj).LIZ);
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
        sb.append("LiveRoomExitEvent(room=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C986703mg(Room room) {
        this.LIZ = room;
    }
}
