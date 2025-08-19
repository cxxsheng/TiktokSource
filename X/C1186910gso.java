package X;

import android.app.Activity;
import android.content.Context;
import android.graphics.Typeface;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.ug.UGFileUtilsKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.discover.commodity.holder.selects.filters.items.FilterCornerBg;
import com.ss.android.ugc.aweme.discover.model.commodity.select.BusinessItem;
import com.ss.android.ugc.aweme.discover.model.commodity.select.FilterBarConfig;
import com.ss.android.ugc.aweme.discover.model.commodity.select.IconStruct;
import com.ss.android.ugc.aweme.discover.model.commodity.select.RenderItem;
import com.ss.android.ugc.aweme.discover.model.commodity.select.SelectItemStatus;
import com.ss.android.ugc.aweme.discover.model.commodity.select.SelectStatusHelper;
import com.ss.android.ugc.aweme.discover.model.commodity.select.StyleItem;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.poi.event.CityFilterBoardCloseEvent;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.search.abtest.settings.SearchFilterExtraSearchFixedSettings;
import com.ss.android.ugc.aweme.search.api.business.ISearchBusinessService;
import com.ss.android.ugc.aweme.search.components.absettings.SearchFilterCostOptExperiment;
import com.ss.android.ugc.aweme.search.components.filter.FilterViewModel;
import com.ss.android.ugc.aweme.search.filter.component.BaseFilterSubBoardView;
import com.ss.android.ugc.aweme.search.filter.component.PoiFilterBoardView;
import com.ss.android.ugc.aweme.search.filter.component.board.BaseBoardTextView;
import com.ss.android.ugc.aweme.search.filter.component.board.CommonSingleLineTextComponent;
import com.ss.android.ugc.aweme.search.filter.component.panel.FilterMultiSelectPanel;
import com.ss.android.ugc.aweme.search.mob.CitySelectPanelShowMobEvent;
import com.ss.android.ugc.aweme.search.mob.ClickSearchFilterMobEvent;
import com.ss.android.ugc.aweme.search.mob.ShowFilterOptionMobEvent;
import com.ss.android.ugc.aweme.search.model.SearchEnterParam;
import com.ss.android.ugc.aweme.search.model.SearchResultParam;
import com.ss.android.ugc.aweme.ui.UIExtKt;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import org.greenrobot.eventbus.Subscribe;

/* renamed from: X.0gso, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1186910gso {
    public static final Map<String, InterfaceC1187200gtH> LIZ = MapsKt__MapsKt.mapOf(new Pair("c_dropdown_with_multiple_column", new InterfaceC1187200gtH() { // from class: X.0gsm
        @Override // X.InterfaceC1187200gtH
        public final AbstractViewOnClickListenerC1187620gtx LIZ(ViewGroup parent) throws Throwable {
            Intrinsics.checkNotNullParameter(parent, "parent");
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d2fe1, parent, false);
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.in1);
            TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.in2);
            SmartImageView smartImageView = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.in0);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.inw).setVisibility(8);
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            return new BaseFilterSubBoardView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, smartImageView, textView) { // from class: X.0gsl
                public static final /* synthetic */ int u = 0;

                /* renamed from: t, reason: collision with root package name */
                public final Lazy f3018t;

                public final FilterMultiSelectPanel LJJJJLL() {
                    return (FilterMultiSelectPanel) this.f3018t.getValue();
                }

                @Override // com.ss.android.ugc.aweme.search.filter.component.BaseFilterSubBoardView, X.AbstractViewOnClickListenerC1187620gtx, com.ss.android.ugc.aweme.discover.model.commodity.select.BaseSelectItemView
                public final void onPutCachedPool() {
                    super.onPutCachedPool();
                    if (this.b == null) {
                        return;
                    }
                    LJJJJLL().LIZ();
                }

                @Override // com.ss.android.ugc.aweme.search.filter.component.BaseFilterSubBoardView
                public final View LJJJ() {
                    RenderItem renderItemLIZ = LIZ();
                    if (renderItemLIZ != null) {
                        FilterMultiSelectPanel filterMultiSelectPanelLJJJJLL = LJJJJLL();
                        List<Float> list = FilterMultiSelectPanel.LJIIZILJ;
                        filterMultiSelectPanelLJJJJLL.LJIIIIZZ(0, renderItemLIZ);
                    }
                    return LJJJJLL().LIZJ;
                }

                @Override // com.ss.android.ugc.aweme.search.filter.component.BaseFilterSubBoardView
                public final void LJJJJI() {
                    InterfaceC1188230guw mob;
                    String type;
                    String searchType;
                    String strW0;
                    String strW02;
                    SearchResultParam searchResultParamI0;
                    InterfaceC1186810gse interfaceC1186810gse;
                    InterfaceC1188230guw mob2;
                    List<RenderItem> childrenComponent;
                    RenderItem renderItem;
                    BusinessItem businessItem;
                    InterfaceC1186810gse interfaceC1186810gse2;
                    LJJJJLL().LJII();
                    RenderItem renderItemLIZ = LIZ();
                    if (renderItemLIZ != null) {
                        LJIIJ(renderItemLIZ);
                    }
                    FilterViewModel filterViewModel = this.b;
                    String keyword = null;
                    if (filterViewModel != null && (interfaceC1186810gse2 = filterViewModel.p) != null) {
                        mob = interfaceC1186810gse2.getMob();
                    } else {
                        mob = null;
                    }
                    ClickSearchFilterMobEvent clickSearchFilterMobEvent = new ClickSearchFilterMobEvent();
                    RenderItem renderItemLIZ2 = LIZ();
                    if (renderItemLIZ2 != null && (childrenComponent = renderItemLIZ2.getChildrenComponent()) != null && (renderItem = (RenderItem) CollectionsKt___CollectionsKt.getOrNull(childrenComponent, 0)) != null && (businessItem = renderItem.getBusinessItem()) != null) {
                        type = businessItem.getType();
                    } else {
                        type = null;
                    }
                    clickSearchFilterMobEvent.LJJI("filter_type", type);
                    clickSearchFilterMobEvent.LJJI("button_type", "close_filter");
                    FilterViewModel filterViewModel2 = this.b;
                    if (filterViewModel2 != null && (interfaceC1186810gse = filterViewModel2.p) != null && (mob2 = interfaceC1186810gse.getMob()) != null) {
                        searchType = mob2.getSearchType();
                    } else {
                        searchType = null;
                    }
                    clickSearchFilterMobEvent.LJLIIIL(searchType);
                    if (mob != null) {
                        strW0 = mob.w0();
                    } else {
                        strW0 = null;
                    }
                    clickSearchFilterMobEvent.LJJLL(strW0);
                    clickSearchFilterMobEvent.LJJI("is_hidden", ProfileManager.VERSION);
                    C882420Ycn c882420Ycn = C1972707hK.LIZ;
                    if (mob != null) {
                        strW02 = mob.w0();
                    } else {
                        strW02 = null;
                    }
                    clickSearchFilterMobEvent.LJJLIIIJL(c882420Ycn.LJFF(strW02));
                    if (mob != null && (searchResultParamI0 = mob.i0()) != null) {
                        keyword = searchResultParamI0.getKeyword();
                    }
                    clickSearchFilterMobEvent.LJJZ(keyword);
                    clickSearchFilterMobEvent.post();
                }

                @Override // com.ss.android.ugc.aweme.search.filter.component.BaseFilterSubBoardView
                public final void LJJJJIZL() {
                    InterfaceC1188230guw mob;
                    String type;
                    String searchType;
                    String strW0;
                    String strW02;
                    SearchResultParam searchResultParamI0;
                    InterfaceC1186810gse interfaceC1186810gse;
                    InterfaceC1188230guw mob2;
                    List<RenderItem> childrenComponent;
                    RenderItem renderItem;
                    BusinessItem businessItem;
                    InterfaceC1186810gse interfaceC1186810gse2;
                    FilterViewModel filterViewModel = this.b;
                    String keyword = null;
                    if (filterViewModel != null && (interfaceC1186810gse2 = filterViewModel.p) != null) {
                        mob = interfaceC1186810gse2.getMob();
                    } else {
                        mob = null;
                    }
                    ClickSearchFilterMobEvent clickSearchFilterMobEvent = new ClickSearchFilterMobEvent();
                    RenderItem renderItemLIZ = LIZ();
                    if (renderItemLIZ != null && (childrenComponent = renderItemLIZ.getChildrenComponent()) != null && (renderItem = (RenderItem) CollectionsKt___CollectionsKt.getOrNull(childrenComponent, 0)) != null && (businessItem = renderItem.getBusinessItem()) != null) {
                        type = businessItem.getType();
                    } else {
                        type = null;
                    }
                    clickSearchFilterMobEvent.LJJI("filter_type", type);
                    clickSearchFilterMobEvent.LJJI("button_type", "open_filter");
                    FilterViewModel filterViewModel2 = this.b;
                    if (filterViewModel2 != null && (interfaceC1186810gse = filterViewModel2.p) != null && (mob2 = interfaceC1186810gse.getMob()) != null) {
                        searchType = mob2.getSearchType();
                    } else {
                        searchType = null;
                    }
                    clickSearchFilterMobEvent.LJLIIIL(searchType);
                    if (mob != null) {
                        strW0 = mob.w0();
                    } else {
                        strW0 = null;
                    }
                    clickSearchFilterMobEvent.LJJLL(strW0);
                    clickSearchFilterMobEvent.LJJI("is_hidden", ProfileManager.VERSION);
                    C882420Ycn c882420Ycn = C1972707hK.LIZ;
                    if (mob != null) {
                        strW02 = mob.w0();
                    } else {
                        strW02 = null;
                    }
                    clickSearchFilterMobEvent.LJJLIIIJL(c882420Ycn.LJFF(strW02));
                    if (mob != null && (searchResultParamI0 = mob.i0()) != null) {
                        keyword = searchResultParamI0.getKeyword();
                    }
                    clickSearchFilterMobEvent.LJJZ(keyword);
                    clickSearchFilterMobEvent.post();
                }

                @Override // com.ss.android.ugc.aweme.search.filter.component.BaseFilterSubBoardView, X.C1187580gtt, X.AbstractC1186690gsS, X.AbstractViewOnClickListenerC1187620gtx, android.view.View.OnClickListener
                public final void onClick(View view) {
                    ViewEventTracker.onViewClick(view);
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        LJJJJLI(this, view);
                    } else {
                        OperateMonitor.onClick(view, C1186880gsl.class.getName());
                        LJJJJLI(this, view);
                    }
                }

                public final RenderItem LJJJJZ(List<RenderItem> list) {
                    if (list != null) {
                        for (RenderItem renderItem : list) {
                            if (renderItem.getText() != null && renderItem.getCurrentStatus() != null) {
                                RenderItem renderItemLJJJJZ = LJJJJZ(renderItem.getChildrenComponent());
                                if (renderItemLJJJJZ != null) {
                                    return renderItemLJJJJZ;
                                }
                                return renderItem;
                            }
                        }
                        return null;
                    }
                    return null;
                }

                @Override // X.C1187580gtt, com.ss.android.ugc.aweme.discover.model.commodity.select.BaseSelectItemView
                public final void LJIIJ(RenderItem renderItem) {
                    boolean z;
                    String text;
                    RenderItem renderItem2;
                    String text2;
                    RenderItem renderItem3;
                    String text3;
                    TextView textView2;
                    IconStruct defaultHeadIcon;
                    String defaultTextColor;
                    Intrinsics.checkNotNullParameter(renderItem, "renderItem");
                    Boolean boolIsDefaultSelect = Boolean.FALSE;
                    RenderItem renderItemLJJJJZ = LJJJJZ(renderItem.getChildrenComponent());
                    IconStruct defaultTailIcon = null;
                    if (renderItemLJJJJZ != null && renderItemLJJJJZ.getText() != null && renderItemLJJJJZ.getCurrentStatus() != null) {
                        text = renderItemLJJJJZ.getText();
                        boolIsDefaultSelect = renderItemLJJJJZ.isDefaultSelect();
                        z = true;
                    } else {
                        z = false;
                        text = null;
                    }
                    LJIILIIL(z);
                    super.LJIIJ(renderItem);
                    if (z) {
                        TextView textView3 = this.k;
                        if (textView3 != null) {
                            LJJIII(textView3, text);
                        }
                    } else {
                        TextView textView4 = this.k;
                        if (textView4 != null) {
                            List<RenderItem> childrenComponent = renderItem.getChildrenComponent();
                            if (childrenComponent != null && (renderItem3 = (RenderItem) CollectionsKt___CollectionsKt.firstOrNull((List) childrenComponent)) != null) {
                                text2 = renderItem3.getText();
                            } else {
                                text2 = null;
                            }
                            LJJIII(textView4, text2);
                        }
                        List<RenderItem> childrenComponent2 = renderItem.getChildrenComponent();
                        if (childrenComponent2 != null && (renderItem2 = (RenderItem) CollectionsKt___CollectionsKt.firstOrNull((List) childrenComponent2)) != null) {
                            boolIsDefaultSelect = renderItem2.isDefaultSelect();
                        } else {
                            boolIsDefaultSelect = null;
                        }
                    }
                    FilterMultiSelectPanel filterMultiSelectPanelLJJJJLL = LJJJJLL();
                    List<Float> list = FilterMultiSelectPanel.LJIIZILJ;
                    filterMultiSelectPanelLJJJJLL.LJIIIIZZ(0, renderItem);
                    LJJJJLL().LJIILLIIL = renderItem.getPanelItemWidthStrategy();
                    LJJJJJ(renderItem);
                    if (!this.s) {
                        Boolean bool = Boolean.TRUE;
                        if (Intrinsics.areEqual(boolIsDefaultSelect, bool) && !Intrinsics.areEqual(renderItem.getShouldShowAsManualSelectWhenDefaultSelect(), bool) && LIZIZ()) {
                            TextView textView5 = this.k;
                            if (textView5 != null) {
                                StyleItem styleItem = renderItem.getStyleItem();
                                if (styleItem != null) {
                                    defaultTextColor = styleItem.getDefaultTextColor();
                                } else {
                                    defaultTextColor = null;
                                }
                                AbstractViewOnClickListenerC1187620gtx.LJJIIJ(this, textView5, defaultTextColor);
                            }
                            SmartImageView smartImageView2 = this.h;
                            if (smartImageView2 != null) {
                                StyleItem styleItem2 = renderItem.getStyleItem();
                                if (styleItem2 != null) {
                                    defaultHeadIcon = styleItem2.getDefaultHeadIcon();
                                } else {
                                    defaultHeadIcon = null;
                                }
                                LJJI(smartImageView2, defaultHeadIcon);
                            }
                            SmartImageView smartImageView3 = this.i;
                            if (smartImageView3 != null) {
                                StyleItem styleItem3 = renderItem.getStyleItem();
                                if (styleItem3 != null) {
                                    defaultTailIcon = styleItem3.getDefaultTailIcon();
                                }
                                LJJI(smartImageView3, defaultTailIcon);
                            }
                            TextView textView6 = this.k;
                            if (textView6 != null) {
                                textView6.setTypeface(Typeface.DEFAULT);
                            }
                            if (Intrinsics.areEqual(renderItem.getUseTextWhenDefaultSelect(), bool) && (text3 = renderItem.getText()) != null && text3.length() != 0 && (textView2 = this.k) != null) {
                                LJJIII(textView2, renderItem.getText());
                            }
                        }
                    }
                    Float width = renderItem.getWidth();
                    if (width != null) {
                        float fFloatValue = width.floatValue();
                        TextView textView7 = this.k;
                        if (textView7 != null) {
                            textView7.setMaxWidth(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, fFloatValue, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                        }
                    }
                }

                public static void LJJJJLI(C1186880gsl c1186880gsl, View view) {
                    String simpleName;
                    InterfaceC1186810gse interfaceC1186810gse;
                    FilterViewModel filterViewModel = c1186880gsl.b;
                    if (filterViewModel == null || (interfaceC1186810gse = filterViewModel.p) == null || !interfaceC1186810gse.onRefreshLoading()) {
                        super.onClick(view);
                    }
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb = new StringBuilder();
                            sb.append(System.currentTimeMillis());
                            sb.append(",2,");
                            sb.append(c1186880gsl.toString());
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
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.fi.com3.FilterMultiSelectView", "com_ss_android_ugc_aweme_search_filter_component_FilterMultiSelectView_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, null, smartImageView, null, textView, 64);
                    Intrinsics.checkNotNullParameter(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "root");
                    this.f3018t = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 891));
                }
            };
        }
    }), new Pair("c_vertical_line", new InterfaceC1187200gtH() { // from class: X.0gss
        @Override // X.InterfaceC1187200gtH
        public final AbstractViewOnClickListenerC1187620gtx LIZ(ViewGroup parent) {
            Intrinsics.checkNotNullParameter(parent, "parent");
            return C05NH.LIZ(parent);
        }
    }), new Pair("c_default", new InterfaceC1187200gtH() { // from class: X.0gsp
        @Override // X.InterfaceC1187200gtH
        public final AbstractViewOnClickListenerC1187620gtx LIZ(ViewGroup parent) throws Throwable {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
            Intrinsics.checkNotNullParameter(parent, "parent");
            if (C877120YMh.LIZ) {
                ISearchBusinessService.LIZ.getClass();
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = C877210YMq.LIZ().LJJJJJ(R.layout.__res_0x7f0d2fe1, parent);
            } else {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d2fe1, parent, false);
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.in1);
            LinearLayout linearLayout = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.inx);
            SmartImageView smartImageView = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.iny);
            TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.in2);
            SmartImageView smartImageView2 = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.in0);
            FilterCornerBg filterCornerBg = (FilterCornerBg) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.inw);
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            return new ViewOnLayoutChangeListenerC1187110gt8(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, linearLayout, smartImageView, smartImageView2, textView, filterCornerBg);
        }
    }), new Pair("c_dropdown_text_default", new InterfaceC1187200gtH() { // from class: X.0gsu
        @Override // X.InterfaceC1187200gtH
        public final AbstractViewOnClickListenerC1187620gtx LIZ(ViewGroup parent) {
            Intrinsics.checkNotNullParameter(parent, "parent");
            return C1186990gsw.LIZ(parent);
        }
    }), new Pair("c_address_edit_board", new InterfaceC1187200gtH() { // from class: X.0gsA
        @Override // X.InterfaceC1187200gtH
        public final AbstractViewOnClickListenerC1187620gtx LIZ(ViewGroup parent) {
            Intrinsics.checkNotNullParameter(parent, "parent");
            return C1186520gsB.LIZ(parent);
        }
    }), new Pair("c_calendar_select_board", new InterfaceC1187200gtH() { // from class: X.0gsC
        @Override // X.InterfaceC1187200gtH
        public final AbstractViewOnClickListenerC1187620gtx LIZ(ViewGroup parent) throws Throwable {
            Intrinsics.checkNotNullParameter(parent, "parent");
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d2fdc, parent, false);
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.in1);
            LinearLayout linearLayout = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.djs);
            SmartImageView smartImageView = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.djr);
            TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.inu);
            LinearLayout linearLayout2 = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.fgm);
            TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.iru);
            TextView textView3 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.irk);
            TextView textView4 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.xka);
            TextView textView5 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.xj5);
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            return new C1186840gsh(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, linearLayout, textView, smartImageView, linearLayout2, textView2, textView3, textView4, textView5);
        }
    }), new Pair("c_city_select_board", new InterfaceC1187200gtH() { // from class: X.0gsq
        @Override // X.InterfaceC1187200gtH
        public final AbstractViewOnClickListenerC1187620gtx LIZ(ViewGroup parent) throws Throwable {
            Intrinsics.checkNotNullParameter(parent, "parent");
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d2fe1, parent, false);
            final View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.in1);
            final LinearLayout linearLayout = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.inx);
            final SmartImageView smartImageView = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.iny);
            final TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.in2);
            final SmartImageView smartImageView2 = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.in0);
            final FilterCornerBg filterCornerBg = (FilterCornerBg) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.inw);
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            return new C1187580gtt(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, linearLayout, smartImageView, smartImageView2, textView, filterCornerBg) { // from class: X.0gu2
                public static final /* synthetic */ int v = 0;
                public boolean s;

                /* renamed from: t, reason: collision with root package name */
                public String f3025t;
                public boolean u;

                @Override // X.AbstractViewOnClickListenerC1187620gtx, com.ss.android.ugc.aweme.discover.model.commodity.select.BaseSelectItemView
                public final void onPutCachedPool() {
                    super.onPutCachedPool();
                    this.s = true;
                    this.f3025t = "输入城市名搜索";
                    this.u = true;
                }

                @Override // X.C1187580gtt, X.AbstractC1186690gsS, X.AbstractViewOnClickListenerC1187620gtx, android.view.View.OnClickListener
                public final void onClick(View view) {
                    ViewEventTracker.onViewClick(view);
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        LJJJ(this, view);
                    } else {
                        OperateMonitor.onClick(view, C1187670gu2.class.getName());
                        LJJJ(this, view);
                    }
                }

                @Override // X.C1187580gtt, com.ss.android.ugc.aweme.discover.model.commodity.select.BaseSelectItemView
                public final void LJIIJ(RenderItem renderItem) {
                    C1187840guJ c1187840guJ;
                    String str;
                    IconStruct selectedHeadIcon;
                    String selectedTextColor;
                    String str2;
                    C1187840guJ c1187840guJ2;
                    Intrinsics.checkNotNullParameter(renderItem, "renderItem");
                    super.LJIIJ(renderItem);
                    FilterViewModel filterViewModel = this.b;
                    IconStruct selectedTailIcon = null;
                    if (filterViewModel != null && (c1187840guJ = filterViewModel.v) != null && (str = c1187840guJ.LIZIZ) != null && str.length() != 0) {
                        TextView textView2 = this.k;
                        if (textView2 != null) {
                            FilterViewModel filterViewModel2 = this.b;
                            if (filterViewModel2 != null && (c1187840guJ2 = filterViewModel2.v) != null) {
                                str2 = c1187840guJ2.LIZIZ;
                            } else {
                                str2 = null;
                            }
                            LJJIII(textView2, str2);
                        }
                        TextView textView3 = this.k;
                        if (textView3 != null) {
                            StyleItem styleItem = renderItem.getStyleItem();
                            if (styleItem != null) {
                                selectedTextColor = styleItem.getSelectedTextColor();
                            } else {
                                selectedTextColor = null;
                            }
                            AbstractViewOnClickListenerC1187620gtx.LJJIIJ(this, textView3, selectedTextColor);
                        }
                        SmartImageView smartImageView3 = this.h;
                        if (smartImageView3 != null) {
                            StyleItem styleItem2 = renderItem.getStyleItem();
                            if (styleItem2 == null || (selectedHeadIcon = styleItem2.getSelectedTextIcon()) == null) {
                                StyleItem styleItem3 = renderItem.getStyleItem();
                                if (styleItem3 != null) {
                                    selectedHeadIcon = styleItem3.getSelectedHeadIcon();
                                } else {
                                    selectedHeadIcon = null;
                                }
                            }
                            LJJI(smartImageView3, selectedHeadIcon);
                        }
                        SmartImageView smartImageView4 = this.i;
                        if (smartImageView4 != null) {
                            StyleItem styleItem4 = renderItem.getStyleItem();
                            if (styleItem4 != null) {
                                selectedTailIcon = styleItem4.getSelectedTailIcon();
                            }
                            LJJI(smartImageView4, selectedTailIcon);
                        }
                    }
                }

                @Subscribe
                public final void onCityFilterBoardClosed(CityFilterBoardCloseEvent event) {
                    InterfaceC1188230guw mob;
                    String type;
                    String searchType;
                    String strW0;
                    String strW02;
                    SearchResultParam searchResultParamI0;
                    InterfaceC1186810gse interfaceC1186810gse;
                    InterfaceC1188230guw mob2;
                    BusinessItem businessItem;
                    InterfaceC1186810gse interfaceC1186810gse2;
                    int iHashCode;
                    Intrinsics.checkNotNullParameter(event, "event");
                    if (SearchFilterExtraSearchFixedSettings.INSTANCE.getEnable()) {
                        int iLIZJ = C0YR2.LIZJ();
                        Activity activityLIZ = C822230W7e.LIZ(this.a);
                        if (activityLIZ != null) {
                            iHashCode = activityLIZ.hashCode();
                        } else {
                            iHashCode = 0;
                        }
                        if (iLIZJ != iHashCode) {
                            return;
                        }
                    }
                    if (event.getBusinessType() != 100) {
                        return;
                    }
                    FilterViewModel filterViewModel = this.b;
                    String keyword = null;
                    if (filterViewModel != null && (interfaceC1186810gse2 = filterViewModel.p) != null) {
                        mob = interfaceC1186810gse2.getMob();
                    } else {
                        mob = null;
                    }
                    ClickSearchFilterMobEvent clickSearchFilterMobEvent = new ClickSearchFilterMobEvent();
                    RenderItem renderItemLIZ = LIZ();
                    if (renderItemLIZ != null && (businessItem = renderItemLIZ.getBusinessItem()) != null) {
                        type = businessItem.getType();
                    } else {
                        type = null;
                    }
                    clickSearchFilterMobEvent.LJJI("filter_type", type);
                    clickSearchFilterMobEvent.LJJI("button_type", "close_filter");
                    FilterViewModel filterViewModel2 = this.b;
                    if (filterViewModel2 != null && (interfaceC1186810gse = filterViewModel2.p) != null && (mob2 = interfaceC1186810gse.getMob()) != null) {
                        searchType = mob2.getSearchType();
                    } else {
                        searchType = null;
                    }
                    clickSearchFilterMobEvent.LJLIIIL(searchType);
                    if (mob != null) {
                        strW0 = mob.w0();
                    } else {
                        strW0 = null;
                    }
                    clickSearchFilterMobEvent.LJJLL(strW0);
                    C882420Ycn c882420Ycn = C1972707hK.LIZ;
                    if (mob != null) {
                        strW02 = mob.w0();
                    } else {
                        strW02 = null;
                    }
                    clickSearchFilterMobEvent.LJJLIIIJL(c882420Ycn.LJFF(strW02));
                    if (mob != null && (searchResultParamI0 = mob.i0()) != null) {
                        keyword = searchResultParamI0.getKeyword();
                    }
                    clickSearchFilterMobEvent.LJJZ(keyword);
                    clickSearchFilterMobEvent.LJJI("is_hidden", ProfileManager.VERSION);
                    clickSearchFilterMobEvent.post();
                }

                /* JADX WARN: Removed duplicated region for block: B:165:0x0250  */
                /* JADX WARN: Removed duplicated region for block: B:46:0x00d1  */
                /* JADX WARN: Removed duplicated region for block: B:56:0x00eb  */
                @org.greenrobot.eventbus.Subscribe
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void onCityChanged(com.ss.android.ugc.aweme.poi.event.BusinessChangeCityEvent r15) throws org.json.JSONException {
                    /*
                        Method dump skipped, instructions count: 648
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C1187670gu2.onCityChanged(com.ss.android.ugc.aweme.poi.event.BusinessChangeCityEvent):void");
                }

                @Override // X.C1187580gtt, X.AbstractViewOnClickListenerC1187620gtx
                public final void LJIJJLI(FilterViewModel viewModel, RenderItem renderItem) {
                    String statusPath;
                    Intrinsics.checkNotNullParameter(viewModel, "viewModel");
                    Intrinsics.checkNotNullParameter(renderItem, "renderItem");
                    super.LJIJJLI(viewModel, renderItem);
                    if (viewModel.v.LJFF != null) {
                        SelectStatusHelper selectStatusHelper = viewModel.l;
                        RenderItem renderItemLIZ = LIZ();
                        String rawData = null;
                        if (renderItemLIZ != null) {
                            statusPath = renderItemLIZ.getStatusPath();
                        } else {
                            statusPath = null;
                        }
                        SelectItemStatus selectItemStatusLJIIIIZZ = selectStatusHelper.LJIIIIZZ(statusPath);
                        if (selectItemStatusLJIIIIZZ == null) {
                            SelectStatusHelper selectStatusHelper2 = viewModel.l;
                            RenderItem renderItemLIZ2 = LIZ();
                            if (renderItemLIZ2 != null) {
                                rawData = renderItemLIZ2.getStatusPath();
                            }
                            selectStatusHelper2.LJIL(rawData, viewModel.v.LJFF, false);
                            return;
                        }
                        SelectItemStatus selectItemStatus = viewModel.v.LJFF;
                        if (selectItemStatus != null) {
                            rawData = selectItemStatus.getRawData();
                        }
                        selectItemStatusLJIIIIZZ.setRawData(rawData);
                    }
                }

                public static void LJJJ(C1187670gu2 c1187670gu2, View view) {
                    SearchEnterParam searchEnterParam;
                    InterfaceC1188230guw mob;
                    String type;
                    String searchType;
                    String strW0;
                    String strW02;
                    String keyword;
                    SearchResultParam searchResultParamI0;
                    InterfaceC1186810gse interfaceC1186810gse;
                    InterfaceC1188230guw mob2;
                    BusinessItem businessItem;
                    InterfaceC1186810gse interfaceC1186810gse2;
                    InterfaceC1186810gse interfaceC1186810gse3;
                    InterfaceC1188230guw mob3;
                    SearchResultParam searchResultParamI02;
                    c1187670gu2.getClass();
                    SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(UGFileUtilsKt.getContext(), "aweme://nearby/select/nearby");
                    smartRouteBuildRoute.withParam("custom_style", true);
                    smartRouteBuildRoute.withParam("hide_history", c1187670gu2.s);
                    smartRouteBuildRoute.withParam("hide_hot_city", false);
                    smartRouteBuildRoute.withParam("custom_hint", c1187670gu2.f3025t);
                    smartRouteBuildRoute.withParam("only_show_l2", c1187670gu2.u);
                    smartRouteBuildRoute.withParam("business_type", 100);
                    FilterViewModel filterViewModel = c1187670gu2.b;
                    String simpleName = null;
                    if (filterViewModel != null && (interfaceC1186810gse3 = filterViewModel.p) != null && (mob3 = interfaceC1186810gse3.getMob()) != null && (searchResultParamI02 = mob3.i0()) != null) {
                        searchEnterParam = searchResultParamI02.getSearchEnterParam();
                    } else {
                        searchEnterParam = null;
                    }
                    if (C1187770guC.LIZJ(searchEnterParam)) {
                        smartRouteBuildRoute.withParam("channel_type", 1);
                    }
                    smartRouteBuildRoute.open();
                    FilterViewModel filterViewModel2 = c1187670gu2.b;
                    if (filterViewModel2 != null && (interfaceC1186810gse2 = filterViewModel2.p) != null) {
                        mob = interfaceC1186810gse2.getMob();
                    } else {
                        mob = null;
                    }
                    ClickSearchFilterMobEvent clickSearchFilterMobEvent = new ClickSearchFilterMobEvent();
                    RenderItem renderItemLIZ = c1187670gu2.LIZ();
                    if (renderItemLIZ != null && (businessItem = renderItemLIZ.getBusinessItem()) != null) {
                        type = businessItem.getType();
                    } else {
                        type = null;
                    }
                    clickSearchFilterMobEvent.LJJI("filter_type", type);
                    clickSearchFilterMobEvent.LJJI("button_type", "open_filter");
                    FilterViewModel filterViewModel3 = c1187670gu2.b;
                    if (filterViewModel3 != null && (interfaceC1186810gse = filterViewModel3.p) != null && (mob2 = interfaceC1186810gse.getMob()) != null) {
                        searchType = mob2.getSearchType();
                    } else {
                        searchType = null;
                    }
                    clickSearchFilterMobEvent.LJLIIIL(searchType);
                    if (mob != null) {
                        strW0 = mob.w0();
                    } else {
                        strW0 = null;
                    }
                    clickSearchFilterMobEvent.LJJLL(strW0);
                    C882420Ycn c882420Ycn = C1972707hK.LIZ;
                    if (mob != null) {
                        strW02 = mob.w0();
                    } else {
                        strW02 = null;
                    }
                    clickSearchFilterMobEvent.LJJLIIIJL(c882420Ycn.LJFF(strW02));
                    if (mob != null && (searchResultParamI0 = mob.i0()) != null) {
                        keyword = searchResultParamI0.getKeyword();
                    } else {
                        keyword = null;
                    }
                    clickSearchFilterMobEvent.LJJZ(keyword);
                    clickSearchFilterMobEvent.LJJI("is_hidden", ProfileManager.VERSION);
                    clickSearchFilterMobEvent.post();
                    new CitySelectPanelShowMobEvent().post();
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb = new StringBuilder();
                            sb.append(System.currentTimeMillis());
                            sb.append(",2,");
                            sb.append(c1187670gu2.toString());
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
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.fi.p.cit4", "com_ss_android_ugc_aweme_search_filter_poi_CitySelectBoardView_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, linearLayout, smartImageView, smartImageView2, null, textView, filterCornerBg);
                    Intrinsics.checkNotNullParameter(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "root");
                    this.s = true;
                    this.f3025t = "输入城市名搜索";
                    this.u = true;
                    this.a.addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: X.0guz
                        @Override // android.view.View.OnAttachStateChangeListener
                        public final void onViewAttachedToWindow(View v2) {
                            Intrinsics.checkNotNullParameter(v2, "v");
                            EventBusWrapper.register(this.a);
                        }

                        @Override // android.view.View.OnAttachStateChangeListener
                        public final void onViewDetachedFromWindow(View v2) {
                            Intrinsics.checkNotNullParameter(v2, "v");
                            EventBusWrapper.unregister(this.a);
                        }
                    });
                    if (linearLayout != null) {
                        linearLayout.setPadding(0, 0, 0, 0);
                    }
                }
            };
        }
    }), new Pair("c_dropdown_with_multiple_column_and_bar", new InterfaceC1187200gtH() { // from class: X.0gsr
        @Override // X.InterfaceC1187200gtH
        public final AbstractViewOnClickListenerC1187620gtx LIZ(ViewGroup parent) throws Throwable {
            Intrinsics.checkNotNullParameter(parent, "parent");
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d2fe1, parent, false);
            final View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.in1);
            final TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.in2);
            final SmartImageView smartImageView = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.iny);
            final SmartImageView smartImageView2 = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.in0);
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.inw);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setVisibility(8);
            }
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            return new BaseFilterSubBoardView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, smartImageView, smartImageView2, textView) { // from class: X.0gu0
                public static final /* synthetic */ int w = 0;

                /* renamed from: t, reason: collision with root package name */
                public final Lazy f3023t;
                public String u;
                public String v;

                public final C1187710gu6 LJJJJLL() {
                    return (C1187710gu6) this.f3023t.getValue();
                }

                @Override // com.ss.android.ugc.aweme.search.filter.component.BaseFilterSubBoardView
                public final View LJJJ() {
                    RenderItem renderItemLIZ = LIZ();
                    if (renderItemLIZ != null) {
                        C1187710gu6 c1187710gu6LJJJJLL = LJJJJLL();
                        List<Float> list = FilterMultiSelectPanel.LJIIZILJ;
                        c1187710gu6LJJJJLL.LJIIIIZZ(0, renderItemLIZ);
                    }
                    return LJJJJLL().LJJIIJZLJL;
                }

                @Override // com.ss.android.ugc.aweme.search.filter.component.BaseFilterSubBoardView, X.AbstractViewOnClickListenerC1187620gtx, com.ss.android.ugc.aweme.discover.model.commodity.select.BaseSelectItemView
                public final void onPutCachedPool() {
                    super.onPutCachedPool();
                    if (this.b == null) {
                        return;
                    }
                    this.u = null;
                    this.v = null;
                    LJJJJLL().LIZ();
                }

                @Override // com.ss.android.ugc.aweme.search.filter.component.BaseFilterSubBoardView
                public final void LJJJJI() {
                    InterfaceC1188230guw mob;
                    String type;
                    String searchType;
                    SearchResultParam searchResultParamI0;
                    InterfaceC1186810gse interfaceC1186810gse;
                    InterfaceC1188230guw mob2;
                    List<RenderItem> childrenComponent;
                    RenderItem renderItem;
                    BusinessItem businessItem;
                    String strW0;
                    InterfaceC1186810gse interfaceC1186810gse2;
                    LJJJJLL().LJII();
                    RenderItem renderItemLIZ = LIZ();
                    if (renderItemLIZ != null) {
                        LJIIJ(renderItemLIZ);
                    }
                    FilterViewModel filterViewModel = this.b;
                    String keyword = null;
                    if (filterViewModel != null && (interfaceC1186810gse2 = filterViewModel.p) != null) {
                        mob = interfaceC1186810gse2.getMob();
                    } else {
                        mob = null;
                    }
                    String strW02 = this.u;
                    if (strW02 == null) {
                        if (mob != null) {
                            strW02 = mob.w0();
                        } else {
                            strW02 = null;
                        }
                    }
                    String strLJFF = this.v;
                    if (strLJFF == null) {
                        C882420Ycn c882420Ycn = C1972707hK.LIZ;
                        if (mob != null) {
                            strW0 = mob.w0();
                        } else {
                            strW0 = null;
                        }
                        strLJFF = c882420Ycn.LJFF(strW0);
                    }
                    this.u = null;
                    this.v = null;
                    ClickSearchFilterMobEvent clickSearchFilterMobEvent = new ClickSearchFilterMobEvent();
                    RenderItem renderItemLIZ2 = LIZ();
                    if (renderItemLIZ2 != null && (childrenComponent = renderItemLIZ2.getChildrenComponent()) != null && (renderItem = (RenderItem) CollectionsKt___CollectionsKt.getOrNull(childrenComponent, 0)) != null && (businessItem = renderItem.getBusinessItem()) != null) {
                        type = businessItem.getType();
                    } else {
                        type = null;
                    }
                    clickSearchFilterMobEvent.LJJI("filter_type", type);
                    clickSearchFilterMobEvent.LJJI("button_type", "close_filter");
                    FilterViewModel filterViewModel2 = this.b;
                    if (filterViewModel2 != null && (interfaceC1186810gse = filterViewModel2.p) != null && (mob2 = interfaceC1186810gse.getMob()) != null) {
                        searchType = mob2.getSearchType();
                    } else {
                        searchType = null;
                    }
                    clickSearchFilterMobEvent.LJLIIIL(searchType);
                    clickSearchFilterMobEvent.LJJLL(strW02);
                    clickSearchFilterMobEvent.LJJI("is_hidden", ProfileManager.VERSION);
                    clickSearchFilterMobEvent.LJJLIIIJL(strLJFF);
                    if (mob != null && (searchResultParamI0 = mob.i0()) != null) {
                        keyword = searchResultParamI0.getKeyword();
                    }
                    clickSearchFilterMobEvent.LJJZ(keyword);
                    clickSearchFilterMobEvent.post();
                }

                @Override // com.ss.android.ugc.aweme.search.filter.component.BaseFilterSubBoardView
                public final void LJJJJIZL() {
                    InterfaceC1188230guw mob;
                    String type;
                    String searchType;
                    String strW0;
                    String strW02;
                    SearchResultParam searchResultParamI0;
                    InterfaceC1186810gse interfaceC1186810gse;
                    InterfaceC1188230guw mob2;
                    List<RenderItem> childrenComponent;
                    RenderItem renderItem;
                    BusinessItem businessItem;
                    InterfaceC1186810gse interfaceC1186810gse2;
                    FilterViewModel filterViewModel = this.b;
                    String keyword = null;
                    if (filterViewModel != null && (interfaceC1186810gse2 = filterViewModel.p) != null) {
                        mob = interfaceC1186810gse2.getMob();
                    } else {
                        mob = null;
                    }
                    ClickSearchFilterMobEvent clickSearchFilterMobEvent = new ClickSearchFilterMobEvent();
                    RenderItem renderItemLIZ = LIZ();
                    if (renderItemLIZ != null && (childrenComponent = renderItemLIZ.getChildrenComponent()) != null && (renderItem = (RenderItem) CollectionsKt___CollectionsKt.getOrNull(childrenComponent, 0)) != null && (businessItem = renderItem.getBusinessItem()) != null) {
                        type = businessItem.getType();
                    } else {
                        type = null;
                    }
                    clickSearchFilterMobEvent.LJJI("filter_type", type);
                    clickSearchFilterMobEvent.LJJI("button_type", "open_filter");
                    FilterViewModel filterViewModel2 = this.b;
                    if (filterViewModel2 != null && (interfaceC1186810gse = filterViewModel2.p) != null && (mob2 = interfaceC1186810gse.getMob()) != null) {
                        searchType = mob2.getSearchType();
                    } else {
                        searchType = null;
                    }
                    clickSearchFilterMobEvent.LJLIIIL(searchType);
                    if (mob != null) {
                        strW0 = mob.w0();
                    } else {
                        strW0 = null;
                    }
                    clickSearchFilterMobEvent.LJJLL(strW0);
                    clickSearchFilterMobEvent.LJJI("is_hidden", ProfileManager.VERSION);
                    C882420Ycn c882420Ycn = C1972707hK.LIZ;
                    if (mob != null) {
                        strW02 = mob.w0();
                    } else {
                        strW02 = null;
                    }
                    clickSearchFilterMobEvent.LJJLIIIJL(c882420Ycn.LJFF(strW02));
                    if (mob != null && (searchResultParamI0 = mob.i0()) != null) {
                        keyword = searchResultParamI0.getKeyword();
                    }
                    clickSearchFilterMobEvent.LJJZ(keyword);
                    clickSearchFilterMobEvent.post();
                }

                @Override // com.ss.android.ugc.aweme.search.filter.component.BaseFilterSubBoardView, X.C1187580gtt, X.AbstractC1186690gsS, X.AbstractViewOnClickListenerC1187620gtx, android.view.View.OnClickListener
                public final void onClick(View view) {
                    ViewEventTracker.onViewClick(view);
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        LJJJJLI(this, view);
                    } else {
                        OperateMonitor.onClick(view, C1187650gu0.class.getName());
                        LJJJJLI(this, view);
                    }
                }

                public final RenderItem LJJJJZ(List<RenderItem> list) {
                    if (list != null) {
                        for (RenderItem renderItem : list) {
                            if (renderItem.getText() != null && renderItem.getCurrentStatus() != null) {
                                RenderItem renderItemLJJJJZ = LJJJJZ(renderItem.getChildrenComponent());
                                if (renderItemLJJJJZ != null) {
                                    return renderItemLJJJJZ;
                                }
                                return renderItem;
                            }
                        }
                        return null;
                    }
                    return null;
                }

                @Override // com.ss.android.ugc.aweme.search.filter.component.BaseFilterSubBoardView
                public final void LJJJJJ(RenderItem renderItem) {
                    IconStruct selectingComponentImage;
                    IconStruct selectingTailIcon;
                    String selectingTextColor;
                    Intrinsics.checkNotNullParameter(renderItem, "renderItem");
                    if (this.s) {
                        TextView textView2 = this.k;
                        if (textView2 != null) {
                            textView2.setTypeface(Typeface.DEFAULT_BOLD);
                        }
                        TextView textView3 = this.k;
                        IconStruct selectingHeadIcon = null;
                        if (textView3 != null) {
                            StyleItem styleItem = renderItem.getStyleItem();
                            if (styleItem != null) {
                                selectingTextColor = styleItem.getSelectingTextColor();
                            } else {
                                selectingTextColor = null;
                            }
                            AbstractViewOnClickListenerC1187620gtx.LJJIIJ(this, textView3, selectingTextColor);
                        }
                        SmartImageView smartImageView3 = this.i;
                        if (smartImageView3 != null) {
                            StyleItem styleItem2 = renderItem.getStyleItem();
                            if (styleItem2 != null) {
                                selectingTailIcon = styleItem2.getSelectingTailIcon();
                            } else {
                                selectingTailIcon = null;
                            }
                            LJJI(smartImageView3, selectingTailIcon);
                        }
                        SmartImageView smartImageView4 = this.j;
                        if (smartImageView4 != null) {
                            StyleItem styleItem3 = renderItem.getStyleItem();
                            if (styleItem3 != null) {
                                selectingComponentImage = styleItem3.getSelectingComponentImage();
                            } else {
                                selectingComponentImage = null;
                            }
                            LJJI(smartImageView4, selectingComponentImage);
                        }
                        if (LJJJJLL().LJIJJ == 0) {
                            SmartImageView smartImageView5 = this.h;
                            if (smartImageView5 != null) {
                                StyleItem styleItem4 = renderItem.getStyleItem();
                                if (styleItem4 != null) {
                                    selectingHeadIcon = styleItem4.getCitySelectingHeadIcon();
                                }
                                LJJI(smartImageView5, selectingHeadIcon);
                                return;
                            }
                            return;
                        }
                        SmartImageView smartImageView6 = this.h;
                        if (smartImageView6 == null) {
                            return;
                        }
                        StyleItem styleItem5 = renderItem.getStyleItem();
                        if (styleItem5 != null) {
                            selectingHeadIcon = styleItem5.getSelectingHeadIcon();
                        }
                        LJJI(smartImageView6, selectingHeadIcon);
                    }
                }

                @Subscribe
                public final void onCityFilterBoardClosed(CityFilterBoardCloseEvent event) {
                    InterfaceC1188230guw mob;
                    String searchType;
                    String strW0;
                    String strW02;
                    String keyword;
                    String strW03;
                    SearchResultParam searchResultParamI0;
                    InterfaceC1186810gse interfaceC1186810gse;
                    InterfaceC1188230guw mob2;
                    InterfaceC1186810gse interfaceC1186810gse2;
                    int iHashCode;
                    Intrinsics.checkNotNullParameter(event, "event");
                    if (SearchFilterExtraSearchFixedSettings.INSTANCE.getEnable()) {
                        int iLIZJ = C0YR2.LIZJ();
                        Activity activity = UIExtKt.getActivity(this.a);
                        if (activity != null) {
                            iHashCode = activity.hashCode();
                        } else {
                            iHashCode = 0;
                        }
                        if (iLIZJ != iHashCode) {
                            return;
                        }
                    }
                    if (event.getBusinessType() != 100) {
                        return;
                    }
                    FilterViewModel filterViewModel = this.b;
                    String strW04 = null;
                    if (filterViewModel != null && (interfaceC1186810gse2 = filterViewModel.p) != null) {
                        mob = interfaceC1186810gse2.getMob();
                    } else {
                        mob = null;
                    }
                    ClickSearchFilterMobEvent clickSearchFilterMobEvent = new ClickSearchFilterMobEvent();
                    clickSearchFilterMobEvent.LJJI("filter_type", "by_city");
                    clickSearchFilterMobEvent.LJJI("button_type", "close_filter");
                    FilterViewModel filterViewModel2 = this.b;
                    if (filterViewModel2 != null && (interfaceC1186810gse = filterViewModel2.p) != null && (mob2 = interfaceC1186810gse.getMob()) != null) {
                        searchType = mob2.getSearchType();
                    } else {
                        searchType = null;
                    }
                    clickSearchFilterMobEvent.LJLIIIL(searchType);
                    if (mob != null) {
                        strW0 = mob.w0();
                    } else {
                        strW0 = null;
                    }
                    clickSearchFilterMobEvent.LJJLL(strW0);
                    C882420Ycn c882420Ycn = C1972707hK.LIZ;
                    if (mob != null) {
                        strW02 = mob.w0();
                    } else {
                        strW02 = null;
                    }
                    clickSearchFilterMobEvent.LJJLIIIJL(c882420Ycn.LJFF(strW02));
                    if (mob != null && (searchResultParamI0 = mob.i0()) != null) {
                        keyword = searchResultParamI0.getKeyword();
                    } else {
                        keyword = null;
                    }
                    clickSearchFilterMobEvent.LJJZ(keyword);
                    clickSearchFilterMobEvent.LJJI("is_hidden", ProfileManager.VERSION);
                    clickSearchFilterMobEvent.post();
                    if (mob != null) {
                        strW03 = mob.w0();
                    } else {
                        strW03 = null;
                    }
                    this.u = strW03;
                    if (mob != null) {
                        strW04 = mob.w0();
                    }
                    this.v = c882420Ycn.LJFF(strW04);
                }

                @Override // X.C1187580gtt, com.ss.android.ugc.aweme.discover.model.commodity.select.BaseSelectItemView
                public final void LJIIJ(RenderItem renderItem) {
                    boolean z;
                    String text;
                    boolean z2;
                    RenderItem renderItem2;
                    String text2;
                    RenderItem renderItem3;
                    String text3;
                    TextView textView2;
                    IconStruct defaultHeadIcon;
                    String defaultTextColor;
                    TextView textView3;
                    IconStruct cityDefaultHeadIcon;
                    String defaultTextColor2;
                    String barText;
                    FilterBarConfig filterBarConfig;
                    C1187840guJ c1187840guJ;
                    String str;
                    IconStruct citySelectedHeadIcon;
                    String selectedTextColor;
                    String str2;
                    C1187840guJ c1187840guJ2;
                    C1187840guJ c1187840guJ3;
                    String str3;
                    Intrinsics.checkNotNullParameter(renderItem, "renderItem");
                    Boolean boolIsDefaultSelect = Boolean.FALSE;
                    RenderItem renderItemLJJJJZ = LJJJJZ(renderItem.getChildrenComponent());
                    IconStruct defaultTailIcon = null;
                    if (renderItemLJJJJZ != null && renderItemLJJJJZ.getText() != null && renderItemLJJJJZ.getCurrentStatus() != null) {
                        text = renderItemLJJJJZ.getText();
                        boolIsDefaultSelect = renderItemLJJJJZ.isDefaultSelect();
                        z = true;
                    } else {
                        z = false;
                        text = null;
                    }
                    if (LJJJJLL().LJIJJ == 0) {
                        FilterViewModel filterViewModel = this.b;
                        if (filterViewModel != null && (c1187840guJ3 = filterViewModel.v) != null && (str3 = c1187840guJ3.LIZIZ) != null && str3.length() != 0) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                    } else {
                        z2 = z;
                    }
                    LJIILIIL(z2);
                    super.LJIIJ(renderItem);
                    if (LJJJJLL().LJIJJ == 0) {
                        FilterViewModel filterViewModel2 = this.b;
                        if (filterViewModel2 != null && (c1187840guJ = filterViewModel2.v) != null && (str = c1187840guJ.LIZIZ) != null && str.length() != 0) {
                            TextView textView4 = this.k;
                            if (textView4 != null) {
                                FilterViewModel filterViewModel3 = this.b;
                                if (filterViewModel3 != null && (c1187840guJ2 = filterViewModel3.v) != null) {
                                    str2 = c1187840guJ2.LIZIZ;
                                } else {
                                    str2 = null;
                                }
                                LJJIII(textView4, str2);
                            }
                            TextView textView5 = this.k;
                            if (textView5 != null) {
                                StyleItem styleItem = renderItem.getStyleItem();
                                if (styleItem != null) {
                                    selectedTextColor = styleItem.getSelectedTextColor();
                                } else {
                                    selectedTextColor = null;
                                }
                                AbstractViewOnClickListenerC1187620gtx.LJJIIJ(this, textView5, selectedTextColor);
                            }
                            SmartImageView smartImageView3 = this.h;
                            if (smartImageView3 != null) {
                                StyleItem styleItem2 = renderItem.getStyleItem();
                                if (styleItem2 == null || (citySelectedHeadIcon = styleItem2.getSelectedTextIcon()) == null) {
                                    StyleItem styleItem3 = renderItem.getStyleItem();
                                    if (styleItem3 != null) {
                                        citySelectedHeadIcon = styleItem3.getCitySelectedHeadIcon();
                                    } else {
                                        citySelectedHeadIcon = null;
                                    }
                                }
                                LJJI(smartImageView3, citySelectedHeadIcon);
                            }
                            SmartImageView smartImageView4 = this.i;
                            if (smartImageView4 != null) {
                                StyleItem styleItem4 = renderItem.getStyleItem();
                                if (styleItem4 != null) {
                                    defaultTailIcon = styleItem4.getSelectedTailIcon();
                                }
                                LJJI(smartImageView4, defaultTailIcon);
                            }
                        } else {
                            TextView textView6 = this.k;
                            if (textView6 != null) {
                                List<FilterBarConfig> barConfigs = renderItem.getBarConfigs();
                                if (barConfigs != null && (filterBarConfig = barConfigs.get(0)) != null) {
                                    barText = filterBarConfig.getBarText();
                                } else {
                                    barText = null;
                                }
                                LJJIII(textView6, barText);
                            }
                            TextView textView7 = this.k;
                            if (textView7 != null) {
                                StyleItem styleItem5 = renderItem.getStyleItem();
                                if (styleItem5 != null) {
                                    defaultTextColor2 = styleItem5.getDefaultTextColor();
                                } else {
                                    defaultTextColor2 = null;
                                }
                                AbstractViewOnClickListenerC1187620gtx.LJJIIJ(this, textView7, defaultTextColor2);
                            }
                            SmartImageView smartImageView5 = this.h;
                            if (smartImageView5 != null) {
                                StyleItem styleItem6 = renderItem.getStyleItem();
                                if (styleItem6 == null || (cityDefaultHeadIcon = styleItem6.getDefaultTextIcon()) == null) {
                                    StyleItem styleItem7 = renderItem.getStyleItem();
                                    if (styleItem7 != null) {
                                        cityDefaultHeadIcon = styleItem7.getCityDefaultHeadIcon();
                                    } else {
                                        cityDefaultHeadIcon = null;
                                    }
                                }
                                LJJI(smartImageView5, cityDefaultHeadIcon);
                            }
                            SmartImageView smartImageView6 = this.i;
                            if (smartImageView6 != null) {
                                StyleItem styleItem8 = renderItem.getStyleItem();
                                if (styleItem8 != null) {
                                    defaultTailIcon = styleItem8.getDefaultTailIcon();
                                }
                                LJJI(smartImageView6, defaultTailIcon);
                            }
                        }
                    } else {
                        if (z) {
                            TextView textView8 = this.k;
                            if (textView8 != null) {
                                LJJIII(textView8, text);
                            }
                        } else {
                            TextView textView9 = this.k;
                            if (textView9 != null) {
                                List<RenderItem> childrenComponent = renderItem.getChildrenComponent();
                                if (childrenComponent != null && (renderItem3 = (RenderItem) CollectionsKt___CollectionsKt.firstOrNull((List) childrenComponent)) != null) {
                                    text2 = renderItem3.getText();
                                } else {
                                    text2 = null;
                                }
                                LJJIII(textView9, text2);
                            }
                            List<RenderItem> childrenComponent2 = renderItem.getChildrenComponent();
                            if (childrenComponent2 != null && (renderItem2 = (RenderItem) CollectionsKt___CollectionsKt.firstOrNull((List) childrenComponent2)) != null) {
                                boolIsDefaultSelect = renderItem2.isDefaultSelect();
                            } else {
                                boolIsDefaultSelect = null;
                            }
                        }
                        if (!this.s) {
                            Boolean bool = Boolean.TRUE;
                            if (Intrinsics.areEqual(boolIsDefaultSelect, bool) && LIZIZ()) {
                                TextView textView10 = this.k;
                                if (textView10 != null) {
                                    StyleItem styleItem9 = renderItem.getStyleItem();
                                    if (styleItem9 != null) {
                                        defaultTextColor = styleItem9.getDefaultTextColor();
                                    } else {
                                        defaultTextColor = null;
                                    }
                                    AbstractViewOnClickListenerC1187620gtx.LJJIIJ(this, textView10, defaultTextColor);
                                }
                                SmartImageView smartImageView7 = this.h;
                                if (smartImageView7 != null) {
                                    StyleItem styleItem10 = renderItem.getStyleItem();
                                    if (styleItem10 != null) {
                                        defaultHeadIcon = styleItem10.getDefaultHeadIcon();
                                    } else {
                                        defaultHeadIcon = null;
                                    }
                                    LJJI(smartImageView7, defaultHeadIcon);
                                }
                                SmartImageView smartImageView8 = this.i;
                                if (smartImageView8 != null) {
                                    StyleItem styleItem11 = renderItem.getStyleItem();
                                    if (styleItem11 != null) {
                                        defaultTailIcon = styleItem11.getDefaultTailIcon();
                                    }
                                    LJJI(smartImageView8, defaultTailIcon);
                                }
                                TextView textView11 = this.k;
                                if (textView11 != null) {
                                    textView11.setTypeface(Typeface.DEFAULT);
                                }
                                if (Intrinsics.areEqual(renderItem.getUseTextWhenDefaultSelect(), bool) && (text3 = renderItem.getText()) != null && text3.length() != 0 && (textView2 = this.k) != null) {
                                    LJJIII(textView2, renderItem.getText());
                                }
                            }
                        }
                    }
                    StyleItem styleItem12 = renderItem.getStyleItem();
                    if (styleItem12 != null && styleItem12.isAlwaysBold() > 0 && (textView3 = this.k) != null) {
                        textView3.setTypeface(Typeface.DEFAULT_BOLD);
                    }
                    LJJJJLL().LJIIIIZZ(0, renderItem);
                    LJJJJLL().LJIILLIIL = renderItem.getPanelItemWidthStrategy();
                    LJJJJJ(renderItem);
                    Float width = renderItem.getWidth();
                    if (width != null) {
                        float fFloatValue = width.floatValue();
                        TextView textView12 = this.k;
                        if (textView12 != null) {
                            textView12.setMaxWidth(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, fFloatValue, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                        }
                    }
                }

                /* JADX WARN: Removed duplicated region for block: B:62:0x0125  */
                /* JADX WARN: Removed duplicated region for block: B:72:0x013f  */
                @org.greenrobot.eventbus.Subscribe
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void onCityChanged(com.ss.android.ugc.aweme.poi.event.BusinessChangeCityEvent r19) throws org.json.JSONException {
                    /*
                        Method dump skipped, instructions count: 672
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C1187650gu0.onCityChanged(com.ss.android.ugc.aweme.poi.event.BusinessChangeCityEvent):void");
                }

                public static void LJJJJLI(C1187650gu0 c1187650gu0, View view) {
                    String simpleName;
                    InterfaceC1186810gse interfaceC1186810gse;
                    FilterViewModel filterViewModel = c1187650gu0.b;
                    if (filterViewModel == null || (interfaceC1186810gse = filterViewModel.p) == null || !interfaceC1186810gse.onRefreshLoading()) {
                        super.onClick(view);
                    }
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb = new StringBuilder();
                            sb.append(System.currentTimeMillis());
                            sb.append(",2,");
                            sb.append(c1187650gu0.toString());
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
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.fi.com3.fil40", "com_ss_android_ugc_aweme_search_filter_component_FilterMultiSelectWithBarView_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }

                @Override // X.C1187580gtt, X.AbstractViewOnClickListenerC1187620gtx
                public final void LJIJJLI(FilterViewModel viewModel, RenderItem renderItem) {
                    String strFetchLabelName;
                    RenderItem renderItemLIZ;
                    List<FilterBarConfig> barConfigs;
                    FilterBarConfig filterBarConfig;
                    String dataId;
                    Intrinsics.checkNotNullParameter(viewModel, "viewModel");
                    Intrinsics.checkNotNullParameter(renderItem, "renderItem");
                    super.LJIJJLI(viewModel, renderItem);
                    Lazy lazy = SearchFilterCostOptExperiment.LIZ;
                    InterfaceC1186810gse interfaceC1186810gse = viewModel.p;
                    String rawData = null;
                    if (interfaceC1186810gse != null) {
                        strFetchLabelName = interfaceC1186810gse.fetchLabelName();
                    } else {
                        strFetchLabelName = null;
                    }
                    if (SearchFilterCostOptExperiment.LIZ(strFetchLabelName)) {
                        LJJJJLL().LJIJI = renderItem;
                    }
                    if (viewModel.v.LJFF != null && (renderItemLIZ = LIZ()) != null && (barConfigs = renderItemLIZ.getBarConfigs()) != null && (filterBarConfig = barConfigs.get(0)) != null && (dataId = filterBarConfig.getDataId()) != null) {
                        SelectItemStatus selectItemStatusLJIIIIZZ = viewModel.l.LJIIIIZZ(dataId);
                        if (selectItemStatusLJIIIIZZ == null) {
                            viewModel.l.LJIL(dataId, viewModel.v.LJFF, false);
                            return;
                        }
                        SelectItemStatus selectItemStatus = viewModel.v.LJFF;
                        if (selectItemStatus != null) {
                            rawData = selectItemStatus.getRawData();
                        }
                        selectItemStatusLJIIIIZZ.setRawData(rawData);
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, smartImageView, smartImageView2, null, textView, 64);
                    Intrinsics.checkNotNullParameter(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "root");
                    this.a.addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: X.0guy
                        @Override // android.view.View.OnAttachStateChangeListener
                        public final void onViewAttachedToWindow(View v) {
                            Intrinsics.checkNotNullParameter(v, "v");
                            EventBusWrapper.register(this.a);
                        }

                        @Override // android.view.View.OnAttachStateChangeListener
                        public final void onViewDetachedFromWindow(View v) {
                            Intrinsics.checkNotNullParameter(v, "v");
                            EventBusWrapper.unregister(this.a);
                        }
                    });
                    this.f3023t = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 892));
                }
            };
        }
    }), new Pair("c_select_board", new InterfaceC1187200gtH() { // from class: X.0gs8
        @Override // X.InterfaceC1187200gtH
        public final AbstractViewOnClickListenerC1187620gtx LIZ(ViewGroup parent) throws Throwable {
            Intrinsics.checkNotNullParameter(parent, "parent");
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d2fda, parent, false);
            TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.inq);
            SmartImageView smartImageView = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.ino);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.inp).getLayoutParams().width = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 6, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
            Intrinsics.checkNotNull(smartImageView);
            Intrinsics.checkNotNull(textView);
            return new PoiFilterBoardView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, smartImageView, textView);
        }
    }), new Pair("c_dropdown_in_select_board", new InterfaceC1187200gtH() { // from class: X.0gsa
        @Override // X.InterfaceC1187200gtH
        public final AbstractViewOnClickListenerC1187620gtx LIZ(ViewGroup parent) throws Throwable {
            Intrinsics.checkNotNullParameter(parent, "parent");
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d2fae, parent, false);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
            C1186760gsZ c1186760gsZ = new C1186760gsZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c1186760gsZ.a, R.id.gki);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
            TextView textView = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
            Intrinsics.checkNotNullParameter(textView, "textView");
            Context context = textView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.TextPrimary));
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c1186760gsZ.a, R.id.gkh);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
            TextView textView2 = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
            Intrinsics.checkNotNullParameter(textView2, "textView");
            Context context2 = textView2.getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            textView2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context2, R.color.TextSecondary));
            return c1186760gsZ;
        }
    }), new Pair("c_single_text_in_select_board", new InterfaceC1187200gtH() { // from class: X.0gtZ
        @Override // X.InterfaceC1187200gtH
        public final AbstractViewOnClickListenerC1187620gtx LIZ(ViewGroup parent) {
            Intrinsics.checkNotNullParameter(parent, "parent");
            Context context = parent.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            return new CommonSingleLineTextComponent(new BaseBoardTextView(context, null, 6)) { // from class: X.0gtL
                public static final /* synthetic */ int h = 0;

                /* JADX WARN: Removed duplicated region for block: B:51:0x00ca  */
                @Override // com.ss.android.ugc.aweme.discover.model.commodity.select.BaseSelectItemView
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void LJI() {
                    /*
                        r6 = this;
                        com.ss.android.ugc.aweme.discover.model.commodity.select.RenderItem r5 = r6.LIZ()
                        if (r5 != 0) goto L7
                        return
                    L7:
                        com.ss.android.ugc.aweme.search.components.filter.FilterViewModel r0 = r6.b
                        r3 = 0
                        if (r0 == 0) goto Lcd
                        X.0gse r0 = r0.p
                        if (r0 == 0) goto Lcd
                        X.0guw r4 = r0.getMob()
                    L14:
                        com.ss.android.ugc.aweme.discover.model.commodity.select.BaseSelectItemView r0 = r5.getRenderView()
                        if (r0 == 0) goto Lca
                        boolean r1 = r0.LIZIZ()
                        r0 = 1
                        if (r1 != r0) goto Lca
                    L21:
                        com.ss.android.ugc.aweme.search.mob.ClickFilterOptionMobEvent r2 = new com.ss.android.ugc.aweme.search.mob.ClickFilterOptionMobEvent
                        r2.<init>()
                        java.lang.String r1 = java.lang.String.valueOf(r0)
                        java.lang.String r0 = "click_option_type"
                        r2.LJJI(r0, r1)
                        if (r4 == 0) goto Lc7
                        java.lang.String r0 = r4.getEnterFrom()
                    L35:
                        r2.LJJIJIIJI(r0)
                        com.ss.android.ugc.aweme.discover.model.commodity.select.RenderItem$FilterLogParams r0 = r5.getFilterLogParams()
                        java.lang.String r1 = r0.LIZ()
                        java.lang.String r0 = "filter_option"
                        r2.LJJI(r0, r1)
                        com.ss.android.ugc.aweme.discover.model.commodity.select.BusinessItem r0 = r5.getBusinessItem()
                        if (r0 == 0) goto Lc5
                        java.lang.String r1 = r0.getType()
                    L4f:
                        java.lang.String r0 = "filter_type"
                        r2.LJJI(r0, r1)
                        com.ss.android.ugc.aweme.discover.model.commodity.select.RenderItem$FilterLogParams r0 = r5.getFilterLogParams()
                        java.lang.String r1 = r0.LJIIJ()
                        java.lang.String r0 = "is_hidden"
                        r2.LJJI(r0, r1)
                        com.ss.android.ugc.aweme.discover.model.commodity.select.RenderItem$FilterLogParams r0 = r5.getFilterLogParams()
                        java.lang.String r1 = r0.LJI()
                        java.lang.String r0 = "option_position"
                        r2.LJJI(r0, r1)
                        com.ss.android.ugc.aweme.discover.model.commodity.select.RenderItem r0 = r5.getParentRenderItem()
                        if (r0 == 0) goto Lc3
                        com.ss.android.ugc.aweme.discover.model.commodity.select.RenderItem$FilterLogParams r0 = r0.getFilterLogParams()
                        if (r0 == 0) goto Lc3
                        java.lang.String r1 = r0.LIZ()
                    L7e:
                        java.lang.String r0 = "parent_filter_option"
                        r2.LJJI(r0, r1)
                        if (r4 == 0) goto Lc1
                        java.lang.String r0 = r4.w0()
                    L89:
                        r2.LJJLL(r0)
                        if (r4 == 0) goto Lbf
                        java.lang.String r0 = r4.w0()
                    L92:
                        r2.LJJLIIIJ(r0)
                        if (r4 == 0) goto Lbd
                        com.ss.android.ugc.aweme.search.model.SearchResultParam r0 = r4.i0()
                        if (r0 == 0) goto Lbd
                        java.lang.String r0 = r0.getKeyword()
                    La1:
                        r2.LJJZ(r0)
                        com.ss.android.ugc.aweme.search.components.filter.FilterViewModel r0 = r6.b
                        if (r0 == 0) goto Lb6
                        X.0gse r0 = r0.p
                        if (r0 == 0) goto Lb6
                        X.0guw r0 = r0.getMob()
                        if (r0 == 0) goto Lb6
                        java.lang.String r3 = r0.getSearchType()
                    Lb6:
                        r2.LJLIIIL(r3)
                        r2.post()
                        return
                    Lbd:
                        r0 = r3
                        goto La1
                    Lbf:
                        r0 = r3
                        goto L92
                    Lc1:
                        r0 = r3
                        goto L89
                    Lc3:
                        r1 = r3
                        goto L7e
                    Lc5:
                        r1 = r3
                        goto L4f
                    Lc7:
                        r0 = r3
                        goto L35
                    Lca:
                        r0 = 0
                        goto L21
                    Lcd:
                        r4 = r3
                        goto L14
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C1187240gtL.LJI():void");
                }

                @Override // com.ss.android.ugc.aweme.discover.model.commodity.select.BaseSelectItemView
                public final void LJII() {
                    RenderItem renderItemLIZ;
                    InterfaceC1188230guw mob;
                    String enterFrom;
                    String type;
                    String strLIZ;
                    String strW0;
                    String strW02;
                    String keyword;
                    InterfaceC1186810gse interfaceC1186810gse;
                    InterfaceC1188230guw mob2;
                    SearchResultParam searchResultParamI0;
                    RenderItem.FilterLogParams filterLogParams;
                    InterfaceC1186810gse interfaceC1186810gse2;
                    if (this.f || (renderItemLIZ = LIZ()) == null) {
                        return;
                    }
                    FilterViewModel filterViewModel = this.b;
                    String searchType = null;
                    if (filterViewModel != null && (interfaceC1186810gse2 = filterViewModel.p) != null) {
                        mob = interfaceC1186810gse2.getMob();
                    } else {
                        mob = null;
                    }
                    ShowFilterOptionMobEvent showFilterOptionMobEvent = new ShowFilterOptionMobEvent();
                    if (mob != null) {
                        enterFrom = mob.getEnterFrom();
                    } else {
                        enterFrom = null;
                    }
                    showFilterOptionMobEvent.LJJIJIIJI(enterFrom);
                    showFilterOptionMobEvent.LJJI("filter_option", renderItemLIZ.getFilterLogParams().LIZ());
                    BusinessItem businessItem = renderItemLIZ.getBusinessItem();
                    if (businessItem != null) {
                        type = businessItem.getType();
                    } else {
                        type = null;
                    }
                    showFilterOptionMobEvent.LJJI("filter_type", type);
                    showFilterOptionMobEvent.LJJI("is_hidden", renderItemLIZ.getFilterLogParams().LJIIJ());
                    showFilterOptionMobEvent.LJJI("option_position", renderItemLIZ.getFilterLogParams().LJI());
                    RenderItem parentRenderItem = renderItemLIZ.getParentRenderItem();
                    if (parentRenderItem != null && (filterLogParams = parentRenderItem.getFilterLogParams()) != null) {
                        strLIZ = filterLogParams.LIZ();
                    } else {
                        strLIZ = null;
                    }
                    showFilterOptionMobEvent.LJJI("parent_filter_option", strLIZ);
                    if (mob != null) {
                        strW0 = mob.w0();
                    } else {
                        strW0 = null;
                    }
                    showFilterOptionMobEvent.LJJLL(strW0);
                    if (mob != null) {
                        strW02 = mob.w0();
                    } else {
                        strW02 = null;
                    }
                    showFilterOptionMobEvent.LJJLIIIJ(strW02);
                    if (mob != null && (searchResultParamI0 = mob.i0()) != null) {
                        keyword = searchResultParamI0.getKeyword();
                    } else {
                        keyword = null;
                    }
                    showFilterOptionMobEvent.LJJZ(keyword);
                    FilterViewModel filterViewModel2 = this.b;
                    if (filterViewModel2 != null && (interfaceC1186810gse = filterViewModel2.p) != null && (mob2 = interfaceC1186810gse.getMob()) != null) {
                        searchType = mob2.getSearchType();
                    }
                    showFilterOptionMobEvent.LJLIIIL(searchType);
                    showFilterOptionMobEvent.post();
                    this.f = true;
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(itemView);
                    Intrinsics.checkNotNullParameter(itemView, "itemView");
                }
            };
        }
    }));
}
