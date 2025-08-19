package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.dsp.playerservice.datasource.MDLunaDataSource;
import com.ss.android.ugc.aweme.player.player.PlaybackState;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1AoG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2194731AoG {
    public final MDLunaDataSource LIZ;
    public final int LIZIZ;
    public PlaybackState LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2194731AoG)) {
            return false;
        }
        C2194731AoG c2194731AoG = (C2194731AoG) obj;
        return Intrinsics.areEqual(this.LIZ, c2194731AoG.LIZ) && this.LIZIZ == c2194731AoG.LIZIZ && this.LIZJ == c2194731AoG.LIZJ;
    }

    public final int hashCode() {
        int iHashCode = ((this.LIZ.hashCode() * 31) + this.LIZIZ) * 31;
        PlaybackState playbackState = this.LIZJ;
        return iHashCode + (playbackState == null ? 0 : playbackState.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LunaDataSourceWrapper(dataSource=");
        sb.append(this.LIZ);
        sb.append(", index=");
        sb.append(this.LIZIZ);
        sb.append(", playStatus=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C2194731AoG(MDLunaDataSource dataSource, int i, PlaybackState playbackState) {
        Intrinsics.checkNotNullParameter(dataSource, "dataSource");
        this.LIZ = dataSource;
        this.LIZIZ = i;
        this.LIZJ = playbackState;
    }
}
