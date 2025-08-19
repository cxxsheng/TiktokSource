package X;

import android.content.Context;
import android.graphics.Paint;
import android.graphics.Typeface;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.discover.commodity.holder.selects.filters.items.FilterCornerBg;
import com.ss.android.ugc.aweme.discover.commodity.holder.selects.filters.items.PoiFilterCornerBg;
import com.ss.android.ugc.aweme.discover.model.commodity.select.BusinessItem;
import com.ss.android.ugc.aweme.discover.model.commodity.select.IconStruct;
import com.ss.android.ugc.aweme.discover.model.commodity.select.RenderItem;
import com.ss.android.ugc.aweme.discover.model.commodity.select.SelectItemStatus;
import com.ss.android.ugc.aweme.discover.model.commodity.select.SelectStatusHelper;
import com.ss.android.ugc.aweme.discover.model.commodity.select.StyleItem;
import com.ss.android.ugc.aweme.search.components.filter.FilterViewModel;
import com.ss.android.ugc.aweme.search.filter.component.BaseFilterSubBoardView;
import com.ss.android.ugc.aweme.search.filter.component.panel.PoiFilterSingleSelectPanel;
import com.ss.android.ugc.aweme.search.mob.ClickSearchFilterMobEvent;
import com.ss.android.ugc.aweme.search.model.SearchResultParam;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0gsw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1186990gsw {
    /* JADX WARN: Type inference failed for: r1v2, types: [X.0gsx, X.0gtt] */
    public static C1187000gsx LIZ(ViewGroup parent) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d2fe4, parent, false);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.t1a);
        LinearLayout linearLayout = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.t0_);
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.t1b);
        SmartImageView smartImageView = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.t0__res_0x7f0a8360);
        PoiFilterCornerBg poiFilterCornerBg = (PoiFilterCornerBg) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.t0__res_0x7f0a835d);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
        ?? r1 = new BaseFilterSubBoardView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, linearLayout, smartImageView, textView, poiFilterCornerBg) { // from class: X.0gsx
            public static final /* synthetic */ int x = 0;

            /* renamed from: t, reason: collision with root package name */
            public final Lazy f3019t;
            public final int u;
            public final int v;
            public String w;

            @Override // com.ss.android.ugc.aweme.search.filter.component.BaseFilterSubBoardView
            public final View LJJJ() {
                RenderItem renderItemLIZ = LIZ();
                if (renderItemLIZ != null) {
                    ((PoiFilterSingleSelectPanel) this.f3019t.getValue()).LIZ(renderItemLIZ);
                }
                return ((PoiFilterSingleSelectPanel) this.f3019t.getValue()).LIZJ;
            }

            @Override // com.ss.android.ugc.aweme.search.filter.component.BaseFilterSubBoardView, X.AbstractViewOnClickListenerC1187620gtx, com.ss.android.ugc.aweme.discover.model.commodity.select.BaseSelectItemView
            public final void onPutCachedPool() {
                super.onPutCachedPool();
                if (this.b == null) {
                    return;
                }
                this.w = null;
                PoiFilterSingleSelectPanel poiFilterSingleSelectPanel = (PoiFilterSingleSelectPanel) this.f3019t.getValue();
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(poiFilterSingleSelectPanel.LJ);
                poiFilterSingleSelectPanel.LJFF.setData(new ArrayList());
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
                clickSearchFilterMobEvent.LJJI("is_hidden", "0");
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
                clickSearchFilterMobEvent.LJJI("is_hidden", "0");
                clickSearchFilterMobEvent.post();
            }

            @Override // com.ss.android.ugc.aweme.discover.model.commodity.select.BaseSelectItemView
            public final void LJIIIZ(List<? extends SelectItemStatus> subSelectItemStatus) {
                Intrinsics.checkNotNullParameter(subSelectItemStatus, "subSelectItemStatus");
                super.LJIIIZ(subSelectItemStatus);
                RenderItem renderItemLIZ = LIZ();
                if (renderItemLIZ != null) {
                    LJIIJ(renderItemLIZ);
                }
            }

            @Override // X.C1187580gtt, com.ss.android.ugc.aweme.discover.model.commodity.select.BaseSelectItemView
            public final void LJIIJ(RenderItem renderItem) {
                String text;
                RenderItem renderItem2;
                String defaultBgColor;
                IconStruct defaultComponentImage;
                IconStruct defaultTailIcon;
                IconStruct defaultHeadIcon;
                String defaultTextColor;
                String selectingBgColor;
                String selectingBgColor2;
                Intrinsics.checkNotNullParameter(renderItem, "renderItem");
                Unit unit = null;
                boolean z = false;
                String text2 = null;
                for (SelectItemStatus selectItemStatus : renderItem.getSubSelectStatus()) {
                    if (selectItemStatus.getText() != null) {
                        text2 = selectItemStatus.getText();
                        z = true;
                    }
                }
                LJIILIIL(z);
                super.LJIIJ(renderItem);
                if (z) {
                    TextView textView2 = this.k;
                    if (textView2 != null) {
                        LJJIII(textView2, text2);
                    }
                } else {
                    TextView textView3 = this.k;
                    if (textView3 != null) {
                        List<RenderItem> childrenComponent = renderItem.getChildrenComponent();
                        if (childrenComponent != null && (renderItem2 = (RenderItem) CollectionsKt___CollectionsKt.firstOrNull((List) childrenComponent)) != null) {
                            text = renderItem2.getText();
                        } else {
                            text = null;
                        }
                        LJJIII(textView3, text);
                    }
                }
                ((PoiFilterSingleSelectPanel) this.f3019t.getValue()).LIZ(renderItem);
                LJJJJJ(renderItem);
                if (this.s) {
                    View viewLJJIJIL = C1187580gtt.LJJIJIL(this.a);
                    if (viewLJJIJIL == null) {
                        viewLJJIJIL = this.a;
                    }
                    int[] iArr = {0, 0};
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(viewLJJIJIL, iArr);
                    int height = iArr[1] + viewLJJIJIL.getHeight();
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(this.a, iArr);
                    int height2 = iArr[1] + this.a.getHeight();
                    FilterCornerBg filterCornerBg = this.l;
                    if (filterCornerBg != null) {
                        filterCornerBg.setExpandHeight(height - height2);
                    }
                    FilterCornerBg filterCornerBg2 = this.l;
                    if (filterCornerBg2 != null) {
                        FilterCornerBg.LIZLLL(filterCornerBg2, this.u);
                    }
                    if (this.l instanceof PoiFilterCornerBg) {
                        int iLIZ = this.v;
                        StyleItem styleItem = renderItem.getStyleItem();
                        if (styleItem != null && (selectingBgColor = styleItem.getSelectingBgColor()) != null && selectingBgColor.length() != 0) {
                            Context context = this.a.getContext();
                            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                            StyleItem styleItem2 = renderItem.getStyleItem();
                            if (styleItem2 != null) {
                                selectingBgColor2 = styleItem2.getSelectingBgColor();
                            } else {
                                selectingBgColor2 = null;
                            }
                            iLIZ = C1187100gt7.LIZ(R.color.Transparent, context, null, selectingBgColor2);
                        }
                        FilterCornerBg filterCornerBg3 = this.l;
                        Intrinsics.checkNotNull(filterCornerBg3, "null cannot be cast to non-null type com.ss.android.ugc.aweme.discover.commodity.holder.selects.filters.items.PoiFilterCornerBg");
                        PoiFilterCornerBg poiFilterCornerBg2 = (PoiFilterCornerBg) filterCornerBg3;
                        Paint.Style style = Paint.Style.FILL;
                        poiFilterCornerBg2.getClass();
                        Intrinsics.checkNotNullParameter(style, "style");
                        poiFilterCornerBg2.p.setColor(iLIZ);
                        poiFilterCornerBg2.p.setStyle(style);
                        poiFilterCornerBg2.p.setStrokeWidth(1.0f);
                        poiFilterCornerBg2.setShouldPainExpandArea(true);
                        poiFilterCornerBg2.invalidate();
                    }
                } else {
                    FilterCornerBg filterCornerBg4 = this.l;
                    if (filterCornerBg4 != null) {
                        filterCornerBg4.setExpandHeight(0.0f);
                    }
                    FilterCornerBg filterCornerBg5 = this.l;
                    if (filterCornerBg5 instanceof PoiFilterCornerBg) {
                        Intrinsics.checkNotNull(filterCornerBg5, "null cannot be cast to non-null type com.ss.android.ugc.aweme.discover.commodity.holder.selects.filters.items.PoiFilterCornerBg");
                        ((PoiFilterCornerBg) filterCornerBg5).setShouldPainExpandArea(false);
                    }
                }
                if (Intrinsics.areEqual(text2, this.w) && LIZIZ()) {
                    TextView textView4 = this.k;
                    if (textView4 != null) {
                        LJJIII(textView4, renderItem.getText());
                    }
                    if (!this.s) {
                        TextView textView5 = this.k;
                        if (textView5 != null) {
                            textView5.setTypeface(Typeface.DEFAULT);
                        }
                        TextView textView6 = this.k;
                        if (textView6 != null) {
                            StyleItem styleItem3 = renderItem.getStyleItem();
                            if (styleItem3 != null) {
                                defaultTextColor = styleItem3.getDefaultTextColor();
                            } else {
                                defaultTextColor = null;
                            }
                            AbstractViewOnClickListenerC1187620gtx.LJJIIJ(this, textView6, defaultTextColor);
                        }
                        SmartImageView smartImageView2 = this.h;
                        if (smartImageView2 != null) {
                            StyleItem styleItem4 = renderItem.getStyleItem();
                            if (styleItem4 != null) {
                                defaultHeadIcon = styleItem4.getDefaultHeadIcon();
                            } else {
                                defaultHeadIcon = null;
                            }
                            LJJI(smartImageView2, defaultHeadIcon);
                        }
                        SmartImageView smartImageView3 = this.i;
                        if (smartImageView3 != null) {
                            StyleItem styleItem5 = renderItem.getStyleItem();
                            if (styleItem5 != null) {
                                defaultTailIcon = styleItem5.getDefaultTailIcon();
                            } else {
                                defaultTailIcon = null;
                            }
                            LJJI(smartImageView3, defaultTailIcon);
                        }
                        SmartImageView smartImageView4 = this.j;
                        if (smartImageView4 != null) {
                            StyleItem styleItem6 = renderItem.getStyleItem();
                            if (styleItem6 != null) {
                                defaultComponentImage = styleItem6.getDefaultComponentImage();
                            } else {
                                defaultComponentImage = null;
                            }
                            LJJI(smartImageView4, defaultComponentImage);
                        }
                    }
                    StyleItem styleItem7 = renderItem.getStyleItem();
                    if (styleItem7 != null && (defaultBgColor = styleItem7.getDefaultBgColor()) != null && (!StringsKt__StringsKt.isBlank(defaultBgColor))) {
                        try {
                            FilterCornerBg filterCornerBg6 = this.l;
                            if (filterCornerBg6 != null) {
                                Context context2 = this.a.getContext();
                                Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                                filterCornerBg6.setPaintColor(C1187100gt7.LIZ(R.color.transparent, context2, null, defaultBgColor));
                                unit = Unit.INSTANCE;
                            }
                            Result.m1866constructorimpl(unit);
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sea.fi.p.poi215", "renuiv", "java/lang/Throwable", ProfileManager.VERSION);
                            Result.m1866constructorimpl(ResultKt.createFailure(th));
                        }
                    }
                }
            }

            @Override // X.C1187580gtt, X.AbstractViewOnClickListenerC1187620gtx
            public final void LJIJJLI(FilterViewModel viewModel, RenderItem renderItem) {
                RenderItem renderItemLIZ;
                List<RenderItem> childrenComponent;
                RenderItem renderItemLIZ2;
                List<RenderItem> childrenComponent2;
                SelectStatusHelper selectStatusHelper;
                SelectStatusHelper selectStatusHelper2;
                SelectStatusHelper selectStatusHelper3;
                Intrinsics.checkNotNullParameter(viewModel, "viewModel");
                Intrinsics.checkNotNullParameter(renderItem, "renderItem");
                super.LJIJJLI(viewModel, renderItem);
                String str = viewModel.u.LJFF;
                if (str != null && str.length() != 0 && (renderItemLIZ2 = LIZ()) != null && (childrenComponent2 = renderItemLIZ2.getChildrenComponent()) != null) {
                    for (RenderItem renderItem2 : childrenComponent2) {
                        if (renderItem2.getText() != null && Intrinsics.areEqual(renderItem2.getText(), str)) {
                            FilterViewModel filterViewModel = this.b;
                            SelectItemStatus selectItemStatusLIZ = null;
                            if (filterViewModel == null || (selectStatusHelper3 = filterViewModel.l) == null || selectStatusHelper3.LJIIIIZZ(renderItem2.getStatusPath()) == null) {
                                FilterViewModel filterViewModel2 = this.b;
                                if (filterViewModel2 != null && (selectStatusHelper2 = filterViewModel2.l) != null) {
                                    selectItemStatusLIZ = selectStatusHelper2.LIZ(renderItem2);
                                }
                                FilterViewModel filterViewModel3 = this.b;
                                if (filterViewModel3 != null && (selectStatusHelper = filterViewModel3.l) != null) {
                                    selectStatusHelper.LJIL(renderItem2.getStatusPath(), selectItemStatusLIZ, false);
                                }
                            }
                        }
                    }
                }
                if (this.w == null && (renderItemLIZ = LIZ()) != null && (childrenComponent = renderItemLIZ.getChildrenComponent()) != null) {
                    for (RenderItem renderItem3 : childrenComponent) {
                        if (Intrinsics.areEqual(renderItem3.isDefaultSelect(), Boolean.TRUE)) {
                            this.w = renderItem3.getText();
                            return;
                        }
                    }
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, linearLayout, null, smartImageView, null, textView, poiFilterCornerBg);
                Intrinsics.checkNotNullParameter(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "root");
                this.f3019t = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 899));
                this.u = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getContext(), R.color.__res_0x7f0600f2);
                this.v = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getContext(), R.color.transparent);
            }
        };
        r1.n = (int) C938603ev.LIZ(105);
        return r1;
    }
}
