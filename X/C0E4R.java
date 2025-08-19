package X;

import Y.ACListenerS20S0200000_7;
import Y.ACListenerS44S0100000_7;
import Y.AObjectS141S0100000_1;
import Y.AObjectS147S0100000_7;
import Y.AObjectS68S0200000_7;
import android.graphics.Paint;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.model.BtmItemBuilder;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.ec.core.imagex.ImageHelper;
import com.bytedance.android.ec.core.plugin.PluginResourcesKt;
import com.bytedance.android.ec.core.utils.ECQuickUtilKt;
import com.bytedance.android.ec.core.utils.ScreenUtils;
import com.bytedance.android.ec.core.widget.flow.FlowLayout;
import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.android.ec.store.common.uiext.ExtensionsKt;
import com.bytedance.android.shopping.store.repository.vo.SearchSuggestWord;
import com.bytedance.android.shopping.store.search.presenter.ShopSearchHotViewPresenter$fillHotWordsByRequest$1;
import com.bytedance.android.shopping.store.search.viewmodel.ShopSearchViewModel;
import com.bytedance.android.shopping.store.settings.ECShopABSettings;
import com.bytedance.android.ui.ec.widget.ecdraweeview.ECDraweeView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenter;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS891S0100000_7;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;

/* renamed from: X.0E4R, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0E4R extends QPresenter {
    public int a;
    public List<SearchSuggestWord> b;
    public final List<SearchSuggestWord> c = new ArrayList();
    public final QLiveData<List<SearchSuggestWord>> d = new QLiveData<>();
    public final QLiveData<Integer> e = new QLiveData<>();
    public FlowLayout f;
    public ShopSearchViewModel g;

    public final int X() {
        int visibleViewCount;
        List<SearchSuggestWord> list = this.b;
        if ((list == null || list.isEmpty()) && 1 != 0) {
            return 8;
        }
        if (ECShopABSettings.getEC_SHOP_SEARCH_GUIDE_STYLE() == 2) {
            int size = list.size();
            FlowLayout flowLayout = this.f;
            if (flowLayout != null) {
                visibleViewCount = flowLayout.getVisibleViewCount();
            } else {
                visibleViewCount = 0;
            }
            if (size > visibleViewCount) {
                return 0;
            }
            return 8;
        }
        if (list.size() > 12) {
            return 0;
        }
        return 8;
    }

    public final List<SearchSuggestWord> W() {
        ((ArrayList) this.c).clear();
        List<SearchSuggestWord> list = this.b;
        int i = 0;
        if (list != null && !list.isEmpty()) {
            int i2 = this.a;
            List<SearchSuggestWord> list2 = this.b;
            Intrinsics.checkNotNull(list2);
            if (i2 >= list2.size()) {
                this.a = 0;
            }
            if (ECShopABSettings.getEC_SHOP_SEARCH_GUIDE_STYLE() == 2) {
                List<SearchSuggestWord> list3 = this.c;
                List<SearchSuggestWord> list4 = this.b;
                Intrinsics.checkNotNull(list4);
                int i3 = this.a;
                List<SearchSuggestWord> list5 = this.b;
                Intrinsics.checkNotNull(list5);
                ((ArrayList) list3).addAll(list4.subList(i3, list5.size()));
            } else {
                List<SearchSuggestWord> list6 = this.c;
                List<SearchSuggestWord> list7 = this.b;
                Intrinsics.checkNotNull(list7);
                int i4 = this.a;
                List<SearchSuggestWord> list8 = this.b;
                Intrinsics.checkNotNull(list8);
                ((ArrayList) list6).addAll(list7.subList(i4, RangesKt___RangesKt.coerceAtMost(i4 + 12, list8.size())));
                this.a += 12;
            }
            for (SearchSuggestWord searchSuggestWord : this.c) {
                int i5 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                searchSuggestWord.setIndex(i);
                i = i5;
            }
            return this.c;
        }
        return this.c;
    }

    public final void Y() {
        ShopSearchViewModel shopSearchViewModel = this.g;
        if (shopSearchViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            shopSearchViewModel = null;
        }
        Pair<String, String>[] pairArr = new Pair[7];
        ShopSearchViewModel shopSearchViewModel2 = this.g;
        if (shopSearchViewModel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            shopSearchViewModel2 = null;
        }
        pairArr[0] = TuplesKt.to("shop_id", shopSearchViewModel2.c.getShopId());
        pairArr[1] = TuplesKt.to("words_num", String.valueOf(C337620D5h.LJI(Integer.valueOf(((ArrayList) this.c).size()))));
        pairArr[2] = TuplesKt.to("words_source", "shop_hot_search");
        pairArr[3] = TuplesKt.to("enter_from", "search_store");
        ShopSearchViewModel shopSearchViewModel3 = this.g;
        if (shopSearchViewModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            shopSearchViewModel3 = null;
        }
        pairArr[4] = TuplesKt.to("enter_from_second", shopSearchViewModel3.c.getEnterFromSecond());
        pairArr[5] = TuplesKt.to("page_name", "ecom_shop_search");
        BtmItemBuilder btmItemBuilder = new BtmItemBuilder("a1.b8121.c369113.d675871", null);
        btmItemBuilder.withPageFinder(PageFinder.via(getView()));
        pairArr[6] = TuplesKt.to("btm_id", btmItemBuilder.obtainEventBtmParams());
        shopSearchViewModel.doEventAction("trending_show", pairArr);
    }

    public final void U() {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        int iLIZ;
        List<String> urlList;
        C0E4T.LIZ(System.currentTimeMillis(), "ec_perf_duration_shop_search", "render_start");
        View view = getQuery().find(R.id.eh4).view();
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        } else {
            marginLayoutParams = null;
        }
        if (marginLayoutParams != null) {
            marginLayoutParams.setMarginStart(C357840Dtj.LIZ(16));
            marginLayoutParams.setMarginEnd(C357840Dtj.LIZ(16));
        }
        view.requestLayout();
        ViewGroup viewGroup = (ViewGroup) getQuery().find(R.id.hd3).view();
        if (ECShopABSettings.getEC_SHOP_SEARCH_GUIDE_STYLE() == 2) {
            FlowLayout flowLayout = new FlowLayout(getQContext().context());
            this.f = flowLayout;
            flowLayout.setMaxLine(3);
            flowLayout.setSpaces(ExtensionsKt.LIZ(8), ExtensionsKt.LIZ(8));
            ViewGroup.MarginLayoutParams marginLayoutParams2 = new ViewGroup.MarginLayoutParams(-1, -1);
            marginLayoutParams2.topMargin = ExtensionsKt.LIZ(8);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(flowLayout, marginLayoutParams2);
            viewGroup.addView(flowLayout);
            this.d.observe(ECQuickUtilKt.lifecycleOwnerSafe(getQContext()), new AObjectS68S0200000_7(flowLayout, this, 7));
        } else {
            C596310NKg c596310NKg = new C596310NKg(getQContext().context(), C357840Dtj.LIZ(16), new ALambdaS891S0100000_7(this, 488));
            viewGroup.addView(c596310NKg);
            this.d.observe(ECQuickUtilKt.lifecycleOwnerSafe(getQContext()), new AObjectS147S0100000_7(c596310NKg, 149));
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(getQuery().find(R.id.eh3).view(), new ACListenerS44S0100000_7(this, 72));
        this.e.observe(ECQuickUtilKt.lifecycleOwnerSafe(getQContext()), new AObjectS141S0100000_1(this, 10));
        if (ECShopABSettings.getEC_SHOP_SEARCH_GUIDE_STYLE() != 2) {
            int screenWidth = ((ScreenUtils.getScreenWidth() - (C357840Dtj.LIZ(16) * 2)) - C357840Dtj.LIZ(16)) / 2;
            Paint paint = new Paint();
            paint.setTextSize(C357840Dtj.LIZ(Float.valueOf(17.0f)));
            List<SearchSuggestWord> list = this.b;
            if (list != null) {
                int i = 0;
                for (Object obj : list) {
                    int i2 = i + 1;
                    if (i < 0) {
                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                    }
                    SearchSuggestWord searchSuggestWord = (SearchSuggestWord) obj;
                    String word = searchSuggestWord.getWord();
                    if (word != null) {
                        ECUrlModel icon = searchSuggestWord.getIcon();
                        if ((icon != null && (urlList = icon.getUrlList()) != null && (!urlList.isEmpty())) || V(searchSuggestWord) != null) {
                            iLIZ = screenWidth - C357840Dtj.LIZ(18);
                        } else {
                            iLIZ = screenWidth;
                        }
                        searchSuggestWord.setTrimWord(word);
                        int length = word.length();
                        int i3 = 5;
                        while (true) {
                            if (i3 < length) {
                                String strSubstring = word.substring(0, i3);
                                Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                                if (paint.measureText(strSubstring) >= iLIZ) {
                                    String strSubstring2 = word.substring(0, i3 - 1);
                                    Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
                                    searchSuggestWord.setTrimWord(strSubstring2);
                                    break;
                                }
                                i3++;
                            }
                        }
                    }
                    i = i2;
                }
            }
        }
        List<SearchSuggestWord> list2 = this.b;
        if (list2 != null && (true ^ list2.isEmpty())) {
            getQuery().find(R.id.g_z_res_0x7f0a32c8).view().setVisibility(0);
            this.e.setValue(Integer.valueOf(X()));
            this.d.setValue(W());
        }
        C0E4T.LIZ(System.currentTimeMillis(), "ec_perf_duration_shop_search", "render_end");
        C0E4T.LIZJ("ec_perf_duration_shop_search");
        Y();
    }

    public static Integer V(SearchSuggestWord searchSuggestWord) {
        Integer intOrNull;
        String wordsType = searchSuggestWord.getWordsType();
        if (wordsType == null || (intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(wordsType)) == null) {
            return null;
        }
        if (intOrNull.intValue() == 1) {
            return Integer.valueOf(R.drawable.__res_0x7f085ca6);
        }
        if (intOrNull.intValue() == 2) {
            return Integer.valueOf(R.drawable.__res_0x7f085ca5);
        }
        if (intOrNull.intValue() != 17) {
            return null;
        }
        return Integer.valueOf(R.drawable.__res_0x7f085ca4);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onBind(QModel qModel) {
        this.g = (ShopSearchViewModel) ECQuickUtilKt.vmOfActivitySafe(getQContext(), ShopSearchViewModel.class);
        PluginResourcesKt.inflate(getQContext().context(), R.layout.__res_0x7f0d0ec1, (ViewGroup) getQuery().find(R.id.g_z_res_0x7f0a32c8).view(), true);
        ShopSearchViewModel shopSearchViewModel = this.g;
        if (shopSearchViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            shopSearchViewModel = null;
        }
        List<SearchSuggestWord> searchSuggestWords = shopSearchViewModel.c.getSearchSuggestWords();
        if (searchSuggestWords != null) {
            this.b = CollectionsKt___CollectionsKt.toMutableList((Collection) searchSuggestWords);
            U();
        } else {
            BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookDefault()), null, null, new ShopSearchHotViewPresenter$fillHotWordsByRequest$1(this, null), 3, null);
        }
    }

    public final View T(SearchSuggestWord searchSuggestWord, Function1<? super View, ? extends View> function1) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        ViewGroup.MarginLayoutParams marginLayoutParams2;
        Z(false, searchSuggestWord);
        ShopSearchViewModel shopSearchViewModel = null;
        View viewInflate = LayoutInflater.from(getQContext().context()).inflate(R.layout.__res_0x7f0d0ed0, (ViewGroup) null);
        Intrinsics.checkNotNull(viewInflate);
        View viewInvoke = function1.invoke(viewInflate);
        Intrinsics.checkNotNull(viewInflate);
        ECDraweeView eCDraweeView = (ECDraweeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.y64);
        eCDraweeView.setVisibility(0);
        ViewGroup.LayoutParams layoutParams = eCDraweeView.getLayoutParams();
        if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
            marginLayoutParams2.setMarginStart(eCDraweeView.getDp(4));
        }
        if (searchSuggestWord.getIcon() != null) {
            Intrinsics.checkNotNull(eCDraweeView);
            ECUrlModel icon = searchSuggestWord.getIcon();
            ShopSearchViewModel shopSearchViewModel2 = this.g;
            if (shopSearchViewModel2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            } else {
                shopSearchViewModel = shopSearchViewModel2;
            }
            ImageHelper.LIZIZ(eCDraweeView, icon, shopSearchViewModel.p, null, null, null, null);
        } else {
            Integer numV = V(searchSuggestWord);
            if (numV != null) {
                eCDraweeView.setImageResource(numV.intValue());
                Intrinsics.checkNotNull(eCDraweeView);
                C0DU9.LJIIIIZZ(eCDraweeView, eCDraweeView.getDp(14));
            } else {
                eCDraweeView.setVisibility(8);
                ViewGroup.LayoutParams layoutParams2 = eCDraweeView.getLayoutParams();
                if ((layoutParams2 instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams2) != null) {
                    marginLayoutParams.setMarginStart(0);
                }
            }
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewInflate, new ACListenerS20S0200000_7(this, searchSuggestWord, 36));
        if (viewInvoke != null) {
            viewInflate = viewInvoke;
        }
        Intrinsics.checkNotNullExpressionValue(viewInflate, "run(...)");
        return viewInflate;
    }

    public final void Z(boolean z, SearchSuggestWord searchSuggestWord) {
        String str;
        if (z) {
            str = "trending_words_click";
        } else {
            str = "trending_words_show";
        }
        ShopSearchViewModel shopSearchViewModel = this.g;
        if (shopSearchViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            shopSearchViewModel = null;
        }
        Pair<String, String>[] pairArr = new Pair[10];
        ShopSearchViewModel shopSearchViewModel2 = this.g;
        if (shopSearchViewModel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            shopSearchViewModel2 = null;
        }
        pairArr[0] = TuplesKt.to("shop_id", shopSearchViewModel2.c.getShopId());
        pairArr[1] = TuplesKt.to("words_num", String.valueOf(C337620D5h.LJI(Integer.valueOf(((ArrayList) this.c).size()))));
        pairArr[2] = TuplesKt.to("words_source", "shop_hot_search");
        pairArr[3] = TuplesKt.to("enter_from", "search_store");
        ShopSearchViewModel shopSearchViewModel3 = this.g;
        if (shopSearchViewModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            shopSearchViewModel3 = null;
        }
        pairArr[4] = TuplesKt.to("enter_from_second", shopSearchViewModel3.c.getEnterFromSecond());
        pairArr[5] = TuplesKt.to("page_name", "ecom_shop_search");
        pairArr[6] = TuplesKt.to("words_position", String.valueOf(searchSuggestWord.getIndex()));
        pairArr[7] = TuplesKt.to("words_content", searchSuggestWord.getWord());
        pairArr[8] = TuplesKt.to("group_id", searchSuggestWord.getId());
        StringBuilder sb = StringBuilderCache.get();
        sb.append("a1.b8121.c369113.d675871_i");
        sb.append(searchSuggestWord.getIndex() + 1);
        BtmItemBuilder btmItemBuilder = new BtmItemBuilder(StringBuilderCache.release(sb), null);
        btmItemBuilder.withPageFinder(PageFinder.via(getView()));
        pairArr[9] = TuplesKt.to("btm_id", btmItemBuilder.obtainEventBtmParams());
        shopSearchViewModel.doEventAction(str, pairArr);
    }
}
