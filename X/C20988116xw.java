package X;

import com.bytedance.android.livesdkapi.depend.model.live.linker.LinkerInviteContent;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16xw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20988116xw {
    public final int LIZ;
    public final long LIZIZ;
    public final int LIZJ;
    public final long LIZLLL;
    public final String LJ;
    public final String LJFF;
    public final LinkerInviteContent LJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C20988116xw)) {
            return false;
        }
        C20988116xw c20988116xw = (C20988116xw) obj;
        return this.LIZ == c20988116xw.LIZ && this.LIZIZ == c20988116xw.LIZIZ && this.LIZJ == c20988116xw.LIZJ && this.LIZLLL == c20988116xw.LIZLLL && Intrinsics.areEqual(this.LJ, c20988116xw.LJ) && Intrinsics.areEqual(this.LJFF, c20988116xw.LJFF) && Intrinsics.areEqual(this.LJI, c20988116xw.LJI);
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        long j = this.LIZIZ;
        int i2 = (((i + ((int) (j ^ (j >>> 32)))) * 31) + this.LIZJ) * 31;
        long j2 = this.LIZLLL;
        int iHashCode = (((i2 + ((int) (j2 ^ (j2 >>> 32)))) * 31) + this.LJ.hashCode()) * 31;
        String str = this.LJFF;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        LinkerInviteContent linkerInviteContent = this.LJI;
        return iHashCode2 + (linkerInviteContent != null ? linkerInviteContent.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PermitParams(scene=");
        sb.append(this.LIZ);
        sb.append(", channelId=");
        sb.append(this.LIZIZ);
        sb.append(", permitStatus=");
        sb.append(this.LIZJ);
        sb.append(", roomId=");
        sb.append(this.LIZLLL);
        sb.append(", applyUserId=");
        sb.append(this.LJ);
        sb.append(", applyAnchorSecId=");
        sb.append(this.LJFF);
        sb.append(", applyContent=");
        sb.append(this.LJI);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C20988116xw(int i, long j, int i2, long j2, String applyUserId, String str) {
        Intrinsics.checkNotNullParameter(applyUserId, "applyUserId");
        this.LIZ = i;
        this.LIZIZ = j;
        this.LIZJ = i2;
        this.LIZLLL = j2;
        this.LJ = applyUserId;
        this.LJFF = str;
        this.LJI = null;
    }
}
