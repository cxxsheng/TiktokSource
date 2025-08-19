package X;

import com.bytedance.android.livesdkapi.depend.model.live.linker.LinkerKickOutContent;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16yL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20990616yL {
    public final int LIZ;
    public final long LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final LinkerKickOutContent.KickOutSource LJFF;
    public final long LJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C20990616yL)) {
            return false;
        }
        C20990616yL c20990616yL = (C20990616yL) obj;
        return this.LIZ == c20990616yL.LIZ && this.LIZIZ == c20990616yL.LIZIZ && Intrinsics.areEqual(this.LIZJ, c20990616yL.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c20990616yL.LIZLLL) && Intrinsics.areEqual(this.LJ, c20990616yL.LJ) && this.LJFF == c20990616yL.LJFF && this.LJI == c20990616yL.LJI;
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        long j = this.LIZIZ;
        int i2 = (i + ((int) (j ^ (j >>> 32)))) * 31;
        String str = this.LIZJ;
        int iHashCode = (i2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZLLL;
        int iHashCode2 = (((((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31) + this.LJ.hashCode()) * 31) + this.LJFF.hashCode()) * 31;
        long j2 = this.LJI;
        return iHashCode2 + ((int) (j2 ^ (j2 >>> 32)));
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("KickOutParams(scene=");
        sb.append(this.LIZ);
        sb.append(", channelId=");
        sb.append(this.LIZIZ);
        sb.append(", toUserId=");
        sb.append(this.LIZJ);
        sb.append(", secToUserId=");
        sb.append(this.LIZLLL);
        sb.append(", reqSrc=");
        sb.append(this.LJ);
        sb.append(", kickOutSource=");
        sb.append(this.LJFF);
        sb.append(", toRoomId=");
        sb.append(this.LJI);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public /* synthetic */ C20990616yL(int i, long j, String str, String str2, String str3, LinkerKickOutContent.KickOutSource kickOutSource, int i2) {
        this(i, j, str, str2, str3, (i2 & 32) != 0 ? LinkerKickOutContent.KickOutSource.General : kickOutSource, 0L);
    }

    public C20990616yL(int i, long j, String str, String str2, String reqSrc, LinkerKickOutContent.KickOutSource kickOutSource, long j2) {
        Intrinsics.checkNotNullParameter(reqSrc, "reqSrc");
        Intrinsics.checkNotNullParameter(kickOutSource, "kickOutSource");
        this.LIZ = i;
        this.LIZIZ = j;
        this.LIZJ = str;
        this.LIZLLL = str2;
        this.LJ = reqSrc;
        this.LJFF = kickOutSource;
        this.LJI = j2;
    }
}
