package X;

import com.bytedance.live.livelink.kmp.api.base.video.VideoDataType;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Map;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0P0K, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0P0K {
    public final boolean LIZ;
    public VideoDataType LIZIZ;
    public InterfaceC629630Og2 LIZJ;
    public final int LIZLLL;
    public final int LJ;
    public final long LJFF;
    public final Map<String, Object> LJI;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), this.LIZIZ, this.LIZJ, Integer.valueOf(this.LIZLLL), Integer.valueOf(this.LJ), Long.valueOf(this.LJFF), this.LJI};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0P0K) {
            return CheckNpe.checkEqual(((C0P0K) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("CommonVideoFrame:%s,%s,%s,%s,%s,%s,%s", LIZ());
    }

    public C0P0K(boolean z, VideoDataType type, InterfaceC629630Og2 frameData, int i, int i2, long j, Map<String, Object> extraData) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(frameData, "frameData");
        Intrinsics.checkNotNullParameter(extraData, "extraData");
        this.LIZ = z;
        this.LIZIZ = type;
        this.LIZJ = frameData;
        this.LIZLLL = i;
        this.LJ = i2;
        this.LJFF = j;
        this.LJI = extraData;
    }
}
