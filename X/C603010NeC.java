package X;

import com.bytedance.android.ec.store.repository.vo.StoreV2ProductItemVO;
import com.bytedance.android.shopping.store.repository.dto.DividingLineDTO;
import com.bytedance.android.shopping.store.repository.dto.DymallRecommendInfoResponseDTO;
import com.bytedance.android.shopping.store.repository.dto.GuessYouLikeCardDTO;
import com.bytedance.android.shopping.store.repository.dto.LogExtraDTO;
import com.bytedance.android.shopping.store.repository.dto.ShopBottomGuessYouLikeDTO;
import com.bytedance.android.shopping.store.repository.dto.ShopCardDTO;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0NeC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C603010NeC {
    public static C602990NeA LIZ(DymallRecommendInfoResponseDTO dto) {
        C604900NhF product;
        Intrinsics.checkNotNullParameter(dto, "dto");
        C602990NeA c602990NeA = new C602990NeA();
        c602990NeA.a = dto.getRecommendText();
        List<C604900NhF> products = dto.getProducts();
        ArrayList arrayList = null;
        if (products != null) {
            arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(products, 10));
            for (C604900NhF c604900NhF : products) {
                StoreV2ProductItemVO.R.getClass();
                arrayList.add(C604890NhE.LIZIZ(c604900NhF));
            }
        }
        c602990NeA.b = arrayList;
        c602990NeA.c = dto.getMallUrl();
        LogExtraDTO logExtra = dto.getLogExtra();
        if (logExtra != null) {
            logExtra.getShopId();
        }
        LogExtraDTO logExtra2 = dto.getLogExtra();
        if (logExtra2 != null) {
            logExtra2.getAuthorId();
        }
        dto.getModuleType();
        dto.getNextPageParam();
        dto.getHasNextPage();
        ShopBottomGuessYouLikeDTO guessYouLike = dto.getGuessYouLike();
        if (guessYouLike != null) {
            new Object() { // from class: X.0NeI
                public static final /* synthetic */ int LIZIZ = 0;
                public List<C603060NeH> LIZ;
            };
            guessYouLike.getRecommendText();
            List<GuessYouLikeCardDTO> guessYouLikeCard = guessYouLike.getGuessYouLikeCard();
            if (guessYouLikeCard != null) {
                ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(guessYouLikeCard, 10));
                for (GuessYouLikeCardDTO dto2 : guessYouLikeCard) {
                    Intrinsics.checkNotNullParameter(dto2, "dto");
                    C603060NeH c603060NeH = new C603060NeH();
                    Integer cardType = dto2.getCardType();
                    c603060NeH.LIZ = cardType;
                    if (cardType != null && cardType.intValue() == 0) {
                        C604900NhF product2 = dto2.getProduct();
                        if (product2 != null) {
                            C604890NhE c604890NhE = StoreV2ProductItemVO.R;
                            StoreV2ProductItemVO storeV2ProductItemVO = new StoreV2ProductItemVO() { // from class: X.0NeG
                                public static final /* synthetic */ int S = 0;

                                @Override // com.bytedance.android.ec.store.repository.vo.StoreV2ProductItemVO, com.ss.android.ugc.aweme.kiwi.model.QModel
                                public final int modelType() {
                                    return 3;
                                }
                            };
                            c604890NhE.getClass();
                            C604890NhE.LIZJ(product2, storeV2ProductItemVO);
                        }
                    } else {
                        Integer num = c603060NeH.LIZ;
                        if (num != null && num.intValue() == 4 && (product = dto2.getProduct()) != null) {
                            C604890NhE c604890NhE2 = StoreV2ProductItemVO.R;
                            StoreV2ProductItemVO storeV2ProductItemVO2 = new StoreV2ProductItemVO() { // from class: X.0NeF
                                public static final /* synthetic */ int S = 0;

                                @Override // com.bytedance.android.ec.store.repository.vo.StoreV2ProductItemVO, com.ss.android.ugc.aweme.kiwi.model.QModel
                                public final int modelType() {
                                    return 15;
                                }
                            };
                            c604890NhE2.getClass();
                            C604890NhE.LIZJ(product, storeV2ProductItemVO2);
                        }
                    }
                    DividingLineDTO line = dto2.getLine();
                    if (line != null) {
                        C597950NQo.c.getClass();
                        C597960NQp.LIZ(line);
                    }
                    ShopCardDTO shop = dto2.getShop();
                    if (shop != null) {
                        C603020NeD.LIZ(shop);
                    }
                    List<ShopCardDTO> multiShop = dto2.getMultiShop();
                    if (multiShop != null) {
                        ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(multiShop, 10));
                        Iterator<T> it = multiShop.iterator();
                        while (it.hasNext()) {
                            arrayList3.add(C603020NeD.LIZ((ShopCardDTO) it.next()));
                        }
                    }
                    arrayList2.add(c603060NeH);
                }
            }
        }
        c602990NeA.d = dto.getButtonText();
        c602990NeA.e = dto.getSubTitle();
        c602990NeA.f = dto.getTitlePic();
        c602990NeA.g = dto.getCardBackgroundPic();
        return c602990NeA;
    }
}
