package X;

import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.commerce.anchor.IShopAnchorService;
import com.ss.android.ugc.aweme.commerce.anchor.ShopAnchorServiceDefault;
import com.ss.android.ugc.aweme.commerce.sdk.anchor.ShopAnchorService;
import com.ss.android.ugc.aweme.commerce.sdk.service.CommerceService;
import com.ss.android.ugc.aweme.commerce.service.CommerceServiceDefault;
import com.ss.android.ugc.aweme.commerce.service.ICommerceService;
import java.util.HashSet;
import kotlin.jvm.JvmStatic;

/* renamed from: X.0cjF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1027220cjF {
    @JvmStatic
    public static final ICommerceService LIZIZ() {
        ICommerceService iCommerceServiceCreateICommerceServicebyMonsterPlugin = CommerceService.createICommerceServicebyMonsterPlugin(false);
        if (iCommerceServiceCreateICommerceServicebyMonsterPlugin == null) {
            return new CommerceServiceDefault();
        }
        return iCommerceServiceCreateICommerceServicebyMonsterPlugin;
    }

    @JvmStatic
    public static final IShopAnchorService LIZ() {
        IShopAnchorService iShopAnchorServiceLJII;
        HashSet<String> hashSet = ShopAnchorService.LIZ;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IShopAnchorService.class, false);
        if (serviceFromMap != null) {
            iShopAnchorServiceLJII = (IShopAnchorService) serviceFromMap;
        } else {
            iShopAnchorServiceLJII = ShopAnchorService.LJII();
        }
        if (iShopAnchorServiceLJII == null) {
            return new ShopAnchorServiceDefault();
        }
        return iShopAnchorServiceLJII;
    }
}
