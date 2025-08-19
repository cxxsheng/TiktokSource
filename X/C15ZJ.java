package X;

import com.bytedance.android.shopping.infeed.data.idl.HeaderBannerItemType;
import com.bytedance.android.shopping.infeed.data.idl.InFeedProductPackData;
import com.bytedance.android.shopping.infeed.data.idl.InFeedProductPackDataElements;
import com.bytedance.android.shopping.infeed.data.idl.InFeedProductV2;
import com.bytedance.android.shopping.infeed.data.idl.InFeedUrlModel;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15ZJ, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C15ZJ {
    public static List LIZ(InFeedProductV2 inFeedProductInfo) {
        C20618815fT c20618815fTLJI;
        List<C15ZL> listLIZJ;
        String strLIZJ;
        Long lValueOf;
        Long lValueOf2;
        Integer numLIZIZ;
        Integer numLIZ;
        Integer numLIZLLL;
        String strLIZLLL;
        String str;
        Integer numLJ;
        Integer numLIZJ;
        C15ZL c15zl;
        C15ZL c15zl2;
        C15ZL c15zl3;
        C368300EPh c368300EPhLIZ;
        List<String> listLIZ;
        C15ZL c15zl4;
        InFeedProductPackDataElements elements;
        List<C20618315fO> products;
        C20618315fO c20618315fO;
        Intrinsics.checkNotNullParameter(inFeedProductInfo, "inFeedProductInfo");
        InFeedProductPackData packData = inFeedProductInfo.getPackData();
        InFeedUrlModel inFeedUrlModel = null;
        if (packData != null && (elements = packData.getElements()) != null && (products = elements.getProducts()) != null && (c20618315fO = (C20618315fO) CollectionsKt___CollectionsKt.firstOrNull((List) products)) != null) {
            c20618815fTLJI = c20618315fO.LJI();
        } else {
            c20618815fTLJI = null;
        }
        ArrayList arrayList = new ArrayList();
        if (c20618815fTLJI != null) {
            listLIZJ = c20618815fTLJI.LIZJ();
        } else {
            listLIZJ = null;
        }
        if (listLIZJ != null) {
            C15WD c15wd = new C15WD();
            HeaderBannerItemType headerBannerItemType = HeaderBannerItemType.CoverVideo;
            Intrinsics.checkNotNullParameter(headerBannerItemType, "<set-?>");
            c15wd.LIZ = headerBannerItemType;
            C15WC c15wc = new C15WC();
            List<C15ZL> listLIZJ2 = c20618815fTLJI.LIZJ();
            if (listLIZJ2 != null && (c15zl4 = (C15ZL) CollectionsKt___CollectionsKt.firstOrNull((List) listLIZJ2)) != null) {
                strLIZLLL = c15zl4.LIZLLL();
            } else {
                strLIZLLL = null;
            }
            c15wc.LJI(strLIZLLL);
            List<C15ZL> listLIZJ3 = c20618815fTLJI.LIZJ();
            if (listLIZJ3 != null && (c15zl3 = (C15ZL) CollectionsKt___CollectionsKt.firstOrNull((List) listLIZJ3)) != null && (c368300EPhLIZ = c15zl3.LIZ()) != null && (listLIZ = c368300EPhLIZ.LIZ()) != null) {
                str = (String) CollectionsKt___CollectionsKt.firstOrNull((List) listLIZ);
            } else {
                str = null;
            }
            c15wc.LJFF(str);
            List<C15ZL> listLIZJ4 = c20618815fTLJI.LIZJ();
            if (listLIZJ4 != null && (c15zl2 = (C15ZL) CollectionsKt___CollectionsKt.firstOrNull((List) listLIZJ4)) != null) {
                numLJ = c15zl2.LJ();
            } else {
                numLJ = null;
            }
            c15wc.LJII(numLJ);
            List<C15ZL> listLIZJ5 = c20618815fTLJI.LIZJ();
            if (listLIZJ5 != null && (c15zl = (C15ZL) CollectionsKt___CollectionsKt.firstOrNull((List) listLIZJ5)) != null) {
                numLIZJ = c15zl.LIZJ();
            } else {
                numLIZJ = null;
            }
            c15wc.LJ(numLIZJ);
            c15wd.LIZLLL = c15wc;
            List<InFeedUrlModel> listLIZIZ = c20618815fTLJI.LIZIZ();
            if (listLIZIZ != null) {
                inFeedUrlModel = (InFeedUrlModel) CollectionsKt___CollectionsKt.firstOrNull((List) listLIZIZ);
            }
            c15wd.LIZIZ = inFeedUrlModel;
            arrayList.add(c15wd);
        } else {
            if (c20618815fTLJI != null) {
                if (c20618815fTLJI.LIZLLL() != null) {
                    C15WD c15wd2 = new C15WD();
                    HeaderBannerItemType headerBannerItemType2 = HeaderBannerItemType.LivePlayback;
                    Intrinsics.checkNotNullParameter(headerBannerItemType2, "<set-?>");
                    c15wd2.LIZ = headerBannerItemType2;
                    C20571915Va c20571915Va = new C20571915Va();
                    C20577415Xd c20577415Xd = new C20577415Xd();
                    c20577415Xd.LJFF(c20618815fTLJI.LIZLLL().LIZIZ());
                    C15ZM c15zmLIZLLL = c20618815fTLJI.LIZLLL().LIZLLL();
                    if (c15zmLIZLLL != null) {
                        strLIZJ = c15zmLIZLLL.LIZJ();
                    } else {
                        strLIZJ = null;
                    }
                    c20577415Xd.LJII(strLIZJ);
                    C15ZM c15zmLIZLLL2 = c20618815fTLJI.LIZLLL().LIZLLL();
                    if (c15zmLIZLLL2 != null && (numLIZLLL = c15zmLIZLLL2.LIZLLL()) != null) {
                        lValueOf = Long.valueOf(numLIZLLL.intValue());
                    } else {
                        lValueOf = null;
                    }
                    c20577415Xd.LJIIIIZZ(lValueOf);
                    C15ZM c15zmLIZLLL3 = c20618815fTLJI.LIZLLL().LIZLLL();
                    if (c15zmLIZLLL3 != null && (numLIZ = c15zmLIZLLL3.LIZ()) != null) {
                        lValueOf2 = Long.valueOf(numLIZ.intValue());
                    } else {
                        lValueOf2 = null;
                    }
                    c20577415Xd.LJ(lValueOf2);
                    C15ZM c15zmLIZLLL4 = c20618815fTLJI.LIZLLL().LIZLLL();
                    if (c15zmLIZLLL4 != null) {
                        numLIZIZ = c15zmLIZLLL4.LIZIZ();
                    } else {
                        numLIZIZ = null;
                    }
                    c20577415Xd.LJI(numLIZIZ);
                    c20571915Va.LIZIZ(c20577415Xd);
                    c15wd2.LIZJ = c20571915Va;
                    List<InFeedUrlModel> listLIZIZ2 = c20618815fTLJI.LIZIZ();
                    if (listLIZIZ2 != null) {
                        inFeedUrlModel = (InFeedUrlModel) CollectionsKt___CollectionsKt.firstOrNull((List) listLIZIZ2);
                    }
                    c15wd2.LIZIZ = inFeedUrlModel;
                    arrayList.add(c15wd2);
                } else if (c20618815fTLJI != null) {
                }
            }
            return arrayList;
        }
        List<InFeedUrlModel> listLIZIZ3 = c20618815fTLJI.LIZIZ();
        if (listLIZIZ3 != null) {
            for (InFeedUrlModel inFeedUrlModel2 : listLIZIZ3) {
                C15WD c15wd3 = new C15WD();
                HeaderBannerItemType headerBannerItemType3 = HeaderBannerItemType.Image;
                Intrinsics.checkNotNullParameter(headerBannerItemType3, "<set-?>");
                c15wd3.LIZ = headerBannerItemType3;
                c15wd3.LIZIZ = inFeedUrlModel2;
                arrayList.add(c15wd3);
            }
        }
        return arrayList;
    }
}
