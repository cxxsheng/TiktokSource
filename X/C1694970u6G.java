package X;

import android.widget.TextView;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.MixStruct;
import com.ss.android.ugc.aweme.payment.mix.PaymentContentType;
import com.ss.ugc.aweme.ChargeStrategyStruct;
import com.ss.ugc.aweme.EntButtonInfo;
import com.ss.ugc.aweme.EntVIPDataStruct;
import com.ss.ugc.aweme.MixChargeStruct;
import com.ss.ugc.aweme.SeriesStructV2;
import java.util.HashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0u6G, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1694970u6G {
    public final TextView LIZ;
    public final MixChargeStruct LIZIZ;
    public final ChargeStrategyStruct LIZJ;
    public final PaymentContentType LIZLLL;
    public final String LJ;
    public final String LJFF;
    public final String LJI;
    public final String LJII;
    public final String LJIIIIZZ;
    public final HashMap<String, Object> LJIIIZ;
    public final Function0<Unit> LJIIJ;
    public final Function0<Boolean> LJIIJJI;
    public final boolean LJIIL;
    public final String LJIILIIL;
    public final Boolean LJIILJJIL;
    public final Map<String, String> LJIILL;
    public final EntVIPDataStruct LJIILLIIL;
    public final EntButtonInfo LJIIZILJ;
    public final SeriesStructV2 LJIJ;
    public final MixStruct LJIJI;
    public final Aweme LJIJJ;
    public final String LJIJJLI;

    public C1694970u6G() {
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1694970u6G)) {
            return false;
        }
        C1694970u6G c1694970u6G = (C1694970u6G) obj;
        return Intrinsics.areEqual(this.LIZ, c1694970u6G.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1694970u6G.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1694970u6G.LIZJ) && this.LIZLLL == c1694970u6G.LIZLLL && Intrinsics.areEqual(this.LJ, c1694970u6G.LJ) && Intrinsics.areEqual(this.LJFF, c1694970u6G.LJFF) && Intrinsics.areEqual(this.LJI, c1694970u6G.LJI) && Intrinsics.areEqual(this.LJII, c1694970u6G.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c1694970u6G.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c1694970u6G.LJIIIZ) && Intrinsics.areEqual(this.LJIIJ, c1694970u6G.LJIIJ) && Intrinsics.areEqual(this.LJIIJJI, c1694970u6G.LJIIJJI) && this.LJIIL == c1694970u6G.LJIIL && Intrinsics.areEqual(this.LJIILIIL, c1694970u6G.LJIILIIL) && Intrinsics.areEqual(this.LJIILJJIL, c1694970u6G.LJIILJJIL) && Intrinsics.areEqual(this.LJIILL, c1694970u6G.LJIILL) && Intrinsics.areEqual(this.LJIILLIIL, c1694970u6G.LJIILLIIL) && Intrinsics.areEqual(this.LJIIZILJ, c1694970u6G.LJIIZILJ) && Intrinsics.areEqual(this.LJIJ, c1694970u6G.LJIJ) && Intrinsics.areEqual(this.LJIJI, c1694970u6G.LJIJI) && Intrinsics.areEqual(this.LJIJJ, c1694970u6G.LJIJJ) && Intrinsics.areEqual(this.LJIJJLI, c1694970u6G.LJIJJLI);
    }

    public final int hashCode() {
        TextView textView = this.LIZ;
        int iHashCode = (textView == null ? 0 : textView.hashCode()) * 31;
        MixChargeStruct mixChargeStruct = this.LIZIZ;
        int iHashCode2 = (iHashCode + (mixChargeStruct == null ? 0 : mixChargeStruct.hashCode())) * 31;
        ChargeStrategyStruct chargeStrategyStruct = this.LIZJ;
        int iHashCode3 = (((((iHashCode2 + (chargeStrategyStruct == null ? 0 : chargeStrategyStruct.hashCode())) * 31) + this.LIZLLL.hashCode()) * 31) + this.LJ.hashCode()) * 31;
        String str = this.LJFF;
        int iHashCode4 = (iHashCode3 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LJI;
        int iHashCode5 = (iHashCode4 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LJII;
        int iHashCode6 = (iHashCode5 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LJIIIIZZ;
        int iHashCode7 = (iHashCode6 + (str4 == null ? 0 : str4.hashCode())) * 31;
        HashMap<String, Object> map = this.LJIIIZ;
        int iHashCode8 = (iHashCode7 + (map == null ? 0 : map.hashCode())) * 31;
        Function0<Unit> function0 = this.LJIIJ;
        int iHashCode9 = (iHashCode8 + (function0 == null ? 0 : function0.hashCode())) * 31;
        Function0<Boolean> function02 = this.LJIIJJI;
        int iHashCode10 = (((iHashCode9 + (function02 == null ? 0 : function02.hashCode())) * 31) + (this.LJIIL ? 1231 : 1237)) * 31;
        String str5 = this.LJIILIIL;
        int iHashCode11 = (iHashCode10 + (str5 == null ? 0 : str5.hashCode())) * 31;
        Boolean bool = this.LJIILJJIL;
        int iHashCode12 = (iHashCode11 + (bool == null ? 0 : bool.hashCode())) * 31;
        Map<String, String> map2 = this.LJIILL;
        int iHashCode13 = (iHashCode12 + (map2 == null ? 0 : map2.hashCode())) * 31;
        EntVIPDataStruct entVIPDataStruct = this.LJIILLIIL;
        int iHashCode14 = (iHashCode13 + (entVIPDataStruct == null ? 0 : entVIPDataStruct.hashCode())) * 31;
        EntButtonInfo entButtonInfo = this.LJIIZILJ;
        int iHashCode15 = (iHashCode14 + (entButtonInfo == null ? 0 : entButtonInfo.hashCode())) * 31;
        SeriesStructV2 seriesStructV2 = this.LJIJ;
        int iHashCode16 = (iHashCode15 + (seriesStructV2 == null ? 0 : seriesStructV2.hashCode())) * 31;
        MixStruct mixStruct = this.LJIJI;
        int iHashCode17 = (iHashCode16 + (mixStruct == null ? 0 : mixStruct.hashCode())) * 31;
        Aweme aweme = this.LJIJJ;
        int iHashCode18 = (iHashCode17 + (aweme == null ? 0 : aweme.hashCode())) * 31;
        String str6 = this.LJIJJLI;
        return iHashCode18 + (str6 != null ? str6.hashCode() : 0);
    }

    public final String toString() {
        return "PayCollectionsButtonData(targetView=" + this.LIZ + ", chargeInfo=" + this.LIZIZ + ", oldChargeStruct=" + this.LIZJ + ", contentType=" + this.LIZLLL + ", id=" + this.LJ + ", authorId=" + this.LJFF + ", eventType=" + this.LJI + ", previousPage=" + this.LJII + ", clickEntrance=" + this.LJIIIIZZ + ", extra=" + this.LJIIIZ + ", refreshCallback=" + this.LJIIJ + ", payClick=" + this.LJIIJJI + ", isForceNight=" + this.LJIIL + ", fromGroupId=" + this.LJIILIIL + ", isPlayletCompilation=" + this.LJIILJJIL + ", cePaymentCommonParam=" + this.LJIILL + ", entVipData=" + this.LJIILLIIL + ", paymentButtonInfo=" + this.LJIIZILJ + ", seriesInfo=" + this.LJIJ + ", mixInfo=" + this.LJIJI + ", extraAweme=" + this.LJIJJ + ", currentPaidAwemeId=" + this.LJIJJLI + ')';
    }

    public C1694970u6G(TextView textView, MixChargeStruct mixChargeStruct, ChargeStrategyStruct chargeStrategyStruct, PaymentContentType contentType, String id, String str, String str2, String str3, String str4, HashMap map, Function0 function0, Function0 function02, boolean z, String str5, Boolean bool, Map map2, EntVIPDataStruct entVIPDataStruct, EntButtonInfo entButtonInfo, SeriesStructV2 seriesStructV2, MixStruct mixStruct, Aweme aweme, String str6, int i) {
        boolean z2 = z;
        Function0 function03 = function02;
        Aweme aweme2 = aweme;
        MixStruct mixStruct2 = mixStruct;
        SeriesStructV2 seriesStructV22 = seriesStructV2;
        EntButtonInfo entButtonInfo2 = entButtonInfo;
        EntVIPDataStruct entVIPDataStruct2 = entVIPDataStruct;
        Map mapEmptyMap = map2;
        Boolean bool2 = bool;
        String str7 = str5;
        Function0 function04 = (i & 1024) != 0 ? null : function0;
        function03 = (i & 2048) != 0 ? null : function03;
        z2 = (i & 4096) != 0 ? false : z2;
        str7 = (i & 8192) != 0 ? null : str7;
        bool2 = (i & 16384) != 0 ? null : bool2;
        mapEmptyMap = (32768 & i) != 0 ? MapsKt__MapsKt.emptyMap() : mapEmptyMap;
        entVIPDataStruct2 = (65536 & i) != 0 ? null : entVIPDataStruct2;
        entButtonInfo2 = (131072 & i) != 0 ? null : entButtonInfo2;
        seriesStructV22 = (262144 & i) != 0 ? null : seriesStructV22;
        mixStruct2 = (524288 & i) != 0 ? null : mixStruct2;
        aweme2 = (1048576 & i) != 0 ? null : aweme2;
        String str8 = (i & 2097152) == 0 ? str6 : null;
        Intrinsics.checkNotNullParameter(contentType, "contentType");
        Intrinsics.checkNotNullParameter(id, "id");
        this.LIZ = textView;
        this.LIZIZ = mixChargeStruct;
        this.LIZJ = chargeStrategyStruct;
        this.LIZLLL = contentType;
        this.LJ = id;
        this.LJFF = str;
        this.LJI = str2;
        this.LJII = str3;
        this.LJIIIIZZ = str4;
        this.LJIIIZ = map;
        this.LJIIJ = function04;
        this.LJIIJJI = function03;
        this.LJIIL = z2;
        this.LJIILIIL = str7;
        this.LJIILJJIL = bool2;
        this.LJIILL = mapEmptyMap;
        this.LJIILLIIL = entVIPDataStruct2;
        this.LJIIZILJ = entButtonInfo2;
        this.LJIJ = seriesStructV22;
        this.LJIJI = mixStruct2;
        this.LJIJJ = aweme2;
        this.LJIJJLI = str8;
    }
}
