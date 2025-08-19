package Y;

import X.C0XNL;
import X.InterfaceC1186810gse;
import android.content.Context;
import android.view.View;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.discover.model.commodity.select.RenderItem;
import com.ss.android.ugc.aweme.discover.model.commodity.select.SelectStatusHelper;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.search.components.filter.FilterViewModel;
import com.ss.android.ugc.aweme.search.components.filter.mob.SearchFilterClearClick;
import com.ss.android.ugc.aweme.search.filter.component.FilterBoardView;
import com.ss.android.ugc.aweme.search.filter.good.GoodFilterBoardView;
import com.ss.android.ugc.aweme.search.model.SearchResultParam;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public class ACListenerS11S1200000_26 implements View.OnClickListener {
    public final int $t;
    public Object l1;
    public Object l2;
    public String s0;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.$t) {
            case 0:
                onClick$0(this, view);
                break;
            case 1:
                onClick$1(this, view);
                break;
        }
    }

    public static final void onClick$0(ACListenerS11S1200000_26 aCListenerS11S1200000_26, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$0(aCListenerS11S1200000_26, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS11S1200000_26.class.getName());
            LIZ$0(aCListenerS11S1200000_26, view);
        }
    }

    public static final void onClick$1(ACListenerS11S1200000_26 aCListenerS11S1200000_26, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$1(aCListenerS11S1200000_26, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS11S1200000_26.class.getName());
            LIZ$1(aCListenerS11S1200000_26, view);
        }
    }

    public static void LIZ$0(ACListenerS11S1200000_26 aCListenerS11S1200000_26, View view) {
        InterfaceC1186810gse interfaceC1186810gse;
        List<RenderItem> childrenComponent;
        SelectStatusHelper selectStatusHelper;
        RenderItem renderItemLIZ = ((FilterBoardView) aCListenerS11S1200000_26.l1).LIZ();
        String simpleName = null;
        if (renderItemLIZ != null && (childrenComponent = renderItemLIZ.getChildrenComponent()) != null) {
            FilterBoardView filterBoardView = (FilterBoardView) aCListenerS11S1200000_26.l1;
            for (RenderItem renderItem : childrenComponent) {
                FilterViewModel filterViewModel = filterBoardView.b;
                if (filterViewModel != null && (selectStatusHelper = filterViewModel.l) != null) {
                    selectStatusHelper.LJIL(renderItem.getStatusPath(), null, false);
                }
            }
        }
        FilterBoardView filterBoardView2 = (FilterBoardView) aCListenerS11S1200000_26.l1;
        SearchFilterClearClick searchFilterClearClick = new SearchFilterClearClick();
        searchFilterClearClick.LJJIIZ(aCListenerS11S1200000_26.s0);
        SearchResultParam searchResultParam = (SearchResultParam) aCListenerS11S1200000_26.l2;
        Context context = ((FilterBoardView) aCListenerS11S1200000_26.l1).a.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        filterBoardView2.LJJIIZI(searchFilterClearClick, searchResultParam, context);
        searchFilterClearClick.LJJIIJ(ProfileManager.VERSION);
        searchFilterClearClick.post();
        FilterViewModel filterViewModel2 = ((FilterBoardView) aCListenerS11S1200000_26.l1).b;
        if (filterViewModel2 != null && (interfaceC1186810gse = filterViewModel2.p) != null) {
            SearchResultParam searchResultParam2 = new SearchResultParam();
            searchResultParam2.scrollTo = "to_sort";
            searchResultParam2.getCommodityResultParam().setFilterOption("");
            searchResultParam2.getCommodityResultParam().setFilterOptionId("");
            searchResultParam2.getCommodityResultParam().setTabSearchType("reset");
            searchResultParam2.getCommodityResultParam().setIsHidden(ProfileManager.VERSION);
            interfaceC1186810gse.search(false, true, searchResultParam2, false);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS11S1200000_26.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.fi.com3.FilterBoardView$getBoardContentView$1$5", "com_ss_android_ugc_aweme_search_filter_component_FilterBoardView$getBoardContentView$1$5_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$1(ACListenerS11S1200000_26 aCListenerS11S1200000_26, View view) {
        InterfaceC1186810gse interfaceC1186810gse;
        List<RenderItem> childrenComponent;
        SelectStatusHelper selectStatusHelper;
        RenderItem renderItemLIZ = ((GoodFilterBoardView) aCListenerS11S1200000_26.l1).LIZ();
        String simpleName = null;
        if (renderItemLIZ != null && (childrenComponent = renderItemLIZ.getChildrenComponent()) != null) {
            GoodFilterBoardView goodFilterBoardView = (GoodFilterBoardView) aCListenerS11S1200000_26.l1;
            for (RenderItem renderItem : childrenComponent) {
                FilterViewModel filterViewModel = goodFilterBoardView.b;
                if (filterViewModel != null && (selectStatusHelper = filterViewModel.l) != null) {
                    selectStatusHelper.LJIL(renderItem.getStatusPath(), null, false);
                }
            }
        }
        GoodFilterBoardView goodFilterBoardView2 = (GoodFilterBoardView) aCListenerS11S1200000_26.l1;
        SearchFilterClearClick searchFilterClearClick = new SearchFilterClearClick();
        searchFilterClearClick.LJJIIZ(aCListenerS11S1200000_26.s0);
        SearchResultParam searchResultParam = (SearchResultParam) aCListenerS11S1200000_26.l2;
        Context context = ((GoodFilterBoardView) aCListenerS11S1200000_26.l1).a.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        goodFilterBoardView2.LJJIIZI(searchFilterClearClick, searchResultParam, context);
        searchFilterClearClick.LJJIIJ(ProfileManager.VERSION);
        searchFilterClearClick.post();
        FilterViewModel filterViewModel2 = ((GoodFilterBoardView) aCListenerS11S1200000_26.l1).b;
        if (filterViewModel2 != null && (interfaceC1186810gse = filterViewModel2.p) != null) {
            SearchResultParam searchResultParam2 = new SearchResultParam();
            searchResultParam2.scrollTo = "to_sort";
            searchResultParam2.getCommodityResultParam().setFilterOption("");
            searchResultParam2.getCommodityResultParam().setFilterOptionId("");
            searchResultParam2.getCommodityResultParam().setTabSearchType("reset");
            searchResultParam2.getCommodityResultParam().setIsHidden(ProfileManager.VERSION);
            interfaceC1186810gse.search(false, true, searchResultParam2, false);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS11S1200000_26.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.fi.goo3.GoodFilterBoardView$getBoardContentView$1$2", "com_ss_android_ugc_aweme_search_filter_good_GoodFilterBoardView$getBoardContentView$1$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public ACListenerS11S1200000_26(Object obj, String str, Object obj2, int i) {
        this.$t = i;
        this.l1 = obj;
        this.s0 = str;
        this.l2 = obj2;
    }
}
