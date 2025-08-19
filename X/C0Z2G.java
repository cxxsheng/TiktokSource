package X;

import com.ss.android.ugc.aweme.miniluna.idl.media.Track;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Z2G, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0Z2G {
    public final C898510Z6o LIZ;
    public final List<Track> LIZIZ;
    public final int LIZJ;
    public final int LIZLLL;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, Integer.valueOf(this.LIZJ), Integer.valueOf(this.LIZLLL)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0Z2G) {
            return CheckNpe.checkEqual(((C0Z2G) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SearchMusicCacheModelCachalot:%s,%s,%s,%s", LIZ());
    }

    public C0Z2G(C898510Z6o data, List<Track> trackList, int i, int i2) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(trackList, "trackList");
        this.LIZ = data;
        this.LIZIZ = trackList;
        this.LIZJ = i;
        this.LIZLLL = i2;
    }
}
