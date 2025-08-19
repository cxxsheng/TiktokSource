package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.ss.android.ugc.aweme.discover.commodity.helper.SearchCommodityAutoPlayConfig;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.JvmStatic;

@ABKey("search_goods_new_card_auto_play_config")
/* renamed from: X.0Ybd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C881700Ybd {

    @Group(isDefault = true, value = "默认配置")
    public static final SearchCommodityAutoPlayConfig LIZ = new SearchCommodityAutoPlayConfig(0.0f, 0.0f, 1.0f, 0.7f, 5000, 10.0f, 5000, 5000, CollectionsKt__CollectionsJVMKt.listOf("toutiao_article"), 0.5f, 1, CollectionsKt__CollectionsKt.emptyList(), null);

    @JvmStatic
    public static final SearchCommodityAutoPlayConfig LIZ() {
        ABManager aBManager = ABManager.getInstance();
        SearchCommodityAutoPlayConfig searchCommodityAutoPlayConfig = LIZ;
        SearchCommodityAutoPlayConfig searchCommodityAutoPlayConfig2 = (SearchCommodityAutoPlayConfig) aBManager.getValueSafely(true, "search_goods_new_card_auto_play_config", 31744, SearchCommodityAutoPlayConfig.class, searchCommodityAutoPlayConfig);
        if (searchCommodityAutoPlayConfig2 != null) {
            return searchCommodityAutoPlayConfig2;
        }
        return searchCommodityAutoPlayConfig;
    }
}
