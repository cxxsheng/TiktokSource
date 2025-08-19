package X;

import com.bytedance.android.ec.common.impl.sku.repository.api.SkuApi;
import com.bytedance.android.ec.common.impl.sku.repository.dto.AddCartResponse;
import com.bytedance.android.ec.common.impl.sku.repository.dto.SkuInfoResponseDTO;
import com.bytedance.android.ec.core.utils.ECLocationHelper;
import com.bytedance.android.ec.sdk.helper.ECAppInfoService;
import io.reactivex.Observable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0DeR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C348360DeR {
    public static final /* synthetic */ int LIZ = 0;

    public static Observable LIZIZ(String productId, String comboId, String comboNum, String extra, String channelId, int i, String str, String str2, String str3) {
        Observable<String> observableAddShopCartNewString;
        Intrinsics.checkNotNullParameter(productId, "productId");
        Intrinsics.checkNotNullParameter(comboId, "comboId");
        Intrinsics.checkNotNullParameter(comboNum, "comboNum");
        Intrinsics.checkNotNullParameter(extra, "extra");
        Intrinsics.checkNotNullParameter(channelId, "channelId");
        SkuApi.LIZ.getClass();
        SkuApi skuApi = C348370DeS.LIZIZ;
        if (skuApi == null || (observableAddShopCartNewString = skuApi.addShopCartNewString(productId, comboId, comboNum, extra, channelId, i, str, str2, str3)) == null) {
            Observable observableError = Observable.error(new Exception("SkuApi.INSTANCE is null"));
            Intrinsics.checkNotNullExpressionValue(observableError, "error(...)");
            return observableError;
        }
        return observableAddShopCartNewString;
    }

    public static Observable LIZ(String campaignId, String productId, String originType, String originId, String comboId, String comboNum, String specDesc, String deviceId, String extra, String authorId, String secAuthorId, String channelId, int i, String str, String str2, String str3) {
        Observable<AddCartResponse> observableAddShopCart;
        Intrinsics.checkNotNullParameter(campaignId, "campaignId");
        Intrinsics.checkNotNullParameter(productId, "productId");
        Intrinsics.checkNotNullParameter(originType, "originType");
        Intrinsics.checkNotNullParameter(originId, "originId");
        Intrinsics.checkNotNullParameter(comboId, "comboId");
        Intrinsics.checkNotNullParameter(comboNum, "comboNum");
        Intrinsics.checkNotNullParameter(specDesc, "specDesc");
        Intrinsics.checkNotNullParameter(deviceId, "deviceId");
        Intrinsics.checkNotNullParameter(extra, "extra");
        Intrinsics.checkNotNullParameter(authorId, "authorId");
        Intrinsics.checkNotNullParameter(secAuthorId, "secAuthorId");
        Intrinsics.checkNotNullParameter(channelId, "channelId");
        SkuApi.LIZ.getClass();
        SkuApi skuApi = C348370DeS.LIZIZ;
        if (skuApi == null || (observableAddShopCart = skuApi.addShopCart("native", campaignId, productId, originType, originId, comboId, comboNum, specDesc, deviceId, extra, authorId, secAuthorId, channelId, i, str, str2, str3)) == null) {
            Observable observableError = Observable.error(new Exception("SkuApi.INSTANCE is null"));
            Intrinsics.checkNotNullExpressionValue(observableError, "error(...)");
            return observableError;
        }
        return observableAddShopCart;
    }

    public static Observable LIZJ(String promotionId, String str, String str2, String str3, String str4, String str5, long j, int i, int i2, Integer num, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14, String str15, String str16, Integer num2, Integer num3, Integer num4, Integer num5, Long l, String str17, String str18, Integer num6, String str19) {
        String str20 = str3;
        Intrinsics.checkNotNullParameter(promotionId, "promotionId");
        SkuApi.LIZ.getClass();
        SkuApi skuApi = C348370DeS.LIZIZ;
        if (skuApi != null) {
            if (!C348120De3.LIZ(str20)) {
                str20 = str2;
            }
            Observable<SkuInfoResponseDTO> skuInfo = skuApi.getSkuInfo(promotionId, str, str2, str20, str4, str5, str12, j, i, i2, num, str6, str7, Integer.valueOf(ECLocationHelper.INSTANCE.isLocationEnabled(ECAppInfoService.INSTANCE.getApplicationContext()) ? 1 : 0), str8, str9, str10, str11, str14, str13, str15, str16, num2, num3, num4, num5, l, str17, str18, num6, str19);
            if (skuInfo != null) {
                return skuInfo;
            }
        }
        Observable observableError = Observable.error(new Exception("SkuApi.INSTANCE is null"));
        Intrinsics.checkNotNullExpressionValue(observableError, "error(...)");
        return observableError;
    }
}
