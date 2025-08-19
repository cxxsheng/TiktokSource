package X;

import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ACx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C263160ACx {
    public final List<Room> LIZ;
    public final int LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Integer.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C263160ACx) {
            return CheckNpe.checkEqual(((C263160ACx) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("LinkSortFollowedList:%s,%s", LIZ());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C263160ACx(List<? extends Room> sortFollowedList, int i) {
        Intrinsics.checkNotNullParameter(sortFollowedList, "sortFollowedList");
        this.LIZ = sortFollowedList;
        this.LIZIZ = i;
    }
}
