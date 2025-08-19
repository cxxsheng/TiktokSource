package X;

import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.livesdk.gift.model.PluginInfo;
import com.bytedance.android.livesdk.gift.model.SeriesGift;
import com.bytedance.android.livesdk.gift.platform.core.model.ReceiverType;
import com.bytedance.android.livesdk.gift.platform.core.model.SendGiftSource;
import com.bytedance.android.livesdk.gift.platform.core.model.SeriesSendType;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0sph, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1646260sph {
    public final long LIZ;
    public final int LIZIZ;
    public final int LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final SendGiftSource LJFF;
    public final String LJI;
    public final IBaseUser LJII;
    public final String LJIIIIZZ;
    public final ArrayList<PluginInfo> LJIIIZ;
    public final boolean LJIIJ;
    public final long LJIIJJI;
    public final int LJIIL;
    public final ReceiverType LJIILIIL;
    public final Long LJIILJJIL;
    public final String LJIILL;
    public final boolean LJIILLIIL;
    public final List<IBaseUser> LJIIZILJ;
    public final List<SeriesGift> LJIJ;
    public final SeriesSendType LJIJI;
    public final String LJIJJ;
    public final String LJIJJLI;
    public final boolean LJIL;
    public final boolean LJJ;
    public final C1645690som LJJI;
    public final C1645690som LJJIFFI;
    public final String LJJII;
    public final boolean LJJIII;
    public final String LJJIIJ;
    public final String LJJIIJZLJL;
    public final Map<String, String> LJJIIZ;
    public final Function1<Integer, Unit> LJJIIZI;

    public C1646260sph() {
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1646260sph)) {
            return false;
        }
        C1646260sph c1646260sph = (C1646260sph) obj;
        return this.LIZ == c1646260sph.LIZ && this.LIZIZ == c1646260sph.LIZIZ && this.LIZJ == c1646260sph.LIZJ && Intrinsics.areEqual(this.LIZLLL, c1646260sph.LIZLLL) && Intrinsics.areEqual(this.LJ, c1646260sph.LJ) && this.LJFF == c1646260sph.LJFF && Intrinsics.areEqual(this.LJI, c1646260sph.LJI) && Intrinsics.areEqual(this.LJII, c1646260sph.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c1646260sph.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c1646260sph.LJIIIZ) && this.LJIIJ == c1646260sph.LJIIJ && this.LJIIJJI == c1646260sph.LJIIJJI && this.LJIIL == c1646260sph.LJIIL && this.LJIILIIL == c1646260sph.LJIILIIL && Intrinsics.areEqual(this.LJIILJJIL, c1646260sph.LJIILJJIL) && Intrinsics.areEqual(this.LJIILL, c1646260sph.LJIILL) && this.LJIILLIIL == c1646260sph.LJIILLIIL && Intrinsics.areEqual(this.LJIIZILJ, c1646260sph.LJIIZILJ) && Intrinsics.areEqual(this.LJIJ, c1646260sph.LJIJ) && this.LJIJI == c1646260sph.LJIJI && Intrinsics.areEqual(this.LJIJJ, c1646260sph.LJIJJ) && Intrinsics.areEqual(this.LJIJJLI, c1646260sph.LJIJJLI) && this.LJIL == c1646260sph.LJIL && this.LJJ == c1646260sph.LJJ && Intrinsics.areEqual(this.LJJI, c1646260sph.LJJI) && Intrinsics.areEqual(this.LJJIFFI, c1646260sph.LJJIFFI) && Intrinsics.areEqual(this.LJJII, c1646260sph.LJJII) && this.LJJIII == c1646260sph.LJJIII && Intrinsics.areEqual(this.LJJIIJ, c1646260sph.LJJIIJ) && Intrinsics.areEqual(this.LJJIIJZLJL, c1646260sph.LJJIIJZLJL) && Intrinsics.areEqual(this.LJJIIZ, c1646260sph.LJJIIZ) && Intrinsics.areEqual(this.LJJIIZI, c1646260sph.LJJIIZI);
    }

    public final int hashCode() {
        long j = this.LIZ;
        int iHashCode = ((((((((((((((int) (j ^ (j >>> 32))) * 31) + this.LIZIZ) * 31) + this.LIZJ) * 31) + this.LIZLLL.hashCode()) * 31) + this.LJ.hashCode()) * 31) + this.LJFF.hashCode()) * 31) + this.LJI.hashCode()) * 31;
        IBaseUser iBaseUser = this.LJII;
        int iHashCode2 = (((iHashCode + (iBaseUser == null ? 0 : iBaseUser.hashCode())) * 31) + this.LJIIIIZZ.hashCode()) * 31;
        ArrayList<PluginInfo> arrayList = this.LJIIIZ;
        int iHashCode3 = (iHashCode2 + (arrayList == null ? 0 : arrayList.hashCode())) * 31;
        int i = this.LJIIJ ? 1231 : 1237;
        long j2 = this.LJIIJJI;
        int i2 = (((((iHashCode3 + i) * 31) + ((int) ((j2 >>> 32) ^ j2))) * 31) + this.LJIIL) * 31;
        ReceiverType receiverType = this.LJIILIIL;
        int iHashCode4 = (i2 + (receiverType == null ? 0 : receiverType.hashCode())) * 31;
        Long l = this.LJIILJJIL;
        int iHashCode5 = (iHashCode4 + (l == null ? 0 : l.hashCode())) * 31;
        String str = this.LJIILL;
        int iHashCode6 = (((iHashCode5 + (str == null ? 0 : str.hashCode())) * 31) + (this.LJIILLIIL ? 1231 : 1237)) * 31;
        List<IBaseUser> list = this.LJIIZILJ;
        int iHashCode7 = (iHashCode6 + (list == null ? 0 : list.hashCode())) * 31;
        List<SeriesGift> list2 = this.LJIJ;
        int iHashCode8 = (((iHashCode7 + (list2 == null ? 0 : list2.hashCode())) * 31) + this.LJIJI.hashCode()) * 31;
        String str2 = this.LJIJJ;
        int iHashCode9 = (iHashCode8 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LJIJJLI;
        int iHashCode10 = (((((iHashCode9 + (str3 == null ? 0 : str3.hashCode())) * 31) + (this.LJIL ? 1231 : 1237)) * 31) + (this.LJJ ? 1231 : 1237)) * 31;
        C1645690som c1645690som = this.LJJI;
        int iHashCode11 = (iHashCode10 + (c1645690som == null ? 0 : c1645690som.hashCode())) * 31;
        C1645690som c1645690som2 = this.LJJIFFI;
        int iHashCode12 = (iHashCode11 + (c1645690som2 == null ? 0 : c1645690som2.hashCode())) * 31;
        String str4 = this.LJJII;
        int iHashCode13 = (((((((iHashCode12 + (str4 == null ? 0 : str4.hashCode())) * 31) + (this.LJJIII ? 1231 : 1237)) * 31) + this.LJJIIJ.hashCode()) * 31) + this.LJJIIJZLJL.hashCode()) * 31;
        Map<String, String> map = this.LJJIIZ;
        return ((iHashCode13 + (map != null ? map.hashCode() : 0)) * 31) + this.LJJIIZI.hashCode();
    }

    public final String toString() {
        return "OpenBigGiftInfo(giftId=" + this.LIZ + ", buffLevel=" + this.LIZIZ + ", count=" + this.LIZJ + ", giftType=" + this.LIZLLL + ", extra=" + this.LJ + ", source=" + this.LJFF + ", vsSource=" + this.LJI + ", user=" + this.LJII + ", giftSourceLog=" + this.LJIIIIZZ + ", pluginInfo=" + this.LJIIIZ + ", isCustomizeGift=" + this.LJIIJ + ", configId=" + this.LJIIJJI + ", sendScene=" + this.LJIIL + ", receiverType=" + this.LJIILIIL + ", roomId=" + this.LJIILJJIL + ", anchorId=" + this.LJIILL + ", sendGiftToMultiUsers=" + this.LJIILLIIL + ", toUsers=" + this.LJIIZILJ + ", seriesGiftsInfo=" + this.LJIJ + ", seriesSendType=" + this.LJIJI + ", seriesName=" + this.LJIJJ + ", afterSendSchema=" + this.LJIJJLI + ", panelLocateRemember=" + this.LJIL + ", disableDisableGiftCombo=" + this.LJJ + ", defaultGiftInfo=" + this.LJJI + ", curSendGiftInfo=" + this.LJJIFFI + ", giftSortExtra=" + this.LJJII + ", isSearchResult=" + this.LJJIII + ", searchWord=" + this.LJJIIJ + ", searchId=" + this.LJJIIJZLJL + ", toRechargeParams=" + this.LJJIIZ + ", callback=" + this.LJJIIZI + ')';
    }

    public C1646260sph(long j, int i, int i2, String str, String str2, SendGiftSource sendGiftSource, String vsSource, IBaseUser iBaseUser, String str3, ArrayList arrayList, boolean z, long j2, int i3, ReceiverType receiverType, Long l, boolean z2, List list, List list2, SeriesSendType seriesSendType, String str4, String str5, boolean z3, boolean z4, C1645690som c1645690som, C1645690som c1645690som2, String str6, boolean z5, String str7, String str8, Map map, Function1 callback, int i4) {
        long j3 = j2;
        boolean z6 = z;
        ArrayList arrayList2 = arrayList;
        IBaseUser iBaseUser2 = iBaseUser;
        SendGiftSource source = sendGiftSource;
        String str9 = str2;
        String str10 = str3;
        Map map2 = map;
        String searchWord = str7;
        boolean z7 = z5;
        String str11 = str6;
        C1645690som c1645690som3 = c1645690som2;
        C1645690som c1645690som4 = c1645690som;
        SeriesSendType seriesSendType2 = seriesSendType;
        boolean z8 = z4;
        boolean z9 = z3;
        String str12 = str4;
        List list3 = list2;
        boolean z10 = z2;
        String str13 = str5;
        ReceiverType receiverType2 = receiverType;
        List list4 = list;
        Long l2 = l;
        int i5 = i3;
        String str14 = (i4 & 8) != 0 ? "" : str;
        str9 = (i4 & 16) != 0 ? "" : str9;
        source = (i4 & 32) != 0 ? SendGiftSource.GiftDialog : source;
        iBaseUser2 = (i4 & 128) != 0 ? null : iBaseUser2;
        str10 = (i4 & 256) != 0 ? "" : str10;
        arrayList2 = (i4 & 512) != 0 ? null : arrayList2;
        z6 = (i4 & 1024) != 0 ? false : z6;
        j3 = (i4 & 2048) != 0 ? 0L : j3;
        i5 = (i4 & 4096) != 0 ? 0 : i5;
        receiverType2 = (i4 & 8192) != 0 ? null : receiverType2;
        l2 = (i4 & 16384) != 0 ? null : l2;
        z10 = (65536 & i4) != 0 ? false : z10;
        list4 = (131072 & i4) != 0 ? null : list4;
        list3 = (262144 & i4) != 0 ? null : list3;
        seriesSendType2 = (524288 & i4) != 0 ? SeriesSendType.NONE : seriesSendType2;
        str12 = (1048576 & i4) != 0 ? null : str12;
        str13 = (2097152 & i4) != 0 ? null : str13;
        z9 = (4194304 & i4) != 0 ? false : z9;
        z8 = (8388608 & i4) != 0 ? false : z8;
        c1645690som4 = (16777216 & i4) != 0 ? null : c1645690som4;
        c1645690som3 = (33554432 & i4) != 0 ? null : c1645690som3;
        str11 = (67108864 & i4) != 0 ? null : str11;
        z7 = (134217728 & i4) != 0 ? false : z7;
        searchWord = (268435456 & i4) != 0 ? "" : searchWord;
        String searchId = (536870912 & i4) == 0 ? str8 : "";
        map2 = (i4 & 1073741824) != 0 ? null : map2;
        String giftType = str14;
        Intrinsics.checkNotNullParameter(giftType, "giftType");
        String extra = str9;
        Intrinsics.checkNotNullParameter(extra, "extra");
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(vsSource, "vsSource");
        String giftSourceLog = str10;
        Intrinsics.checkNotNullParameter(giftSourceLog, "giftSourceLog");
        Intrinsics.checkNotNullParameter(seriesSendType2, "seriesSendType");
        Intrinsics.checkNotNullParameter(searchWord, "searchWord");
        Intrinsics.checkNotNullParameter(searchId, "searchId");
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.LIZ = j;
        this.LIZIZ = i;
        this.LIZJ = i2;
        this.LIZLLL = str14;
        this.LJ = str9;
        this.LJFF = source;
        this.LJI = vsSource;
        this.LJII = iBaseUser2;
        this.LJIIIIZZ = str10;
        this.LJIIIZ = arrayList2;
        this.LJIIJ = z6;
        this.LJIIJJI = j3;
        this.LJIIL = i5;
        this.LJIILIIL = receiverType2;
        this.LJIILJJIL = l2;
        this.LJIILL = null;
        this.LJIILLIIL = z10;
        this.LJIIZILJ = list4;
        this.LJIJ = list3;
        this.LJIJI = seriesSendType2;
        this.LJIJJ = str12;
        this.LJIJJLI = str13;
        this.LJIL = z9;
        this.LJJ = z8;
        this.LJJI = c1645690som4;
        this.LJJIFFI = c1645690som3;
        this.LJJII = str11;
        this.LJJIII = z7;
        this.LJJIIJ = searchWord;
        this.LJJIIJZLJL = searchId;
        this.LJJIIZ = map2;
        this.LJJIIZI = callback;
    }
}
