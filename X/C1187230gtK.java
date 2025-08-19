package X;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.ImageView;
import android.widget.LinearLayout;
import bytekn.foundation.logger.Log;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.discover.model.commodity.select.BaseSelectItemView;
import com.ss.android.ugc.aweme.discover.model.commodity.select.BusinessItem;
import com.ss.android.ugc.aweme.discover.model.commodity.select.RenderItem;
import com.ss.android.ugc.aweme.discover.model.commodity.select.SelectItemStatus;
import com.ss.android.ugc.aweme.discover.model.commodity.select.SelectListStatus;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.search.components.filter.FilterViewModel;
import com.ss.android.ugc.aweme.search.components.filter.mob.BaseFilterMobEvent;
import com.ss.android.ugc.aweme.search.components.filter.mob.SearchFilterShowMobEvent;
import com.ss.android.ugc.aweme.search.components.filter.mob.TrendingWordsClickMobEvent;
import com.ss.android.ugc.aweme.search.components.filter.mob.TrendingWordsShowMobEvent;
import com.ss.android.ugc.aweme.search.filter.component.board.BaseBoardTextView;
import com.ss.android.ugc.aweme.search.model.SearchResultParam;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* renamed from: X.0gtK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1187230gtK extends AbstractC1186690gsS {
    public static final /* synthetic */ int n = 0;
    public final LinearLayout f;
    public final DmtTextView g;
    public final LinearLayout h;
    public final DmtTextView i;
    public final ImageView j;
    public final ViewGroup k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f3021m;

    @Override // com.ss.android.ugc.aweme.discover.model.commodity.select.BaseSelectItemView
    public final void LJII() {
        if (this.f3021m) {
            return;
        }
        LJJIZ();
        this.f3021m = true;
    }

    public final int LJJIJL() {
        RenderItem renderItemLIZ = LIZ();
        if (renderItemLIZ != null && renderItemLIZ.getFilterBoardNewStyle()) {
            return 12;
        }
        return 4;
    }

    public final int LJJIJLIJ() {
        RenderItem renderItemLIZ = LIZ();
        if (renderItemLIZ != null && renderItemLIZ.getFilterBoardNewStyle()) {
            return 7;
        }
        return 8;
    }

    public final void LJJIZ() {
        SearchResultParam searchResultParamI0;
        String strW0;
        InterfaceC1186810gse interfaceC1186810gse;
        InterfaceC1188230guw mob;
        InterfaceC1186810gse interfaceC1186810gse2;
        InterfaceC1188230guw mob2;
        RenderItem renderItemLIZ = LIZ();
        if (renderItemLIZ == null) {
            return;
        }
        FilterViewModel filterViewModel = this.b;
        String text = null;
        if (filterViewModel != null && (interfaceC1186810gse2 = filterViewModel.p) != null && (mob2 = interfaceC1186810gse2.getMob()) != null) {
            searchResultParamI0 = mob2.i0();
        } else {
            searchResultParamI0 = null;
        }
        BaseFilterMobEvent searchFilterShowMobEvent = new SearchFilterShowMobEvent();
        searchFilterShowMobEvent.LJJIIZ(LJJJIL().LJIIL);
        FilterViewModel filterViewModel2 = this.b;
        if (filterViewModel2 != null && (interfaceC1186810gse = filterViewModel2.p) != null && (mob = interfaceC1186810gse.getMob()) != null) {
            strW0 = mob.w0();
        } else {
            strW0 = null;
        }
        searchFilterShowMobEvent.LJJII(strW0);
        searchFilterShowMobEvent.LJJIIJZLJL(C1176270gbe.LJIIZILJ);
        searchFilterShowMobEvent.LJJIII(LJJJIL().LJIILJJIL);
        Context context = this.a.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        LJJIIZI(searchFilterShowMobEvent, searchResultParamI0, context);
        searchFilterShowMobEvent.LJIL(renderItemLIZ.getFilterLogParams());
        searchFilterShowMobEvent.LJIJJLI("filter_option_type", renderItemLIZ.getComponentType());
        Intrinsics.checkNotNull(searchFilterShowMobEvent, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.components.filter.mob.BaseFilterMobEvent");
        searchFilterShowMobEvent.LJJIFFI(renderItemLIZ.getFilterOptionRow());
        searchFilterShowMobEvent.LJJI(renderItemLIZ.getFilterOptionRank());
        searchFilterShowMobEvent.post();
        String groupId = renderItemLIZ.getGroupId();
        if (groupId != null && StringExtKt.isNotNullOrEmpty(groupId)) {
            TrendingWordsShowMobEvent trendingWordsShowMobEvent = new TrendingWordsShowMobEvent();
            trendingWordsShowMobEvent.LJJIIZ(LJJJIL().LJIIL);
            trendingWordsShowMobEvent.LJJIII(renderItemLIZ.getImprId());
            trendingWordsShowMobEvent.LJJIJL(renderItemLIZ.getQueryId());
            trendingWordsShowMobEvent.LJJJ("filter_search_words_panel");
            Context context2 = this.a.getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            LJJIIZI(trendingWordsShowMobEvent, searchResultParamI0, context2);
            trendingWordsShowMobEvent.LJJIJLIJ(LJJJIL().LJFF);
            trendingWordsShowMobEvent.LJJIJIIJI(LJJJIL().LJJLIIIJJI);
            trendingWordsShowMobEvent.LJJIJIL(renderItemLIZ.getGroupId());
            trendingWordsShowMobEvent.LJJIL(renderItemLIZ.getText());
            trendingWordsShowMobEvent.LJJIJ(renderItemLIZ.getFilterOptionRank());
            RenderItem parentRenderItem = renderItemLIZ.getParentRenderItem();
            if (parentRenderItem != null) {
                text = parentRenderItem.getText();
            }
            trendingWordsShowMobEvent.LJJIJIIJIL(text);
            trendingWordsShowMobEvent.post();
        }
    }

    @Override // X.AbstractC1186690gsS, X.AbstractViewOnClickListenerC1187620gtx, android.view.View.OnClickListener
    public final void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LJJIJIIJIL(this, view);
        } else {
            OperateMonitor.onClick(view, C1187230gtK.class.getName());
            LJJIJIIJIL(this, view);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1187230gtK(View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.root);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.f = (LinearLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.gki);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.g = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.gkf);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.h = (LinearLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.gkh);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.i = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.gkg);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        this.j = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.gkd);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, "findViewById(...)");
        this.k = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
    }

    public final void LJJJ(Integer num) {
        if (this.l) {
            this.i.setText(R.string.__res_0x7f1178b5);
            if (num != null) {
                try {
                    ImageView imageView = this.j;
                    Context context = imageView.getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    imageView.setImageDrawable(C1184560gp1.LIZJ(R.drawable.__res_0x7f0854f8, num.intValue(), context));
                    return;
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.fi.com3.boa.dro", "seexp2sta1v", "java/lang/Exception", ProfileManager.VERSION);
                    return;
                }
            }
            WeakReference<Context> weakReference = C879860YWv.LIZ;
            ImageView imageView2 = this.j;
            Intrinsics.checkNotNullParameter(imageView2, "imageView");
            imageView2.setImageResource(R.drawable.__res_0x7f0854f8);
            return;
        }
        this.i.setText(R.string.__res_0x7f1178b4);
        if (num != null) {
            try {
                ImageView imageView3 = this.j;
                Context context2 = imageView3.getContext();
                Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                imageView3.setImageDrawable(C1184560gp1.LIZJ(R.drawable.__res_0x7f0854f5, num.intValue(), context2));
                return;
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.sea.fi.com3.boa.dro", "seexp2sta1v", "java/lang/Exception", ProfileManager.VERSION);
                return;
            }
        }
        WeakReference<Context> weakReference2 = C879860YWv.LIZ;
        ImageView imageView4 = this.j;
        Intrinsics.checkNotNullParameter(imageView4, "imageView");
        imageView4.setImageResource(R.drawable.__res_0x7f0854f5);
    }

    @Override // com.ss.android.ugc.aweme.discover.model.commodity.select.BaseSelectItemView
    public final void LJIIJ(RenderItem renderItem) {
        Object next;
        SelectItemStatus selectItemStatus;
        Long minInterval;
        SelectListStatus selectListStatus;
        List<SelectItemStatus> subSelectItemList;
        Intrinsics.checkNotNullParameter(renderItem, "renderItem");
        super.LJIIJ(renderItem);
        Integer uiMode = renderItem.getUiMode();
        if (uiMode != null) {
            int iIntValue = uiMode.intValue();
            try {
                DmtTextView dmtTextView = this.g;
                Context context = dmtTextView.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                dmtTextView.setTextColor(C1184560gp1.LIZIZ(context, R.color.TextPrimary, iIntValue, false));
                DmtTextView dmtTextView2 = this.i;
                Context context2 = dmtTextView2.getContext();
                Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                dmtTextView2.setTextColor(C1184560gp1.LIZIZ(context2, R.color.TextSecondary, iIntValue, false));
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.fi.com3.boa.dro", "renuiv", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        this.g.setText(renderItem.getText());
        LJJJ(renderItem.getUiMode());
        List<RenderItem> childrenComponent = renderItem.getChildrenComponent();
        Long maxInterval = null;
        if (childrenComponent != null) {
            Iterator<T> it = childrenComponent.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (((RenderItem) next).getRenderView() instanceof C1187610gtw) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            RenderItem renderItem2 = (RenderItem) next;
            if (renderItem2 != null) {
                SelectItemStatus currentStatus = renderItem.getCurrentStatus();
                if ((currentStatus instanceof SelectListStatus) && (selectListStatus = (SelectListStatus) currentStatus) != null && (subSelectItemList = selectListStatus.getSubSelectItemList()) != null) {
                    selectItemStatus = subSelectItemList.get(0);
                } else {
                    selectItemStatus = null;
                }
                BusinessItem businessItem = renderItem2.getBusinessItem();
                if (businessItem != null) {
                    if (selectItemStatus != null) {
                        minInterval = selectItemStatus.getMinInterval();
                    } else {
                        minInterval = null;
                    }
                    businessItem.setMinInterval(minInterval);
                }
                BusinessItem businessItem2 = renderItem2.getBusinessItem();
                if (businessItem2 != null) {
                    if (selectItemStatus != null) {
                        maxInterval = selectItemStatus.getMaxInterval();
                    }
                    businessItem2.setMaxInterval(maxInterval);
                }
                BaseSelectItemView renderView = renderItem2.getRenderView();
                if (renderView != null) {
                    renderView.LJIIJ(renderItem2);
                }
            }
        }
    }

    public static void LJJIJIIJIL(C1187230gtK c1187230gtK, View view) {
        String simpleName;
        c1187230gtK.getClass();
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(c1187230gtK.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.fi.com3.boa.dro", "com_ss_android_ugc_aweme_search_filter_component_board_DropdownComponent_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @Override // X.AbstractViewOnClickListenerC1187620gtx
    public final void LJIJI(final FilterViewModel viewModel, final RenderItem renderItem) {
        boolean z;
        final int iIntValue;
        int size;
        int iIntValue2;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(renderItem, "renderItem");
        super.LJIJI(viewModel, renderItem);
        Integer uiMode = renderItem.getUiMode();
        if (uiMode != null) {
            int iIntValue3 = uiMode.intValue();
            DmtTextView dmtTextView = this.g;
            Context context = dmtTextView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            dmtTextView.setTextColor(C1184560gp1.LIZIZ(context, R.color.TextPrimary, iIntValue3, false));
            DmtTextView dmtTextView2 = this.i;
            Context context2 = dmtTextView2.getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            dmtTextView2.setTextColor(C1184560gp1.LIZIZ(context2, R.color.TextSecondary, iIntValue3, false));
        }
        ViewGroup.LayoutParams layoutParams = this.a.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        RenderItem renderItemLIZ = LIZ();
        if (renderItemLIZ != null && renderItemLIZ.getFilterBoardNewStyle()) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            marginLayoutParams.setMargins(0, 0, 0, 0);
        } else {
            marginLayoutParams.setMargins(0, 0, 0, DuxUnitExtensionKt.dp2px(8));
        }
        LinearLayout linearLayout = this.f;
        if (linearLayout != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(linearLayout, marginLayoutParams);
        }
        RenderItem renderItemLIZ2 = LIZ();
        if (renderItemLIZ2 != null && renderItemLIZ2.getFilterBoardNewStyle()) {
            DmtTextView dmtTextView3 = this.g;
            if (dmtTextView3 != null) {
                dmtTextView3.setPadding(0, DuxUnitExtensionKt.dp2px(10), 0, DuxUnitExtensionKt.dp2px(10));
            }
        } else {
            DmtTextView dmtTextView4 = this.g;
            if (dmtTextView4 != null) {
                dmtTextView4.setPadding(0, DuxUnitExtensionKt.dp2px(12), 0, DuxUnitExtensionKt.dp2px(12));
            }
        }
        this.h.setVisibility(8);
        Integer columnCount = renderItem.getColumnCount();
        if (columnCount != null) {
            iIntValue = columnCount.intValue();
        } else {
            iIntValue = 3;
        }
        List<RenderItem> childrenComponent = renderItem.getChildrenComponent();
        if (childrenComponent != null) {
            size = childrenComponent.size();
        } else {
            size = 0;
        }
        final Ref.IntRef intRef = new Ref.IntRef();
        Integer defaultShowCount = renderItem.getDefaultShowCount();
        if (defaultShowCount != null) {
            iIntValue2 = defaultShowCount.intValue();
        } else {
            iIntValue2 = size;
        }
        intRef.element = iIntValue2;
        if (iIntValue2 > size) {
            intRef.element = size;
        }
        if (size > intRef.element) {
            this.h.setVisibility(0);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.h, new View.OnClickListener() { // from class: X.0gsX
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ViewEventTracker.onViewClick(view);
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        LIZ(this, view);
                    } else {
                        OperateMonitor.onClick(view, ViewOnClickListenerC1186740gsX.class.getName());
                        LIZ(this, view);
                    }
                }

                public static void LIZ(ViewOnClickListenerC1186740gsX viewOnClickListenerC1186740gsX, View view) {
                    String componentType;
                    String groupId;
                    SearchResultParam searchResultParamI0;
                    String text;
                    InterfaceC1186810gse interfaceC1186810gse;
                    InterfaceC1188230guw mob;
                    Integer numValueOf;
                    InterfaceC1186800gsd interfaceC1186800gsd;
                    RenderItem renderItem2;
                    RenderItem.FilterLogParams filterLogParams;
                    String strLJI;
                    RenderItem parentRenderItem;
                    RenderItem renderItem3 = renderItem;
                    if (renderItem3 == null || (parentRenderItem = renderItem3.getParentRenderItem()) == null || (componentType = parentRenderItem.getComponentType()) == null) {
                        componentType = "";
                    }
                    String simpleName = null;
                    if (!this.l && componentType.equals("select_board")) {
                        try {
                            renderItem2 = renderItem;
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.fi.com3.boa.DropdownComponent$bind$2", "com_ss_android_ugc_aweme_search_filter_component_board_DropdownComponent$bind$2__onClick$___twin___", "java/lang/Exception", ProfileManager.VERSION);
                            Log log = Log.INSTANCE;
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("解析异常 ");
                            sb.append(e);
                            log.d("hcxhcxhcx", StringBuilderCache.release(sb));
                        }
                        if (renderItem2 != null && (filterLogParams = renderItem2.getFilterLogParams()) != null && (strLJI = filterLogParams.LJI()) != null) {
                            numValueOf = Integer.valueOf(Integer.parseInt(strLJI));
                        } else {
                            numValueOf = null;
                        }
                        FilterViewModel filterViewModel = viewModel;
                        if (filterViewModel != null && (interfaceC1186800gsd = filterViewModel.i) != null) {
                            interfaceC1186800gsd.LJ(numValueOf);
                        }
                    }
                    C1187230gtK c1187230gtK = this;
                    c1187230gtK.l = !c1187230gtK.l;
                    c1187230gtK.LJJJ(renderItem.getUiMode());
                    C1187230gtK c1187230gtK2 = this;
                    c1187230gtK2.LJJIJIL(intRef.element, iIntValue, c1187230gtK2.l);
                    RenderItem renderItem4 = renderItem;
                    if (renderItem4 != null && (groupId = renderItem4.getGroupId()) != null && StringExtKt.isNotNullOrEmpty(groupId)) {
                        FilterViewModel filterViewModel2 = viewModel;
                        if (filterViewModel2 != null && (interfaceC1186810gse = filterViewModel2.p) != null && (mob = interfaceC1186810gse.getMob()) != null) {
                            searchResultParamI0 = mob.i0();
                        } else {
                            searchResultParamI0 = null;
                        }
                        C1187230gtK c1187230gtK3 = this;
                        TrendingWordsClickMobEvent trendingWordsClickMobEvent = new TrendingWordsClickMobEvent();
                        trendingWordsClickMobEvent.LJJIIZ(this.LJJJIL().LJIIL);
                        trendingWordsClickMobEvent.LJJIII(renderItem.getImprId());
                        trendingWordsClickMobEvent.LJJIJL(renderItem.getQueryId());
                        trendingWordsClickMobEvent.LJJJ("filter_search_words_panel");
                        Context context3 = this.a.getContext();
                        Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
                        c1187230gtK3.LJJIIZI(trendingWordsClickMobEvent, searchResultParamI0, context3);
                        trendingWordsClickMobEvent.LJJIJLIJ(this.LJJJIL().LJFF);
                        trendingWordsClickMobEvent.LJJIJIIJI(this.LJJJIL().LJJLIIIJJI);
                        trendingWordsClickMobEvent.LJJIJIL(renderItem.getGroupId());
                        trendingWordsClickMobEvent.LJJIL(renderItem.getText());
                        trendingWordsClickMobEvent.LJJIJ(renderItem.getFilterOptionRank());
                        RenderItem parentRenderItem2 = renderItem.getParentRenderItem();
                        if (parentRenderItem2 != null) {
                            text = parentRenderItem2.getText();
                        } else {
                            text = null;
                        }
                        trendingWordsClickMobEvent.LJJIJIIJIL(text);
                        trendingWordsClickMobEvent.post();
                    }
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb2 = new StringBuilder();
                            sb2.append(System.currentTimeMillis());
                            sb2.append(",2,");
                            sb2.append(viewOnClickListenerC1186740gsX.toString());
                            sb2.append(',');
                            if (view != null) {
                                simpleName = view.getClass().getSimpleName();
                            }
                            sb2.append(simpleName);
                            sb2.append(',');
                            sb2.append(strLIZ);
                            C0XNL.LIZJ.LIZ(sb2.toString());
                        }
                    } catch (Exception e2) {
                        CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.sea.fi.com3.boa.DropdownComponent$bind$2", "com_ss_android_ugc_aweme_search_filter_component_board_DropdownComponent$bind$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
        }
        LJJIJIL(intRef.element, iIntValue, this.l);
    }

    /* JADX WARN: Removed duplicated region for block: B:49:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0102  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x010b  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x010f  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x019e  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x00ff A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJIJIL(int r16, int r17, boolean r18) {
        /*
            Method dump skipped, instructions count: 427
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1187230gtK.LJJIJIL(int, int, boolean):void");
    }

    public final void LJJIL(ViewGroup parent, List<AbstractViewOnClickListenerC1187620gtx> lineList, boolean z, int i) {
        int iDp2px;
        int iLJJIJL;
        ViewGroup viewGroup;
        int iDp2px2;
        int iDp2px3;
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(lineList, "lineList");
        if (lineList.size() <= 0) {
            return;
        }
        LinearLayout linearLayout = new LinearLayout(parent.getContext());
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(linearLayout, new LinearLayout.LayoutParams(-1, -2));
        linearLayout.setOrientation(0);
        linearLayout.setClipChildren(false);
        linearLayout.setClipToPadding(false);
        int i2 = 0;
        for (AbstractViewOnClickListenerC1187620gtx abstractViewOnClickListenerC1187620gtx : lineList) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            AbstractViewOnClickListenerC1187620gtx abstractViewOnClickListenerC1187620gtx2 = abstractViewOnClickListenerC1187620gtx;
            View view = abstractViewOnClickListenerC1187620gtx2.a;
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            if (view instanceof BaseBoardTextView) {
                if (i2 == i - 1) {
                    iDp2px2 = 0;
                } else {
                    iDp2px2 = DuxUnitExtensionKt.dp2px(LJJIJLIJ());
                }
                if (z) {
                    iDp2px3 = DuxUnitExtensionKt.dp2px(LJJIJL());
                } else {
                    iDp2px3 = DuxUnitExtensionKt.dp2px(8);
                }
                marginLayoutParams.setMargins(0, 0, iDp2px2, iDp2px3);
            } else if (abstractViewOnClickListenerC1187620gtx2 instanceof C1187590gtu) {
                if (z) {
                    iLJJIJL = LJJIJL();
                } else {
                    iLJJIJL = 12;
                }
                marginLayoutParams.setMargins(0, 0, 0, DuxUnitExtensionKt.dp2px(iLJJIJL));
            } else if (abstractViewOnClickListenerC1187620gtx2 instanceof C1187610gtw) {
                if (z) {
                    iDp2px = DuxUnitExtensionKt.dp2px(LJJIJL());
                } else {
                    iDp2px = DuxUnitExtensionKt.dp2px(8);
                }
                marginLayoutParams.setMargins(0, 0, 0, iDp2px);
            }
            Intrinsics.checkNotNull(view, "null cannot be cast to non-null type android.widget.LinearLayout");
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, marginLayoutParams);
            ViewParent parent2 = view.getParent();
            if ((parent2 instanceof ViewGroup) && (viewGroup = (ViewGroup) parent2) != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, view);
            }
            linearLayout.addView(view);
            i2 = i3;
        }
        parent.addView(linearLayout);
        ((ArrayList) lineList).clear();
    }
}
