package X;

import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0VnW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C812630VnW {
    public final VideoItemParams LIZ;
    public final boolean LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Boolean.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C812630VnW) {
            return CheckNpe.checkEqual(((C812630VnW) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("OpenAbstractPanelParams:%s,%s", LIZ());
    }

    public C812630VnW(VideoItemParams videoItemParams, boolean z) {
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        this.LIZ = videoItemParams;
        this.LIZIZ = z;
    }
}
