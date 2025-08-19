package X;

import Y.ACListenerS39S0200000_26;
import Y.ACListenerS63S0100000_26;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.util.TypedValue;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.discover.model.commodity.select.BusinessItem;
import com.ss.android.ugc.aweme.discover.model.commodity.select.RenderItem;
import com.ss.android.ugc.aweme.discover.model.commodity.select.SelectItemStatus;
import com.ss.android.ugc.aweme.discover.model.commodity.select.SelectStatusHelper;
import com.ss.android.ugc.aweme.discover.model.commodity.select.StyleItem;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.location.LocationResult;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.search.components.filter.FilterViewModel;
import com.ss.android.ugc.aweme.search.components.filter.mob.ChooseSearchFilterWord;
import com.ss.android.ugc.aweme.search.components.filter.mob.SearchFilterWordShowMobEvent;
import com.ss.android.ugc.aweme.search.filter.component.board.BaseBoardTextView;
import com.ss.android.ugc.aweme.search.filter.good.GoodFilterTextView;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import com.ss.android.ugc.aweme.search.model.SearchResultParam;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* renamed from: X.0gtu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1187590gtu extends AbstractC1186690gsS {
    public static LocationResult k;
    public final BaseBoardTextView f;
    public final BaseBoardTextView g;
    public final TokenCert h;
    public final TokenCert i;
    public Integer j;

    @Override // com.ss.android.ugc.aweme.discover.model.commodity.select.BaseSelectItemView
    public final void LJII() {
    }

    @Override // X.AbstractViewOnClickListenerC1187620gtx
    public final SelectItemStatus LJIJJ() {
        String cityCode;
        String city;
        BusinessItem businessItem;
        BusinessItem businessItem2;
        SelectItemStatus selectItemStatusLJIJJ = super.LJIJJ();
        String city2 = null;
        if (selectItemStatusLJIJJ == null) {
            return null;
        }
        LocationResult locationResult = k;
        if (locationResult != null) {
            cityCode = locationResult.getCityCode();
        } else {
            cityCode = null;
        }
        selectItemStatusLJIJJ.setConditionField(cityCode);
        LocationResult locationResult2 = k;
        if (locationResult2 != null) {
            city = locationResult2.getCity();
        } else {
            city = null;
        }
        selectItemStatusLJIJJ.setLogText(city);
        LocationResult locationResult3 = k;
        if (locationResult3 != null) {
            city2 = locationResult3.getCity();
        }
        selectItemStatusLJIJJ.setText(city2);
        RenderItem renderItemLIZ = LIZ();
        if (renderItemLIZ != null && (businessItem2 = renderItemLIZ.getBusinessItem()) != null) {
            businessItem2.setConditionField(selectItemStatusLJIJJ.getConditionField());
        }
        RenderItem renderItemLIZ2 = LIZ();
        if (renderItemLIZ2 != null && (businessItem = renderItemLIZ2.getBusinessItem()) != null) {
            businessItem.setLogText(selectItemStatusLJIJJ.getLogText());
        }
        return selectItemStatusLJIJJ;
    }

    public final void LJJIJIL() throws JSONException {
        SearchResultParam searchResultParamI0;
        RenderItem parentRenderItem;
        String strW0;
        InterfaceC1186810gse interfaceC1186810gse;
        InterfaceC1188230guw mob;
        String strW02;
        String city;
        InterfaceC1186810gse interfaceC1186810gse2;
        InterfaceC1188230guw mob2;
        InterfaceC1186810gse interfaceC1186810gse3;
        InterfaceC1188230guw mob3;
        InterfaceC1186810gse interfaceC1186810gse4;
        InterfaceC1188230guw mob4;
        FilterViewModel filterViewModel = this.b;
        String cityCode = null;
        if (filterViewModel != null && (interfaceC1186810gse4 = filterViewModel.p) != null && (mob4 = interfaceC1186810gse4.getMob()) != null) {
            searchResultParamI0 = mob4.i0();
        } else {
            searchResultParamI0 = null;
        }
        RenderItem renderItemLIZ = LIZ();
        if (renderItemLIZ == null || (parentRenderItem = renderItemLIZ.getParentRenderItem()) == null) {
            return;
        }
        SearchFilterWordShowMobEvent searchFilterWordShowMobEvent = new SearchFilterWordShowMobEvent();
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
        Context context = this.a.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        LJJIIZI(searchFilterWordShowMobEvent, searchResultParamI0, context);
        searchFilterWordShowMobEvent.LJIL(renderItemLIZ.getFilterLogParams());
        LocationResult locationResult = k;
        if (locationResult != null) {
            city = locationResult.getCity();
        } else {
            city = null;
        }
        searchFilterWordShowMobEvent.LJIJJLI("filter_option_word_name", city);
        Intrinsics.checkNotNull(searchFilterWordShowMobEvent, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.components.filter.mob.BaseFilterMobEvent");
        LocationResult locationResult2 = k;
        if (locationResult2 != null) {
            cityCode = locationResult2.getCityCode();
        }
        searchFilterWordShowMobEvent.LJIJJLI("filter_option_word_id", cityCode);
        Intrinsics.checkNotNull(searchFilterWordShowMobEvent, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.components.filter.mob.BaseFilterMobEvent");
        searchFilterWordShowMobEvent.LJJI(renderItemLIZ.getFilterOptionRank());
        searchFilterWordShowMobEvent.LJJIFFI(renderItemLIZ.getFilterOptionRow());
        StringBuilder sb = StringBuilderCache.get();
        sb.append(parentRenderItem.getText());
        sb.append("-定位");
        searchFilterWordShowMobEvent.LJIJJLI("sec_filter_option", StringBuilderCache.release(sb));
        Intrinsics.checkNotNull(searchFilterWordShowMobEvent, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.components.filter.mob.BaseFilterMobEvent");
        searchFilterWordShowMobEvent.post();
    }

    public final void LJJIJL() {
        this.f.a.setVisibility(8);
        this.f.LIZ(Boolean.TRUE, LIZIZ());
        this.f.LIZJ(16, 16, null, 2);
        this.f.setMainTitleText(R.string.__res_0x7f1178bb);
        if (this.j != null) {
            try {
                BaseBoardTextView baseBoardTextView = this.f;
                Context context = this.a.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                Integer num = this.j;
                Intrinsics.checkNotNull(num);
                baseBoardTextView.setMainTitleTextColor(Integer.valueOf(C1184560gp1.LIZIZ(context, R.color.__res_0x7f060198, num.intValue(), false)));
                LJJIL();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.fi.com3.boa.loc14", "sesta1fa", "java/lang/Exception", ProfileManager.VERSION);
            }
        } else {
            BaseBoardTextView baseBoardTextView2 = this.f;
            Context context2 = this.a.getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            baseBoardTextView2.setMainTitleTextColor(Integer.valueOf(C1187100gt7.LIZJ(R.color.__res_0x7f060198, context2)));
        }
        this.g.setMainTitleText(R.string.__res_0x7f1178bc);
        if (this.j != null) {
            try {
                BaseBoardTextView baseBoardTextView3 = this.g;
                Context context3 = this.a.getContext();
                Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
                Integer num2 = this.j;
                Intrinsics.checkNotNull(num2);
                baseBoardTextView3.setMainTitleTextColor(Integer.valueOf(C1184560gp1.LIZIZ(context3, R.color.TextPrimary, num2.intValue(), false)));
                BaseBoardTextView baseBoardTextView4 = this.g;
                Context context4 = this.a.getContext();
                Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
                Integer num3 = this.j;
                Intrinsics.checkNotNull(num3);
                baseBoardTextView4.LIZIZ(14, 14, 4, C1184560gp1.LIZJ(R.drawable.__res_0x7f085502, num3.intValue(), context4));
                return;
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.sea.fi.com3.boa.loc14", "sesta1fa", "java/lang/Exception", ProfileManager.VERSION);
                return;
            }
        }
        BaseBoardTextView baseBoardTextView5 = this.g;
        Context context5 = this.a.getContext();
        Intrinsics.checkNotNullExpressionValue(context5, "getContext(...)");
        baseBoardTextView5.setMainTitleTextColor(Integer.valueOf(C1187100gt7.LIZJ(R.color.TextPrimary, context5)));
        this.g.LIZJ(14, 14, Integer.valueOf(R.drawable.__res_0x7f085502), 4);
    }

    @Override // com.ss.android.ugc.aweme.discover.model.commodity.select.BaseSelectItemView
    public final void LJI() throws JSONException {
        SearchResultParam searchResultParamI0;
        RenderItem parentRenderItem;
        List<JSONObject> listEmptyList;
        String strW0;
        InterfaceC1186810gse interfaceC1186810gse;
        InterfaceC1188230guw mob;
        String strW02;
        String city;
        String cityCode;
        String str;
        InterfaceC1186810gse interfaceC1186810gse2;
        InterfaceC1188230guw mob2;
        InterfaceC1186810gse interfaceC1186810gse3;
        InterfaceC1188230guw mob3;
        SelectStatusHelper selectStatusHelper;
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
        if (renderItemLIZ == null || (parentRenderItem = renderItemLIZ.getParentRenderItem()) == null) {
            return;
        }
        FilterViewModel filterViewModel2 = this.b;
        if (filterViewModel2 == null || (selectStatusHelper = filterViewModel2.l) == null || (listEmptyList = selectStatusHelper.getWordListForMob(parentRenderItem.getDataId(), null)) == null) {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        ChooseSearchFilterWord chooseSearchFilterWord = new ChooseSearchFilterWord();
        FilterViewModel filterViewModel3 = this.b;
        if (filterViewModel3 != null && (interfaceC1186810gse3 = filterViewModel3.p) != null && (mob3 = interfaceC1186810gse3.getMob()) != null && Intrinsics.areEqual(mob3.d0(), Boolean.TRUE)) {
            strW0 = LJJJIL().LJIIL;
        } else {
            FilterViewModel filterViewModel4 = this.b;
            if (filterViewModel4 != null && (interfaceC1186810gse = filterViewModel4.p) != null && (mob = interfaceC1186810gse.getMob()) != null) {
                strW0 = mob.w0();
            } else {
                strW0 = null;
            }
        }
        chooseSearchFilterWord.LJJIIZ(strW0);
        FilterViewModel filterViewModel5 = this.b;
        if (filterViewModel5 != null && (interfaceC1186810gse2 = filterViewModel5.p) != null && (mob2 = interfaceC1186810gse2.getMob()) != null) {
            strW02 = mob2.w0();
        } else {
            strW02 = null;
        }
        chooseSearchFilterWord.LJJII(strW02);
        chooseSearchFilterWord.LJJIIJZLJL(C1176270gbe.LJIIZILJ);
        Context context = this.a.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        LJJIIZI(chooseSearchFilterWord, searchResultParamI0, context);
        chooseSearchFilterWord.LJIL(renderItemLIZ.getFilterLogParams());
        LocationResult locationResult = k;
        if (locationResult != null) {
            city = locationResult.getCity();
        } else {
            city = null;
        }
        chooseSearchFilterWord.LJIJJLI("filter_option_word_name", city);
        Intrinsics.checkNotNull(chooseSearchFilterWord, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.components.filter.mob.BaseFilterMobEvent");
        LocationResult locationResult2 = k;
        if (locationResult2 != null) {
            cityCode = locationResult2.getCityCode();
        } else {
            cityCode = null;
        }
        chooseSearchFilterWord.LJIJJLI("filter_option_word_id", cityCode);
        Intrinsics.checkNotNull(chooseSearchFilterWord, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.components.filter.mob.BaseFilterMobEvent");
        chooseSearchFilterWord.LJJI(renderItemLIZ.getFilterOptionRank());
        chooseSearchFilterWord.LJJIFFI(renderItemLIZ.getFilterOptionRow());
        StringBuilder sb = StringBuilderCache.get();
        sb.append(parentRenderItem.getText());
        sb.append("-定位");
        chooseSearchFilterWord.LJIJJLI("sec_filter_option", StringBuilderCache.release(sb));
        Intrinsics.checkNotNull(chooseSearchFilterWord, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.components.filter.mob.BaseFilterMobEvent");
        String str2 = "selected";
        if (LIZIZ()) {
            str = "selected";
        } else {
            str = "unchecked";
        }
        chooseSearchFilterWord.LJIJJLI("status", str);
        Intrinsics.checkNotNull(chooseSearchFilterWord, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.components.filter.mob.BaseFilterMobEvent");
        chooseSearchFilterWord.post();
        GoodFilterTextView.Companion.EventOuterFilterClick eventOuterFilterClick = new GoodFilterTextView.Companion.EventOuterFilterClick();
        ItemMobParam itemMobParamLJJJIL = LJJJIL();
        this.a.getContext();
        C1187600gtv.LIZ(eventOuterFilterClick, itemMobParamLJJJIL, parentRenderItem, this.b);
        BusinessItem businessItem = parentRenderItem.getBusinessItem();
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

    public final void LJJIL() {
        boolean z;
        int iLIZIZ;
        GradientDrawable gradientDrawable;
        StyleItem styleItem;
        FilterViewModel filterViewModel = this.b;
        if (filterViewModel != null && filterViewModel.C) {
            z = true;
        } else {
            z = false;
        }
        GradientDrawable gradientDrawable2 = null;
        if (z) {
            Drawable drawableMutate = this.f.getBackground().mutate();
            if (drawableMutate instanceof GradientDrawable) {
                gradientDrawable = (GradientDrawable) drawableMutate;
            } else {
                gradientDrawable = null;
            }
            RenderItem renderItemLIZ = LIZ();
            if (renderItemLIZ != null && (styleItem = renderItemLIZ.getStyleItem()) != null) {
                if (LIZIZ()) {
                    if (gradientDrawable != null) {
                        int iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 0.5f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                        Context context = this.a.getContext();
                        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                        gradientDrawable.setStroke(iRoundToInt, C1187100gt7.LIZ(R.color.__res_0x7f060156, context, null, styleItem.getSelectedBorderColor()));
                        Context context2 = this.a.getContext();
                        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                        gradientDrawable.setColor(C1187100gt7.LIZ(R.color.__res_0x7f060018, context2, null, styleItem.getSelectedBgColor()));
                    }
                } else if (gradientDrawable != null) {
                    int iRoundToInt2 = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 0.5f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                    Context context3 = this.a.getContext();
                    Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
                    gradientDrawable.setStroke(iRoundToInt2, C1187100gt7.LIZ(R.color.__res_0x7f060156, context3, null, styleItem.getDefaultBorderColor()));
                    Context context4 = this.a.getContext();
                    Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
                    gradientDrawable.setColor(C1187100gt7.LIZ(R.color.__res_0x7f060018, context4, null, styleItem.getDefaultBgColor()));
                }
            }
            this.f.setBackground(gradientDrawable);
            return;
        }
        try {
            Drawable drawableMutate2 = this.f.getBackground().mutate();
            if ((drawableMutate2 instanceof GradientDrawable) && (gradientDrawable2 = (GradientDrawable) drawableMutate2) != null) {
                int iDp2px = (int) DuxUnitExtensionKt.dp2px(0.5f);
                if (LIZIZ()) {
                    Context context5 = this.a.getContext();
                    Intrinsics.checkNotNullExpressionValue(context5, "getContext(...)");
                    iLIZIZ = C1187100gt7.LIZIZ(R.color.__res_0x7f060156, context5, this.j);
                } else {
                    Context context6 = this.a.getContext();
                    Intrinsics.checkNotNullExpressionValue(context6, "getContext(...)");
                    iLIZIZ = C1187100gt7.LIZIZ(R.color.__res_0x7f0600f2, context6, this.j);
                }
                gradientDrawable2.setStroke(iDp2px, iLIZIZ);
            }
            this.f.setBackground(gradientDrawable2);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.fi.com3.boa.loc14", "set24con2vbg", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.model.commodity.select.BaseSelectItemView
    public final void LJIIJ(RenderItem renderItem) {
        Intrinsics.checkNotNullParameter(renderItem, "renderItem");
        super.LJIIJ(renderItem);
        LocationResult locationResult = k;
        if (locationResult != null) {
            Intrinsics.checkNotNull(locationResult);
            LJJIJLIJ(locationResult);
        } else {
            LJJIJL();
        }
    }

    @Override // X.AbstractC1186690gsS, X.AbstractViewOnClickListenerC1187620gtx, android.view.View.OnClickListener
    public final void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LJJIJIIJIL(this, view);
        } else {
            OperateMonitor.onClick(view, C1187590gtu.class.getName());
            LJJIJIIJIL(this, view);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1187590gtu(View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.pz3);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.f = (BaseBoardTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.pzz);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.g = (BaseBoardTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        TokenCert.Companion companion = TokenCert.Companion;
        this.h = companion.with("bpea-search_filter_fuzzy_location");
        this.i = companion.with("bpea-search_filter_location_requset_permission");
    }

    public final void LJJIJLIJ(LocationResult locationResult) {
        Drawable drawableLIZJ;
        int iLIZIZ;
        Intrinsics.checkNotNullParameter(locationResult, "locationResult");
        k = locationResult;
        this.f.a.setVisibility(8);
        this.f.LIZ(Boolean.TRUE, LIZIZ());
        LJJIL();
        Integer num = this.j;
        int i = R.drawable.__res_0x7f085500;
        if (num != null) {
            try {
                BaseBoardTextView baseBoardTextView = this.f;
                if (LIZIZ()) {
                    Context context = this.a.getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    Integer num2 = this.j;
                    Intrinsics.checkNotNull(num2);
                    drawableLIZJ = C1184560gp1.LIZJ(R.drawable.__res_0x7f085500, num2.intValue(), context);
                } else {
                    Context context2 = this.a.getContext();
                    Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                    Integer num3 = this.j;
                    Intrinsics.checkNotNull(num3);
                    drawableLIZJ = C1184560gp1.LIZJ(R.drawable.__res_0x7f085501, num3.intValue(), context2);
                }
                baseBoardTextView.LIZIZ(12, 12, 2, drawableLIZJ);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.fi.com3.boa.loc14", "sesta1su", "java/lang/Exception", ProfileManager.VERSION);
            }
        } else {
            BaseBoardTextView baseBoardTextView2 = this.f;
            if (!LIZIZ()) {
                i = R.drawable.__res_0x7f085501;
            }
            baseBoardTextView2.LIZJ(12, 12, Integer.valueOf(i), 2);
        }
        this.f.setMainTitleText(locationResult.getCity());
        BaseBoardTextView baseBoardTextView3 = this.f;
        if (LIZIZ()) {
            Context context3 = this.a.getContext();
            Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
            iLIZIZ = C1187100gt7.LIZIZ(R.color.__res_0x7f060156, context3, this.j);
        } else {
            Context context4 = this.a.getContext();
            Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
            iLIZIZ = C1187100gt7.LIZIZ(R.color.TextPrimary, context4, this.j);
        }
        baseBoardTextView3.setMainTitleTextColor(Integer.valueOf(iLIZIZ));
        this.g.setMainTitleText(R.string.__res_0x7f1178bc);
        BaseBoardTextView baseBoardTextView4 = this.g;
        Context context5 = this.a.getContext();
        Intrinsics.checkNotNullExpressionValue(context5, "getContext(...)");
        baseBoardTextView4.setMainTitleTextColor(Integer.valueOf(C1187100gt7.LIZIZ(R.color.TextPrimary, context5, this.j)));
        if (this.j != null) {
            try {
                BaseBoardTextView baseBoardTextView5 = this.g;
                Context context6 = this.a.getContext();
                Intrinsics.checkNotNullExpressionValue(context6, "getContext(...)");
                Integer num4 = this.j;
                Intrinsics.checkNotNull(num4);
                baseBoardTextView5.LIZIZ(14, 14, 4, C1184560gp1.LIZJ(R.drawable.__res_0x7f085502, num4.intValue(), context6));
                return;
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.sea.fi.com3.boa.loc14", "sesta1su", "java/lang/Exception", ProfileManager.VERSION);
                return;
            }
        }
        this.g.LIZJ(14, 14, Integer.valueOf(R.drawable.__res_0x7f085502), 4);
    }

    @Override // X.AbstractViewOnClickListenerC1187620gtx
    public final void LJIJI(FilterViewModel viewModel, RenderItem renderItem) throws JSONException {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(renderItem, "renderItem");
        this.j = renderItem.getUiMode();
        super.LJIJI(viewModel, renderItem);
        if (k == null) {
            TimonTransmit.android_view_View_post(this.a, new RunnableC1187920guR(this));
        } else {
            LJJIJIL();
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.f, new ACListenerS39S0200000_26(this, viewModel, 32));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.g, new ACListenerS63S0100000_26(this, 77));
    }

    public static void LJJIJIIJIL(C1187590gtu c1187590gtu, View view) {
        String simpleName;
        c1187590gtu.getClass();
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(c1187590gtu.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.fi.com3.boa.loc14", "com_ss_android_ugc_aweme_search_filter_component_board_LocationComponent_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
