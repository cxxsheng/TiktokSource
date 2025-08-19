package X;

import com.bytedance.android.live.revlink.impl.pk.service.IPkAudienceLoadService;
import com.bytedance.android.livesdk.link.model.ILinkMicBattleMessage;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16iR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20892016iR implements InterfaceC20895416iz {
    public final long LIZ;
    public final String LIZIZ;
    public final IPkAudienceLoadService.LoadType LIZJ;
    public final long LIZLLL;
    public final int LJ;
    public final long LJFF;
    public final int LJI;
    public final ILinkMicBattleMessage LJII;
    public final String LJIIIIZZ;
    public final long LJIIIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C20892016iR)) {
            return false;
        }
        C20892016iR c20892016iR = (C20892016iR) obj;
        return this.LIZ == c20892016iR.LIZ && Intrinsics.areEqual(this.LIZIZ, c20892016iR.LIZIZ) && this.LIZJ == c20892016iR.LIZJ && this.LIZLLL == c20892016iR.LIZLLL && this.LJ == c20892016iR.LJ && this.LJFF == c20892016iR.LJFF && this.LJI == c20892016iR.LJI && Intrinsics.areEqual(this.LJII, c20892016iR.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c20892016iR.LJIIIIZZ) && this.LJIIIZ == c20892016iR.LJIIIZ;
    }

    public final int hashCode() {
        long j = this.LIZ;
        int i = ((int) (j ^ (j >>> 32))) * 31;
        String str = this.LIZIZ;
        int iHashCode = (((i + (str == null ? 0 : str.hashCode())) * 31) + this.LIZJ.hashCode()) * 31;
        long j2 = this.LIZLLL;
        int i2 = (((iHashCode + ((int) (j2 ^ (j2 >>> 32)))) * 31) + this.LJ) * 31;
        long j3 = this.LJFF;
        int i3 = (((i2 + ((int) (j3 ^ (j3 >>> 32)))) * 31) + this.LJI) * 31;
        ILinkMicBattleMessage iLinkMicBattleMessage = this.LJII;
        int iHashCode2 = (i3 + (iLinkMicBattleMessage == null ? 0 : iLinkMicBattleMessage.hashCode())) * 31;
        String str2 = this.LJIIIIZZ;
        int iHashCode3 = str2 != null ? str2.hashCode() : 0;
        long j4 = this.LJIIIZ;
        return ((iHashCode2 + iHashCode3) * 31) + ((int) ((j4 >>> 32) ^ j4));
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PkAudienceLaunchContext(channelID=");
        sb.append(this.LIZ);
        sb.append(", guestUid=");
        sb.append(this.LIZIZ);
        sb.append(", loadType=");
        sb.append(this.LIZJ);
        sb.append(", pkId=");
        sb.append(this.LIZLLL);
        sb.append(", duration=");
        sb.append(this.LJ);
        sb.append(", startTimeMs=");
        sb.append(this.LJFF);
        sb.append(", matchType=");
        sb.append(this.LJI);
        sb.append(", openBattleMessage=");
        sb.append(this.LJII);
        sb.append(", rawSei=");
        sb.append(this.LJIIIIZZ);
        sb.append(", startLoadBeginTimeMs=");
        sb.append(this.LJIIIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // X.InterfaceC20895216ix
    public final String LIZ() {
        return this.LIZIZ;
    }

    public C20892016iR(long j, String str, IPkAudienceLoadService.LoadType loadType, long j2, int i, long j3, int i2, ILinkMicBattleMessage iLinkMicBattleMessage, String str2, long j4, int i3) {
        int i4 = i2;
        ILinkMicBattleMessage iLinkMicBattleMessage2 = iLinkMicBattleMessage;
        j3 = (i3 & 32) != 0 ? 0L : j3;
        i4 = (i3 & 64) != 0 ? 0 : i4;
        iLinkMicBattleMessage2 = (i3 & 128) != 0 ? null : iLinkMicBattleMessage2;
        String str3 = (i3 & 256) == 0 ? str2 : null;
        long j5 = (i3 & 512) == 0 ? j4 : 0L;
        Intrinsics.checkNotNullParameter(loadType, "loadType");
        this.LIZ = j;
        this.LIZIZ = str;
        this.LIZJ = loadType;
        this.LIZLLL = j2;
        this.LJ = i;
        this.LJFF = j3;
        this.LJI = i4;
        this.LJII = iLinkMicBattleMessage2;
        this.LJIIIIZZ = str3;
        this.LJIIIZ = j5;
    }
}
