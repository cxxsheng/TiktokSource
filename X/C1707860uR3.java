package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.format.model.FormatRoom;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uR3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1707860uR3 {
    public final FormatRoom LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C1707860uR3) && Intrinsics.areEqual(this.LIZ, ((C1707860uR3) obj).LIZ);
    }

    public final int hashCode() {
        FormatRoom formatRoom = this.LIZ;
        if (formatRoom == null) {
            return 0;
        }
        return formatRoom.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FormatRoomUpdate(formatRoom=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1707860uR3(FormatRoom formatRoom) {
        this.LIZ = formatRoom;
    }
}
