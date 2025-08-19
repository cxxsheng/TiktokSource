package X;

import android.content.Context;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.core.view.ViewCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.discover.model.RelatedSearchWordItem;
import com.ss.android.ugc.aweme.discover.model.RelatedWordExtraInfo;
import com.ss.android.ugc.aweme.discover.model.suggest.RecommendWordMob;
import com.ss.android.ugc.aweme.discover.model.suggest.Word;
import com.ss.android.ugc.aweme.discover.ui.MultiColumnViewModel;
import com.ss.android.ugc.aweme.discover.utils.RsItemHelper;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchMixRsDoubleClickIntervalExp;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchMultiColumnOptV1;
import com.ss.android.ugc.aweme.search.adapter.phone.SearchMultiColumnUtils;
import com.ss.android.ugc.aweme.search.channelmob.ChannelLogData;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import com.ss.android.ugc.aweme.search.mob.TrendingWordsClickMobEvent;
import com.ss.android.ugc.aweme.search.model.SearchEnterParam;
import com.ss.android.ugc.aweme.search.model.SearchResultParam;
import com.ss.android.ugc.aweme.search.performance.SearchPerformanceHelper;
import com.ss.android.ugc.aweme.service.lite.ISearchGoldService;
import com.ss.android.ugc.aweme.settings.SearchHistoricalIncludedInResultPageSettings;
import com.ss.android.ugc.aweme.settings.SearchMixRsDoubleClickInterval;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;

/* renamed from: X.0Yh0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C885030Yh0 extends RecyclerView.Adapter<C885020Ygz> {
    public ItemMobParam a;
    public List<? extends RelatedSearchWordItem> b;
    public RecommendWordMob c;
    public SearchResultParam d;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i) {
        return 1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        List<? extends RelatedSearchWordItem> list = this.b;
        if (list != null) {
            return list.size();
        }
        return 0;
    }

    public C885030Yh0(ItemMobParam itemMobParam) {
        this.a = itemMobParam;
        C850710XIs.LIZIZ(36);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        return new C885020Ygz(SearchPerformanceHelper.LIZJ(R.layout.__res_0x7f0d317a, parent));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, final int i) {
        final RelatedSearchWordItem relatedSearchWordItem;
        String wordsType;
        float fMeasureText;
        UrlModel wordImg;
        final C885020Ygz viewHolder2 = (C885020Ygz) viewHolder;
        Intrinsics.checkNotNullParameter(viewHolder2, "viewHolder");
        List<? extends RelatedSearchWordItem> list = this.b;
        if (list != null && (relatedSearchWordItem = list.get(i)) != null) {
            ItemMobParam itemMobParam = this.a;
            if (itemMobParam != null) {
                viewHolder2.LJJII(itemMobParam);
            }
            viewHolder2.h = this.d;
            final RecommendWordMob recommendWordMob = this.c;
            float fFloatValue = RsItemHelper.LIZLLL.getValue().floatValue();
            SmartImageView smartImageView = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewHolder2.itemView, R.id.lmi);
            final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
            RelatedWordExtraInfo relatedWordExtraInfo = relatedSearchWordItem.getRelatedWordExtraInfo();
            if (relatedWordExtraInfo != null) {
                wordsType = relatedWordExtraInfo.getWordsType();
            } else {
                wordsType = null;
            }
            String str = "";
            if (Intrinsics.areEqual(wordsType, "2")) {
                Word word = relatedSearchWordItem.getWord();
                if (word != null && (wordImg = word.getWordImg()) != null) {
                    float fLIZ = C938603ev.LIZ(20);
                    TextView textView = viewHolder2.i;
                    float f = fFloatValue - fLIZ;
                    String relatedWord = relatedSearchWordItem.getRelatedWord();
                    if (relatedWord != null) {
                        str = relatedWord;
                    }
                    CharSequence charSequenceEllipsize = TextUtils.ellipsize(str, textView.getPaint(), f - textView.getTextSize(), TextUtils.TruncateAt.END);
                    Intrinsics.checkNotNullExpressionValue(charSequenceEllipsize, "ellipsize(...)");
                    if (!StringsKt__StringsKt.endsWith$default(charSequenceEllipsize, (CharSequence) "…", false, 2, (Object) null)) {
                        smartImageView.setVisibility(0);
                        LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(C2227308hI.LIZ(wordImg));
                        lightenImageRequestBuilderLoad.into(smartImageView);
                        lightenImageRequestBuilderLoad.display();
                        fFloatValue = f;
                    }
                }
            } else if (Intrinsics.areEqual(wordsType, "39")) {
                booleanRef.element = C1IUN.LIZJ.LLLLZI().isShowCoinIcon("rs", null, relatedSearchWordItem.getRelatedWord(), null);
                if (C1104540ejx.LIZ() && booleanRef.element) {
                    float fLIZ2 = C938603ev.LIZ(20);
                    TextPaint paint = viewHolder2.i.getPaint();
                    if (paint != null) {
                        String relatedWord2 = relatedSearchWordItem.getRelatedWord();
                        if (relatedWord2 != null) {
                            str = relatedWord2;
                        }
                        fMeasureText = paint.measureText(str);
                    } else {
                        fMeasureText = 0.0f;
                    }
                    if (fFloatValue < fMeasureText + fLIZ2) {
                        fFloatValue -= fLIZ2 + viewHolder2.i.getPaint().measureText("…");
                    }
                    smartImageView.setVisibility(0);
                    smartImageView.setImageResource(ISearchGoldService.Companion.getGoldCoinIconId());
                } else {
                    smartImageView.setVisibility(8);
                }
            }
            viewHolder2.i.setMaxWidth((int) fFloatValue);
            viewHolder2.i.setText(relatedSearchWordItem.getRelatedWord());
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(viewHolder2.itemView, new AbstractC1070060dqL() { // from class: X.0gfb
                /* JADX WARN: Multi-variable type inference failed */
                @Override // X.AbstractC1070060dqL
                public final void LIZLLL(MotionEvent event, View view) throws JSONException {
                    MultiColumnViewModel multiColumnViewModel;
                    NextLiveData<C883510YeY> nextLiveDataFl1;
                    C883510YeY value;
                    Integer numValueOf;
                    String schema;
                    SearchEnterParam searchEnterParam;
                    Intrinsics.checkNotNullParameter(view, "view");
                    Intrinsics.checkNotNullParameter(event, "event");
                    if (!NoDoubleClickUtils.LIZ(view, ((Number) SearchMixRsDoubleClickInterval.LIZ.getValue()).longValue()) && ViewCompat.isAttachedToWindow(view)) {
                        ItemMobParam itemMobParamLJJJIL = viewHolder2.LJJJIL();
                        TrendingWordsClickMobEvent trendingWordsClickMobEvent = new TrendingWordsClickMobEvent();
                        trendingWordsClickMobEvent.LJJIIJ("a1128.b9768.c84946.d0");
                        trendingWordsClickMobEvent.LLIIL("related_search");
                        viewHolder2.getClass();
                        trendingWordsClickMobEvent.LJZI("general");
                        Word word2 = relatedSearchWordItem.getWord();
                        String str2 = null;
                        trendingWordsClickMobEvent.LJJIJIL(word2 != null ? word2.getId() : null);
                        viewHolder2.getClass();
                        trendingWordsClickMobEvent.LJJIIZI("single");
                        trendingWordsClickMobEvent.LJJLIIIJ(itemMobParamLJJJIL.LJIILJJIL);
                        trendingWordsClickMobEvent.LJJLIIJ(Integer.valueOf(itemMobParamLJJJIL.LJIIZILJ));
                        trendingWordsClickMobEvent.LJZ(itemMobParamLJJJIL.LJFF);
                        trendingWordsClickMobEvent.LJJLL(itemMobParamLJJJIL.LJIIL);
                        trendingWordsClickMobEvent.LLIIIZ(relatedSearchWordItem.getRelatedWord());
                        trendingWordsClickMobEvent.LLIIJLIL(Integer.valueOf(i));
                        trendingWordsClickMobEvent.LJJLIIIJL(itemMobParamLJJJIL.LJIILLIIL);
                        RecommendWordMob recommendWordMob2 = recommendWordMob;
                        trendingWordsClickMobEvent.LJLLLLLL(recommendWordMob2 != null ? recommendWordMob2.getQueryId() : null);
                        SearchResultParam searchResultParam = viewHolder2.h;
                        trendingWordsClickMobEvent.LJJIJIIJIL((searchResultParam == null || (searchEnterParam = searchResultParam.getSearchEnterParam()) == null) ? null : searchEnterParam.getGroupId());
                        trendingWordsClickMobEvent.LJLJLJ();
                        trendingWordsClickMobEvent.post();
                        RelatedWordExtraInfo relatedWordExtraInfo2 = relatedSearchWordItem.getRelatedWordExtraInfo();
                        if (relatedWordExtraInfo2 != null && (schema = relatedWordExtraInfo2.getSchema()) != null) {
                            SmartRouter.buildRoute(viewHolder2.itemView.getContext(), schema).open();
                            return;
                        }
                        C885020Ygz c885020Ygz = viewHolder2;
                        RelatedSearchWordItem relatedSearchWordItem2 = relatedSearchWordItem;
                        Ref.BooleanRef booleanRef2 = booleanRef;
                        SearchResultParam searchResultParam2 = new SearchResultParam();
                        SearchResultParam searchResultParam3 = c885020Ygz.h;
                        searchResultParam2.setSearchEnterParam(searchResultParam3 != null ? searchResultParam3.getSearchEnterParam() : null);
                        searchResultParam2.setSearchFrom("related_search_keywords");
                        searchResultParam2.setKeyword(relatedSearchWordItem2.getRelatedWord());
                        Word word3 = relatedSearchWordItem2.getWord();
                        searchResultParam2.setQrecQueryId(word3 != null ? word3.getId() : null);
                        searchResultParam2.setQrecImprId(itemMobParamLJJJIL.LJIILJJIL);
                        searchResultParam2.setFirstPassiveSearch(Boolean.TRUE);
                        searchResultParam2.setShowGold(booleanRef2.element ? 1 : 0);
                        Context context = view.getContext();
                        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
                        SearchEnterParam searchEnterParamLJIJJLI = C1168140gOX.LJIJJLI((FragmentActivity) context);
                        if (searchEnterParamLJIJJLI == null) {
                            str2 = null;
                            searchEnterParamLJIJJLI = new SearchEnterParam(null, null, "", null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, true, true, false, false, null, false, false, false, null, null, null, null, 0L, 0L, null, null, null, "", null, 1, "general", null, -1, null, null, null, null, null, null, null, null, null, -1, -1, -1, false, new ChannelLogData(null, null, null), false, null, -1, false, null, null, null, null, "", "", null, null, null, null, null, "", null, 0, "", "", null, null, null, null, null, null, null, null, null, null, null, null, 1, 0.7f, 0, 0, 0, null, null, false, null, null, null, null, null, null, null, null, null, null, false, false, false, false, false, null, 0, true, false, null, null, null, null, null, null, null, null, null, 0L, 0L, null, null, 0, null, null, null, null, null, null, false, false, null, null, null, null, null, null);
                        }
                        if (view.getContext() instanceof FragmentActivity) {
                            Context context2 = view.getContext();
                            Intrinsics.checkNotNull(context2, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
                            multiColumnViewModel = (MultiColumnViewModel) ViewModelProviders.of((FragmentActivity) context2).get(MultiColumnViewModel.class);
                        } else {
                            multiColumnViewModel = str2;
                        }
                        if (SearchMultiColumnOptV1.LIZ()) {
                            numValueOf = Integer.valueOf(SearchMultiColumnUtils.LIZJ(view.getContext(), c885020Ygz.LJJJIL().LJIIJ));
                        } else {
                            if (multiColumnViewModel != 0 && (nextLiveDataFl1 = multiColumnViewModel.fl1()) != null && (value = nextLiveDataFl1.getValue()) != null) {
                                numValueOf = Integer.valueOf(value.LIZ);
                            }
                            Context context3 = view.getContext();
                            Intrinsics.checkNotNull(searchResultParam2);
                            C1170490gSK.LIZLLL(context3, searchResultParam2, searchEnterParamLJIJJLI, str2, str2, ((Number) SearchMixRsDoubleClickIntervalExp.LIZ.getValue()).longValue(), 24);
                        }
                        if (numValueOf != null) {
                            int iIntValue = numValueOf.intValue();
                            String searchStyle = searchEnterParamLJIJJLI.getSearchStyle();
                            if (C1168140gOX.LJII(searchEnterParamLJIJJLI)) {
                                searchStyle = str2;
                            }
                            if (SearchHistoricalIncludedInResultPageSettings.LIZ()) {
                                searchEnterParamLJIJJLI = searchEnterParamLJIJJLI.copy(searchEnterParamLJIJJLI.sugHint, searchEnterParamLJIJJLI.enterSearchFrom, searchEnterParamLJIJJLI.enterBarFrom, searchEnterParamLJIJJLI.enterFromSecond, searchEnterParamLJIJJLI.previousPage, searchEnterParamLJIJJLI.groupId, searchEnterParamLJIJJLI.enterGroupId, searchEnterParamLJIJJLI.trendingWordsFrom, searchEnterParamLJIJJLI.poiId, searchEnterParamLJIJJLI.isAnchor, searchEnterParamLJIJJLI.anchorId, searchEnterParamLJIJJLI.authorId, searchEnterParamLJIJJLI.ruleId, searchEnterParamLJIJJLI.authorName, searchEnterParamLJIJJLI.showContent, searchEnterParamLJIJJLI.showContentGid, searchEnterParamLJIJJLI.displayHint, searchEnterParamLJIJJLI.searchHint, searchEnterParamLJIJJLI.searchHintIcon, searchEnterParamLJIJJLI.hintIconText, searchEnterParamLJIJJLI.hintIconTagType, searchEnterParamLJIJJLI.hintIconRecommendReason, searchEnterParamLJIJJLI.searchHintWordId, searchEnterParamLJIJJLI.searchHintWordLogId, searchEnterParamLJIJJLI.shouldShowScanView, searchEnterParamLJIJJLI.shouldShowSug, searchEnterParamLJIJJLI.shouldDismissSearchResultPageWhenBack, searchEnterParamLJIJJLI.shouldHideSearchTitleBar, searchEnterParamLJIJJLI.pageTitle, searchEnterParamLJIJJLI.onlyShowTargetTable, searchEnterParamLJIJJLI.forceUseOldSearchResultPage, searchEnterParamLJIJJLI.shouldHideTabList, searchEnterParamLJIJJLI.videoPhWord, searchEnterParamLJIJJLI.videoPhWordInfo, searchEnterParamLJIJJLI.hotListKeyword, searchEnterParamLJIJJLI.hotListParam, searchEnterParamLJIJJLI.feedPlayDuration, searchEnterParamLJIJJLI.feedPlayDurationForTotal, searchEnterParamLJIJJLI.commentSearchId, searchStyle, searchEnterParamLJIJJLI.passThroughMarketingInfo, searchEnterParamLJIJJLI.intermediatePageParams, searchEnterParamLJIJJLI.skipHistoryWordStoreEnterMethod, searchEnterParamLJIJJLI.showKeyboard, searchEnterParamLJIJJLI.targetTabName, searchEnterParamLJIJJLI.commentText, searchEnterParamLJIJJLI.isEntity, searchEnterParamLJIJJLI.widgetType, searchEnterParamLJIJJLI.widgetId, searchEnterParamLJIJJLI.addWidgetType, searchEnterParamLJIJJLI.addWidgetFromTokenType, searchEnterParamLJIJJLI.widgetFromTokenType, searchEnterParamLJIJJLI.widgetToolType, searchEnterParamLJIJJLI.widgetInstallType, searchEnterParamLJIJJLI.wordsContent, searchEnterParamLJIJJLI.widgetSearchExtra, searchEnterParamLJIJJLI.tabStatus, searchEnterParamLJIJJLI.initialTabStatus, searchEnterParamLJIJJLI.closeTransition, searchEnterParamLJIJJLI.closeLastActFadeAnim, searchEnterParamLJIJJLI.entranceChannelLogData, searchEnterParamLJIJJLI.sendPullSearchSuccess, searchEnterParamLJIJJLI.extra, searchEnterParamLJIJJLI.showLoadingWhenLoadPlugin, false, searchEnterParamLJIJJLI.ecomSceneId, searchEnterParamLJIJJLI.homepageMallSearchStyle, searchEnterParamLJIJJLI.homepageMallSearchButton, searchEnterParamLJIJJLI.ecommercePassThroughParams, searchEnterParamLJIJJLI.apiParam, searchEnterParamLJIJJLI.searchJson, searchEnterParamLJIJJLI.searchConfig, searchEnterParamLJIJJLI.entranceTab, searchEnterParamLJIJJLI.ecomMarketAddress, searchEnterParamLJIJJLI.shouldKeepOneCommodityTab, searchEnterParamLJIJJLI.shouldShieldSommodityToolbarFunction, searchEnterParamLJIJJLI.searchChannel, searchEnterParamLJIJJLI.pendantParams, searchEnterParamLJIJJLI.searchCount, searchEnterParamLJIJJLI.lastScene, searchEnterParamLJIJJLI.commentPanelIsOpened, searchEnterParamLJIJJLI.fromGid, searchEnterParamLJIJJLI.fromGroupId, searchEnterParamLJIJJLI.groupResultId, searchEnterParamLJIJJLI.wordSource, searchEnterParamLJIJJLI.reason, searchEnterParamLJIJJLI.pictureUrl, searchEnterParamLJIJJLI.pageName, searchEnterParamLJIJJLI.nationalTaskParams, searchEnterParamLJIJJLI.mobParamsExtra, Integer.valueOf(iIntValue), searchEnterParamLJIJJLI.videoInfoExtra, searchEnterParamLJIJJLI.sugExtra, C1170520gSN.LIZ(searchEnterParamLJIJJLI), searchEnterParamLJIJJLI.floatScreen, searchEnterParamLJIJJLI.shouldSetBackgroundWhenPartShow, searchEnterParamLJIJJLI.isLife7Page, searchEnterParamLJIJJLI.showLifeFloatingBar, searchEnterParamLJIJJLI.customStyle, relatedSearchWordItem2.getRelatedWord(), searchEnterParamLJIJJLI.isHalfScreenPhotoSearch, searchEnterParamLJIJJLI.spuId, searchEnterParamLJIJJLI.awemeLifeChannel, searchEnterParamLJIJJLI.richSugPoiId, searchEnterParamLJIJJLI.challengeHashtagId, searchEnterParamLJIJJLI.awemeId, searchEnterParamLJIJJLI.clientEngineExtra, searchEnterParamLJIJJLI.clientServerExtra, searchEnterParamLJIJJLI.experienceExtra, searchEnterParamLJIJJLI.sourceBtmToken, searchEnterParamLJIJJLI.preEnterMethod, searchEnterParamLJIJJLI.gsTouchPrefetch, searchEnterParamLJIJJLI.intermediatePrefetch, searchEnterParamLJIJJLI.coinTouchPrefetch, searchEnterParamLJIJJLI.hotTouchPrefetch, searchEnterParamLJIJJLI.liveStatusTouchPrefetch, searchEnterParamLJIJJLI.penetrateParams, searchEnterParamLJIJJLI.wordsPosition, searchEnterParamLJIJJLI.isFirstOpenContainerPage, searchEnterParamLJIJJLI.isHalfScreen, searchEnterParamLJIJJLI.lifeHomepageFreshType, searchEnterParamLJIJJLI.saleChannel, searchEnterParamLJIJJLI.isMoreCompilation, searchEnterParamLJIJJLI.lifeHistoryKey, searchEnterParamLJIJJLI.isLifeActivity, searchEnterParamLJIJJLI.clientServerParams, searchEnterParamLJIJJLI.lifeLogConfig, searchEnterParamLJIJJLI.lifePageConfigKey, searchEnterParamLJIJJLI.defaultLifeTab, searchEnterParamLJIJJLI.clickTime, searchEnterParamLJIJJLI.routerTime, searchEnterParamLJIJJLI.searchFrom, searchEnterParamLJIJJLI.enterMethod, searchEnterParamLJIJJLI.transitionAnimationType, searchEnterParamLJIJJLI.danmuIsShow, searchEnterParamLJIJJLI.fixedTabMap, searchEnterParamLJIJJLI.productType, searchEnterParamLJIJJLI.seriesInfo, searchEnterParamLJIJJLI.pageUiConfig, searchEnterParamLJIJJLI.passThroughParams, searchEnterParamLJIJJLI.coldBack2Feed, searchEnterParamLJIJJLI.openVosPanel, searchEnterParamLJIJJLI.searchEventParamsExtra, searchEnterParamLJIJJLI.searchHybridInfoString, searchEnterParamLJIJJLI.aiVoiceString, searchEnterParamLJIJJLI.hubbleNewFrameworkParamString, searchEnterParamLJIJJLI.lifeLogicExtra, searchEnterParamLJIJJLI.lifeMallDiscounts);
                            } else {
                                searchEnterParamLJIJJLI = searchEnterParamLJIJJLI.copy(searchEnterParamLJIJJLI.sugHint, searchEnterParamLJIJJLI.enterSearchFrom, searchEnterParamLJIJJLI.enterBarFrom, searchEnterParamLJIJJLI.enterFromSecond, searchEnterParamLJIJJLI.previousPage, searchEnterParamLJIJJLI.groupId, searchEnterParamLJIJJLI.enterGroupId, searchEnterParamLJIJJLI.trendingWordsFrom, searchEnterParamLJIJJLI.poiId, searchEnterParamLJIJJLI.isAnchor, searchEnterParamLJIJJLI.anchorId, searchEnterParamLJIJJLI.authorId, searchEnterParamLJIJJLI.ruleId, searchEnterParamLJIJJLI.authorName, searchEnterParamLJIJJLI.showContent, searchEnterParamLJIJJLI.showContentGid, searchEnterParamLJIJJLI.displayHint, searchEnterParamLJIJJLI.searchHint, searchEnterParamLJIJJLI.searchHintIcon, searchEnterParamLJIJJLI.hintIconText, searchEnterParamLJIJJLI.hintIconTagType, searchEnterParamLJIJJLI.hintIconRecommendReason, searchEnterParamLJIJJLI.searchHintWordId, searchEnterParamLJIJJLI.searchHintWordLogId, searchEnterParamLJIJJLI.shouldShowScanView, searchEnterParamLJIJJLI.shouldShowSug, searchEnterParamLJIJJLI.shouldDismissSearchResultPageWhenBack, searchEnterParamLJIJJLI.shouldHideSearchTitleBar, searchEnterParamLJIJJLI.pageTitle, searchEnterParamLJIJJLI.onlyShowTargetTable, searchEnterParamLJIJJLI.forceUseOldSearchResultPage, searchEnterParamLJIJJLI.shouldHideTabList, searchEnterParamLJIJJLI.videoPhWord, searchEnterParamLJIJJLI.videoPhWordInfo, searchEnterParamLJIJJLI.hotListKeyword, searchEnterParamLJIJJLI.hotListParam, searchEnterParamLJIJJLI.feedPlayDuration, searchEnterParamLJIJJLI.feedPlayDurationForTotal, searchEnterParamLJIJJLI.commentSearchId, searchStyle, searchEnterParamLJIJJLI.passThroughMarketingInfo, searchEnterParamLJIJJLI.intermediatePageParams, searchEnterParamLJIJJLI.skipHistoryWordStoreEnterMethod, searchEnterParamLJIJJLI.showKeyboard, searchEnterParamLJIJJLI.targetTabName, searchEnterParamLJIJJLI.commentText, searchEnterParamLJIJJLI.isEntity, searchEnterParamLJIJJLI.widgetType, searchEnterParamLJIJJLI.widgetId, searchEnterParamLJIJJLI.addWidgetType, searchEnterParamLJIJJLI.addWidgetFromTokenType, searchEnterParamLJIJJLI.widgetFromTokenType, searchEnterParamLJIJJLI.widgetToolType, searchEnterParamLJIJJLI.widgetInstallType, searchEnterParamLJIJJLI.wordsContent, searchEnterParamLJIJJLI.widgetSearchExtra, searchEnterParamLJIJJLI.tabStatus, searchEnterParamLJIJJLI.initialTabStatus, searchEnterParamLJIJJLI.closeTransition, searchEnterParamLJIJJLI.closeLastActFadeAnim, searchEnterParamLJIJJLI.entranceChannelLogData, searchEnterParamLJIJJLI.sendPullSearchSuccess, searchEnterParamLJIJJLI.extra, searchEnterParamLJIJJLI.showLoadingWhenLoadPlugin, false, searchEnterParamLJIJJLI.ecomSceneId, searchEnterParamLJIJJLI.homepageMallSearchStyle, searchEnterParamLJIJJLI.homepageMallSearchButton, searchEnterParamLJIJJLI.ecommercePassThroughParams, searchEnterParamLJIJJLI.apiParam, searchEnterParamLJIJJLI.searchJson, searchEnterParamLJIJJLI.searchConfig, searchEnterParamLJIJJLI.entranceTab, searchEnterParamLJIJJLI.ecomMarketAddress, searchEnterParamLJIJJLI.shouldKeepOneCommodityTab, searchEnterParamLJIJJLI.shouldShieldSommodityToolbarFunction, searchEnterParamLJIJJLI.searchChannel, searchEnterParamLJIJJLI.pendantParams, searchEnterParamLJIJJLI.searchCount, searchEnterParamLJIJJLI.lastScene, searchEnterParamLJIJJLI.commentPanelIsOpened, searchEnterParamLJIJJLI.fromGid, searchEnterParamLJIJJLI.fromGroupId, searchEnterParamLJIJJLI.groupResultId, searchEnterParamLJIJJLI.wordSource, searchEnterParamLJIJJLI.reason, searchEnterParamLJIJJLI.pictureUrl, searchEnterParamLJIJJLI.pageName, searchEnterParamLJIJJLI.nationalTaskParams, searchEnterParamLJIJJLI.mobParamsExtra, Integer.valueOf(iIntValue), searchEnterParamLJIJJLI.videoInfoExtra, searchEnterParamLJIJJLI.sugExtra, C1170520gSN.LIZ(searchEnterParamLJIJJLI), searchEnterParamLJIJJLI.floatScreen, searchEnterParamLJIJJLI.shouldSetBackgroundWhenPartShow, searchEnterParamLJIJJLI.isLife7Page, searchEnterParamLJIJJLI.showLifeFloatingBar, searchEnterParamLJIJJLI.customStyle, searchEnterParamLJIJJLI.keyword, searchEnterParamLJIJJLI.isHalfScreenPhotoSearch, searchEnterParamLJIJJLI.spuId, searchEnterParamLJIJJLI.awemeLifeChannel, searchEnterParamLJIJJLI.richSugPoiId, searchEnterParamLJIJJLI.challengeHashtagId, searchEnterParamLJIJJLI.awemeId, searchEnterParamLJIJJLI.clientEngineExtra, searchEnterParamLJIJJLI.clientServerExtra, searchEnterParamLJIJJLI.experienceExtra, searchEnterParamLJIJJLI.sourceBtmToken, searchEnterParamLJIJJLI.preEnterMethod, searchEnterParamLJIJJLI.gsTouchPrefetch, searchEnterParamLJIJJLI.intermediatePrefetch, searchEnterParamLJIJJLI.coinTouchPrefetch, searchEnterParamLJIJJLI.hotTouchPrefetch, searchEnterParamLJIJJLI.liveStatusTouchPrefetch, searchEnterParamLJIJJLI.penetrateParams, searchEnterParamLJIJJLI.wordsPosition, searchEnterParamLJIJJLI.isFirstOpenContainerPage, searchEnterParamLJIJJLI.isHalfScreen, searchEnterParamLJIJJLI.lifeHomepageFreshType, searchEnterParamLJIJJLI.saleChannel, searchEnterParamLJIJJLI.isMoreCompilation, searchEnterParamLJIJJLI.lifeHistoryKey, searchEnterParamLJIJJLI.isLifeActivity, searchEnterParamLJIJJLI.clientServerParams, searchEnterParamLJIJJLI.lifeLogConfig, searchEnterParamLJIJJLI.lifePageConfigKey, searchEnterParamLJIJJLI.defaultLifeTab, searchEnterParamLJIJJLI.clickTime, searchEnterParamLJIJJLI.routerTime, searchEnterParamLJIJJLI.searchFrom, searchEnterParamLJIJJLI.enterMethod, searchEnterParamLJIJJLI.transitionAnimationType, searchEnterParamLJIJJLI.danmuIsShow, searchEnterParamLJIJJLI.fixedTabMap, searchEnterParamLJIJJLI.productType, searchEnterParamLJIJJLI.seriesInfo, searchEnterParamLJIJJLI.pageUiConfig, searchEnterParamLJIJJLI.passThroughParams, searchEnterParamLJIJJLI.coldBack2Feed, searchEnterParamLJIJJLI.openVosPanel, searchEnterParamLJIJJLI.searchEventParamsExtra, searchEnterParamLJIJJLI.searchHybridInfoString, searchEnterParamLJIJJLI.aiVoiceString, searchEnterParamLJIJJLI.hubbleNewFrameworkParamString, searchEnterParamLJIJJLI.lifeLogicExtra, searchEnterParamLJIJJLI.lifeMallDiscounts);
                            }
                        }
                        Context context32 = view.getContext();
                        Intrinsics.checkNotNull(searchResultParam2);
                        C1170490gSK.LIZLLL(context32, searchResultParam2, searchEnterParamLJIJJLI, str2, str2, ((Number) SearchMixRsDoubleClickIntervalExp.LIZ.getValue()).longValue(), 24);
                    }
                }
            });
        }
    }
}
