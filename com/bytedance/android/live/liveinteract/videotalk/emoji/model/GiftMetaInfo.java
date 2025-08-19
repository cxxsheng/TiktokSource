package com.bytedance.android.live.liveinteract.videotalk.emoji.model;

import X.C07Y1;
import X.C1637900scD;
import com.bytedance.android.livesdk.gift.model.ILiteGiftProtocol;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes8.dex */
public final class GiftMetaInfo {
    public final String LIZ;
    public final String LIZIZ;
    public List<String> LIZJ;
    public final int LIZLLL;
    public final boolean LJ;
    public final long LJFF;
    public final int LJI;
    public final String LJII;
    public final long LJIIIIZZ;
    public final String LJIIIZ;
    public final ILiteGiftProtocol LJIIJ;
    public final String LJIIJJI;
    public final C1637900scD LJIIL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GiftMetaInfo)) {
            return false;
        }
        GiftMetaInfo giftMetaInfo = (GiftMetaInfo) obj;
        return Intrinsics.areEqual(this.LIZ, giftMetaInfo.LIZ) && Intrinsics.areEqual(this.LIZIZ, giftMetaInfo.LIZIZ) && Intrinsics.areEqual(this.LIZJ, giftMetaInfo.LIZJ) && this.LIZLLL == giftMetaInfo.LIZLLL && this.LJ == giftMetaInfo.LJ && this.LJFF == giftMetaInfo.LJFF && this.LJI == giftMetaInfo.LJI && Intrinsics.areEqual(this.LJII, giftMetaInfo.LJII) && this.LJIIIIZZ == giftMetaInfo.LJIIIIZZ && Intrinsics.areEqual(this.LJIIIZ, giftMetaInfo.LJIIIZ) && Intrinsics.areEqual(this.LJIIJ, giftMetaInfo.LJIIJ) && Intrinsics.areEqual(this.LJIIJJI, giftMetaInfo.LJIIJJI) && Intrinsics.areEqual(this.LJIIL, giftMetaInfo.LJIIL);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        String str = this.LIZIZ;
        int iHashCode2 = (((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.LIZJ.hashCode()) * 31) + this.LIZLLL) * 31;
        int i = this.LJ ? 1231 : 1237;
        long j = this.LJFF;
        int i2 = (((((iHashCode2 + i) * 31) + ((int) (j ^ (j >>> 32)))) * 31) + this.LJI) * 31;
        String str2 = this.LJII;
        int iHashCode3 = str2 == null ? 0 : str2.hashCode();
        long j2 = this.LJIIIIZZ;
        int i3 = (((i2 + iHashCode3) * 31) + ((int) (j2 ^ (j2 >>> 32)))) * 31;
        String str3 = this.LJIIIZ;
        int iHashCode4 = (i3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        ILiteGiftProtocol iLiteGiftProtocol = this.LJIIJ;
        int iHashCode5 = (iHashCode4 + (iLiteGiftProtocol == null ? 0 : iLiteGiftProtocol.hashCode())) * 31;
        String str4 = this.LJIIJJI;
        int iHashCode6 = (iHashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31;
        C1637900scD c1637900scD = this.LJIIL;
        return iHashCode6 + (c1637900scD != null ? c1637900scD.hashCode() : 0);
    }

    public final ILiteGiftProtocol getGift() {
        return this.LJIIJ;
    }

    public final List<String> getReceiverUids() {
        return this.LIZJ;
    }

    public final String getSchema() {
        return this.LJIIIZ;
    }

    public final String getScript() {
        return this.LJIIJJI;
    }

    public final String getSenderUid() {
        return this.LIZIZ;
    }

    public final String getGiftEngineType() {
        boolean z;
        boolean z2;
        String str = this.LJIIIZ;
        boolean z3 = false;
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        boolean z4 = !z;
        String str2 = this.LJIIJJI;
        if (str2 != null && str2.length() != 0) {
            z2 = false;
        } else {
            z2 = true;
        }
        boolean z5 = !z2;
        String str3 = this.LJII;
        if (str3 == null || str3.length() == 0) {
            z3 = true;
        }
        boolean z6 = !z3;
        if (z4) {
            if (z5 || z6) {
                String str4 = this.LJIIIZ;
                Intrinsics.checkNotNull(str4);
                String strLIZ = new C07Y1(str4).LIZLLL("url").LIZ("engine_type");
                if (Intrinsics.areEqual(strLIZ, "amaz")) {
                    return "lynx-amaz";
                }
                if (Intrinsics.areEqual(strLIZ, "sar")) {
                    return "lynx-sar";
                }
                return "other";
            }
            return "filament";
        }
        if (z6) {
            if (this.LIZLLL == 2) {
                return "normal-big";
            }
            return LiveAudienceAvatarConfig.DEFAULT;
        }
        return "filament";
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("id:");
        sb.append(this.LIZ);
        sb.append(",type:");
        sb.append(this.LIZLLL);
        sb.append(",isFirst:");
        sb.append(this.LJ);
        sb.append(",micAnimIndex:");
        sb.append(this.LJI);
        sb.append(",scriptRelPath:");
        sb.append(this.LJII);
        sb.append(",duration:");
        sb.append(this.LJIIIIZZ);
        return StringBuilderCache.release(sb);
    }

    public final void setReceiverUids(List<String> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.LIZJ = list;
    }

    public final String getGiftRole(String curUserId) {
        Intrinsics.checkNotNullParameter(curUserId, "curUserId");
        boolean zAreEqual = Intrinsics.areEqual(curUserId, this.LIZIZ);
        boolean zContains = this.LIZJ.contains(curUserId);
        if (zAreEqual) {
            return "pay_master";
        }
        if (zContains) {
            return "receiver";
        }
        return "audience";
    }

    public GiftMetaInfo(String animationId, String str, List<String> receiverUids, int i, boolean z, long j, int i2, String str2, long j2, String str3, ILiteGiftProtocol iLiteGiftProtocol, String str4, C1637900scD c1637900scD) {
        Intrinsics.checkNotNullParameter(animationId, "animationId");
        Intrinsics.checkNotNullParameter(receiverUids, "receiverUids");
        this.LIZ = animationId;
        this.LIZIZ = str;
        this.LIZJ = receiverUids;
        this.LIZLLL = i;
        this.LJ = z;
        this.LJFF = j;
        this.LJI = i2;
        this.LJII = str2;
        this.LJIIIIZZ = j2;
        this.LJIIIZ = str3;
        this.LJIIJ = iLiteGiftProtocol;
        this.LJIIJJI = str4;
        this.LJIIL = c1637900scD;
    }
}
