package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.music.new_model.MusicBuzModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1DQJ, reason: invalid class name */
/* loaded from: classes44.dex */
public final class C1DQJ {
    public final MusicBuzModel LIZ;
    public final int LIZIZ;
    public final boolean LIZJ = true;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1DQJ)) {
            return false;
        }
        C1DQJ c1dqj = (C1DQJ) obj;
        return Intrinsics.areEqual(this.LIZ, c1dqj.LIZ) && this.LIZIZ == c1dqj.LIZIZ && this.LIZJ == c1dqj.LIZJ;
    }

    public final int hashCode() {
        MusicBuzModel musicBuzModel = this.LIZ;
        return ((((musicBuzModel == null ? 0 : musicBuzModel.hashCode()) * 31) + this.LIZIZ) * 31) + (this.LIZJ ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PlayMusicInfo(musicModel=");
        sb.append(this.LIZ);
        sb.append(", pageType=");
        sb.append(this.LIZIZ);
        sb.append(", isLoop=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1DQJ(int i, MusicBuzModel musicBuzModel) {
        this.LIZ = musicBuzModel;
        this.LIZIZ = i;
    }
}
