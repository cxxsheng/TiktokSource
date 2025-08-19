package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import com.ss.bytertc.engine.live.MixedStreamVideoType;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0P2l, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C642640P2l {
    public final String LIZ;
    public final MixedStreamVideoType LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C642640P2l) {
            return CheckNpe.checkEqual(((C642640P2l) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("MultiRoomMixRegionConfig:%s,%s", LIZ());
    }

    public C642640P2l() {
        this("", MixedStreamVideoType.MIXED_STREAM_VIDEO_TYPE_MAIN);
    }

    public C642640P2l(String mutexRoomId, MixedStreamVideoType mixStreamVideoType) {
        Intrinsics.checkNotNullParameter(mutexRoomId, "mutexRoomId");
        Intrinsics.checkNotNullParameter(mixStreamVideoType, "mixStreamVideoType");
        this.LIZ = mutexRoomId;
        this.LIZIZ = mixStreamVideoType;
    }
}
