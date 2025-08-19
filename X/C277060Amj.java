package X;

import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Amj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C277060Amj {
    public final List<? extends Room> LIZ;
    public final int LIZIZ;
    public final boolean LIZJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Integer.valueOf(this.LIZIZ), Boolean.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C277060Amj) {
            return CheckNpe.checkEqual(((C277060Amj) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("RoomsAndPosition:%s,%s,%s", LIZ());
    }

    public C277060Amj(List<? extends Room> rooms, int i, boolean z) {
        Intrinsics.checkNotNullParameter(rooms, "rooms");
        this.LIZ = rooms;
        this.LIZIZ = i;
        this.LIZJ = z;
    }
}
