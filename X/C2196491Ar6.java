package X;

import com.ss.android.ugc.aweme.miniluna.idl.media.Track;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Ar6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2196491Ar6 {
    public final Track LIZ;
    public final int LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Integer.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C2196491Ar6) {
            return CheckNpe.checkEqual(((C2196491Ar6) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("MusicCardAlbumSongHolder$TrackWrapper:%s,%s", LIZ());
    }

    public C2196491Ar6(int i, Track track) {
        Intrinsics.checkNotNullParameter(track, "track");
        this.LIZ = track;
        this.LIZIZ = i;
    }
}
