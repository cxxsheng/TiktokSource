package X;

import com.bytedance.android.shopping.store.shopfeed.list.ShopFeedItemCard;
import com.bytedance.android.shopping.store.shopfeed.list.ShopFeedItemType;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Nyk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C615750Nyk extends AbstractC615760Nyl {
    public static final /* synthetic */ int LIZLLL = 0;
    public final ShopFeedItemCard LIZIZ;
    public final String LIZJ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C615750Nyk(ShopFeedItemCard shopFlowShopCard, String passThroughParams) {
        super(ShopFeedItemType.LYNX_CARD);
        Intrinsics.checkNotNullParameter(shopFlowShopCard, "shopFlowShopCard");
        Intrinsics.checkNotNullParameter(passThroughParams, "passThroughParams");
        this.LIZIZ = shopFlowShopCard;
        this.LIZJ = passThroughParams;
    }
}
