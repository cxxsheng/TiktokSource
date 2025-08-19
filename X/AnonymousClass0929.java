package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.ugc.aweme.EpisodeInfoStructNew;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0929, reason: invalid class name */
/* loaded from: classes45.dex */
public final class AnonymousClass0929 {
    public final int LIZ;
    public final EpisodeInfoStructNew LIZIZ;
    public boolean LIZJ;

    public AnonymousClass0929() {
        this(0, null, 7);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AnonymousClass0929)) {
            return false;
        }
        AnonymousClass0929 anonymousClass0929 = (AnonymousClass0929) obj;
        return this.LIZ == anonymousClass0929.LIZ && Intrinsics.areEqual(this.LIZIZ, anonymousClass0929.LIZIZ) && this.LIZJ == anonymousClass0929.LIZJ;
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        EpisodeInfoStructNew episodeInfoStructNew = this.LIZIZ;
        return ((i + (episodeInfoStructNew == null ? 0 : episodeInfoStructNew.hashCode())) * 31) + (this.LIZJ ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("EpisodeData(viewType=");
        sb.append(this.LIZ);
        sb.append(", episodeData=");
        sb.append(this.LIZIZ);
        sb.append(", hasSentMob=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public AnonymousClass0929(int i, EpisodeInfoStructNew episodeInfoStructNew, int i2) {
        i = (i2 & 1) != 0 ? 0 : i;
        episodeInfoStructNew = (i2 & 2) != 0 ? null : episodeInfoStructNew;
        this.LIZ = i;
        this.LIZIZ = episodeInfoStructNew;
        this.LIZJ = false;
    }
}
