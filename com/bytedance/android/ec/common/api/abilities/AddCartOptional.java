package com.bytedance.android.ec.common.api.abilities;

import com.bytedance.android.ec.common.api.AddCartListener;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class AddCartOptional {
    public final long LIZ;
    public final boolean LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final String LJFF;
    public final Boolean LJI;
    public final String LJII;
    public final String LJIIIIZZ;
    public final String LJIIIZ;
    public final Boolean LJIIJ;
    public final String LJIIJJI;
    public final AddCartListener LJIIL;
    public final Integer LJIILIIL;
    public final String LJIILJJIL;

    public AddCartOptional() {
        this(0L, false, null, null, null, null, null, null, null, null, null, null, null, null, null, 32767, null);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AddCartOptional)) {
            return false;
        }
        AddCartOptional addCartOptional = (AddCartOptional) obj;
        return this.LIZ == addCartOptional.LIZ && this.LIZIZ == addCartOptional.LIZIZ && Intrinsics.areEqual(this.LIZJ, addCartOptional.LIZJ) && Intrinsics.areEqual(this.LIZLLL, addCartOptional.LIZLLL) && Intrinsics.areEqual(this.LJ, addCartOptional.LJ) && Intrinsics.areEqual(this.LJFF, addCartOptional.LJFF) && Intrinsics.areEqual(this.LJI, addCartOptional.LJI) && Intrinsics.areEqual(this.LJII, addCartOptional.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, addCartOptional.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, addCartOptional.LJIIIZ) && Intrinsics.areEqual(this.LJIIJ, addCartOptional.LJIIJ) && Intrinsics.areEqual(this.LJIIJJI, addCartOptional.LJIIJJI) && Intrinsics.areEqual(this.LJIIL, addCartOptional.LJIIL) && Intrinsics.areEqual(this.LJIILIIL, addCartOptional.LJIILIIL) && Intrinsics.areEqual(this.LJIILJJIL, addCartOptional.LJIILJJIL);
    }

    public final int hashCode() {
        long j = this.LIZ;
        int i = ((((int) (j ^ (j >>> 32))) * 31) + (this.LIZIZ ? 1231 : 1237)) * 31;
        String str = this.LIZJ;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZLLL;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LJ;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LJFF;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Boolean bool = this.LJI;
        int iHashCode5 = (iHashCode4 + (bool == null ? 0 : bool.hashCode())) * 31;
        String str5 = this.LJII;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.LJIIIIZZ;
        int iHashCode7 = (iHashCode6 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.LJIIIZ;
        int iHashCode8 = (iHashCode7 + (str7 == null ? 0 : str7.hashCode())) * 31;
        Boolean bool2 = this.LJIIJ;
        int iHashCode9 = (iHashCode8 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        String str8 = this.LJIIJJI;
        int iHashCode10 = (iHashCode9 + (str8 == null ? 0 : str8.hashCode())) * 31;
        AddCartListener addCartListener = this.LJIIL;
        int iHashCode11 = (iHashCode10 + (addCartListener == null ? 0 : addCartListener.hashCode())) * 31;
        Integer num = this.LJIILIIL;
        int iHashCode12 = (iHashCode11 + (num == null ? 0 : num.hashCode())) * 31;
        String str9 = this.LJIILJJIL;
        return iHashCode12 + (str9 != null ? str9.hashCode() : 0);
    }

    public final String toString() {
        return "AddCartOptional(promotionSource=" + this.LIZ + ", setCartGrey=" + this.LIZIZ + ", authorId=" + this.LIZJ + ", secAuthorId=" + this.LIZLLL + ", roomId=" + this.LJ + ", shopId=" + this.LJFF + ", needShowAddCartMotion=" + this.LJI + ", addCartEntranceInfo=" + this.LJII + ", comboId=" + this.LJIIIIZZ + ", marketChannel=" + this.LJIIIZ + ", isGroupingBuy=" + this.LJIIJ + ", receiveAddressId=" + this.LJIIJJI + ", addCartListener=" + this.LJIIL + ", comboNum=" + this.LJIILIIL + ", btmPageId=" + this.LJIILJJIL + ')';
    }

    public final String getAddCartEntranceInfo() {
        return this.LJII;
    }

    public final AddCartListener getAddCartListener() {
        return this.LJIIL;
    }

    public final String getAuthorId() {
        return this.LIZJ;
    }

    public final String getBtmPageId() {
        return this.LJIILJJIL;
    }

    public final String getComboId() {
        return this.LJIIIIZZ;
    }

    public final String getMarketChannel() {
        return this.LJIIIZ;
    }

    public final Boolean getNeedShowAddCartMotion() {
        return this.LJI;
    }

    public final long getPromotionSource() {
        return this.LIZ;
    }

    public final String getReceiveAddressId() {
        return this.LJIIJJI;
    }

    public final String getRoomId() {
        return this.LJ;
    }

    public final String getSecAuthorId() {
        return this.LIZLLL;
    }

    public final boolean getSetCartGrey() {
        return this.LIZIZ;
    }

    public final String getShopId() {
        return this.LJFF;
    }

    public final Boolean isGroupingBuy() {
        return this.LJIIJ;
    }

    public AddCartOptional(long j, boolean z, String str, String str2, String str3, String str4, Boolean bool, String str5, String str6, String str7, Boolean bool2, String str8, AddCartListener addCartListener, Integer num, String str9, int i, DefaultConstructorMarker defaultConstructorMarker) {
        String str10 = str2;
        String str11 = str;
        boolean z2 = z;
        Boolean bool3 = bool;
        String str12 = str4;
        String str13 = str3;
        String str14 = str7;
        String str15 = str6;
        String str16 = str5;
        AddCartListener addCartListener2 = addCartListener;
        String str17 = str8;
        Boolean bool4 = bool2;
        String str18 = str9;
        Integer num2 = num;
        long j2 = (i & 1) != 0 ? 0L : j;
        z2 = (i & 2) != 0 ? false : z2;
        str11 = (i & 4) != 0 ? null : str11;
        str10 = (i & 8) != 0 ? null : str10;
        str13 = (i & 16) != 0 ? null : str13;
        str12 = (i & 32) != 0 ? null : str12;
        bool3 = (i & 64) != 0 ? null : bool3;
        str16 = (i & 128) != 0 ? null : str16;
        str15 = (i & 256) != 0 ? null : str15;
        str14 = (i & 512) != 0 ? null : str14;
        bool4 = (i & 1024) != 0 ? null : bool4;
        str17 = (i & 2048) != 0 ? null : str17;
        addCartListener2 = (i & 4096) != 0 ? null : addCartListener2;
        num2 = (i & 8192) != 0 ? null : num2;
        str18 = (i & 16384) != 0 ? null : str18;
        this.LIZ = j2;
        this.LIZIZ = z2;
        this.LIZJ = str11;
        this.LIZLLL = str10;
        this.LJ = str13;
        this.LJFF = str12;
        this.LJI = bool3;
        this.LJII = str16;
        this.LJIIIIZZ = str15;
        this.LJIIIZ = str14;
        this.LJIIJ = bool4;
        this.LJIIJJI = str17;
        this.LJIIL = addCartListener2;
        this.LJIILIIL = num2;
        this.LJIILJJIL = str18;
    }
}
