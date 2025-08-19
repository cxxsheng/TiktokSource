package X;

import Y.ACListenerS16S0200000_2;
import android.content.Context;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.discover.mixfeed.SearchMixFeed;
import com.ss.android.ugc.aweme.discover.model.SearchCommodityAwemeExtra;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0YDj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public class C874800YDj {
    public final ViewGroup LIZ;
    public final TextView LIZIZ;
    public final TextView LIZJ;
    public final C874890YDs LIZLLL;

    public C874800YDj(ViewGroup commodityContainer) {
        Intrinsics.checkNotNullParameter(commodityContainer, "commodityContainer");
        this.LIZ = commodityContainer;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(commodityContainer, R.id.ejr);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        RecyclerView recyclerView = (RecyclerView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(commodityContainer, R.id.count);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.LIZIZ = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(commodityContainer, R.id.l4__res_0x7f0a51bf);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.LIZJ = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        final Context context = commodityContainer.getContext();
        recyclerView.setLayoutManager(new LinearLayoutManager(context, 0, false));
        recyclerView.addItemDecoration(new RecyclerView.ItemDecoration() { // from class: X.05Tz
            @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
            public final void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.State state) {
                Intrinsics.checkNotNullParameter(outRect, "outRect");
                Intrinsics.checkNotNullParameter(view, "view");
                Intrinsics.checkNotNullParameter(parent, "parent");
                Intrinsics.checkNotNullParameter(state, "state");
                if (parent.getChildAdapterPosition(view) > 0) {
                    outRect.left = (int) UIUtils.dip2Px(context, 8.0f);
                }
            }
        });
        C874890YDs c874890YDs = new C874890YDs();
        this.LIZLLL = c874890YDs;
        recyclerView.setAdapter(c874890YDs);
    }

    public void LIZ(SearchMixFeed searchMixFeed, ItemMobParam itemMobParam, Function1<? super SearchCommodityAwemeExtra, Unit> cb) {
        Intrinsics.checkNotNullParameter(searchMixFeed, "searchMixFeed");
        Intrinsics.checkNotNullParameter(itemMobParam, "itemMobParam");
        Intrinsics.checkNotNullParameter(cb, "cb");
        if (searchMixFeed.getAweme() != null) {
            C874890YDs c874890YDs = this.LIZLLL;
            List<SearchCommodityAwemeExtra> commodityList = searchMixFeed.commodityList;
            Intrinsics.checkNotNullExpressionValue(commodityList, "commodityList");
            c874890YDs.getClass();
            ((ArrayList) c874890YDs.a).clear();
            if (commodityList.isEmpty()) {
                c874890YDs.b = false;
            } else if (commodityList.size() <= 5) {
                ((ArrayList) c874890YDs.a).addAll(commodityList);
                c874890YDs.b = false;
            } else {
                ((ArrayList) c874890YDs.a).addAll(commodityList.subList(0, 5));
                c874890YDs.b = true;
            }
            c874890YDs.c = cb;
            c874890YDs.notifyDataSetChanged();
        }
        C874810YDk c874810YDk = searchMixFeed.searchExtraInAweme;
        if (c874810YDk != null) {
            C0YFI c0yfiLIZ = c874810YDk.LIZ();
            if (c0yfiLIZ != null) {
                String strLIZJ = c0yfiLIZ.LIZJ();
                this.LIZIZ.setText(strLIZJ);
                this.LIZIZ.setContentDescription(strLIZJ);
                C874810YDk c874810YDk2 = searchMixFeed.searchExtraInAweme;
                if (c874810YDk2 != null) {
                    C0YFI c0yfiLIZ2 = c874810YDk2.LIZ();
                    if (c0yfiLIZ2 != null) {
                        String strLIZ = c0yfiLIZ2.LIZ();
                        this.LIZJ.setText(strLIZ);
                        this.LIZJ.setContentDescription(strLIZ);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.LIZ, new ACListenerS16S0200000_2(searchMixFeed, (SearchMixFeed) cb, (Function1<? super SearchCommodityAwemeExtra, Unit>) 429));
                        return;
                    }
                    "Required value was null.".toString();
                    throw new IllegalStateException("Required value was null.");
                }
                "Required value was null.".toString();
                throw new IllegalStateException("Required value was null.");
            }
            "Required value was null.".toString();
            throw new IllegalStateException("Required value was null.");
        }
        "Required value was null.".toString();
        throw new IllegalStateException("Required value was null.");
    }
}
