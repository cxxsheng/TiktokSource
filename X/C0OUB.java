package X;

import com.bytedance.android.livesdk.livecommerce.room.LiveRoomProvider;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0OUB, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0OUB {
    public final String LIZ;
    public final String LIZIZ;
    public final LiveRoomProvider.ECProviderSource LIZJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0OUB) {
            return CheckNpe.checkEqual(((C0OUB) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("RoomApiInfo:%s,%s,%s", LIZ());
    }

    public C0OUB(String roomId, String uniqueKey, LiveRoomProvider.ECProviderSource source) {
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
        Intrinsics.checkNotNullParameter(source, "source");
        this.LIZ = roomId;
        this.LIZIZ = uniqueKey;
        this.LIZJ = source;
    }
}
