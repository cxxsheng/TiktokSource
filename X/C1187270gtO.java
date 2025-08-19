package X;

import android.content.Context;
import android.graphics.Typeface;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import bytekn.foundation.logger.Log;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.discover.commodity.holder.selects.filters.items.FilterCornerBg;
import com.ss.android.ugc.aweme.discover.model.commodity.select.BaseSelectItemView;
import com.ss.android.ugc.aweme.discover.model.commodity.select.BusinessItem;
import com.ss.android.ugc.aweme.discover.model.commodity.select.IconStruct;
import com.ss.android.ugc.aweme.discover.model.commodity.select.RenderItem;
import com.ss.android.ugc.aweme.discover.model.commodity.select.SelectItemStatus;
import com.ss.android.ugc.aweme.discover.model.commodity.select.SelectStatusHelper;
import com.ss.android.ugc.aweme.discover.model.commodity.select.StyleItem;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.search.api.business.ISearchBusinessService;
import com.ss.android.ugc.aweme.search.components.filter.FilterViewModel;
import com.ss.android.ugc.aweme.search.components.filter.mob.BaseFilterMobEvent;
import com.ss.android.ugc.aweme.search.components.filter.mob.ChooseSearchFilterWord;
import com.ss.android.ugc.aweme.search.components.filter.mob.SearchFilterWordShowMobEvent;
import com.ss.android.ugc.aweme.search.components.filter.mob.TrendingWordsClickMobEvent;
import com.ss.android.ugc.aweme.search.components.filter.mob.TrendingWordsShowMobEvent;
import com.ss.android.ugc.aweme.search.ecommerce.api.EcommerceService;
import com.ss.android.ugc.aweme.search.filter.component.FilterPriceReversibleView;
import com.ss.android.ugc.aweme.search.filter.component.FilterPriceView;
import com.ss.android.ugc.aweme.search.filter.component.board.BaseBoardTextView;
import com.ss.android.ugc.aweme.search.filter.coupon.FilterDropdownPanelViewNoButton;
import com.ss.android.ugc.aweme.search.filter.good.GoodDropdownPanelView;
import com.ss.android.ugc.aweme.search.filter.good.GoodFilterBoardView;
import com.ss.android.ugc.aweme.search.filter.good.GoodFilterLeftSubView;
import com.ss.android.ugc.aweme.search.filter.good.GoodFilterSingleSelectView;
import com.ss.android.ugc.aweme.search.filter.good.GoodFilterTextView;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import com.ss.android.ugc.aweme.search.model.SearchResultParam;
import com.ss.android.ugc.aweme.search.model.commodity.CommodityResultParam;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0gtO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1187270gtO {
    public static final Map<String, InterfaceC1187200gtH> LIZ = MapsKt__MapsKt.mapOf(new Pair("c_default", new InterfaceC1187200gtH() { // from class: X.0guZ
        @Override // X.InterfaceC1187200gtH
        public final AbstractViewOnClickListenerC1187620gtx LIZ(ViewGroup parent) {
            Intrinsics.checkNotNullParameter(parent, "parent");
            return GoodFilterTextView.Companion.LIZ(parent);
        }
    }), new Pair("c_default_remix", new InterfaceC1187200gtH() { // from class: X.0gtS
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
            final View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.in1);
            final LinearLayout linearLayout = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.inx);
            final TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.iog);
            final TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.in2);
            final SmartImageView smartImageView = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.in0);
            final FilterCornerBg filterCornerBg = (FilterCornerBg) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.inw);
            final TextView textView3 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.in3);
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            return new GoodFilterTextView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, linearLayout, smartImageView, textView, textView2, filterCornerBg, textView3) { // from class: X.0gty
                public static final /* synthetic */ int w = 0;
                public final TextView u;
                public final TextView v;

                @Override // com.ss.android.ugc.aweme.search.filter.good.GoodFilterTextView, X.C1187580gtt, com.ss.android.ugc.aweme.discover.model.commodity.select.BaseSelectItemView
                public final void LJIIJ(RenderItem renderItem) {
                    Float fValueOf;
                    String defaultBorderColor;
                    String defaultTailTextColor;
                    String defaultTextColor;
                    String defaultHeadTextColor;
                    IconStruct defaultTextIcon;
                    String selectedBorderColor;
                    String selectedTailTextColor;
                    String selectedTextColor;
                    String selectedHeadTextColor;
                    IconStruct selectedTextIcon;
                    String pattern;
                    String textSize;
                    String textSize2;
                    String textSize3;
                    String defaultTailTextColor2;
                    String defaultTextColor2;
                    String defaultHeadTextColor2;
                    Intrinsics.checkNotNullParameter(renderItem, "renderItem");
                    super.LJIIJ(renderItem);
                    TextView textView4 = this.u;
                    if (textView4 != null) {
                        LJJIII(textView4, renderItem.getHeadText());
                    }
                    TextView textView5 = this.k;
                    boolean z = true;
                    if (textView5 != null) {
                        LJJ(textView5, true);
                    }
                    TextView textView6 = this.k;
                    if (textView6 != null) {
                        LJJIII(textView6, renderItem.getText());
                    }
                    TextView textView7 = this.v;
                    if (textView7 != null) {
                        LJJ(textView7, true);
                    }
                    TextView textView8 = this.v;
                    if (textView8 != null) {
                        LJJIII(textView8, renderItem.getTailText());
                    }
                    TextView textView9 = this.u;
                    String defaultBgColor = null;
                    if (textView9 != null) {
                        StyleItem styleItem = renderItem.getStyleItem();
                        if (styleItem != null) {
                            defaultHeadTextColor2 = styleItem.getDefaultHeadTextColor();
                        } else {
                            defaultHeadTextColor2 = null;
                        }
                        AbstractViewOnClickListenerC1187620gtx.LJJIIJ(this, textView9, defaultHeadTextColor2);
                    }
                    TextView textView10 = this.k;
                    if (textView10 != null) {
                        StyleItem styleItem2 = renderItem.getStyleItem();
                        if (styleItem2 != null) {
                            defaultTextColor2 = styleItem2.getDefaultTextColor();
                        } else {
                            defaultTextColor2 = null;
                        }
                        AbstractViewOnClickListenerC1187620gtx.LJJIIJ(this, textView10, defaultTextColor2);
                    }
                    TextView textView11 = this.v;
                    if (textView11 != null) {
                        StyleItem styleItem3 = renderItem.getStyleItem();
                        if (styleItem3 != null) {
                            defaultTailTextColor2 = styleItem3.getDefaultTailTextColor();
                        } else {
                            defaultTailTextColor2 = null;
                        }
                        AbstractViewOnClickListenerC1187620gtx.LJJIIJ(this, textView11, defaultTailTextColor2);
                    }
                    TextView textView12 = this.u;
                    if (textView12 != null) {
                        StyleItem styleItem4 = renderItem.getStyleItem();
                        if (styleItem4 != null) {
                            textSize3 = styleItem4.getTextSize();
                        } else {
                            textSize3 = null;
                        }
                        AbstractViewOnClickListenerC1187620gtx.LJJIIJZLJL(textView12, textSize3);
                    }
                    TextView textView13 = this.k;
                    if (textView13 != null) {
                        StyleItem styleItem5 = renderItem.getStyleItem();
                        if (styleItem5 != null) {
                            textSize2 = styleItem5.getTextSize();
                        } else {
                            textSize2 = null;
                        }
                        AbstractViewOnClickListenerC1187620gtx.LJJIIJZLJL(textView13, textSize2);
                    }
                    TextView textView14 = this.v;
                    if (textView14 != null) {
                        StyleItem styleItem6 = renderItem.getStyleItem();
                        if (styleItem6 != null) {
                            textSize = styleItem6.getTextSize();
                        } else {
                            textSize = null;
                        }
                        AbstractViewOnClickListenerC1187620gtx.LJJIIJZLJL(textView14, textSize);
                    }
                    TextView textView15 = this.u;
                    if (textView15 != null) {
                        AbstractViewOnClickListenerC1187620gtx.LJJIFFI(this, textView15, Integer.valueOf(DuxUnitExtensionKt.dp2px(2)));
                    }
                    FilterCornerBg filterCornerBg2 = this.l;
                    if (filterCornerBg2 != null) {
                        filterCornerBg2.setBorderWidth(1.0f);
                    }
                    StyleItem styleItem7 = renderItem.getStyleItem();
                    if (styleItem7 != null && (pattern = styleItem7.getPattern()) != null) {
                        fValueOf = Float.valueOf(Float.parseFloat(pattern));
                    } else {
                        fValueOf = null;
                    }
                    if (fValueOf != null && fValueOf.floatValue() > 0.0f) {
                        FilterCornerBg filterCornerBg3 = this.l;
                        if (filterCornerBg3 != null) {
                            FilterViewModel filterViewModel = this.b;
                            if (filterViewModel == null || !filterViewModel.C) {
                                EcommerceService.LIZ.getClass();
                                EcommerceService ecommerceServiceLIZIZ = C895310Yxa.LIZIZ();
                                if (ecommerceServiceLIZIZ == null || !ecommerceServiceLIZIZ.fromPhotoSearch(this.a.getContext())) {
                                    z = false;
                                }
                            }
                            filterCornerBg3.setFromCommodity(z);
                        }
                        FilterCornerBg filterCornerBg4 = this.l;
                        if (filterCornerBg4 != null) {
                            filterCornerBg4.setTopRadius(DuxUnitExtensionKt.dp2px(fValueOf.floatValue()));
                        }
                        FilterCornerBg filterCornerBg5 = this.l;
                        if (filterCornerBg5 != null) {
                            filterCornerBg5.setBottomRadius(DuxUnitExtensionKt.dp2px(fValueOf.floatValue()));
                        }
                    }
                    if (LIZIZ() && !LIZLLL()) {
                        TextView textView16 = this.u;
                        if (textView16 != null) {
                            LJJIII(textView16, renderItem.getSelectedHeadText());
                        }
                        TextView textView17 = this.u;
                        if (textView17 != null) {
                            textView17.setTypeface(Typeface.DEFAULT_BOLD);
                        }
                        TextView textView18 = this.v;
                        if (textView18 != null) {
                            textView18.setTypeface(Typeface.DEFAULT_BOLD);
                        }
                        SmartImageView smartImageView2 = this.i;
                        if (smartImageView2 != null) {
                            StyleItem styleItem8 = renderItem.getStyleItem();
                            if (styleItem8 != null) {
                                selectedTextIcon = styleItem8.getSelectedTextIcon();
                            } else {
                                selectedTextIcon = null;
                            }
                            LJJI(smartImageView2, selectedTextIcon);
                        }
                        TextView textView19 = this.u;
                        if (textView19 != null) {
                            StyleItem styleItem9 = renderItem.getStyleItem();
                            if (styleItem9 != null) {
                                selectedHeadTextColor = styleItem9.getSelectedHeadTextColor();
                            } else {
                                selectedHeadTextColor = null;
                            }
                            AbstractViewOnClickListenerC1187620gtx.LJJIIJ(this, textView19, selectedHeadTextColor);
                        }
                        TextView textView20 = this.k;
                        if (textView20 != null) {
                            StyleItem styleItem10 = renderItem.getStyleItem();
                            if (styleItem10 != null) {
                                selectedTextColor = styleItem10.getSelectedTextColor();
                            } else {
                                selectedTextColor = null;
                            }
                            AbstractViewOnClickListenerC1187620gtx.LJJIIJ(this, textView20, selectedTextColor);
                        }
                        TextView textView21 = this.v;
                        if (textView21 != null) {
                            StyleItem styleItem11 = renderItem.getStyleItem();
                            if (styleItem11 != null) {
                                selectedTailTextColor = styleItem11.getSelectedTailTextColor();
                            } else {
                                selectedTailTextColor = null;
                            }
                            AbstractViewOnClickListenerC1187620gtx.LJJIIJ(this, textView21, selectedTailTextColor);
                        }
                        FilterCornerBg filterCornerBg6 = this.l;
                        if (filterCornerBg6 != null) {
                            Context context = this.a.getContext();
                            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                            StyleItem styleItem12 = renderItem.getStyleItem();
                            if (styleItem12 != null) {
                                selectedBorderColor = styleItem12.getSelectedBorderColor();
                            } else {
                                selectedBorderColor = null;
                            }
                            int iLIZ = C1187100gt7.LIZ(R.color.__res_0x7f060156, context, renderItem.getUiMode(), selectedBorderColor);
                            Context context2 = this.a.getContext();
                            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                            StyleItem styleItem13 = renderItem.getStyleItem();
                            if (styleItem13 != null) {
                                defaultBgColor = styleItem13.getSelectedBgColor();
                            }
                            FilterCornerBg.LIZIZ(filterCornerBg6, iLIZ, C1187100gt7.LIZ(R.color.transparent, context2, renderItem.getUiMode(), defaultBgColor));
                        }
                    } else {
                        TextView textView22 = this.v;
                        if (textView22 != null) {
                            textView22.setTypeface(Typeface.DEFAULT);
                        }
                        TextView textView23 = this.u;
                        if (textView23 != null) {
                            textView23.setTypeface(Typeface.DEFAULT);
                        }
                        SmartImageView smartImageView3 = this.i;
                        if (smartImageView3 != null) {
                            StyleItem styleItem14 = renderItem.getStyleItem();
                            if (styleItem14 != null) {
                                defaultTextIcon = styleItem14.getDefaultTextIcon();
                            } else {
                                defaultTextIcon = null;
                            }
                            LJJI(smartImageView3, defaultTextIcon);
                        }
                        TextView textView24 = this.u;
                        if (textView24 != null) {
                            StyleItem styleItem15 = renderItem.getStyleItem();
                            if (styleItem15 != null) {
                                defaultHeadTextColor = styleItem15.getDefaultHeadTextColor();
                            } else {
                                defaultHeadTextColor = null;
                            }
                            AbstractViewOnClickListenerC1187620gtx.LJJIIJ(this, textView24, defaultHeadTextColor);
                        }
                        TextView textView25 = this.k;
                        if (textView25 != null) {
                            StyleItem styleItem16 = renderItem.getStyleItem();
                            if (styleItem16 != null) {
                                defaultTextColor = styleItem16.getDefaultTextColor();
                            } else {
                                defaultTextColor = null;
                            }
                            AbstractViewOnClickListenerC1187620gtx.LJJIIJ(this, textView25, defaultTextColor);
                        }
                        TextView textView26 = this.v;
                        if (textView26 != null) {
                            StyleItem styleItem17 = renderItem.getStyleItem();
                            if (styleItem17 != null) {
                                defaultTailTextColor = styleItem17.getDefaultTailTextColor();
                            } else {
                                defaultTailTextColor = null;
                            }
                            AbstractViewOnClickListenerC1187620gtx.LJJIIJ(this, textView26, defaultTailTextColor);
                        }
                        FilterCornerBg filterCornerBg7 = this.l;
                        if (filterCornerBg7 != null) {
                            Context context3 = this.a.getContext();
                            Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
                            StyleItem styleItem18 = renderItem.getStyleItem();
                            if (styleItem18 != null) {
                                defaultBorderColor = styleItem18.getDefaultBorderColor();
                            } else {
                                defaultBorderColor = null;
                            }
                            int iLIZ2 = C1187100gt7.LIZ(R.color.__res_0x7f060156, context3, renderItem.getUiMode(), defaultBorderColor);
                            Context context4 = this.a.getContext();
                            Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
                            StyleItem styleItem19 = renderItem.getStyleItem();
                            if (styleItem19 != null) {
                                defaultBgColor = styleItem19.getDefaultBgColor();
                            }
                            FilterCornerBg.LIZIZ(filterCornerBg7, iLIZ2, C1187100gt7.LIZ(R.color.transparent, context4, renderItem.getUiMode(), defaultBgColor));
                        }
                    }
                    StyleItem styleItem20 = renderItem.getStyleItem();
                    if (styleItem20 != null && styleItem20.getSelectedTextIcon() != null) {
                        TextView textView27 = this.k;
                        if (textView27 != null) {
                            LJJ(textView27, false);
                        }
                        TextView textView28 = this.u;
                        if (textView28 != null) {
                            AbstractViewOnClickListenerC1187620gtx.LJJIFFI(this, textView28, 0);
                        }
                    }
                    TextView textView29 = this.k;
                    if (textView29 != null) {
                        textView29.setTypeface(Typeface.DEFAULT_BOLD);
                    }
                }

                @Override // com.ss.android.ugc.aweme.search.filter.good.GoodFilterTextView, X.C1187580gtt, X.AbstractViewOnClickListenerC1187620gtx
                public final void LJIJJLI(FilterViewModel viewModel, RenderItem renderItem) {
                    Intrinsics.checkNotNullParameter(viewModel, "viewModel");
                    Intrinsics.checkNotNullParameter(renderItem, "renderItem");
                    super.LJIJJLI(viewModel, renderItem);
                    this.c = false;
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, linearLayout, null, smartImageView, null, textView2, filterCornerBg);
                    Intrinsics.checkNotNullParameter(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "root");
                    this.u = textView;
                    this.v = textView3;
                }
            };
        }
    }), new Pair("c_select_board", new InterfaceC1187200gtH() { // from class: X.0gsN
        @Override // X.InterfaceC1187200gtH
        public final AbstractViewOnClickListenerC1187620gtx LIZ(ViewGroup parent) throws Throwable {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
            Intrinsics.checkNotNullParameter(parent, "parent");
            if (C877120YMh.LIZ) {
                ISearchBusinessService.LIZ.getClass();
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = C877210YMq.LIZ().LJJJJJ(R.layout.__res_0x7f0d2fda, parent);
            } else {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d2fda, parent, false);
            }
            TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.inq);
            SmartImageView smartImageView = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.ino);
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
            Intrinsics.checkNotNull(smartImageView);
            Intrinsics.checkNotNull(textView);
            return new GoodFilterBoardView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, smartImageView, textView);
        }
    }), new Pair("c_vertical_line", new InterfaceC1187200gtH() { // from class: X.0gt5
        @Override // X.InterfaceC1187200gtH
        public final AbstractViewOnClickListenerC1187620gtx LIZ(ViewGroup parent) {
            Intrinsics.checkNotNullParameter(parent, "parent");
            View view = new View(parent.getContext());
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, new ViewGroup.LayoutParams(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, (float) 0.5d, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 16, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))));
            view.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(parent.getContext().getResources(), R.color.__res_0x7f0600f2));
            view.setImportantForAccessibility(2);
            SmartImageView smartImageView = new SmartImageView(parent.getContext());
            LinearLayout linearLayout = new LinearLayout(parent.getContext());
            linearLayout.setGravity(16);
            linearLayout.addView(view);
            linearLayout.addView(smartImageView);
            return new C1187060gt3(linearLayout, view, smartImageView);
        }
    }), new Pair("c_dropdown_with_default_select", new InterfaceC1187200gtH() { // from class: X.0gtT
        @Override // X.InterfaceC1187200gtH
        public final AbstractViewOnClickListenerC1187620gtx LIZ(ViewGroup parent) throws Throwable {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
            Intrinsics.checkNotNullParameter(parent, "parent");
            if (C877120YMh.LIZ) {
                ISearchBusinessService.LIZ.getClass();
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = C877210YMq.LIZ().LJJJJJ(R.layout.__res_0x7f0d2fe3, parent);
            } else {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d2fe3, parent, false);
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.in1);
            TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.in2);
            SmartImageView smartImageView = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.in0);
            DuxImageView duxImageView = (DuxImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.inz);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.inw).setVisibility(8);
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            return new GoodFilterSingleSelectView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, smartImageView, textView, duxImageView);
        }
    }), new Pair("c_price_sort_with_arrow", new InterfaceC1187200gtH() { // from class: X.0gtU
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
            return new FilterPriceView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, linearLayout, smartImageView, smartImageView2, textView, filterCornerBg);
        }
    }), new Pair("c_price_sort_support_counter_select", new InterfaceC1187200gtH() { // from class: X.0gtV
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
            return new FilterPriceReversibleView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, linearLayout, smartImageView, smartImageView2, textView, filterCornerBg);
        }
    }), new Pair("c_column_switch", new InterfaceC1187200gtH() { // from class: X.0gsW
        @Override // X.InterfaceC1187200gtH
        public final AbstractViewOnClickListenerC1187620gtx LIZ(ViewGroup parent) {
            Intrinsics.checkNotNullParameter(parent, "parent");
            FrameLayout frameLayout = new FrameLayout(parent.getContext());
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout, new FrameLayout.LayoutParams(-2, -2));
            SmartImageView smartImageView = new SmartImageView(parent.getContext());
            float f = 20;
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            layoutParams.gravity = 17;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(smartImageView, layoutParams);
            smartImageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
            frameLayout.addView(smartImageView);
            return new C1186700gsT(frameLayout, smartImageView);
        }
    }), new Pair("c_dropdown", new InterfaceC1187200gtH() { // from class: X.0gtQ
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
            Intrinsics.checkNotNull(linearLayout);
            GoodDropdownPanelView goodDropdownPanelView = new GoodDropdownPanelView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, linearLayout, smartImageView, smartImageView2, textView, filterCornerBg);
            goodDropdownPanelView.n = (int) C938603ev.LIZ(105);
            return goodDropdownPanelView;
        }
    }), new Pair("c_dropdown_no_button", new InterfaceC1187200gtH() { // from class: X.0gtP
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
            Intrinsics.checkNotNull(linearLayout);
            FilterDropdownPanelViewNoButton filterDropdownPanelViewNoButton = new FilterDropdownPanelViewNoButton(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, linearLayout, smartImageView, smartImageView2, textView, filterCornerBg);
            filterDropdownPanelViewNoButton.n = (int) C938603ev.LIZ(105);
            return filterDropdownPanelViewNoButton;
        }
    }), new Pair("c_dropdown_in_select_board", new InterfaceC1187200gtH() { // from class: X.0gtM
        @Override // X.InterfaceC1187200gtH
        public final AbstractViewOnClickListenerC1187620gtx LIZ(ViewGroup parent) throws Throwable {
            Intrinsics.checkNotNullParameter(parent, "parent");
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d2fae, parent, false);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
            C1187230gtK c1187230gtK = new C1187230gtK(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
            WeakReference<Context> weakReference = C879860YWv.LIZ;
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c1187230gtK.a, R.id.gki);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
            C879860YWv.LIZIZ(R.color.TextPrimary, (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c1187230gtK.a, R.id.gkh);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
            C879860YWv.LIZIZ(R.color.TextSecondary, (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2);
            return c1187230gtK;
        }
    }), new Pair("c_single_text_in_select_board", new InterfaceC1187200gtH() { // from class: X.0gta
        @Override // X.InterfaceC1187200gtH
        public final AbstractViewOnClickListenerC1187620gtx LIZ(ViewGroup parent) {
            Intrinsics.checkNotNullParameter(parent, "parent");
            Context context = parent.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            final BaseBoardTextView baseBoardTextView = new BaseBoardTextView(context, null, 6);
            return new AbstractC1186690gsS(baseBoardTextView) { // from class: X.0gtq
                public static final /* synthetic */ int g = 0;
                public boolean f;

                @Override // com.ss.android.ugc.aweme.discover.model.commodity.select.BaseSelectItemView
                public final void LJI() throws JSONException {
                    SearchResultParam searchResultParamI0;
                    String strW0;
                    InterfaceC1186810gse interfaceC1186810gse;
                    InterfaceC1188230guw mob;
                    String strW02;
                    String str;
                    List<JSONObject> listEmptyList;
                    SelectStatusHelper selectStatusHelper;
                    String text;
                    InterfaceC1186810gse interfaceC1186810gse2;
                    InterfaceC1188230guw mob2;
                    InterfaceC1186810gse interfaceC1186810gse3;
                    InterfaceC1188230guw mob3;
                    InterfaceC1186810gse interfaceC1186810gse4;
                    InterfaceC1188230guw mob4;
                    FilterViewModel filterViewModel = this.b;
                    Map<String, Object> logInfo = null;
                    if (filterViewModel != null && (interfaceC1186810gse4 = filterViewModel.p) != null && (mob4 = interfaceC1186810gse4.getMob()) != null) {
                        searchResultParamI0 = mob4.i0();
                    } else {
                        searchResultParamI0 = null;
                    }
                    RenderItem renderItemLIZ = LIZ();
                    if (renderItemLIZ == null) {
                        return;
                    }
                    BaseFilterMobEvent chooseSearchFilterWord = new ChooseSearchFilterWord();
                    FilterViewModel filterViewModel2 = this.b;
                    if (filterViewModel2 != null && (interfaceC1186810gse3 = filterViewModel2.p) != null && (mob3 = interfaceC1186810gse3.getMob()) != null && Intrinsics.areEqual(mob3.d0(), Boolean.TRUE)) {
                        strW0 = LJJJIL().LJIIL;
                    } else {
                        FilterViewModel filterViewModel3 = this.b;
                        if (filterViewModel3 != null && (interfaceC1186810gse = filterViewModel3.p) != null && (mob = interfaceC1186810gse.getMob()) != null) {
                            strW0 = mob.w0();
                        } else {
                            strW0 = null;
                        }
                    }
                    chooseSearchFilterWord.LJJIIZ(strW0);
                    FilterViewModel filterViewModel4 = this.b;
                    if (filterViewModel4 != null && (interfaceC1186810gse2 = filterViewModel4.p) != null && (mob2 = interfaceC1186810gse2.getMob()) != null) {
                        strW02 = mob2.w0();
                    } else {
                        strW02 = null;
                    }
                    chooseSearchFilterWord.LJJII(strW02);
                    chooseSearchFilterWord.LJJIIJZLJL(C1176270gbe.LJIIZILJ);
                    Context context2 = this.a.getContext();
                    Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                    LJJIIZI(chooseSearchFilterWord, searchResultParamI0, context2);
                    chooseSearchFilterWord.LJIL(renderItemLIZ.getFilterLogParams());
                    chooseSearchFilterWord.LJJI(renderItemLIZ.getFilterOptionRank());
                    chooseSearchFilterWord.LJJIFFI(renderItemLIZ.getFilterOptionRow());
                    String str2 = "selected";
                    if (LIZIZ()) {
                        str = "selected";
                    } else {
                        str = "unchecked";
                    }
                    chooseSearchFilterWord.LJIJJLI("status", str);
                    Intrinsics.checkNotNull(chooseSearchFilterWord, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.components.filter.mob.BaseFilterMobEvent");
                    chooseSearchFilterWord.post();
                    String groupId = renderItemLIZ.getGroupId();
                    if (groupId != null && StringExtKt.isNotNullOrEmpty(groupId)) {
                        TrendingWordsClickMobEvent trendingWordsClickMobEvent = new TrendingWordsClickMobEvent();
                        trendingWordsClickMobEvent.LJJIIZ(LJJJIL().LJIIL);
                        trendingWordsClickMobEvent.LJJIII(renderItemLIZ.getImprId());
                        trendingWordsClickMobEvent.LJJIJL(renderItemLIZ.getQueryId());
                        trendingWordsClickMobEvent.LJJJ("filter_search_words_panel");
                        Context context3 = this.a.getContext();
                        Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
                        LJJIIZI(trendingWordsClickMobEvent, searchResultParamI0, context3);
                        trendingWordsClickMobEvent.LJJIJLIJ(LJJJIL().LJFF);
                        trendingWordsClickMobEvent.LJJIJIIJI(LJJJIL().LJJLIIIJJI);
                        trendingWordsClickMobEvent.LJJIJIL(renderItemLIZ.getGroupId());
                        trendingWordsClickMobEvent.LJJIL(renderItemLIZ.getText());
                        trendingWordsClickMobEvent.LJJIJ(renderItemLIZ.getFilterOptionRank());
                        RenderItem parentRenderItem = renderItemLIZ.getParentRenderItem();
                        if (parentRenderItem != null) {
                            text = parentRenderItem.getText();
                        } else {
                            text = null;
                        }
                        trendingWordsClickMobEvent.LJJIJIIJIL(text);
                        trendingWordsClickMobEvent.post();
                    }
                    RenderItem parentRenderItem2 = renderItemLIZ.getParentRenderItem();
                    if (parentRenderItem2 == null) {
                        return;
                    }
                    FilterViewModel filterViewModel5 = this.b;
                    if (filterViewModel5 == null || (selectStatusHelper = filterViewModel5.l) == null || (listEmptyList = selectStatusHelper.getWordListForMob(parentRenderItem2.getDataId(), null)) == null) {
                        listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                    }
                    GoodFilterTextView.Companion.EventOuterFilterClick eventOuterFilterClick = new GoodFilterTextView.Companion.EventOuterFilterClick();
                    ItemMobParam itemMobParamLJJJIL = LJJJIL();
                    this.a.getContext();
                    C1187600gtv.LIZ(eventOuterFilterClick, itemMobParamLJJJIL, parentRenderItem2, this.b);
                    BusinessItem businessItem = parentRenderItem2.getBusinessItem();
                    if (businessItem != null) {
                        logInfo = businessItem.getLogInfo();
                    }
                    eventOuterFilterClick.LJJ(logInfo, false);
                    eventOuterFilterClick.LJLLI(ProfileManager.VERSION);
                    eventOuterFilterClick.LJLL(listEmptyList.toString());
                    if (listEmptyList.isEmpty()) {
                        str2 = "unchecked";
                    }
                    eventOuterFilterClick.LJLLL(str2);
                    eventOuterFilterClick.post();
                }

                @Override // com.ss.android.ugc.aweme.discover.model.commodity.select.BaseSelectItemView
                public final void LJII() throws JSONException {
                    SearchResultParam searchResultParamI0;
                    String strW0;
                    InterfaceC1186810gse interfaceC1186810gse;
                    InterfaceC1188230guw mob;
                    String strW02;
                    InterfaceC1186810gse interfaceC1186810gse2;
                    InterfaceC1188230guw mob2;
                    InterfaceC1186810gse interfaceC1186810gse3;
                    InterfaceC1188230guw mob3;
                    InterfaceC1186810gse interfaceC1186810gse4;
                    InterfaceC1188230guw mob4;
                    if (this.f) {
                        return;
                    }
                    FilterViewModel filterViewModel = this.b;
                    String text = null;
                    if (filterViewModel != null && (interfaceC1186810gse4 = filterViewModel.p) != null && (mob4 = interfaceC1186810gse4.getMob()) != null) {
                        searchResultParamI0 = mob4.i0();
                    } else {
                        searchResultParamI0 = null;
                    }
                    RenderItem renderItemLIZ = LIZ();
                    if (renderItemLIZ == null) {
                        return;
                    }
                    BaseFilterMobEvent searchFilterWordShowMobEvent = new SearchFilterWordShowMobEvent();
                    FilterViewModel filterViewModel2 = this.b;
                    if (filterViewModel2 != null && (interfaceC1186810gse3 = filterViewModel2.p) != null && (mob3 = interfaceC1186810gse3.getMob()) != null && Intrinsics.areEqual(mob3.d0(), Boolean.TRUE)) {
                        strW0 = LJJJIL().LJIIL;
                    } else {
                        FilterViewModel filterViewModel3 = this.b;
                        if (filterViewModel3 != null && (interfaceC1186810gse = filterViewModel3.p) != null && (mob = interfaceC1186810gse.getMob()) != null) {
                            strW0 = mob.w0();
                        } else {
                            strW0 = null;
                        }
                    }
                    searchFilterWordShowMobEvent.LJJIIZ(strW0);
                    FilterViewModel filterViewModel4 = this.b;
                    if (filterViewModel4 != null && (interfaceC1186810gse2 = filterViewModel4.p) != null && (mob2 = interfaceC1186810gse2.getMob()) != null) {
                        strW02 = mob2.w0();
                    } else {
                        strW02 = null;
                    }
                    searchFilterWordShowMobEvent.LJJII(strW02);
                    searchFilterWordShowMobEvent.LJJIIJZLJL(C1176270gbe.LJIIZILJ);
                    Context context2 = this.a.getContext();
                    Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                    LJJIIZI(searchFilterWordShowMobEvent, searchResultParamI0, context2);
                    searchFilterWordShowMobEvent.LJIL(renderItemLIZ.getFilterLogParams());
                    searchFilterWordShowMobEvent.LJJI(renderItemLIZ.getFilterOptionRank());
                    searchFilterWordShowMobEvent.LJJIFFI(renderItemLIZ.getFilterOptionRow());
                    searchFilterWordShowMobEvent.post();
                    String groupId = renderItemLIZ.getGroupId();
                    if (groupId != null && StringExtKt.isNotNullOrEmpty(groupId)) {
                        TrendingWordsShowMobEvent trendingWordsShowMobEvent = new TrendingWordsShowMobEvent();
                        trendingWordsShowMobEvent.LJJIIZ(LJJJIL().LJIIL);
                        trendingWordsShowMobEvent.LJJIII(renderItemLIZ.getImprId());
                        trendingWordsShowMobEvent.LJJIJL(renderItemLIZ.getQueryId());
                        trendingWordsShowMobEvent.LJJJ("filter_search_words_panel");
                        Context context3 = this.a.getContext();
                        Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
                        LJJIIZI(trendingWordsShowMobEvent, searchResultParamI0, context3);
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
                    this.f = true;
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(baseBoardTextView);
                    Intrinsics.checkNotNullParameter(baseBoardTextView, "itemView");
                }

                @Override // X.AbstractC1186690gsS, X.AbstractViewOnClickListenerC1187620gtx, android.view.View.OnClickListener
                public final void onClick(View view) {
                    ViewEventTracker.onViewClick(view);
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        LJJIJIIJIL(this, view);
                    } else {
                        OperateMonitor.onClick(view, C1187550gtq.class.getName());
                        LJJIJIIJIL(this, view);
                    }
                }

                /* JADX WARN: Removed duplicated region for block: B:10:0x0025  */
                @Override // com.ss.android.ugc.aweme.discover.model.commodity.select.BaseSelectItemView
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void LJIIJ(com.ss.android.ugc.aweme.discover.model.commodity.select.RenderItem r10) {
                    /*
                        Method dump skipped, instructions count: 303
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C1187550gtq.LJIIJ(com.ss.android.ugc.aweme.discover.model.commodity.select.RenderItem):void");
                }

                @Override // X.AbstractViewOnClickListenerC1187620gtx
                public final void LJIJI(FilterViewModel viewModel, RenderItem renderItem) {
                    int iLIZIZ;
                    Intrinsics.checkNotNullParameter(viewModel, "viewModel");
                    Intrinsics.checkNotNullParameter(renderItem, "renderItem");
                    super.LJIJI(viewModel, renderItem);
                    View view = this.a;
                    if ((view instanceof BaseBoardTextView) && view != null) {
                        if (renderItem.getFilterBoardNewStyle()) {
                            view.setPadding(DuxUnitExtensionKt.dp2px(8), 0, DuxUnitExtensionKt.dp2px(8), 0);
                        } else {
                            view.setPadding(DuxUnitExtensionKt.dp2px(4), 0, DuxUnitExtensionKt.dp2px(4), 0);
                        }
                        if (this.d > 0 && renderItem.getFilterBoardNewStyle()) {
                            iLIZIZ = this.d;
                        } else {
                            iLIZIZ = (C14HI.LIZIZ(this.a.getContext(), null, null) - DuxUnitExtensionKt.dp2px(48)) / 3;
                        }
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, new LinearLayout.LayoutParams(iLIZIZ, DuxUnitExtensionKt.dp2px(36)));
                    }
                }

                public static void LJJIJIIJIL(C1187550gtq c1187550gtq, View view) {
                    BusinessItem businessItem;
                    InterfaceC1186810gse interfaceC1186810gse;
                    String strLIZ;
                    String strLIZIZ;
                    String strLIZ2;
                    String str;
                    RenderItem.FilterLogParams filterLogParams;
                    RenderItem.FilterLogParams filterLogParams2;
                    RenderItem.FilterLogParams filterLogParams3;
                    String dataId;
                    RenderItem renderItemLIZ = c1187550gtq.LIZ();
                    String simpleName = null;
                    if (renderItemLIZ != null) {
                        businessItem = renderItemLIZ.getBusinessItem();
                    } else {
                        businessItem = null;
                    }
                    if (businessItem == null) {
                        Context context2 = c1187550gtq.a.getContext();
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("businessItem 为空【");
                        RenderItem renderItemLIZ2 = c1187550gtq.LIZ();
                        if (renderItemLIZ2 != null) {
                            dataId = renderItemLIZ2.getDataId();
                        } else {
                            dataId = null;
                        }
                        sb.append(dataId);
                        sb.append((char) 12305);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(Toast.makeText(context2, StringBuilderCache.release(sb), 0));
                    } else {
                        if (c1187550gtq.LIZIZ()) {
                            c1187550gtq.LJIILLIIL();
                        } else {
                            c1187550gtq.LJIIJJI();
                        }
                        c1187550gtq.LJI();
                        FilterViewModel filterViewModel = c1187550gtq.b;
                        if (filterViewModel != null && (interfaceC1186810gse = filterViewModel.p) != null) {
                            SearchResultParam searchResultParam = new SearchResultParam();
                            searchResultParam.scrollTo = "to_sort";
                            CommodityResultParam commodityResultParam = searchResultParam.getCommodityResultParam();
                            RenderItem renderItemLIZ3 = c1187550gtq.LIZ();
                            if (renderItemLIZ3 != null && (filterLogParams3 = renderItemLIZ3.getFilterLogParams()) != null) {
                                strLIZ = filterLogParams3.LIZ();
                            } else {
                                strLIZ = null;
                            }
                            commodityResultParam.setFilterOption(strLIZ);
                            CommodityResultParam commodityResultParam2 = searchResultParam.getCommodityResultParam();
                            RenderItem renderItemLIZ4 = c1187550gtq.LIZ();
                            if (renderItemLIZ4 != null && (filterLogParams2 = renderItemLIZ4.getFilterLogParams()) != null) {
                                strLIZIZ = filterLogParams2.LIZIZ();
                            } else {
                                strLIZIZ = null;
                            }
                            commodityResultParam2.setFilterOptionId(strLIZIZ);
                            CommodityResultParam commodityResultParam3 = searchResultParam.getCommodityResultParam();
                            RenderItem renderItemLIZ5 = c1187550gtq.LIZ();
                            if (renderItemLIZ5 != null && (filterLogParams = renderItemLIZ5.getFilterLogParams()) != null) {
                                strLIZ2 = filterLogParams.LIZ();
                            } else {
                                strLIZ2 = null;
                            }
                            commodityResultParam3.setFilterOptionType(strLIZ2);
                            CommodityResultParam commodityResultParam4 = searchResultParam.getCommodityResultParam();
                            if (c1187550gtq.LIZIZ()) {
                                str = "selected";
                            } else {
                                str = "unchecked";
                            }
                            commodityResultParam4.setTabSearchType(str);
                            searchResultParam.getCommodityResultParam().setIsHidden(ProfileManager.VERSION);
                            interfaceC1186810gse.search(false, true, searchResultParam, false);
                        }
                    }
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ3 = v2.LIZ();
                            StringBuilder sb2 = new StringBuilder();
                            sb2.append(System.currentTimeMillis());
                            sb2.append(",2,");
                            sb2.append(c1187550gtq.toString());
                            sb2.append(',');
                            if (view != null) {
                                simpleName = view.getClass().getSimpleName();
                            }
                            sb2.append(simpleName);
                            sb2.append(',');
                            sb2.append(strLIZ3);
                            C0XNL.LIZJ.LIZ(sb2.toString());
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.fi.com3.boa.SingleLineTextComponent", "com_ss_android_ugc_aweme_search_filter_component_board_SingleLineTextComponent_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            };
        }
    }), new Pair("c_double_text_in_select_board", new InterfaceC1187200gtH() { // from class: X.0gtb
        @Override // X.InterfaceC1187200gtH
        public final AbstractViewOnClickListenerC1187620gtx LIZ(ViewGroup parent) {
            Intrinsics.checkNotNullParameter(parent, "parent");
            Context context = parent.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            final BaseBoardTextView baseBoardTextView = new BaseBoardTextView(context, null, 6);
            return new AbstractC1186690gsS(baseBoardTextView) { // from class: X.0gtr
                public static final /* synthetic */ int g = 0;
                public boolean f;

                @Override // com.ss.android.ugc.aweme.discover.model.commodity.select.BaseSelectItemView
                public final void LJI() throws JSONException {
                    SearchResultParam searchResultParamI0;
                    String strW0;
                    InterfaceC1186810gse interfaceC1186810gse;
                    InterfaceC1188230guw mob;
                    String strW02;
                    String str;
                    List<JSONObject> listEmptyList;
                    SelectStatusHelper selectStatusHelper;
                    String text;
                    InterfaceC1186810gse interfaceC1186810gse2;
                    InterfaceC1188230guw mob2;
                    InterfaceC1186810gse interfaceC1186810gse3;
                    InterfaceC1188230guw mob3;
                    InterfaceC1186810gse interfaceC1186810gse4;
                    InterfaceC1188230guw mob4;
                    FilterViewModel filterViewModel = this.b;
                    Map<String, Object> logInfo = null;
                    if (filterViewModel != null && (interfaceC1186810gse4 = filterViewModel.p) != null && (mob4 = interfaceC1186810gse4.getMob()) != null) {
                        searchResultParamI0 = mob4.i0();
                    } else {
                        searchResultParamI0 = null;
                    }
                    RenderItem renderItemLIZ = LIZ();
                    if (renderItemLIZ == null) {
                        return;
                    }
                    BaseFilterMobEvent chooseSearchFilterWord = new ChooseSearchFilterWord();
                    FilterViewModel filterViewModel2 = this.b;
                    if (filterViewModel2 != null && (interfaceC1186810gse3 = filterViewModel2.p) != null && (mob3 = interfaceC1186810gse3.getMob()) != null && Intrinsics.areEqual(mob3.d0(), Boolean.TRUE)) {
                        strW0 = LJJJIL().LJIIL;
                    } else {
                        FilterViewModel filterViewModel3 = this.b;
                        if (filterViewModel3 != null && (interfaceC1186810gse = filterViewModel3.p) != null && (mob = interfaceC1186810gse.getMob()) != null) {
                            strW0 = mob.w0();
                        } else {
                            strW0 = null;
                        }
                    }
                    chooseSearchFilterWord.LJJIIZ(strW0);
                    FilterViewModel filterViewModel4 = this.b;
                    if (filterViewModel4 != null && (interfaceC1186810gse2 = filterViewModel4.p) != null && (mob2 = interfaceC1186810gse2.getMob()) != null) {
                        strW02 = mob2.w0();
                    } else {
                        strW02 = null;
                    }
                    chooseSearchFilterWord.LJJII(strW02);
                    chooseSearchFilterWord.LJJIIJZLJL(C1176270gbe.LJIIZILJ);
                    Context context2 = this.a.getContext();
                    Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                    LJJIIZI(chooseSearchFilterWord, searchResultParamI0, context2);
                    chooseSearchFilterWord.LJIL(renderItemLIZ.getFilterLogParams());
                    chooseSearchFilterWord.LJJI(renderItemLIZ.getFilterOptionRank());
                    chooseSearchFilterWord.LJJIFFI(renderItemLIZ.getFilterOptionRow());
                    String str2 = "selected";
                    if (LIZIZ()) {
                        str = "selected";
                    } else {
                        str = "unchecked";
                    }
                    chooseSearchFilterWord.LJIJJLI("status", str);
                    Intrinsics.checkNotNull(chooseSearchFilterWord, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.components.filter.mob.BaseFilterMobEvent");
                    chooseSearchFilterWord.post();
                    String groupId = renderItemLIZ.getGroupId();
                    if (groupId != null && StringExtKt.isNotNullOrEmpty(groupId)) {
                        TrendingWordsClickMobEvent trendingWordsClickMobEvent = new TrendingWordsClickMobEvent();
                        trendingWordsClickMobEvent.LJJIIZ(LJJJIL().LJIIL);
                        trendingWordsClickMobEvent.LJJIII(renderItemLIZ.getImprId());
                        trendingWordsClickMobEvent.LJJIJL(renderItemLIZ.getQueryId());
                        trendingWordsClickMobEvent.LJJJ("filter_search_words_panel");
                        Context context3 = this.a.getContext();
                        Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
                        LJJIIZI(trendingWordsClickMobEvent, searchResultParamI0, context3);
                        trendingWordsClickMobEvent.LJJIJLIJ(LJJJIL().LJFF);
                        trendingWordsClickMobEvent.LJJIJIIJI(LJJJIL().LJJLIIIJJI);
                        trendingWordsClickMobEvent.LJJIJIL(renderItemLIZ.getGroupId());
                        trendingWordsClickMobEvent.LJJIL(renderItemLIZ.getText());
                        trendingWordsClickMobEvent.LJJIJ(renderItemLIZ.getFilterOptionRank());
                        RenderItem parentRenderItem = renderItemLIZ.getParentRenderItem();
                        if (parentRenderItem != null) {
                            text = parentRenderItem.getText();
                        } else {
                            text = null;
                        }
                        trendingWordsClickMobEvent.LJJIJIIJIL(text);
                        trendingWordsClickMobEvent.post();
                    }
                    RenderItem parentRenderItem2 = renderItemLIZ.getParentRenderItem();
                    if (parentRenderItem2 == null) {
                        return;
                    }
                    FilterViewModel filterViewModel5 = this.b;
                    if (filterViewModel5 == null || (selectStatusHelper = filterViewModel5.l) == null || (listEmptyList = selectStatusHelper.getWordListForMob(parentRenderItem2.getDataId(), null)) == null) {
                        listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                    }
                    GoodFilterTextView.Companion.EventOuterFilterClick eventOuterFilterClick = new GoodFilterTextView.Companion.EventOuterFilterClick();
                    ItemMobParam itemMobParamLJJJIL = LJJJIL();
                    this.a.getContext();
                    C1187600gtv.LIZ(eventOuterFilterClick, itemMobParamLJJJIL, parentRenderItem2, this.b);
                    BusinessItem businessItem = parentRenderItem2.getBusinessItem();
                    if (businessItem != null) {
                        logInfo = businessItem.getLogInfo();
                    }
                    eventOuterFilterClick.LJJ(logInfo, false);
                    eventOuterFilterClick.LJLLI(ProfileManager.VERSION);
                    eventOuterFilterClick.LJLL(listEmptyList.toString());
                    if (listEmptyList.isEmpty()) {
                        str2 = "unchecked";
                    }
                    eventOuterFilterClick.LJLLL(str2);
                    eventOuterFilterClick.post();
                }

                @Override // com.ss.android.ugc.aweme.discover.model.commodity.select.BaseSelectItemView
                public final void LJII() throws JSONException {
                    SearchResultParam searchResultParamI0;
                    String strW0;
                    InterfaceC1186810gse interfaceC1186810gse;
                    InterfaceC1188230guw mob;
                    String strW02;
                    InterfaceC1186810gse interfaceC1186810gse2;
                    InterfaceC1188230guw mob2;
                    InterfaceC1186810gse interfaceC1186810gse3;
                    InterfaceC1188230guw mob3;
                    InterfaceC1186810gse interfaceC1186810gse4;
                    InterfaceC1188230guw mob4;
                    if (this.f) {
                        return;
                    }
                    FilterViewModel filterViewModel = this.b;
                    String text = null;
                    if (filterViewModel != null && (interfaceC1186810gse4 = filterViewModel.p) != null && (mob4 = interfaceC1186810gse4.getMob()) != null) {
                        searchResultParamI0 = mob4.i0();
                    } else {
                        searchResultParamI0 = null;
                    }
                    RenderItem renderItemLIZ = LIZ();
                    if (renderItemLIZ == null) {
                        return;
                    }
                    BaseFilterMobEvent searchFilterWordShowMobEvent = new SearchFilterWordShowMobEvent();
                    FilterViewModel filterViewModel2 = this.b;
                    if (filterViewModel2 != null && (interfaceC1186810gse3 = filterViewModel2.p) != null && (mob3 = interfaceC1186810gse3.getMob()) != null && Intrinsics.areEqual(mob3.d0(), Boolean.TRUE)) {
                        strW0 = LJJJIL().LJIIL;
                    } else {
                        FilterViewModel filterViewModel3 = this.b;
                        if (filterViewModel3 != null && (interfaceC1186810gse = filterViewModel3.p) != null && (mob = interfaceC1186810gse.getMob()) != null) {
                            strW0 = mob.w0();
                        } else {
                            strW0 = null;
                        }
                    }
                    searchFilterWordShowMobEvent.LJJIIZ(strW0);
                    FilterViewModel filterViewModel4 = this.b;
                    if (filterViewModel4 != null && (interfaceC1186810gse2 = filterViewModel4.p) != null && (mob2 = interfaceC1186810gse2.getMob()) != null) {
                        strW02 = mob2.w0();
                    } else {
                        strW02 = null;
                    }
                    searchFilterWordShowMobEvent.LJJII(strW02);
                    searchFilterWordShowMobEvent.LJJIIJZLJL(C1176270gbe.LJIIZILJ);
                    Context context2 = this.a.getContext();
                    Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                    LJJIIZI(searchFilterWordShowMobEvent, searchResultParamI0, context2);
                    searchFilterWordShowMobEvent.LJJI(renderItemLIZ.getFilterOptionRank());
                    searchFilterWordShowMobEvent.LJJIFFI(renderItemLIZ.getFilterOptionRow());
                    searchFilterWordShowMobEvent.LJIL(renderItemLIZ.getFilterLogParams());
                    searchFilterWordShowMobEvent.post();
                    String groupId = renderItemLIZ.getGroupId();
                    if (groupId != null && StringExtKt.isNotNullOrEmpty(groupId)) {
                        TrendingWordsShowMobEvent trendingWordsShowMobEvent = new TrendingWordsShowMobEvent();
                        trendingWordsShowMobEvent.LJJIIZ(LJJJIL().LJIIL);
                        trendingWordsShowMobEvent.LJJIII(renderItemLIZ.getImprId());
                        trendingWordsShowMobEvent.LJJIJL(renderItemLIZ.getQueryId());
                        trendingWordsShowMobEvent.LJJJ("filter_search_words_panel");
                        Context context3 = this.a.getContext();
                        Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
                        LJJIIZI(trendingWordsShowMobEvent, searchResultParamI0, context3);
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
                    this.f = true;
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(baseBoardTextView);
                    Intrinsics.checkNotNullParameter(baseBoardTextView, "itemView");
                }

                @Override // X.AbstractC1186690gsS, X.AbstractViewOnClickListenerC1187620gtx, android.view.View.OnClickListener
                public final void onClick(View view) {
                    ViewEventTracker.onViewClick(view);
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        LJJIJIIJIL(this, view);
                    } else {
                        OperateMonitor.onClick(view, C1187560gtr.class.getName());
                        LJJIJIIJIL(this, view);
                    }
                }

                /* JADX WARN: Removed duplicated region for block: B:10:0x0025  */
                @Override // com.ss.android.ugc.aweme.discover.model.commodity.select.BaseSelectItemView
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void LJIIJ(com.ss.android.ugc.aweme.discover.model.commodity.select.RenderItem r10) {
                    /*
                        Method dump skipped, instructions count: 385
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C1187560gtr.LJIIJ(com.ss.android.ugc.aweme.discover.model.commodity.select.RenderItem):void");
                }

                @Override // X.AbstractViewOnClickListenerC1187620gtx
                public final void LJIJI(FilterViewModel viewModel, RenderItem renderItem) {
                    int iLIZIZ;
                    Intrinsics.checkNotNullParameter(viewModel, "viewModel");
                    Intrinsics.checkNotNullParameter(renderItem, "renderItem");
                    super.LJIJI(viewModel, renderItem);
                    View view = this.a;
                    if ((view instanceof BaseBoardTextView) && view != null) {
                        if (renderItem.getFilterBoardNewStyle()) {
                            view.setPadding(DuxUnitExtensionKt.dp2px(8), 0, DuxUnitExtensionKt.dp2px(8), 0);
                        } else {
                            view.setPadding(DuxUnitExtensionKt.dp2px(4), 0, DuxUnitExtensionKt.dp2px(4), 0);
                        }
                        if (this.d > 0 && renderItem.getFilterBoardNewStyle()) {
                            iLIZIZ = this.d;
                        } else {
                            iLIZIZ = (C14HI.LIZIZ(this.a.getContext(), null, null) - DuxUnitExtensionKt.dp2px(48)) / 3;
                        }
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, new LinearLayout.LayoutParams(iLIZIZ, DuxUnitExtensionKt.dp2px(44)));
                    }
                }

                public static void LJJIJIIJIL(C1187560gtr c1187560gtr, View view) {
                    BusinessItem businessItem;
                    InterfaceC1186810gse interfaceC1186810gse;
                    String strLIZ;
                    String strLIZIZ;
                    String filterOptionType;
                    String str;
                    RenderItem.FilterLogParams filterLogParams;
                    RenderItem.FilterLogParams filterLogParams2;
                    RenderItem.FilterLogParams filterLogParams3;
                    String dataId;
                    RenderItem renderItemLIZ = c1187560gtr.LIZ();
                    String simpleName = null;
                    if (renderItemLIZ != null) {
                        businessItem = renderItemLIZ.getBusinessItem();
                    } else {
                        businessItem = null;
                    }
                    if (businessItem == null) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("businessItem 为空【");
                        RenderItem renderItemLIZ2 = c1187560gtr.LIZ();
                        if (renderItemLIZ2 != null) {
                            dataId = renderItemLIZ2.getDataId();
                        } else {
                            dataId = null;
                        }
                        sb.append(dataId);
                        sb.append((char) 12305);
                        StringBuilderCache.release(sb);
                    } else {
                        if (c1187560gtr.LIZIZ()) {
                            c1187560gtr.LJIILLIIL();
                        } else {
                            c1187560gtr.LJIIJJI();
                        }
                        c1187560gtr.LJI();
                        FilterViewModel filterViewModel = c1187560gtr.b;
                        if (filterViewModel != null && (interfaceC1186810gse = filterViewModel.p) != null) {
                            SearchResultParam searchResultParam = new SearchResultParam();
                            searchResultParam.scrollTo = "to_sort";
                            CommodityResultParam commodityResultParam = searchResultParam.getCommodityResultParam();
                            RenderItem renderItemLIZ3 = c1187560gtr.LIZ();
                            if (renderItemLIZ3 != null && (filterLogParams3 = renderItemLIZ3.getFilterLogParams()) != null) {
                                strLIZ = filterLogParams3.LIZ();
                            } else {
                                strLIZ = null;
                            }
                            commodityResultParam.setFilterOption(strLIZ);
                            CommodityResultParam commodityResultParam2 = searchResultParam.getCommodityResultParam();
                            RenderItem renderItemLIZ4 = c1187560gtr.LIZ();
                            if (renderItemLIZ4 != null && (filterLogParams2 = renderItemLIZ4.getFilterLogParams()) != null) {
                                strLIZIZ = filterLogParams2.LIZIZ();
                            } else {
                                strLIZIZ = null;
                            }
                            commodityResultParam2.setFilterOptionId(strLIZIZ);
                            CommodityResultParam commodityResultParam3 = searchResultParam.getCommodityResultParam();
                            RenderItem renderItemLIZ5 = c1187560gtr.LIZ();
                            if (renderItemLIZ5 != null && (filterLogParams = renderItemLIZ5.getFilterLogParams()) != null) {
                                filterOptionType = filterLogParams.getFilterOptionType();
                            } else {
                                filterOptionType = null;
                            }
                            commodityResultParam3.setFilterOptionType(filterOptionType);
                            CommodityResultParam commodityResultParam4 = searchResultParam.getCommodityResultParam();
                            if (c1187560gtr.LIZIZ()) {
                                str = "selected";
                            } else {
                                str = "unchecked";
                            }
                            commodityResultParam4.setTabSearchType(str);
                            searchResultParam.getCommodityResultParam().setIsHidden(ProfileManager.VERSION);
                            interfaceC1186810gse.search(false, true, searchResultParam, false);
                        }
                    }
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ2 = v2.LIZ();
                            StringBuilder sb2 = new StringBuilder();
                            sb2.append(System.currentTimeMillis());
                            sb2.append(",2,");
                            sb2.append(c1187560gtr.toString());
                            sb2.append(',');
                            if (view != null) {
                                simpleName = view.getClass().getSimpleName();
                            }
                            sb2.append(simpleName);
                            sb2.append(',');
                            sb2.append(strLIZ2);
                            C0XNL.LIZJ.LIZ(sb2.toString());
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.fi.com3.boa.DoubleLineTextComponent", "com_ss_android_ugc_aweme_search_filter_component_board_DoubleLineTextComponent_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            };
        }
    }), new Pair("c_interval_input", new InterfaceC1187200gtH() { // from class: X.0gtN
        @Override // X.InterfaceC1187200gtH
        public final AbstractViewOnClickListenerC1187620gtx LIZ(ViewGroup parent) throws Throwable {
            Intrinsics.checkNotNullParameter(parent, "parent");
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d2fdf, parent, false);
            TextView view = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.yyo);
            WeakReference<Context> weakReference = C879860YWv.LIZ;
            Intrinsics.checkNotNull(view);
            Intrinsics.checkNotNullParameter(view, "view");
            view.setBackgroundResource(R.drawable.__res_0x7f085508);
            C879860YWv.LIZIZ(R.color.TextPrimary, view);
            view.setHintTextColor(C879860YWv.LIZ(R.color.__res_0x7f060187));
            TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.hp8);
            Intrinsics.checkNotNull(textView);
            C879860YWv.LIZIZ(R.color.TextPrimary, textView);
            Intrinsics.checkNotNullParameter(textView, "textView");
            textView.setHintTextColor(C879860YWv.LIZ(R.color.__res_0x7f060187));
            textView.setBackgroundResource(R.drawable.__res_0x7f085508);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "apply(...)");
            return new C1187610gtw(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        }
    }), new Pair("c_tab_select", new InterfaceC1187200gtH() { // from class: X.0gtW
        @Override // X.InterfaceC1187200gtH
        public final AbstractViewOnClickListenerC1187620gtx LIZ(ViewGroup parent) throws Throwable {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
            Intrinsics.checkNotNullParameter(parent, "parent");
            if (C877120YMh.LIZ) {
                ISearchBusinessService.LIZ.getClass();
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = C877210YMq.LIZ().LJJJJJ(R.layout.__res_0x7f0d2f91, parent);
            } else {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d2f91, parent, false);
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.zuv);
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            return new C1187520gtn(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
        }
    }), new Pair("c_location", new InterfaceC1187200gtH() { // from class: X.0gtX
        @Override // X.InterfaceC1187200gtH
        public final AbstractViewOnClickListenerC1187620gtx LIZ(ViewGroup parent) throws Throwable {
            Intrinsics.checkNotNullParameter(parent, "parent");
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d2fe0, parent, false);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
            C1187590gtu c1187590gtu = new C1187590gtu(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
            WeakReference<Context> weakReference = C879860YWv.LIZ;
            BaseBoardTextView view = c1187590gtu.f;
            Intrinsics.checkNotNullParameter(view, "view");
            view.setBackgroundResource(R.drawable.__res_0x7f085508);
            return c1187590gtu;
        }
    }), new Pair("c_slide_filter", new InterfaceC1187200gtH() { // from class: X.0gtR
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
            final View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.in1);
            final LinearLayout linearLayout = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.inx);
            final SmartImageView smartImageView = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.iny);
            final TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.in2);
            final SmartImageView smartImageView2 = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.in0);
            final FilterCornerBg filterCornerBg = (FilterCornerBg) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.inw);
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            return new GoodFilterTextView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, linearLayout, smartImageView, smartImageView2, textView, filterCornerBg) { // from class: X.0gtp
                public static final /* synthetic */ int w = 0;
                public Boolean u;
                public boolean v;

                @Override // com.ss.android.ugc.aweme.search.filter.good.GoodFilterTextView, X.AbstractViewOnClickListenerC1187620gtx, com.ss.android.ugc.aweme.discover.model.commodity.select.BaseSelectItemView
                public final void onPutCachedPool() {
                    super.onPutCachedPool();
                    this.u = null;
                    this.v = true;
                }

                @Override // com.ss.android.ugc.aweme.search.filter.good.GoodFilterTextView, com.ss.android.ugc.aweme.discover.model.commodity.select.BaseSelectItemView
                public final void LJII() {
                    RenderItem renderItemLIZ;
                    Map<String, Object> logInfo;
                    if (this.s || (renderItemLIZ = LIZ()) == null) {
                        return;
                    }
                    int iLIZJ = LIZJ();
                    GoodFilterTextView.Companion.EventOuterFilterShow eventOuterFilterShow = new GoodFilterTextView.Companion.EventOuterFilterShow();
                    ItemMobParam itemMobParamLJJJIL = LJJJIL();
                    this.a.getContext();
                    C1187600gtv.LIZ(eventOuterFilterShow, itemMobParamLJJJIL, renderItemLIZ, this.b);
                    BusinessItem businessItem = renderItemLIZ.getBusinessItem();
                    if (businessItem != null) {
                        logInfo = businessItem.getLogInfo();
                    } else {
                        logInfo = null;
                    }
                    eventOuterFilterShow.LJJ(logInfo, false);
                    eventOuterFilterShow.LJLLILLLL(String.valueOf(iLIZJ));
                    eventOuterFilterShow.LJLLI("0");
                    eventOuterFilterShow.LJLJLLL(renderItemLIZ.getComponentType());
                    eventOuterFilterShow.post();
                    this.s = true;
                }

                @Override // com.ss.android.ugc.aweme.search.filter.good.GoodFilterTextView, X.C1187580gtt
                public final void LJJIJIIJIL() {
                    SelectStatusHelper selectStatusHelper;
                    String dataId;
                    String logText;
                    String str;
                    InterfaceC1186810gse interfaceC1186810gse;
                    List<RenderItem> childrenComponent;
                    RenderItem renderItem;
                    SelectItemStatus selectItemStatusLIZ;
                    SelectStatusHelper selectStatusHelper2;
                    SelectStatusHelper selectStatusHelper3;
                    RenderItem renderItemLIZ = LIZ();
                    if (renderItemLIZ == null) {
                        return;
                    }
                    Map<String, Object> logInfo = null;
                    if (LIZIZ()) {
                        RenderItem renderItemLIZ2 = LIZ();
                        if (renderItemLIZ2 != null && (childrenComponent = renderItemLIZ2.getChildrenComponent()) != null && (renderItem = childrenComponent.get(0)) != null) {
                            renderItem.setDefaultSelect(Boolean.TRUE);
                            FilterViewModel filterViewModel = this.b;
                            if (filterViewModel != null && (selectStatusHelper3 = filterViewModel.l) != null) {
                                selectItemStatusLIZ = selectStatusHelper3.LIZ(renderItem);
                            } else {
                                selectItemStatusLIZ = null;
                            }
                            renderItem.setCurrentStatus(selectItemStatusLIZ);
                            FilterViewModel filterViewModel2 = this.b;
                            if (filterViewModel2 != null && (selectStatusHelper2 = filterViewModel2.l) != null) {
                                selectStatusHelper2.LJIL(renderItem.getStatusPath(), renderItem.getCurrentStatus(), false);
                            }
                        }
                    } else {
                        FilterViewModel filterViewModel3 = this.b;
                        if (filterViewModel3 != null && (selectStatusHelper = filterViewModel3.l) != null) {
                            RenderItem renderItemLIZ3 = LIZ();
                            if (renderItemLIZ3 != null) {
                                dataId = renderItemLIZ3.getDataId();
                            } else {
                                dataId = null;
                            }
                            selectStatusHelper.LJIL(dataId, null, false);
                        }
                    }
                    FilterViewModel filterViewModel4 = this.b;
                    if (filterViewModel4 != null) {
                        filterViewModel4.b = LIZIZ();
                    }
                    Log log = Log.INSTANCE;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("国家补贴 点击发起搜索 hasSideBar ");
                    sb.append(this.b);
                    sb.append("?.hasSideBar");
                    log.d("ec_slide_filter", StringBuilderCache.release(sb));
                    BusinessItem businessItem = renderItemLIZ.getBusinessItem();
                    if (businessItem != null) {
                        logText = businessItem.getLogText();
                    } else {
                        logText = null;
                    }
                    int iLIZJ = LIZJ();
                    if (LIZIZ()) {
                        str = "selected";
                    } else {
                        str = "unchecked";
                    }
                    String componentType = renderItemLIZ.getComponentType();
                    GoodFilterTextView.Companion.EventOuterFilterClick eventOuterFilterClick = new GoodFilterTextView.Companion.EventOuterFilterClick();
                    ItemMobParam itemMobParamLJJJIL = LJJJIL();
                    this.a.getContext();
                    C1187600gtv.LIZ(eventOuterFilterClick, itemMobParamLJJJIL, renderItemLIZ, this.b);
                    BusinessItem businessItem2 = renderItemLIZ.getBusinessItem();
                    if (businessItem2 != null) {
                        logInfo = businessItem2.getLogInfo();
                    }
                    eventOuterFilterClick.LJJ(logInfo, false);
                    eventOuterFilterClick.LJLLILLLL(String.valueOf(iLIZJ));
                    eventOuterFilterClick.LJLLI("0");
                    eventOuterFilterClick.LJLJL(logText);
                    eventOuterFilterClick.LJLJLLL(componentType);
                    eventOuterFilterClick.LJLLL(str);
                    eventOuterFilterClick.post();
                    FilterViewModel filterViewModel5 = this.b;
                    if (filterViewModel5 != null && (interfaceC1186810gse = filterViewModel5.p) != null) {
                        SearchResultParam searchResultParam = new SearchResultParam();
                        searchResultParam.setEnterMethod("by_sort");
                        searchResultParam.getCommodityResultParam().setIsHidden("0");
                        searchResultParam.getCommodityResultParam().setFilterOptionType(renderItemLIZ.getComponentType());
                        searchResultParam.getCommodityResultParam().setFilterOption(logText);
                        searchResultParam.getCommodityResultParam().setFilterOptionId(renderItemLIZ.getDataId());
                        searchResultParam.getCommodityResultParam().setSortBy(renderItemLIZ.getText());
                        interfaceC1186810gse.search(true, false, searchResultParam, false);
                    }
                }

                @Override // com.ss.android.ugc.aweme.search.filter.good.GoodFilterTextView, X.C1187580gtt, X.AbstractC1186690gsS, X.AbstractViewOnClickListenerC1187620gtx, android.view.View.OnClickListener
                public final void onClick(View view) {
                    ViewEventTracker.onViewClick(view);
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        LJJJJJ(this, view);
                    } else {
                        OperateMonitor.onClick(view, C1187540gtp.class.getName());
                        LJJJJJ(this, view);
                    }
                }

                @Override // com.ss.android.ugc.aweme.search.filter.good.GoodFilterTextView, X.C1187580gtt, com.ss.android.ugc.aweme.discover.model.commodity.select.BaseSelectItemView
                public final void LJIIJ(RenderItem renderItem) {
                    List<RenderItem> childrenComponent;
                    List<SelectItemStatus> subSelectStatus;
                    Intrinsics.checkNotNullParameter(renderItem, "renderItem");
                    RenderItem renderItemLIZ = LIZ();
                    if (renderItemLIZ != null) {
                        renderItemLIZ.setRenderView(this);
                    }
                    if (!Intrinsics.areEqual(this.u, Boolean.valueOf(LIZIZ()))) {
                        this.u = Boolean.valueOf(LIZIZ());
                        Log.INSTANCE.d("ec_slide_filter", "国家补贴 渲染 renderUIView");
                        super.LJIIJ(renderItem);
                    }
                    RenderItem renderItemLIZ2 = LIZ();
                    int iIntValue = Integer.MIN_VALUE;
                    if (renderItemLIZ2 != null && (subSelectStatus = renderItemLIZ2.getSubSelectStatus()) != null) {
                        Iterator<T> it = subSelectStatus.iterator();
                        loop0: while (true) {
                            iIntValue = Integer.MIN_VALUE;
                            while (it.hasNext()) {
                                Integer position = ((SelectItemStatus) it.next()).getPosition();
                                if (position != null) {
                                    iIntValue = position.intValue();
                                }
                            }
                        }
                    }
                    RenderItem renderItemLIZ3 = LIZ();
                    if (renderItemLIZ3 != null && (childrenComponent = renderItemLIZ3.getChildrenComponent()) != null) {
                        for (RenderItem renderItem2 : childrenComponent) {
                            BaseSelectItemView renderView = renderItem2.getRenderView();
                            if (renderView != null) {
                                renderView.LJIIZILJ(iIntValue, renderItem2);
                            }
                        }
                    }
                }

                @Override // X.AbstractViewOnClickListenerC1187620gtx
                public final void LJIJI(FilterViewModel viewModel, RenderItem renderItem) {
                    Intrinsics.checkNotNullParameter(viewModel, "viewModel");
                    Intrinsics.checkNotNullParameter(renderItem, "renderItem");
                    super.LJIJI(viewModel, renderItem);
                    Log log = Log.INSTANCE;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("国家补贴 bind renderview ");
                    sb.append(hashCode());
                    sb.append(" renderItem ");
                    sb.append(renderItem.hashCode());
                    log.d("ec_slide_filter", StringBuilderCache.release(sb));
                }

                @Override // com.ss.android.ugc.aweme.search.filter.good.GoodFilterTextView, X.C1187580gtt, X.AbstractViewOnClickListenerC1187620gtx
                public final void LJIJJLI(FilterViewModel viewModel, RenderItem renderItem) {
                    Intrinsics.checkNotNullParameter(viewModel, "viewModel");
                    Intrinsics.checkNotNullParameter(renderItem, "renderItem");
                    super.LJIJJLI(viewModel, renderItem);
                    List<RenderItem> childrenComponent = renderItem.getChildrenComponent();
                    if (childrenComponent != null) {
                        if (C0IQ4.LIZ()) {
                            viewModel.H.setValue(childrenComponent);
                        } else {
                            viewModel.H.postValue(childrenComponent);
                        }
                    }
                    viewModel.c = renderItem.getSubBoardWidth();
                }

                public static void LJJJJJ(C1187540gtp c1187540gtp, View view) {
                    String simpleName;
                    RenderItem renderItemLIZ;
                    List<RenderItem> childrenComponent;
                    c1187540gtp.getClass();
                    Log.INSTANCE.d("ec_slide_filter", "国家补贴点击 onClick");
                    super.onClick(view);
                    if (c1187540gtp.LIZIZ() && !c1187540gtp.v && (renderItemLIZ = c1187540gtp.LIZ()) != null && (childrenComponent = renderItemLIZ.getChildrenComponent()) != null) {
                        for (RenderItem renderItem : childrenComponent) {
                            BaseSelectItemView renderView = renderItem.getRenderView();
                            if (renderView != null) {
                                renderView.LJFF(renderItem);
                            }
                        }
                    }
                    c1187540gtp.v = false;
                    RenderItem renderItemLIZ2 = c1187540gtp.LIZ();
                    if (renderItemLIZ2 != null) {
                        c1187540gtp.LJIIJ(renderItemLIZ2);
                    }
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb = new StringBuilder();
                            sb.append(System.currentTimeMillis());
                            sb.append(",2,");
                            sb.append(c1187540gtp.toString());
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
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.fi.goo3.GoodFilterLeftBoardView", "com_ss_android_ugc_aweme_search_filter_good_GoodFilterLeftBoardView_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, linearLayout, smartImageView, smartImageView2, null, textView, filterCornerBg);
                    Intrinsics.checkNotNullParameter(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "root");
                    this.v = true;
                }
            };
        }
    }), new Pair("c_slide_sub_filter", new InterfaceC1187200gtH() { // from class: X.0gtE
        @Override // X.InterfaceC1187200gtH
        public final AbstractViewOnClickListenerC1187620gtx LIZ(ViewGroup parent) {
            Intrinsics.checkNotNullParameter(parent, "parent");
            return GoodFilterLeftSubView.Companion.LIZ(parent);
        }
    }), new Pair("c_select_sideslip", new InterfaceC1187200gtH() { // from class: X.0gtY
        @Override // X.InterfaceC1187200gtH
        public final AbstractViewOnClickListenerC1187620gtx LIZ(ViewGroup parent) throws Throwable {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
            Intrinsics.checkNotNullParameter(parent, "parent");
            if (C877120YMh.LIZ) {
                ISearchBusinessService.LIZ.getClass();
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = C877210YMq.LIZ().LJJJJJ(R.layout.__res_0x7f0d2fe9, parent);
            } else {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d2fe9, parent, false);
            }
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
            return new C1187720gu7(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        }
    }));
}
