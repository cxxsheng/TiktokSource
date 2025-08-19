package X;

import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.JsonElement;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.goods.GoodsBusinessConfig;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.ReplaceWith;
import kotlin.text.StringsKt__StringNumberConversionsKt;

/* renamed from: X.0Z6u, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public class C898570Z6u extends C898510Z6o {
    public transient int v;
    public transient boolean w = true;
    public transient GoodsBusinessConfig x;

    @Override // com.ss.ugc.android.cachalot.core.model.FeedModel
    @Deprecated(message = "电商垂搜内直接使用hasMore字段", replaceWith = @ReplaceWith(expression = "hasMore", imports = {}))
    public final boolean hasMore() {
        return super.hasMore();
    }

    @Override // X.C898510Z6o, com.ss.ugc.android.cachalot.core.model.FeedModel
    /* renamed from: LJIILL, reason: merged with bridge method [inline-methods] */
    public C898570Z6u copy() {
        C898570Z6u c898570Z6u = new C898570Z6u();
        copyInto(c898570Z6u);
        c898570Z6u.v = this.v;
        c898570Z6u.w = this.w;
        c898570Z6u.x = this.x;
        return c898570Z6u;
    }

    @Override // X.C898510Z6o
    public void LJIIL() {
        int iIntValue;
        Map<String, String> nextPage;
        String str;
        Integer intOrNull;
        super.LJIIL();
        this.w = super.hasMore();
        GoodsBusinessConfig goodsBusinessConfig = (GoodsBusinessConfig) GsonProtectorUtils.fromJson(C898070Z4w.LIZ, (JsonElement) getBusinessConfigJson(), GoodsBusinessConfig.class);
        this.x = goodsBusinessConfig;
        if (goodsBusinessConfig != null && (nextPage = goodsBusinessConfig.getNextPage()) != null && (str = nextPage.get("cursor")) != null && (intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(str)) != null) {
            iIntValue = intOrNull.intValue();
        } else {
            iIntValue = 0;
        }
        this.v = iIntValue;
    }
}
