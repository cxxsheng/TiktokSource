package X;

import Y.ACListenerS15S0201000_26;
import Y.ACallableS121S0200000_26;
import Y.ACallableS31S0201000_26;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.TerminalMonitor;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.discover.commodity.holder.guidesearch.CommodityGuideSearchFixWidthContainer;
import com.ss.android.ugc.aweme.discover.mob.ISearchContext;
import com.ss.android.ugc.aweme.discover.model.GsIconStruct;
import com.ss.android.ugc.aweme.discover.model.GsIconStructKt;
import com.ss.android.ugc.aweme.discover.model.GuideSearchWord;
import com.ss.android.ugc.aweme.discover.model.GuideSearchWordsExtra;
import com.ss.android.ugc.aweme.discover.model.globaldoodle.GuideSearchDataBindConfig;
import com.ss.android.ugc.aweme.discover.ui.PreventParentInterruptRecyclerView;
import com.ss.android.ugc.aweme.discover.widget.GuideSearchHeadView;
import com.ss.android.ugc.aweme.search.api.business.ISearchBusinessService;
import com.ss.android.ugc.aweme.search.mob.TrendingWordsClickMobEvent;
import com.ss.android.ugc.aweme.search.model.SearchEnterParam;
import defpackage.v2;
import java.util.Collection;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Callable;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS551S0200000_26;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

@Deprecated(message = "please use CommodityGuideSearchHeadViewV2")
/* renamed from: X.0ghM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public class C1179810ghM extends GuideSearchHeadView implements InterfaceC818260Vwb {
    public final C1179830ghO s;

    /* renamed from: t, reason: collision with root package name */
    public C1179910ghW f2993t;
    public GuideSearchDataBindConfig u;
    public int v;
    public int w;
    public final Lazy x;
    public final Set<String> y;

    @Override // com.ss.android.ugc.aweme.discover.widget.GuideSearchHeadView
    public final void LJFF() {
    }

    @Override // com.ss.android.ugc.aweme.discover.widget.GuideSearchHeadView
    public final void LJIIIIZZ() {
    }

    @Override // com.ss.android.ugc.aweme.discover.widget.GuideSearchHeadView
    public int getJsFilterId() {
        return R.layout.__res_0x7f0d2f75;
    }

    @Override // com.ss.android.ugc.aweme.discover.widget.GuideSearchHeadView
    public boolean getNeedItemDecoration() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.discover.widget.GuideSearchHeadView
    public C1179830ghO getAdapter() {
        return this.s;
    }

    @Override // com.ss.android.ugc.aweme.discover.widget.GuideSearchHeadView
    public final void LJIIJ() {
        this.y.clear();
    }

    public InterfaceC1179700ghB getGSItemClickListener() {
        return getGuideSearchItemClickListener();
    }

    public final InterfaceC1179700ghB getGuideSearchItemClickListener() {
        return (InterfaceC1179700ghB) this.x.getValue();
    }

    public final String getSearchPosition() {
        SearchEnterParam searchEnterParamLJJJZ;
        String enterSearchFrom;
        if (C1178790gfi.LIZ(getContext())) {
            ISearchBusinessService.LIZ.getClass();
            ISearchBusinessService iSearchBusinessServiceLIZIZ = C877210YMq.LIZIZ();
            if (iSearchBusinessServiceLIZIZ == null || (searchEnterParamLJJJZ = iSearchBusinessServiceLIZIZ.LJJJZ(getContext())) == null || (enterSearchFrom = searchEnterParamLJJJZ.getEnterSearchFrom()) == null) {
                return "";
            }
            return enterSearchFrom;
        }
        return "ecommerce";
    }

    @Override // com.ss.android.ugc.aweme.discover.widget.GuideSearchHeadView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.com5.hol.gui3.CommodityGuideSearchHeadView", "com_ss_android_ugc_aweme_discover_commodity_holder_guidesearch_CommodityGuideSearchHeadView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // com.ss.android.ugc.aweme.discover.widget.GuideSearchHeadView
    public final void LJIIL(List<GuideSearchWord> wordList, GuideSearchWordsExtra guideSearchWordsExtra, int i) {
        Intrinsics.checkNotNullParameter(wordList, "wordList");
        Task.callInBackground(new ACallableS121S0200000_26(this, wordList, 1));
    }

    @Override // com.ss.android.ugc.aweme.discover.widget.GuideSearchHeadView
    public final void LJIILIIL(GuideSearchWord word, int i, GuideSearchWordsExtra guideSearchWordsExtra) {
        Intrinsics.checkNotNullParameter(word, "word");
        Task.callInBackground(new ACallableS31S0201000_26(i, this, word, 0));
    }

    @Override // com.ss.android.ugc.aweme.discover.widget.GuideSearchHeadView
    public final void LJIIJJI(final GuideSearchWord word, final int i, GuideSearchWordsExtra guideSearchWordsExtra) {
        final String str;
        Intrinsics.checkNotNullParameter(word, "word");
        if (word.getSelected()) {
            str = "selected";
        } else {
            str = "canceled";
        }
        Task.callInBackground(new Callable() { // from class: X.0ghL
            @Override // java.util.concurrent.Callable
            public final Object call() {
                String strLIZ;
                TrendingWordsClickMobEvent trendingWordsClickMobEvent = new TrendingWordsClickMobEvent();
                trendingWordsClickMobEvent.LLIIL("guide_search");
                trendingWordsClickMobEvent.LJZI(this.a.getSearchPosition());
                trendingWordsClickMobEvent.LJJIJIIJI(this.a.getSearchPosition());
                trendingWordsClickMobEvent.LJJIJIL(word.getId());
                C0YET c0yet = ISearchContext.LIZ;
                String searchLabel = this.a.getSearchLabel();
                c0yet.getClass();
                C0YET.LIZIZ(searchLabel);
                trendingWordsClickMobEvent.LJJLIIIJ(C1176270gbe.LIZLLL());
                trendingWordsClickMobEvent.LJJLIIJ(0);
                trendingWordsClickMobEvent.LJZ(this.a.getOriginalKeyword());
                C0YET.LIZIZ(this.a.getSearchLabel());
                trendingWordsClickMobEvent.LJJLL(C1176270gbe.LIZLLL());
                trendingWordsClickMobEvent.LLIIJLIL(Integer.valueOf(i));
                trendingWordsClickMobEvent.LLIIIZ(word.getWord());
                trendingWordsClickMobEvent.LJLLLLLL(word.getQueryId());
                trendingWordsClickMobEvent.LJLLLL(this.a.getOriginalKeyword());
                trendingWordsClickMobEvent.LLIILII(GsIconStructKt.LIZJ(word));
                GsIconStruct icon = word.getIcon();
                if (icon != null) {
                    strLIZ = GsIconStructKt.LIZ(icon);
                } else {
                    strLIZ = null;
                }
                trendingWordsClickMobEvent.LJJI("label_content", strLIZ);
                trendingWordsClickMobEvent.LJJI("state", str);
                trendingWordsClickMobEvent.LJLJLJ();
                trendingWordsClickMobEvent.post();
                return Unit.INSTANCE;
            }
        });
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r1v0, types: [X.0ghO] */
    public C1179810ghM(Context context, AttributeSet attributeSet, boolean z) {
        int i;
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        final C1179820ghN c1179820ghN = (C1179820ghN) this;
        this.s = new GuideSearchHeadView.GuideSearchAdapter(c1179820ghN) { // from class: X.0ghO
            public final C1179850ghQ h;
            public final /* synthetic */ C1179810ghM i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super();
                this.i = c1179820ghN;
                this.h = new C1179850ghQ();
            }

            @Override // com.ss.android.ugc.aweme.discover.widget.GuideSearchHeadView.GuideSearchAdapter
            public final void LLLLJI(List<GuideSearchWord> list, GuideSearchWordsExtra guideSearchWordsExtra) {
                this.h.LIZIZ = list;
                super.LLLLJI(list, guideSearchWordsExtra);
            }

            @Override // com.ss.android.ugc.aweme.discover.widget.GuideSearchHeadView.GuideSearchAdapter, androidx.recyclerview.widget.RecyclerView.Adapter
            public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i2) {
                View view;
                Intrinsics.checkNotNullParameter(parent, "parent");
                ISearchBusinessService.LIZ.getClass();
                ISearchBusinessService iSearchBusinessServiceLIZIZ = C877210YMq.LIZIZ();
                if (iSearchBusinessServiceLIZIZ == null || (view = iSearchBusinessServiceLIZIZ.LJJJJJ(R.layout.__res_0x7f0d303d, parent)) == null) {
                    view = new View(this.i.getContext());
                }
                return new C1179920ghX(view, this.i.getSearchLabel(), this.i.u);
            }

            @Override // com.ss.android.ugc.aweme.discover.widget.GuideSearchHeadView.GuideSearchAdapter, androidx.recyclerview.widget.RecyclerView.Adapter
            public final void onBindViewHolder(RecyclerView.ViewHolder holder, int i2) {
                Integer bottomMargin;
                Integer topMargin;
                int[] widths;
                Intrinsics.checkNotNullParameter(holder, "holder");
                this.h.LIZ(i2);
                GuideSearchWord guideSearchWord = this.c.get(i2);
                this.i.getListView().getScrollState();
                ((GuideSearchHeadView.GuideSearchViewHolder) holder).h2(guideSearchWord);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(holder.itemView, new ACListenerS15S0201000_26(this, this.i, i2, 0));
                View view = holder.itemView;
                C1179810ghM c1179810ghM = this.i;
                if (view instanceof CommodityGuideSearchFixWidthContainer) {
                    CommodityGuideSearchFixWidthContainer commodityGuideSearchFixWidthContainer = (CommodityGuideSearchFixWidthContainer) view;
                    commodityGuideSearchFixWidthContainer.setPosition(i2);
                    commodityGuideSearchFixWidthContainer.setItemOversizeListener(c1179810ghM);
                    GuideSearchDataBindConfig guideSearchDataBindConfig = c1179810ghM.u;
                    int i3 = 0;
                    if (guideSearchDataBindConfig != null && (widths = guideSearchDataBindConfig.getWidths()) != null && widths.length == 2) {
                        commodityGuideSearchFixWidthContainer.setMinItemWidth(C938603ev.LIZ(widths[0]));
                        commodityGuideSearchFixWidthContainer.setMaxItemWidth(C938603ev.LIZ(widths[1]));
                    }
                    GuideSearchDataBindConfig guideSearchDataBindConfig2 = c1179810ghM.u;
                    if (guideSearchDataBindConfig2 != null && (topMargin = guideSearchDataBindConfig2.getTopMargin()) != null) {
                        int iIntValue = topMargin.intValue() - 10;
                        if (iIntValue < 0) {
                            iIntValue = 0;
                        }
                        C1214150hak.LJIIIIZZ(view, (int) C938603ev.LIZ(iIntValue));
                    }
                    GuideSearchDataBindConfig guideSearchDataBindConfig3 = c1179810ghM.u;
                    if (guideSearchDataBindConfig3 != null && (bottomMargin = guideSearchDataBindConfig3.getBottomMargin()) != null) {
                        int iIntValue2 = bottomMargin.intValue() - 10;
                        if (iIntValue2 >= 0) {
                            i3 = iIntValue2;
                        }
                        C1214150hak.LJFF(view, (int) C938603ev.LIZ(i3));
                    }
                }
            }
        };
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(context, 0, false);
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        if (layoutParams != null) {
            i = layoutParams.height;
        } else {
            i = 0;
        }
        this.v = i;
        ViewGroup.LayoutParams layoutParams2 = getLayoutParams();
        this.w = layoutParams2 != null ? layoutParams2.width : 0;
        getListView().setLayoutManager(linearLayoutManager);
        getListView().setAdapter(getAdapter());
        getListView().setPreventInterrupt(z);
        this.x = LazyKt__LazyJVMKt.lazy(new ALambdaS551S0200000_26(context, this, 3));
        this.y = new LinkedHashSet();
    }

    @Override // X.InterfaceC818260Vwb
    public final void LIZ(float f, int i, boolean z) throws JSONException {
        int i2;
        String word = getAdapter().c.get(i).getWord();
        if (word != null && !this.y.contains(word)) {
            this.y.add(word);
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("query", getOriginalKeyword());
            jSONObject.put("word", word);
            if (z) {
                i2 = 1;
            } else {
                i2 = 0;
            }
            jSONObject.put("isBigFont", i2);
            jSONObject.put("maxWidth", Float.valueOf(f));
            TrackerAttributionWrapper.appLogNewUtilsOnEventV3("search_commodity_gs_oversize_monitor", jSONObject, "com.ss.android.ugc.aweme.discover.commodity.holder.guidesearch.CommodityGuideSearchHeadView", "com.ss.android.ugc.aweme.discover.commodity.holder.guidesearch.CommodityGuideSearchHeadView", "onItemOversize", "(IZF)V", "0");
            TerminalMonitor.monitorCommonLog("search_commodity_gs_oversize_monitor", jSONObject);
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.widget.GuideSearchHeadView
    public final List<GuideSearchWord> LJIIIZ(List<GuideSearchWord> wordList, GuideSearchWordsExtra guideSearchWordsExtra, String originalKeyword) {
        int length;
        String viewWord;
        String strSubstring;
        Intrinsics.checkNotNullParameter(wordList, "wordList");
        Intrinsics.checkNotNullParameter(originalKeyword, "originalKeyword");
        List<GuideSearchWord> mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) wordList);
        for (GuideSearchWord guideSearchWord : mutableList) {
            guideSearchWord.setViewWord(guideSearchWord.getWord());
            String viewWord2 = guideSearchWord.getViewWord();
            if (viewWord2 != null) {
                length = viewWord2.length();
            } else {
                length = 0;
            }
            if (length > getGsItemWordsCount() - 1 && getGsItemWordsCount() - 1 > 0) {
                StringBuilder sb = StringBuilderCache.get();
                String viewWord3 = guideSearchWord.getViewWord();
                if (viewWord3 != null) {
                    strSubstring = viewWord3.substring(0, getGsItemWordsCount() - 1);
                    Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                } else {
                    strSubstring = null;
                }
                sb.append(strSubstring);
                sb.append("...");
                viewWord = StringBuilderCache.release(sb);
            } else {
                viewWord = guideSearchWord.getViewWord();
            }
            guideSearchWord.setViewWord(viewWord);
        }
        return mutableList;
    }

    @Override // com.ss.android.ugc.aweme.discover.widget.GuideSearchHeadView
    public void LIZLLL(List<GuideSearchWord> wordList, GuideSearchWordsExtra guideSearchWordsExtra, GuideSearchDataBindConfig guideSearchDataBindConfig, String originalKeyword, String str, boolean z, boolean z2) {
        int iIntValue;
        Integer leftMargin;
        Intrinsics.checkNotNullParameter(wordList, "wordList");
        Intrinsics.checkNotNullParameter(originalKeyword, "originalKeyword");
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        if (layoutParams != null) {
            int i = layoutParams.height;
            if (i == 0) {
                layoutParams.height = this.v;
            } else {
                this.v = i;
            }
            int i2 = layoutParams.width;
            if (i2 == 0) {
                layoutParams.width = this.w;
            } else {
                this.w = i2;
            }
        }
        if (guideSearchDataBindConfig != null && (leftMargin = guideSearchDataBindConfig.getLeftMargin()) != null) {
            iIntValue = leftMargin.intValue();
        } else {
            iIntValue = 16;
        }
        float f = iIntValue - 4;
        C1179910ghW c1179910ghW = new C1179910ghW((int) UIUtils.dip2Px(getContext(), f), (int) UIUtils.dip2Px(getContext(), f));
        this.f2993t = c1179910ghW;
        c1179910ghW.c = wordList.size();
        if (getListView().getItemDecorationCount() == 0) {
            PreventParentInterruptRecyclerView listView = getListView();
            C1179910ghW c1179910ghW2 = this.f2993t;
            if (c1179910ghW2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("spaceItemDecoration");
                c1179910ghW2 = null;
            }
            listView.addItemDecoration(c1179910ghW2);
        }
        this.u = guideSearchDataBindConfig;
        super.LIZLLL(wordList, guideSearchWordsExtra, guideSearchDataBindConfig, originalKeyword, str, z, z2);
    }
}
