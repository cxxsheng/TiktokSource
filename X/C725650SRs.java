package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.tools.infini.core.audio.PlayMusicType;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0SRs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C725650SRs {
    public final PlayMusicType LIZ;
    public final C723090SHw LIZIZ;
    public final boolean LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C725650SRs)) {
            return false;
        }
        C725650SRs c725650SRs = (C725650SRs) obj;
        return Intrinsics.areEqual(this.LIZ, c725650SRs.LIZ) && Intrinsics.areEqual(this.LIZIZ, c725650SRs.LIZIZ) && this.LIZJ == c725650SRs.LIZJ;
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        C723090SHw c723090SHw = this.LIZIZ;
        return ((iHashCode + (c723090SHw == null ? 0 : c723090SHw.hashCode())) * 31) + (this.LIZJ ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PlayMusicOp(type=");
        sb.append(this.LIZ);
        sb.append(", musicInfo=");
        sb.append(this.LIZIZ);
        sb.append(", isResetPlayTime=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C725650SRs(PlayMusicType type, C723090SHw c723090SHw, boolean z) {
        Intrinsics.checkNotNullParameter(type, "type");
        this.LIZ = type;
        this.LIZIZ = c723090SHw;
        this.LIZJ = z;
    }
}
