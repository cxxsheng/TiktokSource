package X;

import com.ss.android.ugc.aweme.apibean.SongListInfo;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Adl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2188221Adl {
    public final SongListInfo LIZ;
    public final String LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C2188221Adl) {
            return CheckNpe.checkEqual(((C2188221Adl) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("PublishPlaylistSelectEvent:%s,%s", LIZ());
    }

    public C2188221Adl(SongListInfo songListInfo) {
        Intrinsics.checkNotNullParameter(songListInfo, "songListInfo");
        this.LIZ = songListInfo;
        this.LIZIZ = "playlist_detail";
    }
}
