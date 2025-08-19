package X;

import android.content.Context;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.poi.mob.PoiMobUtils;
import com.ss.android.ugc.aweme.share.action.BaseCopyAction;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.android.ugc.aweme.trade.goods.share.GoodsSharePackage;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15l8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20653915l8 extends BaseCopyAction {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C20653915l8(GoodsSharePackage sharePackage) {
        super(45, "", true);
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
    }

    @Override // com.ss.android.ugc.aweme.share.action.BaseCopyAction, com.ss.android.ugc.aweme.sharer.ui.SheetAction
    public final void execute(Context context, SharePackage sharePackage) {
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        String str8;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        super.execute(context, sharePackage);
        GoodsSharePackage goodsSharePackage = (GoodsSharePackage) sharePackage;
        Map<String, String> map = goodsSharePackage.b;
        EventMapBuilder eventMapBuilder = new EventMapBuilder();
        eventMapBuilder.appendParam("platform", "copy");
        eventMapBuilder.appendParam("share_mode", "normal_share");
        String str9 = null;
        if (map != null) {
            str = map.get("product_id");
        } else {
            str = null;
        }
        eventMapBuilder.appendParam("product_id", str);
        if (map != null) {
            str2 = map.get("poi_id");
        } else {
            str2 = null;
        }
        eventMapBuilder.appendParam("poi_id", str2);
        if (map != null) {
            str3 = map.get("poi_backend_type");
        } else {
            str3 = null;
        }
        eventMapBuilder.appendParam("poi_backend_type", str3);
        if (map != null) {
            str9 = map.get("poi_device_samecity");
        }
        eventMapBuilder.appendParam("poi_device_samecity", str9);
        String str10 = "";
        if (map == null || (str4 = map.get("product_type")) == null) {
            str4 = "";
        }
        eventMapBuilder.appendParam("product_type", str4);
        if (map == null || (str5 = map.get("product_bizline")) == null) {
            str5 = "";
        }
        eventMapBuilder.appendParam("product_bizline", str5);
        if (map == null || (str6 = map.get("poi_enter_page")) == null) {
            str6 = "";
        }
        eventMapBuilder.appendParam("poi_enter_page", str6);
        if (map == null || (str7 = map.get("poi_enter_id")) == null) {
            str7 = "";
        }
        eventMapBuilder.appendParam("poi_enter_id", str7);
        if (map != null && (str8 = map.get("detail_enter_page")) != null) {
            str10 = str8;
        }
        eventMapBuilder.appendParam("detail_enter_page", str10);
        C0BEH.LIZIZ(PoiMobUtils.LJIIJJI(sharePackage), eventMapBuilder);
        PoiMobUtils.LIZLLL(goodsSharePackage.d, eventMapBuilder);
        Map<String, String> mapBuilder = eventMapBuilder.builder();
        Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
        C1002310c54.LIZJ("share_poi_goods", mapBuilder);
    }
}
