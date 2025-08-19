package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0rGD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1585820rGD {
    public final String LIZ;
    public final long LIZIZ;
    public final long LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final Long LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1585820rGD)) {
            return false;
        }
        C1585820rGD c1585820rGD = (C1585820rGD) obj;
        return Intrinsics.areEqual(this.LIZ, c1585820rGD.LIZ) && this.LIZIZ == c1585820rGD.LIZIZ && this.LIZJ == c1585820rGD.LIZJ && Intrinsics.areEqual(this.LIZLLL, c1585820rGD.LIZLLL) && Intrinsics.areEqual(this.LJ, c1585820rGD.LJ) && Intrinsics.areEqual(this.LJFF, c1585820rGD.LJFF);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        long j = this.LIZIZ;
        int i = (iHashCode + ((int) (j ^ (j >>> 32)))) * 31;
        long j2 = this.LIZJ;
        int iHashCode2 = (((((i + ((int) (j2 ^ (j2 >>> 32)))) * 31) + this.LIZLLL.hashCode()) * 31) + this.LJ.hashCode()) * 31;
        Long l = this.LJFF;
        return iHashCode2 + (l == null ? 0 : l.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VideoPinContent(scene=");
        sb.append(this.LIZ);
        sb.append(", itemId=");
        sb.append(this.LIZIZ);
        sb.append(", msgId=");
        sb.append(this.LIZJ);
        sb.append(", nickname=");
        sb.append(this.LIZLLL);
        sb.append(", commenterId=");
        sb.append(this.LJ);
        sb.append(", videoPinId=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1585820rGD(long j, long j2, String nickname, String commenterId) {
        Intrinsics.checkNotNullParameter(nickname, "nickname");
        Intrinsics.checkNotNullParameter(commenterId, "commenterId");
        this.LIZ = "video_highlight";
        this.LIZIZ = j;
        this.LIZJ = j2;
        this.LIZLLL = nickname;
        this.LJ = commenterId;
        this.LJFF = null;
    }
}
