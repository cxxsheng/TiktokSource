package X;

import android.view.View;
import com.ss.android.ugc.aweme.discover.mixfeed.SearchMixFeed;
import com.ss.android.ugc.aweme.search.dynamic.base.model.DynamicCardData;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import com.ss.android.ugc.aweme.search.mob.SearchCardHeightMobEvent;
import com.ss.android.ugc.aweme.search.utils.SearchDensityTool;
import com.ss.android.ugc.aweme.search.utils.SearchTools;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Map;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0YnK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class RunnableC888950YnK<T> implements Runnable {
    public CallbackRunnable _d_p;
    public final View a;
    public final T b;
    public final int c;
    public final ItemMobParam d;

    @Override // java.lang.Runnable
    public final void run() {
        final SearchCardHeightMobEvent searchCardHeightMobEvent = new SearchCardHeightMobEvent();
        TimonTransmit.android_view_View_post(this.a, new Runnable(this) { // from class: X.0YnJ
            public CallbackRunnable _d_p;
            public final /* synthetic */ RunnableC888950YnK<T> a;

            {
                this.a = this;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.lang.Runnable
            public final void run() {
                int height;
                String str;
                String str2;
                String str3;
                String str4;
                if (this.a.a.getMeasuredHeight() != 0) {
                    height = this.a.a.getMeasuredHeight();
                } else {
                    height = this.a.a.getHeight();
                }
                if (this.a.d == null) {
                    return;
                }
                Lazy lazy = SearchTools.LIZ;
                int iLIZJ = SearchDensityTool.LIZJ(height);
                T t2 = this.a.b;
                String str5 = null;
                if (t2 instanceof SearchMixFeed) {
                    SearchMixFeed searchMixFeed = (SearchMixFeed) t2;
                    if (searchMixFeed.cardHeightPosted) {
                        return;
                    }
                    Map<String, String> serverLogData = searchMixFeed.getServerLogData();
                    if (serverLogData != null) {
                        str3 = serverLogData.get("search_result_id");
                    } else {
                        str3 = null;
                    }
                    Map<String, String> serverLogData2 = ((SearchMixFeed) this.a.b).getServerLogData();
                    if (serverLogData2 != null) {
                        str4 = serverLogData2.get("token_type");
                    } else {
                        str4 = null;
                    }
                    Map<String, String> serverLogData3 = ((SearchMixFeed) this.a.b).getServerLogData();
                    if (serverLogData3 != null) {
                        str5 = serverLogData3.get("is_ad");
                    }
                    RunnableC888950YnK<T> runnableC888950YnK = this.a;
                    ((SearchMixFeed) runnableC888950YnK.b).cardHeightPosted = true;
                    SearchCardHeightMobEvent searchCardHeightMobEvent2 = searchCardHeightMobEvent;
                    searchCardHeightMobEvent2.LJJIJIIJI(runnableC888950YnK.d.LJII);
                    searchCardHeightMobEvent2.LJJLIIJ(Integer.valueOf(this.a.c));
                    searchCardHeightMobEvent2.LJJLL(this.a.d.LJIIL);
                    searchCardHeightMobEvent2.LJLI(str3);
                    searchCardHeightMobEvent2.LJJI("token_type", str4);
                    searchCardHeightMobEvent2.LJJI("is_ad", str5);
                    searchCardHeightMobEvent2.LJJZ(this.a.d.LJFF);
                    searchCardHeightMobEvent2.LJJI("card_height", String.valueOf(iLIZJ));
                    searchCardHeightMobEvent2.post();
                    return;
                }
                if (!(t2 instanceof DynamicCardData) || ((DynamicCardData) t2).getCardHeightPosted()) {
                    return;
                }
                Map<String, String> serverLogData4 = ((DynamicCardData) this.a.b).getServerLogData();
                if (serverLogData4 != null) {
                    str = serverLogData4.get("search_result_id");
                } else {
                    str = null;
                }
                Map<String, String> serverLogData5 = ((DynamicCardData) this.a.b).getServerLogData();
                if (serverLogData5 != null) {
                    str2 = serverLogData5.get("token_type");
                } else {
                    str2 = null;
                }
                Map<String, String> serverLogData6 = ((DynamicCardData) this.a.b).getServerLogData();
                if (serverLogData6 != null) {
                    str5 = serverLogData6.get("is_ad");
                }
                ((DynamicCardData) this.a.b).setCardHeightPosted(true);
                SearchCardHeightMobEvent searchCardHeightMobEvent3 = searchCardHeightMobEvent;
                searchCardHeightMobEvent3.LJJIJIIJI(this.a.d.LJII);
                searchCardHeightMobEvent3.LJJLIIJ(Integer.valueOf(this.a.c));
                searchCardHeightMobEvent3.LJJLL(this.a.d.LJIIL);
                searchCardHeightMobEvent3.LJLI(str);
                searchCardHeightMobEvent3.LJJI("token_type", str2);
                searchCardHeightMobEvent3.LJJI("is_ad", str5);
                searchCardHeightMobEvent3.LJJZ(this.a.d.LJFF);
                searchCardHeightMobEvent3.LJJI("card_height", String.valueOf(iLIZJ));
                searchCardHeightMobEvent3.post();
            }
        });
    }

    public RunnableC888950YnK(View view, T t2, int i, ItemMobParam itemMobParam) {
        Intrinsics.checkNotNullParameter(view, "view");
        this.a = view;
        this.b = t2;
        this.c = i;
        this.d = itemMobParam;
    }
}
