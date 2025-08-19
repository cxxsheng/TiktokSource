package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0l14, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1345790l14 {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final Long LIZLLL;
    public final boolean LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1345790l14)) {
            return false;
        }
        C1345790l14 c1345790l14 = (C1345790l14) obj;
        return Intrinsics.areEqual(this.LIZ, c1345790l14.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1345790l14.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1345790l14.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1345790l14.LIZLLL) && this.LJ == c1345790l14.LJ;
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Long l = this.LIZLLL;
        return ((iHashCode3 + (l != null ? l.hashCode() : 0)) * 31) + (this.LJ ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GuideUseLunaDialogV2AppendPlaylistConfig(title=");
        sb.append(this.LIZ);
        sb.append(", titleDefault=");
        sb.append(this.LIZIZ);
        sb.append(", subTitle=");
        sb.append(this.LIZJ);
        sb.append(", playlistSongCnt=");
        sb.append(this.LIZLLL);
        sb.append(", isCollectedBefore=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1345790l14() {
        this(null, "已加入我的歌单", null, "抖音添加的歌曲，可以在汽水音乐听完整版", false);
    }

    public C1345790l14(Long l, String str, String str2, String str3, boolean z) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = l;
        this.LJ = z;
    }
}
