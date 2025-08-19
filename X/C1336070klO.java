package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.music.model.Music;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0klO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1336070klO {
    public final String LIZ;
    public final boolean LIZIZ;
    public final String LIZJ;
    public final Music LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1336070klO)) {
            return false;
        }
        C1336070klO c1336070klO = (C1336070klO) obj;
        return Intrinsics.areEqual(this.LIZ, c1336070klO.LIZ) && this.LIZIZ == c1336070klO.LIZIZ && Intrinsics.areEqual(this.LIZJ, c1336070klO.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1336070klO.LIZLLL);
    }

    public final int hashCode() {
        int iHashCode = ((this.LIZ.hashCode() * 31) + (this.LIZIZ ? 1231 : 1237)) * 31;
        String str = this.LIZJ;
        return ((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.LIZLLL.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ParamsMusic(collectMusicId=");
        sb.append(this.LIZ);
        sb.append(", isFavorite=");
        sb.append(this.LIZIZ);
        sb.append(", musicItemId=");
        sb.append(this.LIZJ);
        sb.append(", musicModel=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1336070klO(String collectMusicId, String str, Music musicModel) {
        Intrinsics.checkNotNullParameter(collectMusicId, "collectMusicId");
        Intrinsics.checkNotNullParameter(musicModel, "musicModel");
        this.LIZ = collectMusicId;
        this.LIZIZ = true;
        this.LIZJ = str;
        this.LIZLLL = musicModel;
    }
}
