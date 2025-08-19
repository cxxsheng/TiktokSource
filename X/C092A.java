package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.ugc.aweme.EpisodeInfoStructNew;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.092A, reason: invalid class name */
/* loaded from: classes45.dex */
public final class C092A {
    public final int LIZ;
    public final EpisodeInfoStructNew LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C092A)) {
            return false;
        }
        C092A c092a = (C092A) obj;
        return this.LIZ == c092a.LIZ && Intrinsics.areEqual(this.LIZIZ, c092a.LIZIZ);
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        EpisodeInfoStructNew episodeInfoStructNew = this.LIZIZ;
        return i + (episodeInfoStructNew == null ? 0 : episodeInfoStructNew.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("EpisodeData(viewType=");
        sb.append(this.LIZ);
        sb.append(", episodeData=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C092A() {
        this(0, null);
    }

    public C092A(int i, EpisodeInfoStructNew episodeInfoStructNew) {
        this.LIZ = i;
        this.LIZIZ = episodeInfoStructNew;
    }
}
