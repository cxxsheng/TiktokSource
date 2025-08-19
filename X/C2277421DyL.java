package X;

import com.bytedance.android.format.model.FormatLiveRoom;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1DyL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2277421DyL {
    public final FormatLiveRoom LIZ;

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("FormatLiveEvent$FormatEnterRoomEvent:%s", this.LIZ);
    }

    public C2277421DyL(FormatLiveRoom room) {
        Intrinsics.checkNotNullParameter(room, "room");
        this.LIZ = room;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2277421DyL)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C2277421DyL) obj).LIZ}, new Object[]{this.LIZ});
    }
}
