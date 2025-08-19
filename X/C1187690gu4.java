package X;

import android.content.Context;
import android.graphics.Paint;
import android.graphics.Rect;
import android.util.TypedValue;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.discover.commodity.holder.selects.filters.items.FilterCornerBg;
import com.ss.android.ugc.aweme.discover.commodity.holder.selects.filters.items.HeadLineFilterCornerBg;
import com.ss.android.ugc.aweme.discover.model.commodity.select.BaseSelectItemView;
import com.ss.android.ugc.aweme.discover.model.commodity.select.RenderItem;
import com.ss.android.ugc.aweme.discover.model.commodity.select.SelectItemStatus;
import com.ss.android.ugc.aweme.discover.model.commodity.select.SelectStatusHelper;
import com.ss.android.ugc.aweme.discover.model.commodity.select.StyleItem;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.live_ad.utils.LiveAdUtilsKt;
import com.ss.android.ugc.aweme.poi.widget.BubbleLayout;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.search.components.filter.FilterViewModel;
import com.ss.android.ugc.aweme.search.filter.component.panel.HeadLineFilterMultiSelectPanel;
import com.ss.android.ugc.aweme.search.model.SearchResultParam;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0gu4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1187690gu4 extends C1187580gtt {
    public static final /* synthetic */ int v = 0;
    public final HeadLineFilterMultiSelectPanel s;

    /* renamed from: t, reason: collision with root package name */
    public int f3027t;
    public float u;

    public final void LJJJJIZL() {
        SelectStatusHelper selectStatusHelper;
        this.s.LIZJ(this.f3027t);
        LJIILIIL(false);
        RenderItem renderItemLIZ = LIZ();
        if (renderItemLIZ != null) {
            renderItemLIZ.setCurSelected(false);
            renderItemLIZ.setCurrentStatus(null);
            LJIIJ(renderItemLIZ);
            FilterViewModel filterViewModel = this.b;
            if (filterViewModel != null && (selectStatusHelper = filterViewModel.l) != null) {
                selectStatusHelper.LJIL(renderItemLIZ.getStatusPath(), null, false);
            }
        }
    }

    @Override // X.C1187580gtt
    public final void LJJIJIIJIL() {
        SearchResultParam searchResultParamI0;
        String keyword;
        String dataId;
        InterfaceC1186810gse interfaceC1186810gse;
        InterfaceC1186810gse interfaceC1186810gse2;
        InterfaceC1188230guw mob;
        FilterViewModel filterViewModel = this.b;
        String statusPath = null;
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
        } else {
            dataId = null;
        }
        searchResultParam.setCurrentRenderItemDataId(dataId);
        RenderItem renderItemLIZ2 = LIZ();
        if (renderItemLIZ2 != null) {
            statusPath = renderItemLIZ2.getStatusPath();
        }
        searchResultParam.setCurrentRenderItemDataIds(statusPath);
        searchResultParam.setHidden(true);
        FilterViewModel filterViewModel2 = this.b;
        if (filterViewModel2 != null && (interfaceC1186810gse = filterViewModel2.p) != null) {
            Intrinsics.checkNotNull(searchResultParam);
            interfaceC1186810gse.search(false, false, searchResultParam, false);
        }
    }

    public final void LJJJI() {
        SelectItemStatus selectItemStatusLIZ;
        SelectStatusHelper selectStatusHelper;
        SelectStatusHelper selectStatusHelper2;
        SelectStatusHelper selectStatusHelper3;
        this.s.LIZJ(this.f3027t);
        if (LIZIZ()) {
            RenderItem renderItemLIZ = LIZ();
            if (renderItemLIZ != null) {
                LJIIJ(renderItemLIZ);
                return;
            }
            return;
        }
        LJIILIIL(true);
        RenderItem renderItemLIZ2 = LIZ();
        if (renderItemLIZ2 != null) {
            FilterViewModel filterViewModel = this.b;
            SelectItemStatus selectItemStatusLIZ2 = null;
            if (filterViewModel != null && (selectStatusHelper3 = filterViewModel.l) != null) {
                selectItemStatusLIZ = selectStatusHelper3.LIZ(renderItemLIZ2);
            } else {
                selectItemStatusLIZ = null;
            }
            renderItemLIZ2.setCurrentStatus(selectItemStatusLIZ);
            LJIIJ(renderItemLIZ2);
            FilterViewModel filterViewModel2 = this.b;
            if (filterViewModel2 != null && (selectStatusHelper = filterViewModel2.l) != null) {
                String statusPath = renderItemLIZ2.getStatusPath();
                FilterViewModel filterViewModel3 = this.b;
                if (filterViewModel3 != null && (selectStatusHelper2 = filterViewModel3.l) != null) {
                    selectItemStatusLIZ2 = selectStatusHelper2.LIZ(renderItemLIZ2);
                }
                selectStatusHelper.LJIL(statusPath, selectItemStatusLIZ2, false);
            }
        }
    }

    @Override // X.C1187580gtt, X.AbstractC1186690gsS, X.AbstractViewOnClickListenerC1187620gtx, android.view.View.OnClickListener
    public final void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LJJJ(this, view);
        } else {
            OperateMonitor.onClick(view, C1187690gu4.class.getName());
            LJJJ(this, view);
        }
    }

    public final void LJJJJ(String str) {
        if (!StringsKt__StringsKt.isBlank(str)) {
            try {
                FilterCornerBg filterCornerBg = this.l;
                Unit unit = null;
                if (filterCornerBg != null) {
                    Context context = this.a.getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    filterCornerBg.setPaintColor(C1187100gt7.LIZ(R.color.transparent, context, null, str));
                    unit = Unit.INSTANCE;
                }
                Result.m1866constructorimpl(unit);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sea.fi.com3.are", "sefilbgba", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
        }
    }

    public final void LJJJJI(String str) {
        try {
            View view = this.a;
            Context context = view.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            view.setBackgroundColor(C1187100gt7.LIZ(R.color.transparent, context, null, str));
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sea.fi.com3.are", "seitvba", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    @Override // X.C1187580gtt, com.ss.android.ugc.aweme.discover.model.commodity.select.BaseSelectItemView
    public final void LJIIJ(RenderItem renderItem) {
        String defaultBgColor;
        String selectedBgColor;
        HeadLineFilterCornerBg headLineFilterCornerBg;
        String selectedHeadLineColor;
        Intrinsics.checkNotNullParameter(renderItem, "renderItem");
        super.LJIIJ(renderItem);
        LinearLayout linearLayout = this.g;
        if (linearLayout != null) {
            linearLayout.setPadding(0, 0, 0, 0);
        }
        float f = this.u;
        if (f >= 0.0f) {
            C1044620dBJ.LJJJZ(this.g, (int) f);
        }
        int iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 48, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        TextView textView = this.k;
        if (textView != null) {
            textView.setHeight(iRoundToInt);
        }
        TextView textView2 = this.k;
        if (textView2 != null) {
            textView2.setGravity(16);
        }
        LinearLayout linearLayout2 = this.g;
        if (linearLayout2 != null) {
            float f2 = 16;
            linearLayout2.setPadding(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), 0, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), 0);
        }
        FilterCornerBg filterCornerBg = this.l;
        if ((filterCornerBg instanceof HeadLineFilterCornerBg) && (headLineFilterCornerBg = (HeadLineFilterCornerBg) filterCornerBg) != null) {
            Rect rect = new Rect(0, 0, LiveAdUtilsKt.LIZJ(this.a.getContext(), 2.0f), iRoundToInt);
            Paint paint = new Paint();
            Context context = this.a.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            StyleItem styleItem = renderItem.getStyleItem();
            if (styleItem != null) {
                selectedHeadLineColor = styleItem.getSelectedHeadLineColor();
            } else {
                selectedHeadLineColor = null;
            }
            paint.setColor(C1187100gt7.LIZ(R.color.__res_0x7f061857, context, null, selectedHeadLineColor));
            paint.setStyle(Paint.Style.FILL);
            paint.setAntiAlias(true);
            paint.setStrokeWidth(BubbleLayout.w);
            headLineFilterCornerBg.q = rect;
            headLineFilterCornerBg.r = paint;
            headLineFilterCornerBg.invalidate();
            headLineFilterCornerBg.p = LIZIZ() | renderItem.isCurSelected();
        }
        if (LIZIZ() | renderItem.isCurSelected()) {
            StyleItem styleItem2 = renderItem.getStyleItem();
            if (styleItem2 != null && (selectedBgColor = styleItem2.getSelectedBgColor()) != null) {
                LJJJJ(selectedBgColor);
                LJJJJI(selectedBgColor);
                FilterCornerBg filterCornerBg2 = this.l;
                if (filterCornerBg2 != null) {
                    LJJ(filterCornerBg2, true);
                    return;
                }
                return;
            }
            return;
        }
        StyleItem styleItem3 = renderItem.getStyleItem();
        if (styleItem3 == null || (defaultBgColor = styleItem3.getDefaultBgColor()) == null) {
            return;
        }
        LJJJJ(defaultBgColor);
        LJJJJI(defaultBgColor);
        FilterCornerBg filterCornerBg3 = this.l;
        if (filterCornerBg3 == null) {
            return;
        }
        LJJ(filterCornerBg3, false);
    }

    @Override // X.C1187580gtt, X.AbstractViewOnClickListenerC1187620gtx
    public final void LJIJJLI(FilterViewModel viewModel, RenderItem renderItem) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(renderItem, "renderItem");
        super.LJIJJLI(viewModel, renderItem);
        this.c = true;
    }

    public static void LJJJ(C1187690gu4 c1187690gu4, View view) {
        String simpleName;
        List<RenderItem> childrenComponent;
        HeadLineFilterMultiSelectPanel.FilterMultiSelectAdapter filterMultiSelectAdapter;
        Collection collection;
        C1187690gu4 c1187690gu42;
        LinearLayout linearLayout;
        HeadLineFilterMultiSelectPanel headLineFilterMultiSelectPanel = c1187690gu4.s;
        int size = ((ArrayList) headLineFilterMultiSelectPanel.LIZLLL).size();
        int i = 0;
        while (true) {
            simpleName = null;
            if (i >= size) {
                break;
            }
            C1187950guU c1187950guU = (C1187950guU) CollectionsKt___CollectionsKt.getOrNull(headLineFilterMultiSelectPanel.LIZLLL, i);
            if (c1187950guU != null && (linearLayout = c1187950guU.LIZIZ) != null) {
                linearLayout.setVisibility(0);
            }
            C1187950guU c1187950guU2 = (C1187950guU) CollectionsKt___CollectionsKt.getOrNull(headLineFilterMultiSelectPanel.LIZLLL, i);
            if (c1187950guU2 != null && (filterMultiSelectAdapter = c1187950guU2.LIZJ) != null && (collection = filterMultiSelectAdapter.a) != null) {
                int i2 = 0;
                for (Object obj : collection) {
                    int i3 = i2 + 1;
                    if (i2 < 0) {
                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                    }
                    RenderItem renderItem = (RenderItem) obj;
                    if (renderItem.getRenderView() != null) {
                        BaseSelectItemView renderView = renderItem.getRenderView();
                        if ((renderView instanceof C1187690gu4) && (c1187690gu42 = (C1187690gu4) renderView) != null) {
                            c1187690gu42.LJJJJIZL();
                        }
                    } else {
                        headLineFilterMultiSelectPanel.LIZ.l.LJIL(renderItem.getStatusPath(), null, false);
                    }
                    HeadLineFilterMultiSelectPanel.LJFF(0, renderItem);
                    i2 = i3;
                }
            }
            i++;
        }
        boolean zLIZIZ = c1187690gu4.LIZIZ();
        c1187690gu4.LJJJI();
        RenderItem renderItemLIZ = c1187690gu4.LIZ();
        if (renderItemLIZ != null && (childrenComponent = renderItemLIZ.getChildrenComponent()) != null && !childrenComponent.isEmpty()) {
            RenderItem renderItemLIZ2 = c1187690gu4.LIZ();
            if (renderItemLIZ2 != null) {
                c1187690gu4.s.LJ(c1187690gu4.f3027t + 1, renderItemLIZ2);
            }
        } else {
            FilterViewModel filterViewModel = c1187690gu4.b;
            if (filterViewModel != null) {
                filterViewModel.Zk1(false);
            }
            if (!zLIZIZ) {
                c1187690gu4.LJJIJIIJIL();
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(c1187690gu4.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.fi.com3.are", "com_ss_android_ugc_aweme_search_filter_component_AreaFilterMultiTextView_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1187690gu4(HeadLineFilterMultiSelectPanel panel, View root, LinearLayout linearLayout, SmartImageView smartImageView, TextView textView, HeadLineFilterCornerBg headLineFilterCornerBg) {
        super(root, linearLayout, null, smartImageView, null, textView, headLineFilterCornerBg);
        Intrinsics.checkNotNullParameter(panel, "panel");
        Intrinsics.checkNotNullParameter(root, "root");
        this.s = panel;
        this.u = -1.0f;
    }
}
