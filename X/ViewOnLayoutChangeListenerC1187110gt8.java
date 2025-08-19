package X;

import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.lighten.loader.SmartImageView;
import com.ss.android.ugc.aweme.discover.commodity.holder.selects.filters.items.FilterCornerBg;
import com.ss.android.ugc.aweme.discover.model.commodity.select.BusinessItem;
import com.ss.android.ugc.aweme.discover.model.commodity.select.RenderItem;
import com.ss.android.ugc.aweme.search.components.filter.FilterContainerView;
import com.ss.android.ugc.aweme.search.components.filter.FilterViewModel;
import com.ss.android.ugc.aweme.search.mob.ClickFilterOptionMobEvent;
import com.ss.android.ugc.aweme.search.mob.ShowFilterOptionMobEvent;
import com.ss.android.ugc.aweme.search.mob.TrendingWordsClickMobEvent;
import com.ss.android.ugc.aweme.search.mob.TrendingWordsShowMobEvent;
import com.ss.android.ugc.aweme.search.model.SearchEnterParam;
import com.ss.android.ugc.aweme.search.model.SearchResultParam;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0gt8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public class ViewOnLayoutChangeListenerC1187110gt8 extends C1187580gtt implements View.OnLayoutChangeListener, C0BFW {
    public static final /* synthetic */ int u = 0;
    public boolean s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f3020t;

    @Override // X.AbstractViewOnClickListenerC1187620gtx, com.ss.android.ugc.aweme.discover.model.commodity.select.BaseSelectItemView
    public final void onPutCachedPool() {
        super.onPutCachedPool();
        this.s = false;
        this.f3020t = false;
    }

    @Override // com.ss.android.ugc.aweme.discover.model.commodity.select.BaseSelectItemView
    public final void LJII() {
        FilterContainerView filterContainerViewLJJIJIL;
        InterfaceC1188230guw mob;
        String type;
        String logText;
        String searchType;
        String strW0;
        String strW02;
        String keyword;
        SearchResultParam searchResultParamI0;
        InterfaceC1186810gse interfaceC1186810gse;
        InterfaceC1188230guw mob2;
        BusinessItem businessItem;
        BusinessItem businessItem2;
        InterfaceC1186810gse interfaceC1186810gse2;
        if (!this.s && LIZ() != null && (filterContainerViewLJJIJIL = C1187580gtt.LJJIJIL(this.a)) != null && this.a.getWidth() != 0 && filterContainerViewLJJIJIL.getWidth() != 0) {
            int left = filterContainerViewLJJIJIL.getLeft();
            int right = filterContainerViewLJJIJIL.getRight();
            int i = C0YN2.LIZLLL(this.a)[0];
            if (left <= i && i <= right) {
                FilterViewModel filterViewModel = this.b;
                String enterFrom = null;
                if (filterViewModel != null && (interfaceC1186810gse2 = filterViewModel.p) != null) {
                    mob = interfaceC1186810gse2.getMob();
                } else {
                    mob = null;
                }
                ShowFilterOptionMobEvent showFilterOptionMobEvent = new ShowFilterOptionMobEvent();
                BtmSDK btmSDK = BtmSDK.INSTANCE;
                PageFinder pageFinderVia = PageFinder.via(this.f);
                Intrinsics.checkNotNullExpressionValue(pageFinderVia, "via(...)");
                showFilterOptionMobEvent.LJJIIZ(btmSDK.createReportParams("c0.d0", pageFinderVia));
                RenderItem renderItemLIZ = LIZ();
                if (renderItemLIZ != null && (businessItem2 = renderItemLIZ.getBusinessItem()) != null) {
                    type = businessItem2.getType();
                } else {
                    type = null;
                }
                showFilterOptionMobEvent.LJJI("filter_type", type);
                RenderItem renderItemLIZ2 = LIZ();
                if (renderItemLIZ2 != null && (businessItem = renderItemLIZ2.getBusinessItem()) != null) {
                    logText = businessItem.getLogText();
                } else {
                    logText = null;
                }
                showFilterOptionMobEvent.LJJI("filter_option", logText);
                FilterViewModel filterViewModel2 = this.b;
                if (filterViewModel2 != null && (interfaceC1186810gse = filterViewModel2.p) != null && (mob2 = interfaceC1186810gse.getMob()) != null) {
                    searchType = mob2.getSearchType();
                } else {
                    searchType = null;
                }
                showFilterOptionMobEvent.LJLIIIL(searchType);
                if (mob != null) {
                    strW0 = mob.w0();
                } else {
                    strW0 = null;
                }
                showFilterOptionMobEvent.LJJLL(strW0);
                C882420Ycn c882420Ycn = C1972707hK.LIZ;
                if (mob != null) {
                    strW02 = mob.w0();
                } else {
                    strW02 = null;
                }
                showFilterOptionMobEvent.LJJLIIIJL(c882420Ycn.LJFF(strW02));
                if (mob != null && (searchResultParamI0 = mob.i0()) != null) {
                    keyword = searchResultParamI0.getKeyword();
                } else {
                    keyword = null;
                }
                showFilterOptionMobEvent.LJJZ(keyword);
                showFilterOptionMobEvent.LJJI("is_hidden", "0");
                if (mob != null) {
                    enterFrom = mob.getEnterFrom();
                }
                showFilterOptionMobEvent.LJJIJIIJI(enterFrom);
                showFilterOptionMobEvent.LJJI("filter_rank", String.valueOf(LIZJ()));
                showFilterOptionMobEvent.post();
                this.s = true;
            }
        }
    }

    public final void LJJJ() {
        InterfaceC1188230guw mob;
        String enterSearchFrom;
        String qrecQueryId;
        String keyword;
        SearchResultParam searchResultParamI0;
        SearchResultParam searchResultParamI02;
        SearchResultParam searchResultParamI03;
        SearchEnterParam searchEnterParam;
        InterfaceC1186810gse interfaceC1186810gse;
        TextView textView;
        FilterContainerView filterContainerViewLJJIJIL = C1187580gtt.LJJIJIL(this.a);
        boolean z = false;
        if (filterContainerViewLJJIJIL != null && (textView = this.k) != null) {
            int left = (this.a.getLeft() - filterContainerViewLJJIJIL.getScrollX()) + ((this.a.getWidth() - textView.getWidth()) / 2);
            int right = (this.a.getRight() - filterContainerViewLJJIJIL.getScrollX()) - ((this.a.getWidth() - textView.getWidth()) / 2);
            int left2 = filterContainerViewLJJIJIL.getLeft();
            if (left <= filterContainerViewLJJIJIL.getRight() && left2 <= left) {
                int left3 = filterContainerViewLJJIJIL.getLeft();
                if (right <= filterContainerViewLJJIJIL.getRight() && left3 <= right) {
                    z = true;
                }
            }
        }
        if (!this.f3020t && z) {
            FilterViewModel filterViewModel = this.b;
            String text = null;
            if (filterViewModel != null && (interfaceC1186810gse = filterViewModel.p) != null) {
                mob = interfaceC1186810gse.getMob();
            } else {
                mob = null;
            }
            TrendingWordsShowMobEvent trendingWordsShowMobEvent = new TrendingWordsShowMobEvent();
            BtmSDK btmSDK = BtmSDK.INSTANCE;
            PageFinder pageFinderVia = PageFinder.via(this.f);
            Intrinsics.checkNotNullExpressionValue(pageFinderVia, "via(...)");
            trendingWordsShowMobEvent.LJJIIZ(btmSDK.createReportParams("c0.d0", pageFinderVia));
            if (mob != null && (searchResultParamI03 = mob.i0()) != null && (searchEnterParam = searchResultParamI03.getSearchEnterParam()) != null) {
                enterSearchFrom = searchEnterParam.getEnterSearchFrom();
            } else {
                enterSearchFrom = null;
            }
            trendingWordsShowMobEvent.LJJIJIIJI(enterSearchFrom);
            trendingWordsShowMobEvent.LJJLIIIJ(C1176270gbe.LJIILL);
            if (mob != null && (searchResultParamI02 = mob.i0()) != null) {
                qrecQueryId = searchResultParamI02.getQrecQueryId();
            } else {
                qrecQueryId = null;
            }
            trendingWordsShowMobEvent.LJLLLLLL(qrecQueryId);
            if (mob != null && (searchResultParamI0 = mob.i0()) != null) {
                keyword = searchResultParamI0.getKeyword();
            } else {
                keyword = null;
            }
            trendingWordsShowMobEvent.LJZ(keyword);
            RenderItem renderItemLIZ = LIZ();
            if (renderItemLIZ != null) {
                text = renderItemLIZ.getText();
            }
            trendingWordsShowMobEvent.LLIIIZ(text);
            trendingWordsShowMobEvent.LLIIJLIL(Integer.valueOf(LIZJ()));
            trendingWordsShowMobEvent.LLIIL("filter_option");
            trendingWordsShowMobEvent.post();
        }
        this.f3020t = z;
    }

    @Override // X.C1187580gtt
    public final void LJJIJIIJIL() {
        InterfaceC1188230guw mob;
        String type;
        String logText;
        String searchType;
        String strW0;
        String strW02;
        String keyword;
        String enterFrom;
        SearchResultParam searchResultParamI0;
        String keyword2;
        String dataId;
        String enterSearchFrom;
        String qrecQueryId;
        String keyword3;
        SearchResultParam searchResultParamI02;
        SearchResultParam searchResultParamI03;
        SearchResultParam searchResultParamI04;
        SearchEnterParam searchEnterParam;
        InterfaceC1186810gse interfaceC1186810gse;
        InterfaceC1186810gse interfaceC1186810gse2;
        InterfaceC1188230guw mob2;
        SearchResultParam searchResultParamI05;
        InterfaceC1186810gse interfaceC1186810gse3;
        InterfaceC1188230guw mob3;
        BusinessItem businessItem;
        BusinessItem businessItem2;
        InterfaceC1186810gse interfaceC1186810gse4;
        FilterViewModel filterViewModel = this.b;
        String text = null;
        if (filterViewModel != null && (interfaceC1186810gse4 = filterViewModel.p) != null) {
            mob = interfaceC1186810gse4.getMob();
        } else {
            mob = null;
        }
        ClickFilterOptionMobEvent clickFilterOptionMobEvent = new ClickFilterOptionMobEvent();
        BtmSDK btmSDK = BtmSDK.INSTANCE;
        PageFinder pageFinderVia = PageFinder.via(this.f);
        Intrinsics.checkNotNullExpressionValue(pageFinderVia, "via(...)");
        clickFilterOptionMobEvent.LJJIIZ(btmSDK.createReportParams("c0.d0", pageFinderVia));
        RenderItem renderItemLIZ = LIZ();
        if (renderItemLIZ != null && (businessItem2 = renderItemLIZ.getBusinessItem()) != null) {
            type = businessItem2.getType();
        } else {
            type = null;
        }
        clickFilterOptionMobEvent.LJJI("filter_type", type);
        RenderItem renderItemLIZ2 = LIZ();
        if (renderItemLIZ2 != null && (businessItem = renderItemLIZ2.getBusinessItem()) != null) {
            logText = businessItem.getLogText();
        } else {
            logText = null;
        }
        clickFilterOptionMobEvent.LJJI("filter_option", logText);
        FilterViewModel filterViewModel2 = this.b;
        if (filterViewModel2 != null && (interfaceC1186810gse3 = filterViewModel2.p) != null && (mob3 = interfaceC1186810gse3.getMob()) != null) {
            searchType = mob3.getSearchType();
        } else {
            searchType = null;
        }
        clickFilterOptionMobEvent.LJLIIIL(searchType);
        if (mob != null) {
            strW0 = mob.w0();
        } else {
            strW0 = null;
        }
        clickFilterOptionMobEvent.LJJLL(strW0);
        C882420Ycn c882420Ycn = C1972707hK.LIZ;
        if (mob != null) {
            strW02 = mob.w0();
        } else {
            strW02 = null;
        }
        clickFilterOptionMobEvent.LJJLIIIJL(c882420Ycn.LJFF(strW02));
        if (mob != null && (searchResultParamI05 = mob.i0()) != null) {
            keyword = searchResultParamI05.getKeyword();
        } else {
            keyword = null;
        }
        clickFilterOptionMobEvent.LJJZ(keyword);
        clickFilterOptionMobEvent.LJJI("is_hidden", "0");
        if (mob != null) {
            enterFrom = mob.getEnterFrom();
        } else {
            enterFrom = null;
        }
        clickFilterOptionMobEvent.LJJIJIIJI(enterFrom);
        clickFilterOptionMobEvent.LJJI("filter_rank", String.valueOf(LIZJ()));
        clickFilterOptionMobEvent.post();
        FilterViewModel filterViewModel3 = this.b;
        if (filterViewModel3 != null && (interfaceC1186810gse2 = filterViewModel3.p) != null && (mob2 = interfaceC1186810gse2.getMob()) != null) {
            searchResultParamI0 = mob2.i0();
        } else {
            searchResultParamI0 = null;
        }
        SearchResultParam searchResultParam = new SearchResultParam();
        if (searchResultParamI0 != null) {
            keyword2 = searchResultParamI0.getKeyword();
        } else {
            keyword2 = null;
        }
        searchResultParam.setKeyword(keyword2);
        RenderItem renderItemLIZ3 = LIZ();
        if (renderItemLIZ3 != null) {
            dataId = renderItemLIZ3.getDataId();
        } else {
            dataId = null;
        }
        searchResultParam.setCurrentRenderItemDataId(dataId);
        searchResultParam.setHidden(false);
        FilterViewModel filterViewModel4 = this.b;
        if (filterViewModel4 != null && (interfaceC1186810gse = filterViewModel4.p) != null) {
            Intrinsics.checkNotNull(searchResultParam);
            interfaceC1186810gse.search(false, false, searchResultParam, false);
        }
        TrendingWordsClickMobEvent trendingWordsClickMobEvent = new TrendingWordsClickMobEvent();
        PageFinder pageFinderVia2 = PageFinder.via(this.f);
        Intrinsics.checkNotNullExpressionValue(pageFinderVia2, "via(...)");
        trendingWordsClickMobEvent.LJJIIZ(btmSDK.createReportParams("c0.d0", pageFinderVia2));
        if (mob != null && (searchResultParamI04 = mob.i0()) != null && (searchEnterParam = searchResultParamI04.getSearchEnterParam()) != null) {
            enterSearchFrom = searchEnterParam.getEnterSearchFrom();
        } else {
            enterSearchFrom = null;
        }
        trendingWordsClickMobEvent.LJJIJIIJI(enterSearchFrom);
        trendingWordsClickMobEvent.LJJLIIIJ(C1176270gbe.LJIILL);
        if (mob != null && (searchResultParamI03 = mob.i0()) != null) {
            qrecQueryId = searchResultParamI03.getQrecQueryId();
        } else {
            qrecQueryId = null;
        }
        trendingWordsClickMobEvent.LJLLLLLL(qrecQueryId);
        if (mob != null && (searchResultParamI02 = mob.i0()) != null) {
            keyword3 = searchResultParamI02.getKeyword();
        } else {
            keyword3 = null;
        }
        trendingWordsClickMobEvent.LJZ(keyword3);
        RenderItem renderItemLIZ4 = LIZ();
        if (renderItemLIZ4 != null) {
            text = renderItemLIZ4.getText();
        }
        trendingWordsClickMobEvent.LLIIIZ(text);
        trendingWordsClickMobEvent.LLIIJLIL(Integer.valueOf(LIZJ()));
        trendingWordsClickMobEvent.LLIIL("filter_option");
        trendingWordsClickMobEvent.post();
    }

    @Override // X.C1187580gtt, X.AbstractC1186690gsS, X.AbstractViewOnClickListenerC1187620gtx, android.view.View.OnClickListener
    public final void onClick(View view) {
        InterfaceC1186810gse interfaceC1186810gse;
        ViewEventTracker.onViewClick(view);
        FilterViewModel filterViewModel = this.b;
        if (filterViewModel != null && (interfaceC1186810gse = filterViewModel.p) != null && interfaceC1186810gse.onRefreshLoading()) {
            return;
        }
        RenderItem renderItemLIZ = LIZ();
        if (renderItemLIZ != null) {
            renderItemLIZ.setManualSelected(true);
        }
        super.onClick(view);
    }

    @Override // X.C1187580gtt, X.AbstractViewOnClickListenerC1187620gtx
    public void LJIJJLI(FilterViewModel viewModel, RenderItem renderItem) {
        CopyOnWriteArraySet<C0BFW> scrollChangeListeners;
        CopyOnWriteArraySet<C0BFW> scrollChangeListeners2;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(renderItem, "renderItem");
        super.LJIJJLI(viewModel, renderItem);
        if (!this.s) {
            this.a.removeOnLayoutChangeListener(this);
            this.a.addOnLayoutChangeListener(this);
            FilterContainerView filterContainerViewLJJIJIL = C1187580gtt.LJJIJIL(this.a);
            if (filterContainerViewLJJIJIL != null && (scrollChangeListeners2 = filterContainerViewLJJIJIL.getScrollChangeListeners()) != null) {
                scrollChangeListeners2.remove(this);
            }
            FilterContainerView filterContainerViewLJJIJIL2 = C1187580gtt.LJJIJIL(this.a);
            if (filterContainerViewLJJIJIL2 != null && (scrollChangeListeners = filterContainerViewLJJIJIL2.getScrollChangeListeners()) != null) {
                scrollChangeListeners.add(this);
            }
        }
        this.c = false;
    }

    @Override // X.C0BFW
    public final void onScrollChanged(int i, int i2, int i3, int i4) {
        View view = this.a;
        if (view != null) {
            TimonTransmit.android_view_View_post(view, new Runnable() { // from class: X.0gtA
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.LJII();
                    ViewOnLayoutChangeListenerC1187110gt8 viewOnLayoutChangeListenerC1187110gt8 = this.a;
                    if (viewOnLayoutChangeListenerC1187110gt8.s) {
                        viewOnLayoutChangeListenerC1187110gt8.a.removeOnLayoutChangeListener(viewOnLayoutChangeListenerC1187110gt8);
                    }
                    this.a.LJJJ();
                }
            });
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ViewOnLayoutChangeListenerC1187110gt8(View root, LinearLayout linearLayout, SmartImageView smartImageView, SmartImageView smartImageView2, TextView textView, FilterCornerBg filterCornerBg) {
        super(root, linearLayout, smartImageView, smartImageView2, null, textView, filterCornerBg);
        Intrinsics.checkNotNullParameter(root, "root");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ViewOnLayoutChangeListenerC1187110gt8(View root, LinearLayout linearLayout, SmartImageView smartImageView, SmartImageView smartImageView2, SmartImageView smartImageView3, TextView textView, FilterCornerBg filterCornerBg) {
        super(root, linearLayout, smartImageView, smartImageView2, smartImageView3, textView, filterCornerBg);
        Intrinsics.checkNotNullParameter(root, "root");
    }

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        View view2 = this.a;
        if (view2 != null) {
            TimonTransmit.android_view_View_post(view2, new Runnable() { // from class: X.0gt9
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    InterfaceC1186810gse interfaceC1186810gse;
                    FilterViewModel filterViewModel = this.a.b;
                    if (filterViewModel == null || (interfaceC1186810gse = filterViewModel.p) == null || !interfaceC1186810gse.onRefreshLoading()) {
                        this.a.LJII();
                        this.a.LJJJ();
                    }
                    ViewOnLayoutChangeListenerC1187110gt8 viewOnLayoutChangeListenerC1187110gt8 = this.a;
                    if (viewOnLayoutChangeListenerC1187110gt8.s) {
                        viewOnLayoutChangeListenerC1187110gt8.a.removeOnLayoutChangeListener(viewOnLayoutChangeListenerC1187110gt8);
                    }
                }
            });
        }
    }
}
