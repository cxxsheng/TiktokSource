package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.apibean.SongListInfo;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Aq2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2195831Aq2 {
    public final SongListInfo LIZ;
    public final String LIZIZ;
    public final String LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2195831Aq2)) {
            return false;
        }
        C2195831Aq2 c2195831Aq2 = (C2195831Aq2) obj;
        return Intrinsics.areEqual(this.LIZ, c2195831Aq2.LIZ) && Intrinsics.areEqual(this.LIZIZ, c2195831Aq2.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c2195831Aq2.LIZJ);
    }

    public final int hashCode() {
        SongListInfo songListInfo = this.LIZ;
        int iHashCode = (songListInfo == null ? 0 : songListInfo.hashCode()) * 31;
        String str = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZJ;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MusicCardListenLaterHeadData(songListInfo=");
        sb.append(this.LIZ);
        sb.append(", totalText=");
        sb.append(this.LIZIZ);
        sb.append(", defaultText=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C2195831Aq2(SongListInfo songListInfo, String str, String str2) {
        this.LIZ = songListInfo;
        this.LIZIZ = str;
        this.LIZJ = str2;
    }
}
