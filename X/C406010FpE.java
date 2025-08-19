package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.shortvideo.model.MusicModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0FpE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C406010FpE {
    public final MusicModel LIZ;
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C406010FpE)) {
            return false;
        }
        C406010FpE c406010FpE = (C406010FpE) obj;
        return Intrinsics.areEqual(this.LIZ, c406010FpE.LIZ) && Intrinsics.areEqual(this.LIZIZ, c406010FpE.LIZIZ);
    }

    public final int hashCode() {
        MusicModel musicModel = this.LIZ;
        int iHashCode = (musicModel == null ? 0 : musicModel.hashCode()) * 31;
        String str = this.LIZIZ;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PreMusicData(preMusicModel=");
        sb.append(this.LIZ);
        sb.append(", preMusicFile=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C406010FpE() {
        this(null, null);
    }

    public C406010FpE(MusicModel musicModel, String str) {
        this.LIZ = musicModel;
        this.LIZIZ = str;
    }
}
