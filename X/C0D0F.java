package X;

import com.bytedance.android.ec.model.order.UltimateBuySingleSkuParams;
import com.bytedance.android.ec.model.sku.SkuRestoreState;
import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.android.shopping.anchorv4.dto.meta.CommonMeta;
import com.bytedance.android.shopping.anchorv4.vm.AnchorV4VM;
import com.bytedance.android.shopping.api.IEShoppingService;
import com.bytedance.android.shopping.data.api.IECSkuYataService;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0D0F, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0D0F {
    public static final C0D0F LIZ = new C0D0F();

    public static String LIZ(AnchorV4VM anchorV4VM, String url) {
        String[] selectSkuKeys;
        Long lValueOf;
        String promotionId;
        IECSkuYataService skuYataService;
        boolean z;
        float f;
        SkuRestoreState skuRestoreStateDeepCopy;
        Intrinsics.checkNotNullParameter(anchorV4VM, "anchorV4VM");
        Intrinsics.checkNotNullParameter(url, "url");
        SkuRestoreState skuRestoreState = anchorV4VM.k;
        String sourcePage = null;
        if (skuRestoreState != null && (skuRestoreStateDeepCopy = skuRestoreState.deepCopy()) != null) {
            selectSkuKeys = skuRestoreStateDeepCopy.getSelectSkuKeys();
            lValueOf = Long.valueOf(skuRestoreStateDeepCopy.getProductCount());
        } else {
            selectSkuKeys = null;
            lValueOf = null;
        }
        CommonMeta commonMetaBl1 = anchorV4VM.bl1();
        String str = "";
        if (commonMetaBl1 == null || (promotionId = commonMetaBl1.getPromotionId()) == null) {
            promotionId = "";
        }
        IEShoppingService iEShoppingService = (IEShoppingService) ECSdk.INSTANCE.getService(IEShoppingService.class);
        if (iEShoppingService != null && (skuYataService = iEShoppingService.getSkuYataService()) != null) {
            CommonMeta commonMetaBl12 = anchorV4VM.bl1();
            if (commonMetaBl12 != null) {
                sourcePage = commonMetaBl12.getSourcePage();
            }
            String str2 = anchorV4VM.c;
            if (str2 != null) {
                str = str2;
            }
            if (anchorV4VM.k != null) {
                z = true;
            } else {
                z = false;
            }
            if (!anchorV4VM.pl1().LJFF) {
                f = 0.0f;
            } else {
                f = 0.5f;
            }
            String strGenerateForUltimateSingleSkuParams$default = IECSkuYataService.DefaultImpls.generateForUltimateSingleSkuParams$default(skuYataService, url, new UltimateBuySingleSkuParams(null, promotionId, 101, selectSkuKeys, lValueOf, null, null, sourcePage, str, Boolean.valueOf(z), Float.valueOf(f), 97, null), (Function0) null, 4, (Object) null);
            if (strGenerateForUltimateSingleSkuParams$default != null) {
                return strGenerateForUltimateSingleSkuParams$default;
            }
        }
        return url;
    }
}
