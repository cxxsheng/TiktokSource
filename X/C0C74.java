package X;

import com.bytedance.android.live.liveinteract.digitavatar.videoavatar.VideoShowMode;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0C74, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0C74 {
    public final VideoShowMode LIZ;
    public final VideoShowMode LIZIZ;
    public final boolean LIZJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, Boolean.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0C74) {
            return CheckNpe.checkEqual(((C0C74) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SetVideoShowModeResult:%s,%s,%s", LIZ());
    }

    public C0C74(VideoShowMode from, VideoShowMode to, boolean z) {
        Intrinsics.checkNotNullParameter(from, "from");
        Intrinsics.checkNotNullParameter(to, "to");
        this.LIZ = from;
        this.LIZIZ = to;
        this.LIZJ = z;
    }
}
