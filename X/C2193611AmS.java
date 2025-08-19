package X;

import com.ss.android.ugc.aweme.miniluna.idl.media.Track;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1AmS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2193611AmS {
    public final Track LIZ;

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("CoverAnchorChangeEvent:%s", this.LIZ);
    }

    public C2193611AmS(Track track) {
        Intrinsics.checkNotNullParameter(track, "track");
        this.LIZ = track;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2193611AmS)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C2193611AmS) obj).LIZ}, new Object[]{this.LIZ});
    }
}
