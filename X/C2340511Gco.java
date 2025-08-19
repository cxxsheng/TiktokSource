package X;

import android.os.Bundle;
import com.ss.android.ugc.aweme.live.goodsshelves.ui.GoodsShelvesDialogFragment;
import com.ss.android.ugc.aweme.live.viewmodel.LiveLocalLifeViewModel;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Gco, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2340511Gco {
    public static GoodsShelvesDialogFragment LIZ(Bundle bundle, String uniqueKey) {
        GoodsShelvesDialogFragment goodsShelvesDialogFragment;
        String logExtra;
        Object obj;
        String string;
        LiveLocalLifeViewModel liveLocalLifeViewModelLIZ;
        Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
        String string2 = null;
        if (C010N.LIZ() && (liveLocalLifeViewModelLIZ = C857530Xdk.LIZ(uniqueKey)) != null && (goodsShelvesDialogFragment = liveLocalLifeViewModelLIZ.H) != null && !goodsShelvesDialogFragment.isAdded() && goodsShelvesDialogFragment.getListTab() == 1) {
            C2340401Gcd.LIZ("live_life_shelf_reuse", new LinkedHashMap(), false);
            goodsShelvesDialogFragment.isDestroyed = false;
        } else {
            goodsShelvesDialogFragment = new GoodsShelvesDialogFragment(uniqueKey);
        }
        LiveLocalLifeViewModel liveLocalLifeViewModelLIZ2 = C857530Xdk.LIZ(uniqueKey);
        if (liveLocalLifeViewModelLIZ2 != null) {
            logExtra = liveLocalLifeViewModelLIZ2.il1().getLogExtra();
        } else {
            logExtra = null;
        }
        if (bundle != null && bundle.get("log_extra") == null && bundle != null) {
            bundle.putString("log_extra", logExtra);
        }
        if (bundle != null && (string = bundle.getString("anchor_product_id")) != null) {
            string2 = string;
        } else {
            LiveLocalLifeViewModel liveLocalLifeViewModelLIZ3 = C857530Xdk.LIZ(uniqueKey);
            if (liveLocalLifeViewModelLIZ3 != null && !liveLocalLifeViewModelLIZ3.q) {
                liveLocalLifeViewModelLIZ3.il1();
                liveLocalLifeViewModelLIZ3.q = true;
                Map<String, Object> autoAnchorInfoV2 = liveLocalLifeViewModelLIZ3.il1().getAutoAnchorInfoV2();
                if (autoAnchorInfoV2 != null && (obj = autoAnchorInfoV2.get("anchor_product_id")) != null) {
                    string2 = obj.toString();
                }
            }
        }
        goodsShelvesDialogFragment.anchorProductId = string2;
        if (bundle != null) {
            bundle.remove("anchor_product_id");
        }
        Bundle bundle2 = new Bundle();
        bundle2.putAll(bundle);
        goodsShelvesDialogFragment.setArguments(bundle2);
        LiveLocalLifeViewModel liveLocalLifeViewModelLIZ4 = C857530Xdk.LIZ(uniqueKey);
        if (liveLocalLifeViewModelLIZ4 != null) {
            liveLocalLifeViewModelLIZ4.G = goodsShelvesDialogFragment;
        }
        return goodsShelvesDialogFragment;
    }
}
