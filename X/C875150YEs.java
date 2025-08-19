package X;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.android.bst.api.BstBindBuilder;
import com.bytedance.android.bst.api.BstBindItem;
import com.bytedance.android.bst.api.BstSDK;
import com.bytedance.android.bst.models.SearchShoppingMediaModel;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.discover.model.SearchCommodityAwemeExtra;
import com.ss.android.ugc.aweme.discover.model.SearchUser;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.flowfeed.utils.a0;
import com.ss.android.ugc.aweme.live.utils.AwemeUtilsKt;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import java.util.HashMap;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0YEs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C875150YEs {
    public static void LIZ(SearchCommodityAwemeExtra commodity, SearchUser searchUser, View view, int i, ItemMobParam itemMobParam) {
        Aweme liveInfo;
        Intrinsics.checkNotNullParameter(commodity, "commodity");
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(itemMobParam, "itemMobParam");
        String string = null;
        if (C876370YJk.LIZ(view, null)) {
            String productId = commodity.getProductId();
            if (productId == null) {
                productId = "";
            }
            SearchShoppingMediaModel searchShoppingMediaModel = new SearchShoppingMediaModel(productId, 0, "live", 0);
            if (searchUser != null && (liveInfo = searchUser.getLiveInfo()) != null) {
                HashMap<String, Object> extraInfo = searchShoppingMediaModel.getExtraInfo();
                Room roomLIZ = AwemeUtilsKt.LIZ(liveInfo);
                if (roomLIZ != null) {
                    string = Long.valueOf(roomLIZ.getId()).toString();
                }
                extraInfo.put("room_id", string);
                searchShoppingMediaModel.getExtraInfo().put("group_id", liveInfo.getGroupId());
                searchShoppingMediaModel.getExtraInfo().put("search_id", itemMobParam.LJIIL);
                searchShoppingMediaModel.getExtraInfo().put("search_params", itemMobParam.LJIILIIL);
                searchShoppingMediaModel.getExtraInfo().put("search_keyword", itemMobParam.LJFF);
            }
            BstBindBuilder bstBindBuilder = new BstBindBuilder();
            bstBindBuilder.setView(view);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("c3265.d90895_i");
            sb.append(itemMobParam.LJIIZILJ + 1);
            sb.append("_i");
            sb.append(i + 1);
            bstBindBuilder.setBtm(StringBuilderCache.release(sb));
            bstBindBuilder.setModel(searchShoppingMediaModel);
            bstBindBuilder.setUniqueKey(commodity);
            BstBindItem bstBindItemBuild = bstBindBuilder.build();
            if (bstBindItemBuild != null) {
                BstSDK.bindView(bstBindItemBuild);
            }
        }
    }

    public static C875110YEo LIZJ(ViewGroup parent, InterfaceC872300Y3t provider, C0Y11 playVideoObserver, a0 a0Var, Function2 function2, float f, String str) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(provider, "provider");
        Intrinsics.checkNotNullParameter(playVideoObserver, "playVideoObserver");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d31cd, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return new C875110YEo(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, function2, provider, playVideoObserver, a0Var, f, str);
    }

    /* JADX WARN: Removed duplicated region for block: B:63:0x020f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZIZ(final X.C875110YEo r14, android.view.ViewGroup r15, com.ss.android.ugc.aweme.discover.model.SearchAggregateCommodity r16, final com.ss.android.ugc.aweme.discover.model.SearchUser r17, com.ss.android.ugc.aweme.search.mob.ItemMobParam r18, int r19, X.C875170YEu r20) {
        /*
            Method dump skipped, instructions count: 923
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C875150YEs.LIZIZ(X.0YEo, android.view.ViewGroup, com.ss.android.ugc.aweme.discover.model.SearchAggregateCommodity, com.ss.android.ugc.aweme.discover.model.SearchUser, com.ss.android.ugc.aweme.search.mob.ItemMobParam, int, X.0YEu):void");
    }
}
