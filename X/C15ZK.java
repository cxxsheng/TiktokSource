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

/* renamed from: X.15ZK, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C15ZK {
    public static List LIZ(InFeedProductV2 inFeedProductInfo) {
        C20618815fT c20618815fTLJI;
        List<C15ZL> listLIZJ;
        List<InFeedUrlModel> listLIZIZ;
        String strLIZLLL;
        String str;
        Integer numLJ;
        Integer numLIZJ;
        C15ZL c15zl;
        C15ZL c15zl2;
        C15ZL c15zl3;
        C15ZL c15zl4;
        C368300EPh c368300EPhLIZ;
        List<String> listLIZ;
        C15ZL c15zl5;
        InFeedProductPackDataElements elements;
        List<C20618315fO> products;
        C20618315fO c20618315fO;
        Intrinsics.checkNotNullParameter(inFeedProductInfo, "inFeedProductInfo");
        InFeedProductPackData packData = inFeedProductInfo.getPackData();
        InFeedUrlModel inFeedUrlModelLIZIZ = null;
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
            if (listLIZJ2 != null && (c15zl5 = (C15ZL) CollectionsKt___CollectionsKt.firstOrNull((List) listLIZJ2)) != null) {
                strLIZLLL = c15zl5.LIZLLL();
            } else {
                strLIZLLL = null;
            }
            c15wc.LJI(strLIZLLL);
            List<C15ZL> listLIZJ3 = c20618815fTLJI.LIZJ();
            if (listLIZJ3 != null && (c15zl4 = (C15ZL) CollectionsKt___CollectionsKt.firstOrNull((List) listLIZJ3)) != null && (c368300EPhLIZ = c15zl4.LIZ()) != null && (listLIZ = c368300EPhLIZ.LIZ()) != null) {
                str = (String) CollectionsKt___CollectionsKt.firstOrNull((List) listLIZ);
            } else {
                str = null;
            }
            c15wc.LJFF(str);
            List<C15ZL> listLIZJ4 = c20618815fTLJI.LIZJ();
            if (listLIZJ4 != null && (c15zl3 = (C15ZL) CollectionsKt___CollectionsKt.firstOrNull((List) listLIZJ4)) != null) {
                numLJ = c15zl3.LJ();
            } else {
                numLJ = null;
            }
            c15wc.LJII(numLJ);
            List<C15ZL> listLIZJ5 = c20618815fTLJI.LIZJ();
            if (listLIZJ5 != null && (c15zl2 = (C15ZL) CollectionsKt___CollectionsKt.firstOrNull((List) listLIZJ5)) != null) {
                numLIZJ = c15zl2.LIZJ();
            } else {
                numLIZJ = null;
            }
            c15wc.LJ(numLIZJ);
            c15wd.LIZLLL = c15wc;
            List<C15ZL> listLIZJ6 = c20618815fTLJI.LIZJ();
            if (listLIZJ6 != null && (c15zl = (C15ZL) CollectionsKt___CollectionsKt.firstOrNull((List) listLIZJ6)) != null) {
                inFeedUrlModelLIZIZ = c15zl.LIZIZ();
            }
            c15wd.LIZIZ = inFeedUrlModelLIZIZ;
            arrayList.add(c15wd);
        } else if (c20618815fTLJI != null && (listLIZIZ = c20618815fTLJI.LIZIZ()) != null) {
            for (InFeedUrlModel inFeedUrlModel : listLIZIZ) {
                C15WD c15wd2 = new C15WD();
                HeaderBannerItemType headerBannerItemType2 = HeaderBannerItemType.Image;
                Intrinsics.checkNotNullParameter(headerBannerItemType2, "<set-?>");
                c15wd2.LIZ = headerBannerItemType2;
                c15wd2.LIZIZ = inFeedUrlModel;
                arrayList.add(c15wd2);
            }
        }
        return arrayList;
    }
}
