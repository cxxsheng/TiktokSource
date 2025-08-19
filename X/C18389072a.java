package X;

import com.bytedance.android.livesdkapi.depend.model.live.episode.Episode;
import com.bytedance.android.livesdkapi.depend.model.live.episode.ReplayListExtra;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.072a, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C18389072a {
    public final Episode LIZ;
    public final String LIZIZ;
    public final ReplayListExtra LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C18389072a)) {
            return false;
        }
        C18389072a c18389072a = (C18389072a) obj;
        return Intrinsics.areEqual(this.LIZ, c18389072a.LIZ) && Intrinsics.areEqual(this.LIZIZ, c18389072a.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c18389072a.LIZJ);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        String str = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        ReplayListExtra replayListExtra = this.LIZJ;
        return iHashCode2 + (replayListExtra != null ? replayListExtra.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("EpisodeWrapper(episode=");
        sb.append(this.LIZ);
        sb.append(", groupName=");
        sb.append(this.LIZIZ);
        sb.append(", extra=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C18389072a(Episode episode, String str, ReplayListExtra replayListExtra) {
        Intrinsics.checkNotNullParameter(episode, "episode");
        this.LIZ = episode;
        this.LIZIZ = str;
        this.LIZJ = replayListExtra;
    }
}
