package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.ss.android.ugc.aweme.commerce.sdk.anchor.ab.ShopAnchorTouchConfig;

@ABKey("shop_anchor_touch_config")
/* renamed from: X.0coO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1030410coO {
    public static final ShopAnchorTouchConfig LIZ;

    public static int LIZ() {
        return (int) C085A.LIZIZ(LIZ.getCommentAnchorValue());
    }

    public static int LIZIZ() {
        return (int) C085A.LIZIZ(LIZ.getFeedAnchorValue());
    }

    static {
        ShopAnchorTouchConfig shopAnchorTouchConfig = new ShopAnchorTouchConfig();
        ShopAnchorTouchConfig shopAnchorTouchConfig2 = (ShopAnchorTouchConfig) ABManager.getInstance().getValueSafely(true, "shop_anchor_touch_config", 31744, ShopAnchorTouchConfig.class, shopAnchorTouchConfig);
        if (shopAnchorTouchConfig2 != null) {
            shopAnchorTouchConfig = shopAnchorTouchConfig2;
        }
        LIZ = shopAnchorTouchConfig;
    }
}
