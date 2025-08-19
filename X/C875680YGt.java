package X;

import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.bcm.api.model.BcmParams;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.PageFinder;
import com.ss.android.ugc.aweme.discover.model.CommodityJumpParams;
import com.ss.android.ugc.aweme.discover.model.EcomInfo;
import com.ss.android.ugc.aweme.discover.model.SearchAggregateCommodity;
import com.ss.android.ugc.aweme.discover.model.SearchUser;
import com.ss.android.ugc.aweme.search.common.impl.SearchBcmServiceDelegate;
import com.ss.android.ugc.aweme.search.ecommerce.api.SearchBcmService;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0YGt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C875680YGt implements Function2<SearchAggregateCommodity, RecyclerView.ViewHolder, Unit> {
    public static final /* synthetic */ int c = 0;
    public final Function2<SearchAggregateCommodity, RecyclerView.ViewHolder, Unit> a;
    public ItemMobParam b;

    /* JADX WARN: Multi-variable type inference failed */
    public C875680YGt(Function2<? super SearchAggregateCommodity, ? super RecyclerView.ViewHolder, Unit> function2) {
        this.a = function2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Unit invoke(SearchAggregateCommodity searchAggregateCommodity, RecyclerView.ViewHolder viewHolder) {
        JSONObject jSONObject;
        String str;
        SearchUser searchUser;
        EcomInfo eComInfo;
        Map<String, String> liveBcmParams;
        String str2;
        SearchAggregateCommodity searchAggregateCommodity2 = searchAggregateCommodity;
        RecyclerView.ViewHolder viewHolder2 = viewHolder;
        Intrinsics.checkNotNullParameter(searchAggregateCommodity2, "searchAggregateCommodity");
        Intrinsics.checkNotNullParameter(viewHolder2, "viewHolder");
        CommodityJumpParams commodityJumpParams = searchAggregateCommodity2.getCommodityJumpParams();
        if (commodityJumpParams == null) {
            commodityJumpParams = new CommodityJumpParams();
        }
        searchAggregateCommodity2.setCommodityJumpParams(commodityJumpParams);
        if (searchAggregateCommodity2.getButtonType().length() > 0) {
            String buttonType = searchAggregateCommodity2.getButtonType();
            if (Intrinsics.areEqual(buttonType, "shop_window_avatar")) {
                str2 = "others_photo";
            } else if (Intrinsics.areEqual(buttonType, "shop_window_live_commodity_card")) {
                str2 = "live_goods";
            } else {
                str2 = "live_cell";
            }
            commodityJumpParams.LJIIIIZZ(str2);
        }
        List<SearchUser> users = searchAggregateCommodity2.getUsers();
        if (users == null || (searchUser = users.get(0)) == null || (eComInfo = searchUser.getEComInfo()) == null || (liveBcmParams = eComInfo.getLiveBcmParams()) == null || (jSONObject = FormatExtensionKtKt.toJSONObject(liveBcmParams)) == null) {
            jSONObject = new JSONObject();
        }
        BtmSDK btmSDK = BtmSDK.INSTANCE;
        String strLIZIZ = commodityJumpParams.LIZIZ();
        if (strLIZIZ == null) {
            strLIZIZ = "c0.d0";
        }
        PageFinder pageFinderVia = PageFinder.via(viewHolder2.itemView);
        Intrinsics.checkNotNullExpressionValue(pageFinderVia, "via(...)");
        BcmParams bcmParams = new BcmParams();
        bcmParams.put("bst_group_type", "live");
        ItemMobParam itemMobParam = this.b;
        if (itemMobParam != null) {
            str = itemMobParam.LJIIL;
        } else {
            str = null;
        }
        bcmParams.put("search_params", C875690YGu.LIZJ(searchAggregateCommodity2, str));
        SearchBcmService searchBcmServiceLIZJ = SearchBcmServiceDelegate.LIZJ();
        if (searchBcmServiceLIZJ != null) {
            searchBcmServiceLIZJ.appendStandardBcmParams(bcmParams, jSONObject);
        }
        searchAggregateCommodity2.setBtmSourceToken(btmSDK.createJumpSourceBtmToken(strLIZIZ, pageFinderVia, bcmParams));
        Function2<SearchAggregateCommodity, RecyclerView.ViewHolder, Unit> function2 = this.a;
        if (function2 != null) {
            function2.invoke(searchAggregateCommodity2, viewHolder2);
        }
        return Unit.INSTANCE;
    }
}
