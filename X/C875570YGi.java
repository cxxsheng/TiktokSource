package X;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.discover.model.Commodity;
import com.ss.android.ugc.aweme.discover.model.SearchUser;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0YGi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C875570YGi {
    public static boolean LIZLLL(SearchUser searchUser) {
        Intrinsics.checkNotNullParameter(searchUser, "searchUser");
        List<Commodity> productList = searchUser.getProductList();
        int i = C875110YEo.A;
        if (searchUser.getLiveInfo() == null && productList != null && productList.size() >= 3) {
            return true;
        }
        return false;
    }

    public static C875580YGj LIZJ(ViewGroup parent, int i, C875640YGp bindParams) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(bindParams, "bindParams");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d31bc, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return new C875580YGj(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, i, bindParams);
    }

    public static void LIZ(C875580YGj searchProducts, ViewGroup commoditiesContainer, SearchUser searchUser, ItemMobParam itemMobParam, View view) {
        Intrinsics.checkNotNullParameter(searchProducts, "searchProducts");
        Intrinsics.checkNotNullParameter(commoditiesContainer, "commoditiesContainer");
        Intrinsics.checkNotNullParameter(searchUser, "searchUser");
        Intrinsics.checkNotNullParameter(itemMobParam, "itemMobParam");
        List<Commodity> productList = searchUser.getProductList();
        if (view != null) {
            view.setVisibility(8);
        }
        if (productList != null && LIZLLL(searchUser)) {
            commoditiesContainer.setVisibility(0);
            for (Commodity commodity : productList) {
                if (commodity != null) {
                    commodity.setSearchUser(searchUser);
                }
            }
            searchProducts.getClass();
            C0YH5 c0yh5 = searchProducts.LIZJ;
            c0yh5.A = itemMobParam;
            c0yh5.setData(productList);
            return;
        }
        commoditiesContainer.setVisibility(8);
        if (view != null) {
            view.setVisibility(0);
        }
    }
}
