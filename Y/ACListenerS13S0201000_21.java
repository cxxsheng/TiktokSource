package Y;

import X.C0G0D;
import X.C0XNL;
import X.C0YJT;
import X.C0YJW;
import X.C0YWY;
import X.C1554350qRS;
import X.C1554520qRj;
import X.C19818112Zc;
import X.C21400218iD;
import X.C870250XyG;
import X.C877210YMq;
import X.C877690YOm;
import X.C878160YQh;
import X.C879300YUr;
import X.C884810Yge;
import X.C884830Ygg;
import X.C886340Yj7;
import android.content.Context;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.bcm.api.model.BcmParams;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.module.keysegment.SearchKeySegmentBubbleHelper;
import com.ss.android.ugc.aweme.discover.commodity.holder.optimize.mob.ISearchCommodityMobHelper;
import com.ss.android.ugc.aweme.discover.model.SearchAggregateCommodity;
import com.ss.android.ugc.aweme.discover.model.suggest.TypeWords;
import com.ss.android.ugc.aweme.discover.model.suggest.TypeWordsParams;
import com.ss.android.ugc.aweme.discover.model.suggest.Word;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.search.api.business.ISearchBusinessService;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import com.ss.android.ugc.aweme.search.mob.TrendingWordsClickMobEvent;
import com.ss.android.ugc.aweme.search.model.SearchResultParam;
import com.ss.android.ugc.aweme.search.relatedword.AwemeVideoType;
import com.ss.android.ugc.aweme.search.view.SearchRecommendWordsCover;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.video.IPlayerManager;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public class ACListenerS13S0201000_21 implements View.OnClickListener {
    public final int $t;
    public int i2;
    public Object l0;
    public Object l1;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.$t) {
            case 0:
                onClick$0(this, view);
                break;
            case 1:
                onClick$1(this, view);
                break;
            case 2:
                onClick$2(this, view);
                break;
            case 3:
                onClick$3(this, view);
                break;
        }
    }

    public static final void onClick$0(ACListenerS13S0201000_21 aCListenerS13S0201000_21, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$0(aCListenerS13S0201000_21, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS13S0201000_21.class.getName());
            LIZ$0(aCListenerS13S0201000_21, view);
        }
    }

    public static final void onClick$1(ACListenerS13S0201000_21 aCListenerS13S0201000_21, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$1(aCListenerS13S0201000_21, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS13S0201000_21.class.getName());
            LIZ$1(aCListenerS13S0201000_21, view);
        }
    }

    public static final void onClick$2(ACListenerS13S0201000_21 aCListenerS13S0201000_21, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$2(aCListenerS13S0201000_21, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS13S0201000_21.class.getName());
            LIZ$2(aCListenerS13S0201000_21, view);
        }
    }

    public static final void onClick$3(ACListenerS13S0201000_21 aCListenerS13S0201000_21, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$3(aCListenerS13S0201000_21, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS13S0201000_21.class.getName());
            LIZ$3(aCListenerS13S0201000_21, view);
        }
    }

    public static void LIZ$0(ACListenerS13S0201000_21 aCListenerS13S0201000_21, View view) {
        CharSequence text;
        IPlayerManager iPlayerManager;
        DuxTextView duxTextView = ((SearchKeySegmentBubbleHelper) aCListenerS13S0201000_21.l0).h;
        String simpleName = null;
        if (duxTextView != null) {
            text = duxTextView.getText();
        } else {
            text = null;
        }
        if (!Intrinsics.areEqual(text, ((SearchKeySegmentBubbleHelper) aCListenerS13S0201000_21.l0).a.getString(R.string.__res_0x7f1179f0))) {
            Long l = (Long) aCListenerS13S0201000_21.l1;
            if (l != null) {
                SearchKeySegmentBubbleHelper searchKeySegmentBubbleHelper = (SearchKeySegmentBubbleHelper) aCListenerS13S0201000_21.l0;
                int i = aCListenerS13S0201000_21.i2;
                long jLongValue = l.longValue();
                C0YWY c0ywy = searchKeySegmentBubbleHelper.d;
                if (c0ywy != null && (iPlayerManager = c0ywy.LJI) != null) {
                    float f = jLongValue;
                    if (f > 0.0f) {
                        iPlayerManager.seek((f * 100.0f) / iPlayerManager.getDuration());
                    } else {
                        iPlayerManager.seek(0.0f);
                    }
                }
                Function0<Unit> function0 = searchKeySegmentBubbleHelper.f8624m;
                if (function0 != null) {
                    function0.invoke();
                }
                if (i == 2) {
                    searchKeySegmentBubbleHelper.LJIIL();
                } else {
                    searchKeySegmentBubbleHelper.LJ();
                }
            }
            ((SearchKeySegmentBubbleHelper) aCListenerS13S0201000_21.l0).LJFF(false);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS13S0201000_21.toString());
                sb.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ba.mod.keysegment.SearchKeySegmentBubbleHelper$setUpBubbleContent$2", "com_ss_android_ugc_aweme_base_module_keysegment_SearchKeySegmentBubbleHelper$setUpBubbleContent$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$1(ACListenerS13S0201000_21 aCListenerS13S0201000_21, View view) {
        Integer numValueOf;
        Aweme aweme = ((C877690YOm) aCListenerS13S0201000_21.l0).LIZJ;
        String simpleName = null;
        if (aweme != null) {
            DmtTextView dmtTextView = (DmtTextView) aCListenerS13S0201000_21.l1;
            int i = aCListenerS13S0201000_21.i2;
            C21400218iD.LIZJ();
            C1554520qRj c1554520qRjLIZ = C1554350qRS.LIZ.LIZ(aweme, "kvsummary", "result_ad");
            AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
            if (awemeRawAdLIZIZ != null && awemeRawAdLIZIZ.getWeChatMiniAppInfo() != null) {
                c1554520qRjLIZ.LIZ.LJI = 0;
            }
            C879300YUr c879300YUr = C879300YUr.LIZIZ;
            Context context = dmtTextView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            c879300YUr.LJIIJJI(context, c1554520qRjLIZ, aweme);
            C19818112Zc c19818112ZcLJ = C21400218iD.LIZIZ().LJ("result_ad", AwemeRawAdExtensions.LIZIZ(aweme), "click", null);
            c19818112ZcLJ.LIZLLL("kvsummary", "refer");
            c19818112ZcLJ.LIZJ(Integer.valueOf(i), "index");
            c19818112ZcLJ.LJIIIZ();
            AwemeRawAd awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(aweme);
            if (awemeRawAdLIZIZ2 != null) {
                numValueOf = Integer.valueOf(awemeRawAdLIZIZ2.getLocalAssetType());
            } else {
                numValueOf = null;
            }
            if (C0G0D.LJI(numValueOf) > 0) {
                EventBusWrapper.post(new C870250XyG("click_ad_kvsummary"));
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS13S0201000_21.toString());
                sb.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com1.sea.el.com3.SearchAdKVElement$bindInNormal$1$1$1$1", "com_ss_android_ugc_aweme_commercialize_search_element_component_SearchAdKVElement$bindInNormal$1$1$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$2(ACListenerS13S0201000_21 aCListenerS13S0201000_21, View view) {
        String simpleName;
        C878160YQh c878160YQhLIZ;
        ISearchCommodityMobHelper.DefaultImpls.mobClick$default(((C0YJT) aCListenerS13S0201000_21.l0).C, null, null, null, 7, null);
        ISearchBusinessService.LIZ.getClass();
        ISearchBusinessService iSearchBusinessServiceLIZIZ = C877210YMq.LIZIZ();
        if (iSearchBusinessServiceLIZIZ != null && (c878160YQhLIZ = iSearchBusinessServiceLIZIZ.LIZ()) != null) {
            c878160YQhLIZ.LIZ(((C0YJT) aCListenerS13S0201000_21.l0).LJJJIL());
        }
        ((SearchAggregateCommodity) aCListenerS13S0201000_21.l1).setButtonType("click_optimize_live");
        SearchAggregateCommodity searchAggregateCommodity = (SearchAggregateCommodity) aCListenerS13S0201000_21.l1;
        BtmSDK btmSDK = BtmSDK.INSTANCE;
        String strA2 = ((C0YJT) aCListenerS13S0201000_21.l0).A2(aCListenerS13S0201000_21.i2, !Intrinsics.areEqual(searchAggregateCommodity.getLevel(), "nature_result"));
        PageFinder pageFinderVia = PageFinder.via(((C0YJT) aCListenerS13S0201000_21.l0).itemView);
        Intrinsics.checkNotNullExpressionValue(pageFinderVia, "via(...)");
        BcmParams bcmParams = new BcmParams();
        bcmParams.put("bst_group_type", "live");
        searchAggregateCommodity.setBtmSourceToken(btmSDK.createJumpSourceBtmToken(strA2, pageFinderVia, bcmParams));
        Function2<SearchAggregateCommodity, RecyclerView.ViewHolder, Unit> function2O2 = ((C0YJT) aCListenerS13S0201000_21.l0).O2();
        if (function2O2 != null) {
            function2O2.invoke((SearchAggregateCommodity) aCListenerS13S0201000_21.l1, (C0YJT) aCListenerS13S0201000_21.l0);
        }
        C0YJW c0yjw = ((C0YJT) aCListenerS13S0201000_21.l0).S;
        if (c0yjw != null) {
            c0yjw.LIZJ();
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS13S0201000_21.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.com5.hol.com1.SearchAdLiveCommodityDoubleViewHolder$bind$1", "com_ss_android_ugc_aweme_discover_commodity_holder_commercialize_SearchAdLiveCommodityDoubleViewHolder$bind$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$3(ACListenerS13S0201000_21 aCListenerS13S0201000_21, View view) {
        String value;
        String queryId;
        TypeWords typeWords;
        TypeWordsParams typeWordsParamsLIZ;
        Word word = (Word) aCListenerS13S0201000_21.l0;
        int i = aCListenerS13S0201000_21.i2;
        C884810Yge recomWordData = ((SearchRecommendWordsCover) aCListenerS13S0201000_21.l1).i;
        Intrinsics.checkNotNull(recomWordData);
        ItemMobParam itemMobParam = ((SearchRecommendWordsCover) aCListenerS13S0201000_21.l1).h;
        Intrinsics.checkNotNull(itemMobParam);
        Intrinsics.checkNotNullParameter(word, "<this>");
        Intrinsics.checkNotNullParameter(recomWordData, "recomWordData");
        Intrinsics.checkNotNullParameter(itemMobParam, "itemMobParam");
        TrendingWordsClickMobEvent trendingWordsClickMobEvent = new TrendingWordsClickMobEvent();
        trendingWordsClickMobEvent.LJJIJIL(word.getId());
        trendingWordsClickMobEvent.LLIIL("click_recom");
        trendingWordsClickMobEvent.LLIIJLIL(Integer.valueOf(i));
        trendingWordsClickMobEvent.LJJLL(itemMobParam.LJIIL);
        trendingWordsClickMobEvent.LJJLIIIJ(itemMobParam.LJIILJJIL);
        trendingWordsClickMobEvent.LJZ(recomWordData.LIZJ);
        trendingWordsClickMobEvent.LLIIIZ(word.getWord());
        trendingWordsClickMobEvent.LJZI(UGCMonitor.TYPE_VIDEO);
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        AwemeVideoType awemeVideoType = recomWordData.LJ;
        String simpleName = null;
        if (awemeVideoType != null) {
            value = awemeVideoType.getValue();
        } else {
            value = null;
        }
        eventMapBuilderNewBuilder.appendParam("enter_group_type", value);
        eventMapBuilderNewBuilder.appendParam("enter_group_id", recomWordData.LIZIZ);
        C886340Yj7<TypeWords> c886340Yj7 = recomWordData.LIZLLL;
        if (c886340Yj7 != null && (typeWords = c886340Yj7.LIZ) != null && (typeWordsParamsLIZ = typeWords.LIZ()) != null) {
            queryId = typeWordsParamsLIZ.getQueryId();
        } else {
            queryId = null;
        }
        eventMapBuilderNewBuilder.appendParam("query_id", queryId);
        trendingWordsClickMobEvent.appendExtraParams(eventMapBuilderNewBuilder.builder());
        TrendingWordsClickMobEvent trendingWordsClickMobEvent2 = trendingWordsClickMobEvent;
        trendingWordsClickMobEvent2.LJLJLJ();
        trendingWordsClickMobEvent2.post();
        SearchResultParam searchResultParam = new SearchResultParam();
        searchResultParam.setSearchFrom("click_recom");
        searchResultParam.setKeyword(((Word) aCListenerS13S0201000_21.l0).getWord());
        Intrinsics.checkNotNull(searchResultParam);
        EventBusWrapper.post(new C884830Ygg(searchResultParam));
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS13S0201000_21.toString());
                sb.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.v.SearchRecommendWordsCover$bindWord$1", "com_ss_android_ugc_aweme_search_view_SearchRecommendWordsCover$bindWord$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public ACListenerS13S0201000_21(Object obj, Object obj2, int i, int i2) {
        this.$t = i2;
        this.l0 = obj;
        this.l1 = obj2;
        this.i2 = i;
    }
}
