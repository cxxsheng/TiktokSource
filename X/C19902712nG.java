package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.12nG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C19902712nG {
    public final String LIZ;
    public final List<String> LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C19902712nG) {
            return CheckNpe.checkEqual(((C19902712nG) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("PlaylistSongRemovedEvent:%s,%s", LIZ());
    }

    public C19902712nG(String playlistId, List<String> mediaIdList) {
        Intrinsics.checkNotNullParameter(playlistId, "playlistId");
        Intrinsics.checkNotNullParameter(mediaIdList, "mediaIdList");
        this.LIZ = playlistId;
        this.LIZIZ = mediaIdList;
    }
}
