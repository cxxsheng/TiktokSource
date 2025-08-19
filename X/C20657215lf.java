package X;

import android.content.Context;
import android.widget.ImageView;
import android.widget.TextView;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.poi.mob.PoiMobUtils;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.android.ugc.aweme.sharer.ui.SheetAction;
import com.ss.android.ugc.aweme.trade.goods.share.GoodsSharePackage;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15lf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20657215lf implements SheetAction {
    public final String a;

    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
    public final boolean badge() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
    public final boolean dismissForDisableAction() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
    public final boolean enable() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
    public final String key() {
        return "report";
    }

    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
    public final int labelId() {
        return R.string.__res_0x7f116970;
    }

    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
    public final String labelText() {
        return "";
    }

    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
    public final int thinIconId() {
        return iconId();
    }

    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
    public final int iconId() {
        if (TiktokSkinHelper.isNightMode()) {
            return R.drawable.__res_0x7f083371;
        }
        return R.drawable.__res_0x7f083370;
    }

    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
    public final void setLabel(TextView textView) {
        C0M60.LIZ(this, textView);
    }

    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
    public final void onFirstVisibleToUser(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
    public final void onIconViewAttachedToWindow(ImageView iconView) {
        Intrinsics.checkNotNullParameter(iconView, "iconView");
    }

    public C20657215lf(String reportUrl) {
        Intrinsics.checkNotNullParameter(reportUrl, "reportUrl");
        this.a = reportUrl;
    }

    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
    public final void execute(Context context, SharePackage sharePackage) {
        GoodsSharePackage goodsSharePackage;
        Map<String, String> map;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        if ((sharePackage instanceof GoodsSharePackage) && (goodsSharePackage = (GoodsSharePackage) sharePackage) != null && (map = goodsSharePackage.b) != null) {
            SmartRouter.buildRoute(context, this.a).open();
            EventMapBuilder eventMapBuilder = new EventMapBuilder();
            eventMapBuilder.appendParam("platform", "report");
            eventMapBuilder.appendParam("share_mode", "normal_share");
            eventMapBuilder.appendParam("poi_id", map.get("poi_id"));
            eventMapBuilder.appendParam("poi_backend_type", map.get("poi_backend_type"));
            eventMapBuilder.appendParam("poi_device_samecity", map.get("poi_device_samecity"));
            eventMapBuilder.appendParam("product_id", map.get("product_id"));
            String str = map.get("product_type");
            String str2 = "";
            if (str == null) {
                str = "";
            }
            eventMapBuilder.appendParam("product_type", str);
            String str3 = map.get("product_bizline");
            if (str3 != null) {
                str2 = str3;
            }
            eventMapBuilder.appendParam("product_bizline", str2);
            String str4 = ((GoodsSharePackage) sharePackage).d;
            Intrinsics.checkNotNull(eventMapBuilder);
            PoiMobUtils.LIZLLL(str4, eventMapBuilder);
            Map<String, String> mapBuilder = eventMapBuilder.builder();
            Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
            C1002310c54.LIZJ("share_poi_goods", mapBuilder);
        }
    }
}
