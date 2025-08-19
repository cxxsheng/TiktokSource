package X;

import com.bytedance.android.livesdkapi.depend.model.live.linker.MultiChannelInfo;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17Go, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21043917Go {
    public final long LIZ;
    public final int LIZIZ;
    public final String LIZJ;
    public final int LIZLLL;
    public final String LJ;
    public final MultiChannelInfo LJFF;
    public final String LJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C21043917Go)) {
            return false;
        }
        C21043917Go c21043917Go = (C21043917Go) obj;
        return this.LIZ == c21043917Go.LIZ && this.LIZIZ == c21043917Go.LIZIZ && Intrinsics.areEqual(this.LIZJ, c21043917Go.LIZJ) && this.LIZLLL == c21043917Go.LIZLLL && Intrinsics.areEqual(this.LJ, c21043917Go.LJ) && Intrinsics.areEqual(this.LJFF, c21043917Go.LJFF) && Intrinsics.areEqual(this.LJI, c21043917Go.LJI);
    }

    public final int hashCode() {
        long j = this.LIZ;
        int iHashCode = ((((((((((int) (j ^ (j >>> 32))) * 31) + this.LIZIZ) * 31) + this.LIZJ.hashCode()) * 31) + this.LIZLLL) * 31) + this.LJ.hashCode()) * 31;
        MultiChannelInfo multiChannelInfo = this.LJFF;
        int iHashCode2 = (iHashCode + (multiChannelInfo == null ? 0 : multiChannelInfo.hashCode())) * 31;
        String str = this.LJI;
        return iHashCode2 + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MediaMultiLinkLaunchParameters(channelID=");
        sb.append(this.LIZ);
        sb.append(", matchType=");
        sb.append(this.LIZIZ);
        sb.append(", linkerID=");
        sb.append(this.LIZJ);
        sb.append(", inviteType=");
        sb.append(this.LIZLLL);
        sb.append(", inviteeList=");
        sb.append(this.LJ);
        sb.append(", multiChannelInfo=");
        sb.append(this.LJFF);
        sb.append(", rtcInfo=");
        sb.append(this.LJI);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C21043917Go(C21043817Gn c21043817Gn) {
        long j = c21043817Gn.LIZ;
        int i = c21043817Gn.LIZIZ;
        String linkerID = c21043817Gn.LJI;
        int i2 = c21043817Gn.LJ;
        String inviteeList = c21043817Gn.LJFF;
        MultiChannelInfo multiChannelInfo = c21043817Gn.LIZLLL;
        String str = c21043817Gn.LJII;
        Intrinsics.checkNotNullParameter(linkerID, "linkerID");
        Intrinsics.checkNotNullParameter(inviteeList, "inviteeList");
        this.LIZ = j;
        this.LIZIZ = i;
        this.LIZJ = linkerID;
        this.LIZLLL = i2;
        this.LJ = inviteeList;
        this.LJFF = multiChannelInfo;
        this.LJI = str;
    }
}
