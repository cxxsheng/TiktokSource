package X;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.ugc.aweme.AdChargeConfig;
import com.ss.ugc.aweme.EntertainmentProductStruct;
import com.ss.ugc.aweme.LimitFreeStruct;
import com.ss.ugc.aweme.MarketingInfo;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0u6x, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1695400u6x {
    public static C1695480u75 LIZIZ(EntertainmentProductStruct productInfo) {
        boolean z;
        LimitFreeStruct limitFreeStruct;
        Intrinsics.checkNotNullParameter(productInfo, "productInfo");
        C1695480u75 c1695480u75 = new C1695480u75();
        c1695480u75.LIZ = Integer.valueOf(productInfo.biz);
        c1695480u75.LIZIZ = Long.valueOf(productInfo.productId);
        c1695480u75.LIZJ = productInfo.productIdStr;
        c1695480u75.LIZLLL = Long.valueOf(productInfo.skuId);
        String str = productInfo.skuIdStr;
        if (str == null) {
            str = "";
        }
        c1695480u75.LJ = str;
        C1695240u6h c1695240u6h = new C1695240u6h();
        C1695360u6t c1695360u6t = new C1695360u6t();
        MarketingInfo marketingInfo = productInfo.marketInfo;
        if (marketingInfo != null && (limitFreeStruct = marketingInfo.limitFree) != null) {
            z = limitFreeStruct.inFree;
        } else {
            z = false;
        }
        c1695360u6t.LIZ = z;
        c1695240u6h.LIZ = c1695360u6t;
        c1695480u75.LJFF = c1695240u6h;
        return c1695480u75;
    }

    public static C1695420u6z LIZ(Aweme aweme) {
        Integer numValueOf;
        List<C1695530u7A> listMutableListOf;
        String str;
        Long lValueOf;
        String str2;
        Integer numValueOf2;
        long j;
        int i;
        long j2;
        String str3;
        long j3;
        Integer numValueOf3;
        String str4;
        String str5;
        Integer numValueOf4;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        C1695420u6z c1695420u6z = new C1695420u6z();
        int iIntValue = -1;
        if (aweme.isSeriesAweme()) {
            numValueOf = Integer.valueOf((int) aweme.getSeriesCurrentEpisode());
        } else if (aweme.isMixAweme()) {
            numValueOf = Integer.valueOf((int) C1694890u68.LJFF(aweme));
        } else {
            numValueOf = -1;
        }
        c1695420u6z.LIZJ = numValueOf;
        AdChargeConfig adChargeConfig = aweme.adChargeConfig;
        boolean z = true;
        if (adChargeConfig != null) {
            if (numValueOf != null) {
                iIntValue = numValueOf.intValue();
            }
            C1695530u7A[] c1695530u7AArr = new C1695530u7A[1];
            C1695530u7A c1695530u7A = new C1695530u7A(null, null, null, null, null, 0L);
            C1695570u7E c1695570u7E = new C1695570u7E(null, null, null);
            C2237431Caw c2237431Caw = new C2237431Caw(null, null, null, null, null, null, null, null);
            c2237431Caw.LJIIJ(adChargeConfig.detainmentText);
            c2237431Caw.LJIIIIZZ(adChargeConfig.coverUrl);
            c1695570u7E.LIZLLL(c2237431Caw);
            c1695530u7A.LJII(c1695570u7E);
            C1695410u6y c1695410u6y = new C1695410u6y("", null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null);
            EntertainmentProductStruct entertainmentProductStruct = aweme.entertainmentProductInfo;
            if (entertainmentProductStruct != null) {
                str4 = entertainmentProductStruct.skuIdStr;
            } else {
                str4 = null;
            }
            c1695410u6y.LJIJI(str4);
            EntertainmentProductStruct entertainmentProductStruct2 = aweme.entertainmentProductInfo;
            if (entertainmentProductStruct2 != null) {
                str5 = entertainmentProductStruct2.productIdStr;
            } else {
                str5 = null;
            }
            c1695410u6y.LJIJJ(str5);
            c1695410u6y.LJIILIIL(aweme.getAid());
            c1695410u6y.LJIL(adChargeConfig.sendUniqId);
            c1695410u6y.LJIJJLI(Long.valueOf(adChargeConfig.timestamp));
            c1695410u6y.LJIJ(adChargeConfig.sign);
            c1695410u6y.LJIILJJIL(Long.valueOf(iIntValue));
            EntertainmentProductStruct entertainmentProductStruct3 = aweme.entertainmentProductInfo;
            if (entertainmentProductStruct3 != null) {
                numValueOf4 = Integer.valueOf(entertainmentProductStruct3.biz);
            } else {
                numValueOf4 = null;
            }
            c1695410u6y.LJIIL(numValueOf4);
            c1695410u6y.LJIIZILJ(Integer.valueOf(adChargeConfig.requiredCount));
            c1695410u6y.LJIILL(Integer.valueOf(adChargeConfig.finishedCount));
            c1695410u6y.LJIILLIIL(Integer.valueOf(adChargeConfig.finishedProgress));
            c1695410u6y.LJIIJ(Integer.valueOf(adChargeConfig.afterFinishedCount));
            c1695410u6y.LJIIJJI(Integer.valueOf(adChargeConfig.afterFinishedProgress));
            c1695530u7A.LJI(CollectionsKt__CollectionsJVMKt.listOf(c1695410u6y));
            c1695530u7A.LJFF(adChargeConfig.adAwardKey);
            c1695530u7AArr[0] = c1695530u7A;
            listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf(c1695530u7AArr);
        } else {
            listMutableListOf = null;
        }
        c1695420u6z.LIZLLL = listMutableListOf;
        AdChargeConfig adChargeConfig2 = aweme.adChargeConfig;
        if (adChargeConfig2 == null || (str = adChargeConfig2.adFrom) == null) {
            str = "";
        }
        c1695420u6z.LJ = str;
        if (adChargeConfig2 != null) {
            lValueOf = Long.valueOf(adChargeConfig2.creatorId);
        } else {
            lValueOf = null;
        }
        c1695420u6z.LJFF = lValueOf;
        AdChargeConfig adChargeConfig3 = aweme.adChargeConfig;
        if (adChargeConfig3 != null) {
            str2 = adChargeConfig3.creatorIdStr;
        } else {
            str2 = null;
        }
        c1695420u6z.LJI = str2;
        if (adChargeConfig3 != null) {
            numValueOf2 = Integer.valueOf(adChargeConfig3.rit);
        } else {
            numValueOf2 = null;
        }
        c1695420u6z.LJII = numValueOf2;
        AdChargeConfig adChargeConfig4 = aweme.adChargeConfig;
        if (adChargeConfig4 != null) {
            j = adChargeConfig4.cursor;
        } else {
            j = 0;
        }
        c1695420u6z.LJIIZILJ = j;
        if (adChargeConfig4 != null) {
            i = adChargeConfig4.strategyType;
        } else {
            i = 0;
        }
        c1695420u6z.LJIJ = i;
        if (adChargeConfig4 == null || !adChargeConfig4.hasMore) {
            z = false;
        }
        c1695420u6z.LJIILLIIL = z;
        if (adChargeConfig4 != null) {
            j2 = adChargeConfig4.timestamp;
        } else {
            j2 = 0;
        }
        c1695420u6z.LJIILIIL = j2;
        if (adChargeConfig4 != null) {
            str3 = adChargeConfig4.certificate;
        } else {
            str3 = null;
        }
        c1695420u6z.LJIILJJIL = str3;
        if (C1693090u3E.LJFF(aweme)) {
            j3 = 1L;
        } else {
            j3 = 0L;
        }
        c1695420u6z.LJIILL = j3;
        c1695420u6z.LIZIZ = Boolean.valueOf(C1693080u3D.LJII(aweme));
        AdChargeConfig adChargeConfig5 = aweme.adChargeConfig;
        if (adChargeConfig5 != null) {
            numValueOf3 = Integer.valueOf(adChargeConfig5.finishedCount);
        } else {
            numValueOf3 = null;
        }
        c1695420u6z.LIZ = numValueOf3;
        c1695420u6z.LJIJI = 0;
        return c1695420u6z;
    }
}
