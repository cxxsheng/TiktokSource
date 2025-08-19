package X;

import com.ss.android.ugc.aweme.discover.model.SearchMusic;
import com.ss.android.ugc.aweme.discover.model.SearchMusicList;
import com.ss.android.ugc.aweme.miniluna.idl.media.Track;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Z21, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0Z21 {
    public final SearchMusicList LIZ;
    public final List<SearchMusic> LIZIZ;
    public final List<Track> LIZJ;
    public final Pair<Integer, Integer> LIZLLL;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0Z21) {
            return CheckNpe.checkEqual(((C0Z21) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SearchMusicCacheModel:%s,%s,%s,%s", LIZ());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C0Z21(SearchMusicList data, List<? extends SearchMusic> list, List<Track> trackList, Pair<Integer, Integer> scrollInfo) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(list, "list");
        Intrinsics.checkNotNullParameter(trackList, "trackList");
        Intrinsics.checkNotNullParameter(scrollInfo, "scrollInfo");
        this.LIZ = data;
        this.LIZIZ = list;
        this.LIZJ = trackList;
        this.LIZLLL = scrollInfo;
    }
}
