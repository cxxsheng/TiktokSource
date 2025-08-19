package X;

import android.text.TextUtils;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.livesdk.gift.model.IGift;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.model.CardType;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.model.GiftPanelIconSource;
import com.huawei.updatesdk.service.appmgr.bean.a;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0syj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1651860syj {
    public final IGift LIZ;
    public final long LIZIZ;
    public final Pair<Integer, C1652300szR> LIZJ;
    public final long LIZLLL;
    public final boolean LJ;
    public final boolean LJFF;
    public final C1652130szA LJI;
    public final Long LJII;
    public final int LJIIIIZZ;
    public final int LJIIIZ;
    public final String LJIIJ;
    public final String LJIIJJI;
    public final String LJIIL;
    public final Boolean LJIILIIL;
    public final IImageModel LJIILJJIL;
    public final String LJIILL;
    public final GiftPanelIconSource LJIILLIIL;
    public Long LJIIZILJ;
    public final C966140b8j LJIJ;
    public final C1652330szU LJIJI;
    public final C1652180szF LJIJJ;
    public final CardType LJIJJLI;
    public final boolean LJIL;
    public C1645690som LJJ;
    public final boolean LJJI;
    public final C1645720sop LJJIFFI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1651860syj)) {
            return false;
        }
        C1651860syj c1651860syj = (C1651860syj) obj;
        return Intrinsics.areEqual(this.LIZ, c1651860syj.LIZ) && this.LIZIZ == c1651860syj.LIZIZ && Intrinsics.areEqual(this.LIZJ, c1651860syj.LIZJ) && this.LIZLLL == c1651860syj.LIZLLL && this.LJ == c1651860syj.LJ && this.LJFF == c1651860syj.LJFF && Intrinsics.areEqual(this.LJI, c1651860syj.LJI) && Intrinsics.areEqual(this.LJII, c1651860syj.LJII) && this.LJIIIIZZ == c1651860syj.LJIIIIZZ && this.LJIIIZ == c1651860syj.LJIIIZ && Intrinsics.areEqual(this.LJIIJ, c1651860syj.LJIIJ) && Intrinsics.areEqual(this.LJIIJJI, c1651860syj.LJIIJJI) && Intrinsics.areEqual(this.LJIIL, c1651860syj.LJIIL) && Intrinsics.areEqual(this.LJIILIIL, c1651860syj.LJIILIIL) && Intrinsics.areEqual(this.LJIILJJIL, c1651860syj.LJIILJJIL) && Intrinsics.areEqual(this.LJIILL, c1651860syj.LJIILL) && this.LJIILLIIL == c1651860syj.LJIILLIIL && Intrinsics.areEqual(this.LJIIZILJ, c1651860syj.LJIIZILJ) && Intrinsics.areEqual(this.LJIJ, c1651860syj.LJIJ) && Intrinsics.areEqual(this.LJIJI, c1651860syj.LJIJI) && Intrinsics.areEqual(this.LJIJJ, c1651860syj.LJIJJ) && this.LJIJJLI == c1651860syj.LJIJJLI && this.LJIL == c1651860syj.LJIL && Intrinsics.areEqual(this.LJJ, c1651860syj.LJJ) && this.LJJI == c1651860syj.LJJI && Intrinsics.areEqual(this.LJJIFFI, c1651860syj.LJJIFFI);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        long j = this.LIZIZ;
        int iHashCode2 = (((iHashCode + ((int) (j ^ (j >>> 32)))) * 31) + this.LIZJ.hashCode()) * 31;
        long j2 = this.LIZLLL;
        int iHashCode3 = (((((((iHashCode2 + ((int) (j2 ^ (j2 >>> 32)))) * 31) + (this.LJ ? 1231 : 1237)) * 31) + (this.LJFF ? 1231 : 1237)) * 31) + this.LJI.hashCode()) * 31;
        Long l = this.LJII;
        int iHashCode4 = (((((iHashCode3 + (l == null ? 0 : l.hashCode())) * 31) + this.LJIIIIZZ) * 31) + this.LJIIIZ) * 31;
        String str = this.LJIIJ;
        int iHashCode5 = (iHashCode4 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LJIIJJI;
        int iHashCode6 = (iHashCode5 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LJIIL;
        int iHashCode7 = (iHashCode6 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Boolean bool = this.LJIILIIL;
        int iHashCode8 = (iHashCode7 + (bool == null ? 0 : bool.hashCode())) * 31;
        IImageModel iImageModel = this.LJIILJJIL;
        int iHashCode9 = (((((iHashCode8 + (iImageModel == null ? 0 : iImageModel.hashCode())) * 31) + this.LJIILL.hashCode()) * 31) + this.LJIILLIIL.hashCode()) * 31;
        Long l2 = this.LJIIZILJ;
        int iHashCode10 = (iHashCode9 + (l2 == null ? 0 : l2.hashCode())) * 31;
        C966140b8j c966140b8j = this.LJIJ;
        int iHashCode11 = (((((((((iHashCode10 + (c966140b8j == null ? 0 : c966140b8j.hashCode())) * 31) + this.LJIJI.hashCode()) * 31) + this.LJIJJ.hashCode()) * 31) + this.LJIJJLI.hashCode()) * 31) + (this.LJIL ? 1231 : 1237)) * 31;
        C1645690som c1645690som = this.LJJ;
        int iHashCode12 = (((iHashCode11 + (c1645690som == null ? 0 : c1645690som.hashCode())) * 31) + (this.LJJI ? 1231 : 1237)) * 31;
        C1645720sop c1645720sop = this.LJJIFFI;
        return iHashCode12 + (c1645720sop != null ? c1645720sop.hashCode() : 0);
    }

    public final String toString() {
        return "DialogIconModel(gift=" + this.LIZ + ", id=" + this.LIZIZ + ", image=" + this.LIZJ + ", expireTimeIntervalSeconds=" + this.LIZLLL + ", isProp=" + this.LJ + ", isPropDummy=" + this.LJFF + ", propInfo=" + this.LJI + ", diamondCount=" + this.LJII + ", groupCount=" + this.LJIIIIZZ + ", groupIndex=" + this.LJIIIZ + ", bottomInfo=" + this.LJIIJ + ", unselectedMainText=" + this.LJIIJJI + ", unselectedSubText=" + this.LJIIL + ", unselectedLocked=" + this.LJIILIIL + ", giftIconImage=" + this.LJIILJJIL + ", giftPanelName=" + this.LJIILL + ", giftPanelIconSource=" + this.LJIILLIIL + ", giftRealDiamond=" + this.LJIIZILJ + ", giftBottomLabelInfo=" + this.LJIJ + ", diyShowIconInfo=" + this.LJIJI + ", cardInfo=" + this.LJIJJ + ", giftIconBuffType=" + this.LJIJJLI + ", shouldTouch=" + this.LJIL + ", panelLocationInfo=" + this.LJJ + ", forceInsertFromAi=" + this.LJJI + ", aiRecommendInfoModel=" + this.LJJIFFI + ')';
    }

    public final boolean LIZIZ() {
        return this.LJJI;
    }

    public final IGift LIZJ() {
        return this.LIZ;
    }

    public final long LIZLLL() {
        return this.LIZIZ;
    }

    public final C1652130szA LJ() {
        return this.LJI;
    }

    public final boolean LJFF() {
        return this.LJ;
    }

    public final void LJI(C1645690som c1645690som) {
        this.LJJ = c1645690som;
    }

    public static C1651860syj LIZ(C1651860syj c1651860syj, Pair pair, long j, int i, int i2, C1652180szF c1652180szF, int i3) {
        IGift gift;
        long j2;
        boolean z;
        boolean z2;
        C1652130szA propInfo;
        Long l;
        String str;
        String str2;
        String str3;
        Boolean bool;
        IImageModel iImageModel;
        String giftPanelName;
        GiftPanelIconSource giftPanelIconSource;
        Long l2;
        C966140b8j c966140b8j;
        C1652330szU diyShowIconInfo;
        CardType giftIconBuffType;
        boolean z3;
        C1645690som c1645690som;
        boolean z4;
        C1645720sop c1645720sop;
        int i4 = i2;
        C1652180szF cardInfo = c1652180szF;
        int i5 = i;
        long j3 = j;
        Pair pair2 = pair;
        if ((i3 & 1) != 0) {
            gift = c1651860syj.LIZ;
        } else {
            gift = null;
        }
        if ((i3 & 2) != 0) {
            j2 = c1651860syj.LIZIZ;
        } else {
            j2 = 0;
        }
        if ((i3 & 4) != 0) {
            pair2 = c1651860syj.LIZJ;
        }
        if ((i3 & 8) != 0) {
            j3 = c1651860syj.LIZLLL;
        }
        if ((i3 & 16) != 0) {
            z = c1651860syj.LJ;
        } else {
            z = false;
        }
        if ((i3 & 32) != 0) {
            z2 = c1651860syj.LJFF;
        } else {
            z2 = false;
        }
        if ((i3 & 64) != 0) {
            propInfo = c1651860syj.LJI;
        } else {
            propInfo = null;
        }
        if ((i3 & 128) != 0) {
            l = c1651860syj.LJII;
        } else {
            l = null;
        }
        if ((i3 & 256) != 0) {
            i5 = c1651860syj.LJIIIIZZ;
        }
        if ((i3 & 512) != 0) {
            i4 = c1651860syj.LJIIIZ;
        }
        if ((i3 & 1024) != 0) {
            str = c1651860syj.LJIIJ;
        } else {
            str = null;
        }
        if ((i3 & 2048) != 0) {
            str2 = c1651860syj.LJIIJJI;
        } else {
            str2 = null;
        }
        if ((i3 & 4096) != 0) {
            str3 = c1651860syj.LJIIL;
        } else {
            str3 = null;
        }
        if ((i3 & 8192) != 0) {
            bool = c1651860syj.LJIILIIL;
        } else {
            bool = null;
        }
        if ((i3 & 16384) != 0) {
            iImageModel = c1651860syj.LJIILJJIL;
        } else {
            iImageModel = null;
        }
        if ((32768 & i3) != 0) {
            giftPanelName = c1651860syj.LJIILL;
        } else {
            giftPanelName = null;
        }
        if ((65536 & i3) != 0) {
            giftPanelIconSource = c1651860syj.LJIILLIIL;
        } else {
            giftPanelIconSource = null;
        }
        if ((131072 & i3) != 0) {
            l2 = c1651860syj.LJIIZILJ;
        } else {
            l2 = null;
        }
        if ((262144 & i3) != 0) {
            c966140b8j = c1651860syj.LJIJ;
        } else {
            c966140b8j = null;
        }
        if ((524288 & i3) != 0) {
            diyShowIconInfo = c1651860syj.LJIJI;
        } else {
            diyShowIconInfo = null;
        }
        if ((1048576 & i3) != 0) {
            cardInfo = c1651860syj.LJIJJ;
        }
        if ((2097152 & i3) != 0) {
            giftIconBuffType = c1651860syj.LJIJJLI;
        } else {
            giftIconBuffType = null;
        }
        if ((4194304 & i3) != 0) {
            z3 = c1651860syj.LJIL;
        } else {
            z3 = false;
        }
        if ((8388608 & i3) != 0) {
            c1645690som = c1651860syj.LJJ;
        } else {
            c1645690som = null;
        }
        if ((16777216 & i3) != 0) {
            z4 = c1651860syj.LJJI;
        } else {
            z4 = false;
        }
        if ((i3 & a.PARSE_IS_REMOVABLE_PREINSTALLED_APK) != 0) {
            c1645720sop = c1651860syj.LJJIFFI;
        } else {
            c1645720sop = null;
        }
        Intrinsics.checkNotNullParameter(gift, "gift");
        Pair image = pair2;
        Intrinsics.checkNotNullParameter(image, "image");
        Intrinsics.checkNotNullParameter(propInfo, "propInfo");
        Intrinsics.checkNotNullParameter(giftPanelName, "giftPanelName");
        Intrinsics.checkNotNullParameter(giftPanelIconSource, "giftPanelIconSource");
        Intrinsics.checkNotNullParameter(diyShowIconInfo, "diyShowIconInfo");
        Intrinsics.checkNotNullParameter(cardInfo, "cardInfo");
        Intrinsics.checkNotNullParameter(giftIconBuffType, "giftIconBuffType");
        int i6 = i4;
        return new C1651860syj(gift, j2, pair2, j3, z, z2, propInfo, l, i5, i6, str, str2, str3, bool, iImageModel, giftPanelName, giftPanelIconSource, l2, c966140b8j, diyShowIconInfo, cardInfo, giftIconBuffType, z3, c1645690som, z4, c1645720sop);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C1651860syj(IGift iGift, long j, Pair pair, long j2, boolean z, boolean z2, C1652130szA c1652130szA, Long l, String str, String str2, Boolean bool, IImageModel iImageModel, String str3, GiftPanelIconSource giftPanelIconSource, C966140b8j c966140b8j, C1652330szU c1652330szU, C1652180szF c1652180szF, CardType cardType, boolean z3, C1645690som c1645690som, C1645720sop c1645720sop, int i) {
        int i2;
        int i3;
        String str4;
        Long l2;
        C2492009it giftUnselectedBottomInfo;
        long diamondCount;
        boolean z4 = z3;
        C1645690som c1645690som2 = c1645690som;
        CardType cardType2 = cardType;
        String name = str3;
        C1652330szU c1652330szU2 = c1652330szU;
        Long lValueOf = l;
        Boolean bool2 = bool;
        String str5 = str2;
        String str6 = str;
        C1652130szA c1652130szA2 = c1652130szA;
        IImageModel image = iImageModel;
        boolean z5 = z2;
        C1652180szF c1652180szF2 = c1652180szF;
        C966140b8j c966140b8j2 = c966140b8j;
        long giftEndingTime = j2;
        boolean z6 = z;
        Pair pair2 = pair;
        GiftPanelIconSource giftPanelIconSource2 = giftPanelIconSource;
        long id = (i & 2) != 0 ? iGift.getId() : j;
        pair2 = (i & 4) != 0 ? TuplesKt.to(-1, new C1652300szR(null, iGift.getImage(), null, null, 13)) : pair2;
        giftEndingTime = (i & 8) != 0 ? iGift.getGiftEndingTime() - ((System.currentTimeMillis() / 1000) - iGift.getNowTimeDiffSeconds()) : giftEndingTime;
        int i4 = 0;
        z6 = (i & 16) != 0 ? false : z6;
        z5 = (i & 32) != 0 ? false : z5;
        c1652130szA2 = (i & 64) != 0 ? new C1652130szA(i4) : c1652130szA2;
        if ((i & 128) != 0) {
            if (iGift.getType() == 3) {
                lValueOf = null;
            } else {
                if (z6 && c1652130szA2 != null) {
                    diamondCount = c1652130szA2.LJI;
                } else {
                    diamondCount = iGift.getDiamondCount();
                }
                lValueOf = Long.valueOf(diamondCount);
            }
        }
        if ((i & 256) != 0) {
            i2 = 1;
        } else {
            i2 = 0;
        }
        if ((i & 512) != 0) {
            i3 = -1;
        } else {
            i3 = 0;
        }
        if ((i & 1024) != 0 && (giftUnselectedBottomInfo = iGift.getGiftUnselectedBottomInfo()) != null) {
            str4 = giftUnselectedBottomInfo.b;
        } else {
            str4 = null;
        }
        str6 = (i & 2048) != 0 ? null : str6;
        str5 = (i & 4096) != 0 ? null : str5;
        bool2 = (i & 8192) != 0 ? Boolean.FALSE : bool2;
        image = (i & 16384) != 0 ? iGift.getImage() : image;
        if ((32768 & i) != 0) {
            name = iGift.getName();
            if ((!(!TextUtils.isEmpty(name)) || name == null) && (name = iGift.getDescribe()) == null) {
                name = "";
            }
        }
        giftPanelIconSource2 = (65536 & i) != 0 ? GiftPanelIconSource.GIFT_LIST : giftPanelIconSource2;
        if ((131072 & i) != 0) {
            l2 = lValueOf;
        } else {
            l2 = null;
        }
        this(iGift, id, pair2, giftEndingTime, z6, z5, c1652130szA2, lValueOf, i2, i3, str4, str6, str5, bool2, image, name, giftPanelIconSource2, l2, (262144 & i) != 0 ? null : c966140b8j2, (524288 & i) != 0 ? new C1652330szU(null, null) : c1652330szU2, (1048576 & i) != 0 ? new C1652180szF(0, null, 0, null, false, null, null, 0, 255) : c1652180szF2, (2097152 & i) != 0 ? CardType.None : cardType2, (4194304 & i) != 0 ? false : z4, (8388608 & i) != 0 ? null : c1645690som2, false, (i & a.PARSE_IS_REMOVABLE_PREINSTALLED_APK) == 0 ? c1645720sop : null);
    }

    public C1651860syj(IGift gift, long j, Pair<Integer, C1652300szR> image, long j2, boolean z, boolean z2, C1652130szA propInfo, Long l, int i, int i2, String str, String str2, String str3, Boolean bool, IImageModel iImageModel, String giftPanelName, GiftPanelIconSource giftPanelIconSource, Long l2, C966140b8j c966140b8j, C1652330szU diyShowIconInfo, C1652180szF cardInfo, CardType giftIconBuffType, boolean z3, C1645690som c1645690som, boolean z4, C1645720sop c1645720sop) {
        Intrinsics.checkNotNullParameter(gift, "gift");
        Intrinsics.checkNotNullParameter(image, "image");
        Intrinsics.checkNotNullParameter(propInfo, "propInfo");
        Intrinsics.checkNotNullParameter(giftPanelName, "giftPanelName");
        Intrinsics.checkNotNullParameter(giftPanelIconSource, "giftPanelIconSource");
        Intrinsics.checkNotNullParameter(diyShowIconInfo, "diyShowIconInfo");
        Intrinsics.checkNotNullParameter(cardInfo, "cardInfo");
        Intrinsics.checkNotNullParameter(giftIconBuffType, "giftIconBuffType");
        this.LIZ = gift;
        this.LIZIZ = j;
        this.LIZJ = image;
        this.LIZLLL = j2;
        this.LJ = z;
        this.LJFF = z2;
        this.LJI = propInfo;
        this.LJII = l;
        this.LJIIIIZZ = i;
        this.LJIIIZ = i2;
        this.LJIIJ = str;
        this.LJIIJJI = str2;
        this.LJIIL = str3;
        this.LJIILIIL = bool;
        this.LJIILJJIL = iImageModel;
        this.LJIILL = giftPanelName;
        this.LJIILLIIL = giftPanelIconSource;
        this.LJIIZILJ = l2;
        this.LJIJ = c966140b8j;
        this.LJIJI = diyShowIconInfo;
        this.LJIJJ = cardInfo;
        this.LJIJJLI = giftIconBuffType;
        this.LJIL = z3;
        this.LJJ = c1645690som;
        this.LJJI = z4;
        this.LJJIFFI = c1645720sop;
    }
}
