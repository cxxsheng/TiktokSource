package X;

import com.bytedance.android.live.revlink.impl.control.launchcontext.PkAnchorLaunchType;
import com.bytedance.android.livesdk.link.model.IAnchorLayoutInfo;
import com.bytedance.android.livesdk.link.model.IBattleAttachedInfo;
import com.bytedance.android.livesdk.link.model.IClientAttachedInfo;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16iW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20892516iW implements InterfaceC20895316iy {
    public final long LIZ;
    public final String LIZIZ;
    public final PkAnchorLaunchType LIZJ;
    public final IClientAttachedInfo LIZLLL;
    public final IBattleAttachedInfo LJ;
    public final IAnchorLayoutInfo LJFF;
    public final String LJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C20892516iW)) {
            return false;
        }
        C20892516iW c20892516iW = (C20892516iW) obj;
        return this.LIZ == c20892516iW.LIZ && Intrinsics.areEqual(this.LIZIZ, c20892516iW.LIZIZ) && this.LIZJ == c20892516iW.LIZJ && Intrinsics.areEqual(this.LIZLLL, c20892516iW.LIZLLL) && Intrinsics.areEqual(this.LJ, c20892516iW.LJ) && Intrinsics.areEqual(this.LJFF, c20892516iW.LJFF) && Intrinsics.areEqual(this.LJI, c20892516iW.LJI);
    }

    public final int hashCode() {
        long j = this.LIZ;
        int i = ((int) (j ^ (j >>> 32))) * 31;
        String str = this.LIZIZ;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        PkAnchorLaunchType pkAnchorLaunchType = this.LIZJ;
        int iHashCode2 = (iHashCode + (pkAnchorLaunchType == null ? 0 : pkAnchorLaunchType.hashCode())) * 31;
        IClientAttachedInfo iClientAttachedInfo = this.LIZLLL;
        int iHashCode3 = (iHashCode2 + (iClientAttachedInfo == null ? 0 : iClientAttachedInfo.hashCode())) * 31;
        IBattleAttachedInfo iBattleAttachedInfo = this.LJ;
        int iHashCode4 = (iHashCode3 + (iBattleAttachedInfo == null ? 0 : iBattleAttachedInfo.hashCode())) * 31;
        IAnchorLayoutInfo iAnchorLayoutInfo = this.LJFF;
        int iHashCode5 = (iHashCode4 + (iAnchorLayoutInfo == null ? 0 : iAnchorLayoutInfo.hashCode())) * 31;
        String str2 = this.LJI;
        return iHashCode5 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PkAnchorLaunchContext(channelID=");
        sb.append(this.LIZ);
        sb.append(", guestUid=");
        sb.append(this.LIZIZ);
        sb.append(", launchType=");
        sb.append(this.LIZJ);
        sb.append(", clientAttachedInfo=");
        sb.append(this.LIZLLL);
        sb.append(", battleAttachedInfo=");
        sb.append(this.LJ);
        sb.append(", layoutInfo=");
        sb.append(this.LJFF);
        sb.append(", eventTrackingInfo=");
        sb.append(this.LJI);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // X.InterfaceC20895216ix
    public final String LIZ() {
        return this.LIZIZ;
    }

    public C20892516iW(long j, String str, PkAnchorLaunchType pkAnchorLaunchType, IClientAttachedInfo iClientAttachedInfo, IBattleAttachedInfo iBattleAttachedInfo, IAnchorLayoutInfo iAnchorLayoutInfo, String str2, int i) {
        pkAnchorLaunchType = (i & 4) != 0 ? null : pkAnchorLaunchType;
        iClientAttachedInfo = (i & 8) != 0 ? null : iClientAttachedInfo;
        iBattleAttachedInfo = (i & 16) != 0 ? null : iBattleAttachedInfo;
        iAnchorLayoutInfo = (i & 32) != 0 ? null : iAnchorLayoutInfo;
        str2 = (i & 64) != 0 ? null : str2;
        this.LIZ = j;
        this.LIZIZ = str;
        this.LIZJ = pkAnchorLaunchType;
        this.LIZLLL = iClientAttachedInfo;
        this.LJ = iBattleAttachedInfo;
        this.LJFF = iAnchorLayoutInfo;
        this.LJI = str2;
    }
}
