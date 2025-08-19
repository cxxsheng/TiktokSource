package X;

import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.android.shopping.anchorv3.repository.dto.DetailCombinePropertiesComponent;
import com.bytedance.android.shopping.anchorv3.repository.dto.DetailCombinePropertiesSkusStruct;
import com.bytedance.android.shopping.anchorv3.repository.dto.ProductFormatGroup;
import com.bytedance.android.shopping.anchorv3.repository.dto.PromotionProductDetailStruct;
import java.util.HashMap;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CWa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C319090CWa {
    public static final C0CWZ LIZ(PromotionProductDetailStruct promotionProductDetailStruct) {
        boolean z;
        List<DetailCombinePropertiesSkusStruct> skus;
        List<ECUrlModel> detailImgs;
        Intrinsics.checkNotNullParameter(promotionProductDetailStruct, "<this>");
        List<ProductFormatGroup> productFormat = promotionProductDetailStruct.getProductFormat();
        if (productFormat != null && !productFormat.isEmpty()) {
            z = false;
        } else {
            z = true;
        }
        HashMap<String, ProductFormatGroup> products = null;
        if (z && promotionProductDetailStruct.getDetailTopTagComponent() == null && (((detailImgs = promotionProductDetailStruct.getDetailImgs()) == null || detailImgs.isEmpty()) && promotionProductDetailStruct.getCombineProperties() == null)) {
            return null;
        }
        ECUrlModel titleImage = promotionProductDetailStruct.getTitleImage();
        List<ProductFormatGroup> productFormat2 = promotionProductDetailStruct.getProductFormat();
        if (productFormat2 == null) {
            productFormat2 = CollectionsKt__CollectionsKt.emptyList();
        }
        C0CW7 detailTopTagComponent = promotionProductDetailStruct.getDetailTopTagComponent();
        String jumpUrl = promotionProductDetailStruct.getJumpUrl();
        DetailCombinePropertiesComponent combineProperties = promotionProductDetailStruct.getCombineProperties();
        if (combineProperties != null) {
            skus = combineProperties.getSkus();
        } else {
            skus = null;
        }
        DetailCombinePropertiesComponent combineProperties2 = promotionProductDetailStruct.getCombineProperties();
        if (combineProperties2 != null) {
            products = combineProperties2.getProducts();
        }
        return new C0CWZ(titleImage, productFormat2, detailTopTagComponent, new DetailCombinePropertiesComponent(jumpUrl, skus, products), promotionProductDetailStruct.getJumpUrl(), promotionProductDetailStruct.getTagCard(), 4);
    }
}
