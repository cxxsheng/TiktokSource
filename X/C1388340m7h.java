package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.music.model.Music;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0m7h, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1388340m7h {
    public final String LIZ;
    public final Music LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1388340m7h)) {
            return false;
        }
        C1388340m7h c1388340m7h = (C1388340m7h) obj;
        return Intrinsics.areEqual(this.LIZ, c1388340m7h.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1388340m7h.LIZIZ);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        Music music = this.LIZIZ;
        return iHashCode + (music == null ? 0 : music.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SynthesizeResult(outputVideoPath=");
        sb.append(this.LIZ);
        sb.append(", music=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1388340m7h(String outputVideoPath, Music music) {
        Intrinsics.checkNotNullParameter(outputVideoPath, "outputVideoPath");
        this.LIZ = outputVideoPath;
        this.LIZIZ = music;
    }
}
