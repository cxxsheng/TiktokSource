package X;

import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.076B, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C076B {
    public final Map<String, String> LIZ;
    public final Room LIZIZ;
    public final DataCenter LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C076B)) {
            return false;
        }
        C076B c076b = (C076B) obj;
        return Intrinsics.areEqual(this.LIZ, c076b.LIZ) && Intrinsics.areEqual(this.LIZIZ, c076b.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c076b.LIZJ);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        Room room = this.LIZIZ;
        int iHashCode2 = (iHashCode + (room == null ? 0 : room.hashCode())) * 31;
        DataCenter dataCenter = this.LIZJ;
        return iHashCode2 + (dataCenter != null ? dataCenter.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ReportData(map=");
        sb.append(this.LIZ);
        sb.append(", room=");
        sb.append(this.LIZIZ);
        sb.append(", dataCenter=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C076B(Map<String, String> map, Room room, DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(map, "map");
        this.LIZ = map;
        this.LIZIZ = room;
        this.LIZJ = dataCenter;
    }
}
