package X;

import Y.ACListenerS13S0201000_21;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.commercialize.search.service.CommercialFlowFeedService;
import com.ss.android.ugc.aweme.commercialize.search.service.ICommercialFlowFeedService;
import com.ss.android.ugc.aweme.discover.commodity.holder.optimize.SearchLiveCommodityDoubleViewHolder;
import com.ss.android.ugc.aweme.discover.model.SearchAggregateCommodity;
import com.ss.android.ugc.aweme.flowfeed.utils.a0;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* renamed from: X.0YJT, reason: invalid class name */
/* loaded from: classes15.dex */
public class C0YJT extends SearchLiveCommodityDoubleViewHolder {
    public static final /* synthetic */ int T = 0;
    public final Function2<SearchAggregateCommodity, RecyclerView.ViewHolder, Unit> R;
    public final C0YJW S;

    @Override // com.ss.android.ugc.aweme.discover.commodity.holder.optimize.SearchLiveCommodityDoubleViewHolder
    public Function2<SearchAggregateCommodity, RecyclerView.ViewHolder, Unit> O2() {
        return this.R;
    }

    @Override // com.ss.android.ugc.aweme.discover.commodity.holder.optimize.SearchLiveCommodityDoubleViewHolder
    public final void N2() {
        C0YJW c0yjw = this.S;
        if (c0yjw != null) {
            c0yjw.LIZIZ();
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.commodity.holder.optimize.SearchLiveCommodityDoubleViewHolder, com.ss.android.ugc.aweme.discover.commodity.holder.optimize.BaseSearchLiveCommodityViewHolder, X.InterfaceC877010YLw
    public final void LJLZ(String type, int i, SearchAggregateCommodity searchAggregateCommodity) throws JSONException, NumberFormatException {
        Intrinsics.checkNotNullParameter(searchAggregateCommodity, "searchAggregateCommodity");
        Intrinsics.checkNotNullParameter(type, "type");
        super.LJLZ(type, i, searchAggregateCommodity);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.itemView, new ACListenerS13S0201000_21(this, searchAggregateCommodity, i, 2));
        C0YJW c0yjw = this.S;
        if (c0yjw != null) {
            c0yjw.LJFF(searchAggregateCommodity.getVersion(), searchAggregateCommodity.getAweme(), false);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C0YJT(View itemView, Function2 function2, InterfaceC872300Y3t provider, C0Y11 playVideoObserver, a0 a0Var, Fragment fragment, Integer num, String str, int i) {
        C875440YFv mPlayVideoObserverDelegate;
        String str2 = str;
        Integer num2 = num;
        Fragment fragment2 = fragment;
        Object[] objArr = 0;
        if ((i & 32) != 0) {
            mPlayVideoObserverDelegate = new C875440YFv(playVideoObserver);
        } else {
            mPlayVideoObserverDelegate = null;
        }
        fragment2 = (i & 64) != 0 ? null : fragment2;
        num2 = (i & 128) != 0 ? null : num2;
        str2 = (i & 256) != 0 ? null : str2;
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(provider, "provider");
        Intrinsics.checkNotNullParameter(playVideoObserver, "playVideoObserver");
        Intrinsics.checkNotNullParameter(mPlayVideoObserverDelegate, "mPlayVideoObserverDelegate");
        super(itemView, function2, provider, playVideoObserver, a0Var, fragment2, num2, objArr == true ? 1 : 0, str2, 128);
        this.R = function2;
        ICommercialFlowFeedService iCommercialFlowFeedServiceLIZ = CommercialFlowFeedService.LIZ();
        this.S = iCommercialFlowFeedServiceLIZ != null ? iCommercialFlowFeedServiceLIZ.LJIJI(getContext(), itemView) : null;
        itemView.addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: X.0YJV
            @Override // android.view.View.OnAttachStateChangeListener
            public final void onViewAttachedToWindow(View v) {
                Intrinsics.checkNotNullParameter(v, "v");
                C0YJW c0yjw = this.a.S;
                if (c0yjw != null) {
                    c0yjw.LIZ();
                }
            }

            @Override // android.view.View.OnAttachStateChangeListener
            public final void onViewDetachedFromWindow(View v) {
                Intrinsics.checkNotNullParameter(v, "v");
                C0YJW c0yjw = this.a.S;
                if (c0yjw != null) {
                    c0yjw.LIZLLL();
                }
            }
        });
        C0Y9M dataProvider = w2().getDataProvider();
        if (dataProvider != null) {
            dataProvider.o = new AbstractC874830YDm() { // from class: X.0YJU
                @Override // X.AbstractC874830YDm, X.InterfaceC909250Zey
                public final void onFirstFrame() {
                    C0YJW c0yjw = this.a.S;
                    if (c0yjw != null) {
                        c0yjw.LJ();
                    }
                }
            };
        }
    }
}
