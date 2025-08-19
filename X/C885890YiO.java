package X;

import Y.AObjectS159S0100000_21;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.discover.absettings.PopularRecommendImageExp;
import com.ss.android.ugc.aweme.discover.absettings.SearchClickRecomOptExp;
import com.ss.android.ugc.aweme.discover.mixfeed.viewholder.RecomWordsViewHolder;
import com.ss.android.ugc.aweme.discover.model.suggest.PopularRecommendData;
import com.ss.android.ugc.aweme.discover.model.suggest.RecomWordData;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.mix.SearchCommonCard;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.mix.card.DividerCard;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.mix.card.popular.ext.PopularRecommendCardStyle;
import com.ss.android.ugc.aweme.search.abtest.experiment.DistanceConfig;
import com.ss.android.ugc.aweme.search.model.SearchEnterParam;
import com.ss.android.ugc.aweme.search.model.SearchResultParam;
import com.ss.android.ugc.aweme.search.model.card.ISearchData;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* renamed from: X.0YiO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C885890YiO implements InterfaceC886860Yjx {
    public final InterfaceC886530YjQ LIZ;
    public final InterfaceC886820Yjt LIZIZ;
    public View LIZJ;
    public TextView LIZLLL;
    public RecyclerView LJ;
    public RecomWordsViewHolder LJFF;
    public final int LJI;
    public final AObjectS159S0100000_21 LJII;
    public LinearLayout LJIIIIZZ;
    public ImageView LJIIIZ;
    public C869760XxT LJIIJ;
    public boolean LJIIJJI;
    public final Lazy LJIIL;

    @Override // X.InterfaceC886860Yjx
    public final boolean LIZ() {
        RecomWordsViewHolder recomWordsViewHolder = this.LJFF;
        if (recomWordsViewHolder == null || !recomWordsViewHolder.LIZLLL()) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC886860Yjx
    public final boolean isShowing() {
        RecomWordsViewHolder recomWordsViewHolder = this.LJFF;
        if (recomWordsViewHolder == null || recomWordsViewHolder.LIZ.getVisibility() != 0) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC886860Yjx
    public final void hide() {
        RecomWordsViewHolder recomWordsViewHolder;
        if ((isShowing() || LIZ()) && (recomWordsViewHolder = this.LJFF) != null) {
            recomWordsViewHolder.LIZJ(false);
        }
    }

    public final int LJIIIIZZ() {
        DividerCard dividerCard;
        C887630YlC value;
        SearchCommonCard searchCommonCard;
        InterfaceC886820Yjt interfaceC886820Yjt = this.LIZIZ;
        InterfaceC887440Ykt interfaceC887440YktLJJZZIII = null;
        if ((interfaceC886820Yjt instanceof SearchCommonCard) && (searchCommonCard = (SearchCommonCard) interfaceC886820Yjt) != null) {
            interfaceC887440YktLJJZZIII = searchCommonCard.LJJZZIII("card_divider");
        }
        if ((interfaceC887440YktLJJZZIII instanceof DividerCard) && (dividerCard = (DividerCard) interfaceC887440YktLJJZZIII) != null && dividerCard.LIZLLL.isInitialized() && (value = dividerCard.LIZLLL.getValue()) != null && value.getVisibility() == 0) {
            return value.getLayoutParams().height;
        }
        return 0;
    }

    @Override // X.InterfaceC886930Yk4
    public final void onAttach() {
        final PopularRecommendData popularRecommendData;
        this.LIZ.LJJLIIIJJI().observe(this.LIZ.getFragment(), this.LJII);
        ISearchData iSearchDataLIZJ = C0YY4.LIZJ(this.LIZ.LJJJJI());
        if (iSearchDataLIZJ != null && (popularRecommendData = iSearchDataLIZJ.getPopularRecommendData()) != null) {
            InterfaceC886480YjL interfaceC886480YjLLJJJLZIJ = this.LIZ.LJJJLZIJ();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("consumeDataOnAttach ");
            sb.append(this.LIZ.getPosition());
            sb.append(" popularRecommendData: ");
            sb.append(popularRecommendData);
            interfaceC886480YjLLJJJLZIJ.d(StringBuilderCache.release(sb));
            View view = this.LIZJ;
            if (view != null) {
                TimonTransmit.android_view_View_post(view, new Runnable() { // from class: X.0YiW
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        if (this.a.LIZ.isAttached()) {
                            this.a.LIZ.LJJJJJL().LIZJ(popularRecommendData);
                        }
                    }
                });
            }
        }
        if (isShowing()) {
            C886510YjO.LIZIZ("card is attached");
        }
    }

    @Override // X.InterfaceC886930Yk4
    public final void onDetach() {
        RecyclerView recyclerViewLJJJJZI;
        this.LIZ.LJJLIIIJJI().removeObserver(this.LJII);
        ISearchData iSearchDataLIZJ = C0YY4.LIZJ(this.LIZ.LJJJJI());
        if (iSearchDataLIZJ != null) {
            iSearchDataLIZJ.setPopularRecommendData(null);
        }
        boolean zIsShowing = isShowing();
        boolean zLIZ = LIZ();
        if (zIsShowing || zLIZ) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("card is detached, showing");
            sb.append(zIsShowing);
            sb.append(" fakeShowing");
            sb.append(zLIZ);
            C886510YjO.LIZIZ(StringBuilderCache.release(sb));
            final int position = this.LIZ.getPosition();
            if (position >= 0 && (recyclerViewLJJJJZI = this.LIZ.LJJJJZI()) != null) {
                TimonTransmit.android_view_View_post(recyclerViewLJJJJZI, new Runnable() { // from class: X.0YiR
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        RecyclerView.Adapter adapter;
                        RecyclerView recyclerViewLJJJJZI2 = this.a.LIZ.LJJJJZI();
                        if (recyclerViewLJJJJZI2 != null && (adapter = recyclerViewLJJJJZI2.getAdapter()) != null) {
                            adapter.notifyItemChanged(position, 0);
                        }
                    }
                });
            }
        }
    }

    @Override // X.InterfaceC886860Yjx
    public final View LJI() {
        int i;
        TextView textView;
        Context context = this.LIZ.getContext();
        if (C885820YiH.LIZJ()) {
            i = R.layout.__res_0x7f0d30df;
        } else {
            i = R.layout.__res_0x7f0d3115;
        }
        View viewLIZIZ = C2234501CQz.LIZIZ(context, i, this.LIZ.getParentView(), false, -1);
        this.LIZJ = viewLIZIZ;
        Intrinsics.checkNotNull(viewLIZIZ);
        if (C885820YiH.LIZJ()) {
            textView = null;
        } else {
            textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZIZ, R.id.tv_title);
        }
        this.LIZLLL = textView;
        this.LJ = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZIZ, R.id.e1v);
        TextView textView2 = this.LIZLLL;
        if (textView2 != null) {
            C885820YiH.LJ(textView2);
            textView2.setText(SearchClickRecomOptExp.LIZ().LJ());
        }
        this.LJIIIIZZ = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZIZ, R.id.ied);
        viewLIZIZ.setVisibility(8);
        if (!C885820YiH.LIZIZ()) {
            LJII(false);
        }
        RecyclerView recyclerView = this.LJ;
        if (recyclerView != null) {
            if (C885820YiH.LIZJ()) {
                C1072340du1.LIZJ(recyclerView, PopularRecommendCardStyle.LIZ());
                C1072340du1.LIZLLL(recyclerView, Math.max(0, PopularRecommendCardStyle.LIZIZ() - ((int) C901003Xh.LIZ(C885080Yh5.LIZ.getCellSpace()))));
            } else {
                ViewGroup.LayoutParams layoutParams = recyclerView.getLayoutParams();
                Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                marginLayoutParams.setMargins(0, ((Number) PopularRecommendCardStyle.LIZLLL.getValue()).intValue(), 0, 0);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(recyclerView, marginLayoutParams);
            }
        }
        TextView textView3 = this.LIZLLL;
        if (textView3 != null) {
            ViewGroup.LayoutParams layoutParams2 = textView3.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams2, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams2;
            marginLayoutParams2.topMargin = 0;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView3, marginLayoutParams2);
        }
        TextView textView4 = this.LIZLLL;
        if (textView4 != null) {
            C885820YiH.LIZ(textView4);
        }
        return viewLIZIZ;
    }

    public final void LJII(boolean z) {
        int top;
        View view = this.LIZJ;
        if (view != null) {
            if (C885820YiH.LIZIZ() && z) {
                DistanceConfig distanceConfig = (DistanceConfig) PopularRecommendImageExp.LIZJ.getValue();
                view.setPadding(distanceConfig.getLeft(), Math.max(0, distanceConfig.getTop() - LJIIIIZZ()), distanceConfig.getRight(), distanceConfig.getBottom());
            } else {
                DistanceConfig distanceConfig2 = (DistanceConfig) PopularRecommendCardStyle.LIZJ.getValue();
                if (C885820YiH.LIZJ()) {
                    top = Math.max(0, distanceConfig2.getTop() - LJIIIIZZ());
                } else {
                    top = distanceConfig2.getTop();
                }
                view.setPadding(distanceConfig2.getLeft(), top, distanceConfig2.getRight(), distanceConfig2.getBottom());
            }
        }
    }

    public final void LJIIIZ(RecomWordData recomWordData) throws JSONException {
        String enterSearchFrom;
        String keyword;
        SearchEnterParam searchEnterParam;
        SearchResultParam searchResultParamLJJJZ = this.LIZ.LJJJZ();
        JSONObject jSONObject = new JSONObject();
        SearchResultParam searchResultParamLJJJZ2 = this.LIZ.LJJJZ();
        if (searchResultParamLJJJZ2 != null && (searchEnterParam = searchResultParamLJJJZ2.getSearchEnterParam()) != null) {
            enterSearchFrom = searchEnterParam.getEnterSearchFrom();
        } else {
            enterSearchFrom = null;
        }
        jSONObject.put("enter_from", enterSearchFrom);
        jSONObject.put("group_id", recomWordData.LIZLLL());
        jSONObject.put("page_name", "click_recom");
        if (searchResultParamLJJJZ == null || (keyword = searchResultParamLJJJZ.getKeyword()) == null) {
            keyword = "";
        }
        jSONObject.put("query", keyword);
        jSONObject.put("search_id", C1176270gbe.LIZLLL());
        TrackerAttributionWrapper.mobClickHelperOnEventV3("search_recom_feedback_click", jSONObject, "com.ss.android.ugc.aweme.discover.ui.feedcontainer.mix.card.popular.module.PopularRecommendViewV2", "com.ss.android.ugc.aweme.discover.ui.feedcontainer.mix.card.popular.module.PopularRecommendViewV2", "sendFeedBackClickEvent", "(Lcom/ss/android/ugc/aweme/discover/model/suggest/RecomWordData;)V", "0");
    }

    public C885890YiO(C886710Yji cardContext, InterfaceC886820Yjt mixBaseCardAbility) {
        Intrinsics.checkNotNullParameter(cardContext, "cardContext");
        Intrinsics.checkNotNullParameter(mixBaseCardAbility, "mixBaseCardAbility");
        this.LIZ = cardContext;
        this.LIZIZ = mixBaseCardAbility;
        this.LJI = C885820YiH.LIZLLL();
        this.LJII = new AObjectS159S0100000_21(this, 238);
        this.LJIIL = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 605));
    }
}
