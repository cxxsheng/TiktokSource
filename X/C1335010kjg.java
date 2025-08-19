package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.ugc.aweme.TrendsMusicInfo;
import com.ss.ugc.aweme.UnifiedMusicGroupStruct;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0kjg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1335010kjg {
    public final Music LIZ;
    public final TrendsMusicInfo LIZIZ;
    public final UnifiedMusicGroupStruct LIZJ;

    /* JADX WARN: Multi-variable type inference failed */
    public C1335010kjg() {
        this((Music) null, (UnifiedMusicGroupStruct) (0 == true ? 1 : 0), 7);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1335010kjg)) {
            return false;
        }
        C1335010kjg c1335010kjg = (C1335010kjg) obj;
        return Intrinsics.areEqual(this.LIZ, c1335010kjg.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1335010kjg.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1335010kjg.LIZJ);
    }

    public final int hashCode() {
        Music music = this.LIZ;
        int iHashCode = (music == null ? 0 : music.hashCode()) * 31;
        TrendsMusicInfo trendsMusicInfo = this.LIZIZ;
        int iHashCode2 = (iHashCode + (trendsMusicInfo == null ? 0 : trendsMusicInfo.hashCode())) * 31;
        UnifiedMusicGroupStruct unifiedMusicGroupStruct = this.LIZJ;
        return iHashCode2 + (unifiedMusicGroupStruct != null ? unifiedMusicGroupStruct.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MusicCardDetail(music=");
        sb.append(this.LIZ);
        sb.append(", trendsMusicInfo=");
        sb.append(this.LIZIZ);
        sb.append(", unifiedMusicGroupStruct=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1335010kjg(Music music, TrendsMusicInfo trendsMusicInfo, UnifiedMusicGroupStruct unifiedMusicGroupStruct) {
        this.LIZ = music;
        this.LIZIZ = trendsMusicInfo;
        this.LIZJ = unifiedMusicGroupStruct;
    }

    public /* synthetic */ C1335010kjg(Music music, UnifiedMusicGroupStruct unifiedMusicGroupStruct, int i) {
        this((i & 1) != 0 ? null : music, (TrendsMusicInfo) null, (i & 4) != 0 ? null : unifiedMusicGroupStruct);
    }
}
