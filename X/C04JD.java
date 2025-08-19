package X;

import com.bytedance.android.livesdk.room.state.RoomDataType;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.04JD, reason: invalid class name */
/* loaded from: classes23.dex */
public final class C04JD extends C1128804Mx {
    public final Boolean LIZ;
    public final RoomDataType LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C04JD)) {
            return false;
        }
        C04JD c04jd = (C04JD) obj;
        return Intrinsics.areEqual(this.LIZ, c04jd.LIZ) && this.LIZIZ == c04jd.LIZIZ;
    }

    public final int hashCode() {
        Boolean bool = this.LIZ;
        return ((bool == null ? 0 : bool.hashCode()) * 31) + this.LIZIZ.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("OnEnterRoomData(isOfficialChannel=");
        sb.append(this.LIZ);
        sb.append(", dataType=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C04JD(Boolean bool, RoomDataType dataType) {
        Intrinsics.checkNotNullParameter(dataType, "dataType");
        this.LIZ = bool;
        this.LIZIZ = dataType;
    }
}
