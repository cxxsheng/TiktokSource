package X;

import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0o8M, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1465630o8M {
    public final Room LIZ;
    public final String LIZIZ;
    public final boolean LIZJ;
    public final boolean LIZLLL;

    public C1465630o8M() {
        this(null, null, 15);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1465630o8M)) {
            return false;
        }
        C1465630o8M c1465630o8M = (C1465630o8M) obj;
        return Intrinsics.areEqual(this.LIZ, c1465630o8M.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1465630o8M.LIZIZ) && this.LIZJ == c1465630o8M.LIZJ && this.LIZLLL == c1465630o8M.LIZLLL;
    }

    public final int hashCode() {
        Room room = this.LIZ;
        return ((((((room == null ? 0 : room.hashCode()) * 31) + this.LIZIZ.hashCode()) * 31) + (this.LIZJ ? 1231 : 1237)) * 31) + (this.LIZLLL ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LaunchLogParam(room=");
        sb.append(this.LIZ);
        sb.append(", launchFrom=");
        sb.append(this.LIZIZ);
        sb.append(", isRetry=");
        sb.append(this.LIZJ);
        sb.append(", isAutoLaunch=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final void LIZ(JSONObject json) {
        Intrinsics.checkNotNullParameter(json, "json");
        json.put("is_retry", this.LIZJ);
        Room room = this.LIZ;
        if (room != null) {
            json.put("live_type", C0C7G.LIZ(room.getStreamType()));
            json.put("room_id", this.LIZ.getRoomId());
            json.put("anchor_id", this.LIZ.getAnchorId());
        }
        json.put("auto_launch", this.LIZLLL);
    }

    public C1465630o8M(Room room, String launchFrom, int i) {
        room = (i & 1) != 0 ? null : room;
        launchFrom = (i & 2) != 0 ? "anchor" : launchFrom;
        Intrinsics.checkNotNullParameter(launchFrom, "launchFrom");
        this.LIZ = room;
        this.LIZIZ = launchFrom;
        this.LIZJ = false;
        this.LIZLLL = false;
    }
}
