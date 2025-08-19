package X;

import Y.ACListenerS34S0200000_21;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.commercialize.search.service.CommercialFlowFeedService;
import com.ss.android.ugc.aweme.commercialize.search.service.ICommercialFlowFeedService;
import com.ss.android.ugc.aweme.discover.commodity.holder.optimize.SearchLiveCommoditySingleViewHolder;
import com.ss.android.ugc.aweme.discover.model.SearchAggregateCommodity;
import com.ss.android.ugc.aweme.flowfeed.utils.a0;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* renamed from: X.0YJY, reason: invalid class name */
/* loaded from: classes15.dex */
public class C0YJY extends SearchLiveCommoditySingleViewHolder {
    public static final /* synthetic */ int U = 0;
    public final Function2<SearchAggregateCommodity, RecyclerView.ViewHolder, Unit> S;
    public final C0YJW T;

    @Override // com.ss.android.ugc.aweme.discover.commodity.holder.optimize.SearchLiveCommoditySingleViewHolder
    public Function2<SearchAggregateCommodity, RecyclerView.ViewHolder, Unit> N2() {
        return this.S;
    }

    @Override // com.ss.android.ugc.aweme.discover.commodity.holder.optimize.SearchLiveCommoditySingleViewHolder
    public final void M2() {
        C0YJW c0yjw = this.T;
        if (c0yjw != null) {
            c0yjw.LIZIZ();
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.commodity.holder.optimize.SearchLiveCommoditySingleViewHolder, com.ss.android.ugc.aweme.discover.commodity.holder.optimize.BaseSearchLiveCommodityViewHolder, X.InterfaceC877010YLw
    public final void LJLZ(String type, int i, SearchAggregateCommodity searchAggregateCommodity) throws JSONException, NumberFormatException {
        Intrinsics.checkNotNullParameter(searchAggregateCommodity, "searchAggregateCommodity");
        Intrinsics.checkNotNullParameter(type, "type");
        super.LJLZ(type, i, searchAggregateCommodity);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.itemView, new ACListenerS34S0200000_21(this, searchAggregateCommodity, 22));
        C0YJW c0yjw = this.T;
        if (c0yjw != null) {
            c0yjw.LJFF(searchAggregateCommodity.getVersion(), searchAggregateCommodity.getAweme(), true);
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /* JADX WARN: Multi-variable type inference failed */
    public C0YJY(int i, View itemView, Fragment fragment, InterfaceC872300Y3t provider, C0Y11 playVideoObserver, a0 a0Var, Integer num, String str, Function2 function2) {
        String str2 = str;
        Object[] objArr = 0;
        Integer num2 = (i & 64) != 0 ? null : num;
        str2 = (i & 128) != 0 ? null : str2;
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(provider, "provider");
        Intrinsics.checkNotNullParameter(playVideoObserver, "playVideoObserver");
        super(itemView, function2, provider, playVideoObserver, a0Var, fragment, num2, objArr == true ? 1 : 0, str2, 128);
        this.S = function2;
        ICommercialFlowFeedService iCommercialFlowFeedServiceLIZ = CommercialFlowFeedService.LIZ();
        this.T = iCommercialFlowFeedServiceLIZ != null ? iCommercialFlowFeedServiceLIZ.LJIJI(getContext(), itemView) : null;
        itemView.addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: X.0YJZ
            @Override // android.view.View.OnAttachStateChangeListener
            public final void onViewAttachedToWindow(View v) {
                Intrinsics.checkNotNullParameter(v, "v");
                C0YJW c0yjw = this.a.T;
                if (c0yjw != null) {
                    c0yjw.LIZ();
                }
            }

            @Override // android.view.View.OnAttachStateChangeListener
            public final void onViewDetachedFromWindow(View v) {
                Intrinsics.checkNotNullParameter(v, "v");
                C0YJW c0yjw = this.a.T;
                if (c0yjw != null) {
                    c0yjw.LIZLLL();
                }
            }
        });
        C0Y9M dataProvider = w2().getDataProvider();
        if (dataProvider != null) {
            dataProvider.o = new AbstractC874830YDm() { // from class: X.0YJX
                @Override // X.AbstractC874830YDm, X.InterfaceC909250Zey
                public final void onFirstFrame() {
                    C0YJW c0yjw = this.a.T;
                    if (c0yjw != null) {
                        c0yjw.LJ();
                    }
                }
            };
        }
    }
}
