package X;

import com.bytedance.android.shopping.store.mall.follows.ThemeStatus;
import com.bytedance.android.shopping.store.mall.follows.apidata.FollowStoreApiDataCacheKey;
import com.bytedance.android.shopping.store.mall.follows.basic.BaseFollowStoreViewModel;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0NKF, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0NKF extends BaseFollowStoreViewModel {
    public final boolean fl1() {
        Map map;
        Object obj = ((LinkedHashMap) this.k).get("skin_info");
        if (obj instanceof Map) {
            map = (Map) obj;
        } else {
            map = null;
        }
        if (map == null || map.size() <= 0) {
            return false;
        }
        return true;
    }

    public final void gl1() {
        ThemeStatus themeStatus;
        if (Intrinsics.areEqual(((LinkedHashMap) this.k).get("app_theme"), "dark")) {
            if (fl1()) {
                themeStatus = ThemeStatus.BIG_SALE_DARK;
            } else {
                themeStatus = ThemeStatus.COMMON_DARK;
            }
        } else if (fl1()) {
            themeStatus = ThemeStatus.BIG_SALE_LIGHT;
        } else {
            themeStatus = ThemeStatus.COMMON_LIGHT;
        }
        this.g.setValue(themeStatus);
    }

    @Override // com.bytedance.android.shopping.store.mall.follows.basic.BaseFollowStoreViewModel
    public final void cl1(Map<String, ? extends Object> pageParams, Map<String, ? extends Object> reqParams, JSONObject jSONObject, FollowStoreApiDataCacheKey cacheKey) {
        Intrinsics.checkNotNullParameter(pageParams, "pageParams");
        Intrinsics.checkNotNullParameter(reqParams, "reqParams");
        Intrinsics.checkNotNullParameter(cacheKey, "cacheKey");
        super.cl1(pageParams, reqParams, jSONObject, cacheKey);
        gl1();
    }
}
