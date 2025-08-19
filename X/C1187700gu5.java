package X;

import android.content.Context;
import android.util.TypedValue;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.lighten.loader.SmartImageView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.discover.commodity.holder.selects.filters.items.FilterCornerBg;
import com.ss.android.ugc.aweme.discover.model.commodity.select.BusinessItem;
import com.ss.android.ugc.aweme.discover.model.commodity.select.RenderItem;
import com.ss.android.ugc.aweme.discover.model.commodity.select.SelectItemStatus;
import com.ss.android.ugc.aweme.discover.model.commodity.select.SelectStatusHelper;
import com.ss.android.ugc.aweme.discover.model.commodity.select.StyleItem;
import com.ss.android.ugc.aweme.search.components.filter.FilterViewModel;
import com.ss.android.ugc.aweme.search.filter.component.panel.FilterMultiSelectPanel;
import com.ss.android.ugc.aweme.search.mob.ClickFilterOptionMobEvent;
import com.ss.android.ugc.aweme.search.model.SearchResultParam;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import java.util.Collection;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.0gu5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public class C1187700gu5 extends C1187580gtt {
    public static final /* synthetic */ int w = 0;
    public final FilterMultiSelectPanel s;

    /* renamed from: t, reason: collision with root package name */
    public int f3028t;
    public float u;
    public int v;

    @Override // X.C1187580gtt
    public final void LJJIJIIJIL() {
        SearchResultParam searchResultParamI0;
        String keyword;
        InterfaceC1186810gse interfaceC1186810gse;
        InterfaceC1186810gse interfaceC1186810gse2;
        InterfaceC1188230guw mob;
        FilterViewModel filterViewModel = this.b;
        String dataId = null;
        if (filterViewModel != null && (interfaceC1186810gse2 = filterViewModel.p) != null && (mob = interfaceC1186810gse2.getMob()) != null) {
            searchResultParamI0 = mob.i0();
        } else {
            searchResultParamI0 = null;
        }
        SearchResultParam searchResultParam = new SearchResultParam();
        if (searchResultParamI0 != null) {
            keyword = searchResultParamI0.getKeyword();
        } else {
            keyword = null;
        }
        searchResultParam.setKeyword(keyword);
        RenderItem renderItemLIZ = LIZ();
        if (renderItemLIZ != null) {
            dataId = renderItemLIZ.getDataId();
        }
        searchResultParam.setCurrentRenderItemDataId(dataId);
        searchResultParam.setHidden(true);
        FilterViewModel filterViewModel2 = this.b;
        if (filterViewModel2 != null && (interfaceC1186810gse = filterViewModel2.p) != null) {
            Intrinsics.checkNotNull(searchResultParam);
            interfaceC1186810gse.search(false, false, searchResultParam, false);
        }
    }

    public final void LJJJI() {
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
        FilterViewModel filterViewModel = this.b;
        String enterFrom = null;
        if (filterViewModel != null && (interfaceC1186810gse2 = filterViewModel.p) != null) {
            mob = interfaceC1186810gse2.getMob();
        } else {
            mob = null;
        }
        ClickFilterOptionMobEvent clickFilterOptionMobEvent = new ClickFilterOptionMobEvent();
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
        if (filterViewModel2 != null && (interfaceC1186810gse = filterViewModel2.p) != null && (mob2 = interfaceC1186810gse.getMob()) != null) {
            searchType = mob2.getSearchType();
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
        if (mob != null && (searchResultParamI0 = mob.i0()) != null) {
            keyword = searchResultParamI0.getKeyword();
        } else {
            keyword = null;
        }
        clickFilterOptionMobEvent.LJJZ(keyword);
        clickFilterOptionMobEvent.LJJI("is_hidden", ProfileManager.VERSION);
        if (mob != null) {
            enterFrom = mob.getEnterFrom();
        }
        clickFilterOptionMobEvent.LJJIJIIJI(enterFrom);
        clickFilterOptionMobEvent.post();
    }

    public final void LJJJ(boolean z) {
        SelectItemStatus selectItemStatusLIZ;
        SelectStatusHelper selectStatusHelper;
        SelectStatusHelper selectStatusHelper2;
        SelectStatusHelper selectStatusHelper3;
        RenderItem renderItemLIZ;
        this.s.LIZLLL(this.f3028t);
        if (z && (renderItemLIZ = LIZ()) != null) {
            renderItemLIZ.setManualSelected(true);
        }
        if (LIZIZ()) {
            RenderItem renderItemLIZ2 = LIZ();
            if (renderItemLIZ2 != null) {
                LJIIJ(renderItemLIZ2);
                return;
            }
            return;
        }
        LJIILIIL(true);
        RenderItem renderItemLIZ3 = LIZ();
        if (renderItemLIZ3 != null) {
            FilterViewModel filterViewModel = this.b;
            SelectItemStatus selectItemStatusLIZ2 = null;
            if (filterViewModel != null && (selectStatusHelper3 = filterViewModel.l) != null) {
                selectItemStatusLIZ = selectStatusHelper3.LIZ(renderItemLIZ3);
            } else {
                selectItemStatusLIZ = null;
            }
            renderItemLIZ3.setCurrentStatus(selectItemStatusLIZ);
            LJIIJ(renderItemLIZ3);
            FilterViewModel filterViewModel2 = this.b;
            if (filterViewModel2 != null && (selectStatusHelper = filterViewModel2.l) != null) {
                String statusPath = renderItemLIZ3.getStatusPath();
                FilterViewModel filterViewModel3 = this.b;
                if (filterViewModel3 != null && (selectStatusHelper2 = filterViewModel3.l) != null) {
                    selectItemStatusLIZ2 = selectStatusHelper2.LIZ(renderItemLIZ3);
                }
                selectStatusHelper.LJIL(statusPath, selectItemStatusLIZ2, false);
            }
        }
    }

    public final void LJJJJ(boolean z) {
        SelectStatusHelper selectStatusHelper;
        RenderItem renderItemLIZ;
        this.s.LIZLLL(this.f3028t);
        if (z && (renderItemLIZ = LIZ()) != null) {
            renderItemLIZ.setManualSelected(false);
        }
        if (!LIZIZ()) {
            RenderItem renderItemLIZ2 = LIZ();
            if (renderItemLIZ2 != null) {
                LJIIJ(renderItemLIZ2);
                return;
            }
            return;
        }
        LJIILIIL(false);
        RenderItem renderItemLIZ3 = LIZ();
        if (renderItemLIZ3 != null) {
            renderItemLIZ3.setCurrentStatus(null);
            LJIIJ(renderItemLIZ3);
            FilterViewModel filterViewModel = this.b;
            if (filterViewModel != null && (selectStatusHelper = filterViewModel.l) != null) {
                selectStatusHelper.LJIL(renderItemLIZ3.getStatusPath(), null, false);
            }
        }
    }

    @Override // X.C1187580gtt, com.ss.android.ugc.aweme.discover.model.commodity.select.BaseSelectItemView
    public void LJIIJ(RenderItem renderItem) {
        String defaultBgColor;
        int iLIZ;
        String selectedBgColor;
        Intrinsics.checkNotNullParameter(renderItem, "renderItem");
        super.LJIIJ(renderItem);
        View view = this.a;
        if (LIZIZ()) {
            Context context = this.a.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            StyleItem styleItem = renderItem.getStyleItem();
            if (styleItem != null) {
                selectedBgColor = styleItem.getSelectedBgColor();
            } else {
                selectedBgColor = null;
            }
            iLIZ = C1187100gt7.LIZ(R.color.transparent, context, null, selectedBgColor);
        } else {
            Context context2 = this.a.getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            StyleItem styleItem2 = renderItem.getStyleItem();
            if (styleItem2 != null) {
                defaultBgColor = styleItem2.getDefaultBgColor();
            } else {
                defaultBgColor = null;
            }
            iLIZ = C1187100gt7.LIZ(R.color.transparent, context2, null, defaultBgColor);
        }
        view.setBackgroundColor(iLIZ);
        float f = this.u;
        if (f >= 0.0f) {
            C1044620dBJ.LJJJZ(this.g, (int) f);
        }
        TextView textView = this.k;
        if (textView != null) {
            textView.setHeight(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 20, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        }
        TextView textView2 = this.k;
        if (textView2 != null) {
            textView2.setGravity(16);
        }
        LinearLayout linearLayout = this.g;
        if (linearLayout != null) {
            float f2 = 16;
            linearLayout.setPadding(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), 0, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), 0);
        }
    }

    @Override // X.C1187580gtt, X.AbstractC1186690gsS, X.AbstractViewOnClickListenerC1187620gtx, android.view.View.OnClickListener
    public final void onClick(View view) {
        List<RenderItem> childrenComponent;
        ViewEventTracker.onViewClick(view);
        this.s.LJIIL(this.f3028t, this.v, LIZ(), true);
        boolean zLIZIZ = LIZIZ();
        LJJJ(true);
        this.s.LJIILL = true;
        RenderItem renderItemLIZ = LIZ();
        if (renderItemLIZ != null) {
            childrenComponent = renderItemLIZ.getChildrenComponent();
        } else {
            childrenComponent = null;
        }
        if (childrenComponent != null && !childrenComponent.isEmpty()) {
            RenderItem renderItemLIZ2 = LIZ();
            if (renderItemLIZ2 != null) {
                this.s.LJIIIIZZ(this.f3028t + 1, renderItemLIZ2);
            }
            LJJJI();
            return;
        }
        FilterMultiSelectPanel filterMultiSelectPanel = this.s;
        if (filterMultiSelectPanel instanceof C1187710gu6) {
            ((C1187710gu6) filterMultiSelectPanel).LJIJJ = 1;
        }
        filterMultiSelectPanel.LJ = CollectionsKt___CollectionsKt.toMutableList((Collection) filterMultiSelectPanel.LJI);
        filterMultiSelectPanel.LJFF = CollectionsKt___CollectionsKt.toMutableList((Collection) filterMultiSelectPanel.LJII);
        filterMultiSelectPanel.LJIIIIZZ = CollectionsKt___CollectionsKt.toMutableList((Collection) filterMultiSelectPanel.LJI);
        filterMultiSelectPanel.LJIIIZ = CollectionsKt___CollectionsKt.toMutableList((Collection) filterMultiSelectPanel.LJII);
        this.s.LJIIJ = true;
        FilterViewModel filterViewModel = this.b;
        if (filterViewModel != null) {
            filterViewModel.Zk1(false);
        }
        if (!zLIZIZ) {
            LJJIJIIJIL();
        }
        LJJJI();
    }

    @Override // X.C1187580gtt, X.AbstractViewOnClickListenerC1187620gtx
    public final void LJIJJLI(FilterViewModel viewModel, RenderItem renderItem) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(renderItem, "renderItem");
        super.LJIJJLI(viewModel, renderItem);
        this.c = true;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1187700gu5(FilterMultiSelectPanel panel, View root, LinearLayout linearLayout, SmartImageView smartImageView, SmartImageView smartImageView2, SmartImageView smartImageView3, TextView textView, FilterCornerBg filterCornerBg) {
        super(root, linearLayout, smartImageView, smartImageView2, smartImageView3, textView, filterCornerBg);
        Intrinsics.checkNotNullParameter(panel, "panel");
        Intrinsics.checkNotNullParameter(root, "root");
        this.s = panel;
        this.u = -1.0f;
    }
}
