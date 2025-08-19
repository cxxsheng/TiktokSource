package X;

import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.openplatform.api.model.shelf.ProductInfo;
import com.bytedance.android.live.openplatform.api.model.shelf.ProductIntroductionInfo;
import com.bytedance.android.live.openplatform.api.model.shelf.ProductJumpSetting;
import com.bytedance.android.live.openplatform.api.model.shelf.ProductLabelInfo;
import com.bytedance.android.live.openplatform.api.model.shelf.ProductPriceInfo;
import com.bytedance.android.live.openplatform.api.model.shelf.ShelfCardInfo;
import com.bytedance.android.live.openplatform.api.model.shelf.ShelfInfo;
import com.bytedance.android.live.openplatform.api.model.shelf.ShelfMicroAppInfo;
import com.bytedance.android.live.openplatform.api.utils.SchemaInfo;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;

/* renamed from: X.0oH6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1471050oH6 {

    @SerializedName("isIntroducing")
    public boolean LJ;

    @SerializedName("shelfInfo")
    public C1471100oHB LJI;

    @SerializedName("snapshotImgData")
    public C1471280oHT LIZ = new C1471280oHT("", "");

    @SerializedName("customizedCover")
    public C1471280oHT LIZIZ = new C1471280oHT("", "");

    @SerializedName("customizedTitle")
    public String LIZJ = "";

    @SerializedName("mountParams")
    public C1471170oHI LIZLLL = new C1471170oHI("", "", "", "", "", "", "");

    @SerializedName("canModifyCover")
    public boolean LJFF = true;

    public final ShelfInfo LIZIZ() {
        String strLIZIZ;
        String strLIZLLL;
        String strLJ;
        String strLJ2;
        String strLJI;
        String strLIZ;
        String strLIZ2;
        String strLJFF;
        long j;
        String strLJII;
        ProductInfo productInfo;
        ArrayList arrayList;
        ArrayList arrayList2;
        ProductPriceInfo productPriceInfo;
        ProductJumpSetting productJumpSetting;
        C1471100oHB c1471100oHB = this.LJI;
        String strLIZ3 = null;
        if (c1471100oHB != null) {
            String strLIZ4 = c1471100oHB.LIZ();
            String strLIZIZ2 = c1471100oHB.LIZIZ();
            ImageModel imageModel = new ImageModel(null, CollectionsKt__CollectionsJVMKt.listOf(c1471100oHB.LJ()));
            C1469690oEu c1469690oEu = new C1469690oEu();
            String strLIZ5 = c1471100oHB.LIZ();
            if (strLIZ5 == null) {
                strLIZ5 = "";
            }
            c1469690oEu.LIZ(strLIZ5);
            SchemaInfo schemaInfoLIZJ = c1469690oEu.LIZJ();
            if (schemaInfoLIZJ != null) {
                strLJII = schemaInfoLIZJ.LJII();
            } else {
                strLJII = null;
            }
            ShelfMicroAppInfo shelfMicroAppInfo = new ShelfMicroAppInfo(strLIZ4, strLIZIZ2, imageModel, strLJII, -1, null);
            ArrayList arrayList3 = new ArrayList();
            List<C1471040oH5> listLIZJ = c1471100oHB.LIZJ();
            if (listLIZJ != null) {
                for (C1471040oH5 c1471040oH5 : listLIZJ) {
                    String str = c1471040oH5.LIZ;
                    String str2 = c1471040oH5.LIZIZ;
                    String str3 = c1471040oH5.LIZJ;
                    String str4 = c1471040oH5.LIZLLL;
                    String str5 = c1471040oH5.LJ;
                    String str6 = c1471040oH5.LJFF;
                    String str7 = c1471040oH5.LJI;
                    long j2 = c1471040oH5.LJII;
                    String str8 = c1471040oH5.LJIIIIZZ;
                    C1471060oH7 c1471060oH7 = c1471040oH5.LJIIIZ;
                    if (c1471060oH7 != null) {
                        String str9 = c1471060oH7.LIZ;
                        String str10 = c1471060oH7.LIZIZ;
                        String str11 = c1471060oH7.LIZJ;
                        List<C1471120oHD> list = c1471060oH7.LIZLLL;
                        if (list != null) {
                            arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
                            for (C1471120oHD c1471120oHD : list) {
                                c1471120oHD.getClass();
                                arrayList.add(new ProductIntroductionInfo(c1471120oHD.LIZ, c1471120oHD.LIZIZ, c1471120oHD.LIZJ, c1471120oHD.LIZLLL));
                            }
                        } else {
                            arrayList = null;
                        }
                        List<C1471130oHE> list2 = c1471060oH7.LJ;
                        if (list2 != null) {
                            arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
                            for (C1471130oHE c1471130oHE : list2) {
                                c1471130oHE.getClass();
                                arrayList2.add(new ProductLabelInfo(c1471130oHE.LIZ, c1471130oHE.LIZIZ, c1471130oHE.LIZJ, c1471130oHE.LIZLLL, c1471130oHE.LJ, c1471130oHE.LJFF, c1471130oHE.LJI, c1471130oHE.LJII));
                            }
                        } else {
                            arrayList2 = null;
                        }
                        C1471160oHH c1471160oHH = c1471060oH7.LJFF;
                        if (c1471160oHH != null) {
                            productPriceInfo = new ProductPriceInfo(c1471160oHH.LIZ, c1471160oHH.LIZIZ, c1471160oHH.LIZJ, c1471160oHH.LIZLLL);
                        } else {
                            productPriceInfo = null;
                        }
                        String str12 = c1471060oH7.LJI;
                        boolean z = c1471060oH7.LJII;
                        C1471090oHA c1471090oHA = c1471060oH7.LJIIIIZZ;
                        if (c1471090oHA != null) {
                            productJumpSetting = new ProductJumpSetting(c1471090oHA.LIZ, c1471090oHA.LIZIZ, c1471090oHA.LIZJ, c1471090oHA.LIZLLL);
                        } else {
                            productJumpSetting = null;
                        }
                        productInfo = new ProductInfo(str9, str10, str11, arrayList, arrayList2, productPriceInfo, str12, z, productJumpSetting);
                    } else {
                        productInfo = null;
                    }
                    arrayList3.add(new ShelfCardInfo(0L, C1469970oFM.LIZ.getAndIncrement(), str, str2, str3, str4, false, str5, null, str7, 0, false, true, j2, null, ShelfCardInfo.Source.Phone.getValue(), str8, null, 0, null, null, str6, null, productInfo, 0, 0, 0, false, c1471040oH5.LJIIJ, c1471040oH5.LJIIJJI, c1471040oH5.LJIIL, c1471040oH5.LJIILIIL, c1471040oH5.LJIILJJIL, c1471040oH5.LJIILLIIL, c1471040oH5.LJIILL));
                }
            }
            return new ShelfInfo(shelfMicroAppInfo, arrayList3, 0L, 0L, 0L, 0, ShelfInfo.MountType.UnsetMount.getValue(), null, null, null, null, 0, 0, null, null, null, false, null, c1471100oHB.LIZLLL(), "auto");
        }
        C1471170oHI c1471170oHI = this.LIZLLL;
        if (c1471170oHI != null) {
            strLIZ3 = c1471170oHI.LIZ();
        }
        C1471170oHI c1471170oHI2 = this.LIZLLL;
        if (c1471170oHI2 != null) {
            strLIZIZ = c1471170oHI2.LIZIZ();
        } else {
            strLIZIZ = null;
        }
        C1471170oHI c1471170oHI3 = this.LIZLLL;
        if (c1471170oHI3 != null) {
            strLIZLLL = c1471170oHI3.LIZLLL();
        } else {
            strLIZLLL = null;
        }
        ImageModel imageModel2 = new ImageModel(null, CollectionsKt__CollectionsJVMKt.listOf(strLIZLLL));
        C1471170oHI c1471170oHI4 = this.LIZLLL;
        if (c1471170oHI4 != null) {
            strLJ = c1471170oHI4.LJ();
        } else {
            strLJ = null;
        }
        ShelfMicroAppInfo shelfMicroAppInfo2 = new ShelfMicroAppInfo(strLIZ3, strLIZIZ, imageModel2, strLJ, -1, null);
        ShelfCardInfo[] shelfCardInfoArr = new ShelfCardInfo[1];
        C1471170oHI c1471170oHI5 = this.LIZLLL;
        if (c1471170oHI5 != null) {
            strLJ2 = c1471170oHI5.LJ();
        } else {
            strLJ2 = null;
        }
        C1471170oHI c1471170oHI6 = this.LIZLLL;
        if (c1471170oHI6 != null) {
            strLJI = c1471170oHI6.LJI();
        } else {
            strLJI = null;
        }
        C1471280oHT c1471280oHT = this.LIZ;
        if (c1471280oHT != null) {
            strLIZ = c1471280oHT.LIZ();
        } else {
            strLIZ = null;
        }
        String str13 = this.LIZJ;
        C1471280oHT c1471280oHT2 = this.LIZIZ;
        if (c1471280oHT2 != null) {
            strLIZ2 = c1471280oHT2.LIZ();
        } else {
            strLIZ2 = null;
        }
        C1471170oHI c1471170oHI7 = this.LIZLLL;
        if (c1471170oHI7 != null) {
            strLJFF = c1471170oHI7.LJFF();
        } else {
            strLJFF = null;
        }
        boolean z2 = this.LJFF;
        if (this.LJ) {
            j = 1;
        } else {
            j = 0;
        }
        String strLIZJ = null;
        shelfCardInfoArr[0] = new ShelfCardInfo(0L, C1469970oFM.LIZ.getAndIncrement(), strLJ2, strLJI, strLIZ, str13, false, strLIZ2, null, strLJFF, 0, false, z2, j, null, ShelfCardInfo.Source.Phone.getValue(), null, null, 0, null, null, null, null, null, 0, 0, 0, false, null, null, null, null, null, 0, 0);
        List listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf(shelfCardInfoArr);
        C1471170oHI c1471170oHI8 = this.LIZLLL;
        if (c1471170oHI8 != null) {
            strLIZJ = c1471170oHI8.LIZJ();
        }
        return new ShelfInfo(shelfMicroAppInfo2, listMutableListOf, 0L, 0L, 0L, 0, ShelfInfo.MountType.UnsetMount.getValue(), null, null, null, null, 0, 0, null, null, null, false, null, strLIZJ, "auto");
    }

    public final void LIZ(C1471100oHB c1471100oHB) {
        this.LJI = c1471100oHB;
    }
}
