package X;

import android.content.Context;
import android.graphics.Paint;
import android.graphics.drawable.GradientDrawable;
import android.os.Build;
import android.text.Editable;
import android.text.InputFilter;
import android.text.TextWatcher;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.discover.model.commodity.select.BusinessItem;
import com.ss.android.ugc.aweme.discover.model.commodity.select.RenderItem;
import com.ss.android.ugc.aweme.discover.model.commodity.select.SelectStatusHelper;
import com.ss.android.ugc.aweme.discover.model.commodity.select.StyleItem;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.search.components.filter.FilterViewModel;
import com.ss.android.ugc.aweme.search.components.filter.mob.ChooseSearchFilterWord;
import com.ss.android.ugc.aweme.search.filter.good.GoodFilterTextView;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import com.ss.android.ugc.aweme.search.model.SearchResultParam;
import com.ss.android.ugc.aweme.search.model.commodity.CommodityResultParam;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.lang.ref.WeakReference;
import java.math.RoundingMode;
import java.text.NumberFormat;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.text.StringsKt__StringNumberConversionsJVMKt;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* renamed from: X.0gtw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1187610gtw extends AbstractC1186690gsS {
    public static final /* synthetic */ int k = 0;
    public final EditText f;
    public final EditText g;
    public Double h;
    public Double i;
    public final View j;

    @Override // com.ss.android.ugc.aweme.discover.model.commodity.select.BaseSelectItemView
    public final void LJII() {
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x00aa  */
    @Override // X.AbstractViewOnClickListenerC1187620gtx
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.ss.android.ugc.aweme.discover.model.commodity.select.SelectItemStatus LJIJJ() {
        /*
            r9 = this;
            com.ss.android.ugc.aweme.discover.model.commodity.select.SelectItemStatus r2 = super.LJIJJ()
            r8 = 0
            if (r2 == 0) goto Ld2
            java.lang.Double r0 = r9.h
            r5 = 100
            if (r0 == 0) goto Lcf
            double r3 = r0.doubleValue()
            double r0 = (double) r5
            double r3 = r3 * r0
            long r0 = (long) r3
            java.lang.Long r7 = java.lang.Long.valueOf(r0)
        L18:
            java.lang.Double r0 = r9.i
            if (r0 == 0) goto L27
            double r3 = r0.doubleValue()
            double r0 = (double) r5
            double r3 = r3 * r0
            long r0 = (long) r3
            java.lang.Long r8 = java.lang.Long.valueOf(r0)
        L27:
            java.lang.StringBuilder r6 = com.bytedance.memoryx.StringBuilderCache.get()
            r3 = 0
            if (r7 == 0) goto Lcb
            long r0 = r7.longValue()
        L33:
            r6.append(r0)
            r5 = 45
            r6.append(r5)
            java.lang.String r1 = ""
            if (r8 != 0) goto Lc8
            r0 = r1
        L40:
            r6.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r6)
            r2.setConditionField(r0)
            java.lang.StringBuilder r0 = com.bytedance.memoryx.StringBuilderCache.get()
            if (r7 == 0) goto L54
            long r3 = r7.longValue()
        L54:
            r0.append(r3)
            r0.append(r5)
            if (r8 == 0) goto L5d
            r1 = r8
        L5d:
            r0.append(r1)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r0)
            r2.setLogText(r0)
            r2.setMinInterval(r7)
            r2.setMaxInterval(r8)
            java.lang.Double r0 = r9.h
            if (r0 != 0) goto L8f
            java.lang.Double r0 = r9.i
            if (r0 == 0) goto Laa
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.Double r0 = r9.i
            java.lang.String r0 = LJJIJLIJ(r0)
            r1.append(r0)
            java.lang.String r0 = "以下"
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
        L8b:
            r2.setText(r0)
            return r2
        L8f:
            java.lang.Double r0 = r9.i
            if (r0 != 0) goto Laa
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.Double r0 = r9.h
            java.lang.String r0 = LJJIJLIJ(r0)
            r1.append(r0)
            java.lang.String r0 = "以上"
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            goto L8b
        Laa:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.Double r0 = r9.h
            java.lang.String r0 = LJJIJLIJ(r0)
            r1.append(r0)
            r1.append(r5)
            java.lang.Double r0 = r9.i
            java.lang.String r0 = LJJIJLIJ(r0)
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            goto L8b
        Lc8:
            r0 = r8
            goto L40
        Lcb:
            r0 = 0
            goto L33
        Lcf:
            r7 = r8
            goto L18
        Ld2:
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1187610gtw.LJIJJ():com.ss.android.ugc.aweme.discover.model.commodity.select.SelectItemStatus");
    }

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
        ChooseSearchFilterWord chooseSearchFilterWord = new ChooseSearchFilterWord();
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
        Context context = this.a.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        LJJIIZI(chooseSearchFilterWord, searchResultParamI0, context);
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
        RenderItem parentRenderItem = renderItemLIZ.getParentRenderItem();
        if (parentRenderItem == null) {
            return;
        }
        FilterViewModel filterViewModel5 = this.b;
        if (filterViewModel5 == null || (selectStatusHelper = filterViewModel5.l) == null || (listEmptyList = selectStatusHelper.getWordListForMob(parentRenderItem.getDataId(), null)) == null) {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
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

    public final void LJJIJIL() throws NumberFormatException {
        InterfaceC1186810gse interfaceC1186810gse;
        String strLIZ;
        String strLIZIZ;
        String str;
        RenderItem.FilterLogParams filterLogParams;
        RenderItem.FilterLogParams filterLogParams2;
        RenderItem.FilterLogParams filterLogParams3;
        RenderItem.FilterLogParams filterLogParams4;
        Long lValueOf;
        Long lValueOf2;
        Double doubleOrNull = StringsKt__StringNumberConversionsJVMKt.toDoubleOrNull(this.f.getText().toString());
        Double doubleOrNull2 = StringsKt__StringNumberConversionsJVMKt.toDoubleOrNull(this.g.getText().toString());
        if (doubleOrNull != null && doubleOrNull2 != null && doubleOrNull2.doubleValue() < doubleOrNull.doubleValue()) {
            doubleOrNull2 = doubleOrNull;
            doubleOrNull = doubleOrNull2;
        }
        AbstractViewOnClickListenerC1187620gtx.LJIL(this.f, LJJIJL(doubleOrNull));
        AbstractViewOnClickListenerC1187620gtx.LJIL(this.g, LJJIJL(doubleOrNull2));
        if (Intrinsics.areEqual(doubleOrNull, this.h) && Intrinsics.areEqual(doubleOrNull2, this.i)) {
            return;
        }
        this.h = doubleOrNull;
        this.i = doubleOrNull2;
        if (doubleOrNull == null && doubleOrNull2 == null) {
            LJIILLIIL();
        } else {
            LJIIJJI();
        }
        RenderItem renderItemLIZ = LIZ();
        String filterOptionType = null;
        if (renderItemLIZ != null && (filterLogParams4 = renderItemLIZ.getFilterLogParams()) != null) {
            Double d = this.h;
            if (d != null) {
                lValueOf = Long.valueOf((long) (d.doubleValue() * 100));
            } else {
                lValueOf = null;
            }
            filterLogParams4.LJIIZILJ(lValueOf);
            Double d2 = this.i;
            if (d2 != null) {
                lValueOf2 = Long.valueOf((long) (d2.doubleValue() * 100));
            } else {
                lValueOf2 = null;
            }
            filterLogParams4.LJIILLIIL(lValueOf2);
        }
        LJI();
        FilterViewModel filterViewModel = this.b;
        if (filterViewModel != null && (interfaceC1186810gse = filterViewModel.p) != null) {
            SearchResultParam searchResultParam = new SearchResultParam();
            searchResultParam.scrollTo = "to_sort";
            CommodityResultParam commodityResultParam = searchResultParam.getCommodityResultParam();
            RenderItem renderItemLIZ2 = LIZ();
            if (renderItemLIZ2 != null && (filterLogParams3 = renderItemLIZ2.getFilterLogParams()) != null) {
                strLIZ = filterLogParams3.LIZ();
            } else {
                strLIZ = null;
            }
            commodityResultParam.setFilterOption(strLIZ);
            CommodityResultParam commodityResultParam2 = searchResultParam.getCommodityResultParam();
            RenderItem renderItemLIZ3 = LIZ();
            if (renderItemLIZ3 != null && (filterLogParams2 = renderItemLIZ3.getFilterLogParams()) != null) {
                strLIZIZ = filterLogParams2.LIZIZ();
            } else {
                strLIZIZ = null;
            }
            commodityResultParam2.setFilterOptionId(strLIZIZ);
            CommodityResultParam commodityResultParam3 = searchResultParam.getCommodityResultParam();
            RenderItem renderItemLIZ4 = LIZ();
            if (renderItemLIZ4 != null && (filterLogParams = renderItemLIZ4.getFilterLogParams()) != null) {
                filterOptionType = filterLogParams.getFilterOptionType();
            }
            commodityResultParam3.setFilterOptionType(filterOptionType);
            CommodityResultParam commodityResultParam4 = searchResultParam.getCommodityResultParam();
            if (LIZIZ()) {
                str = "selected";
            } else {
                str = "unchecked";
            }
            commodityResultParam4.setTabSearchType(str);
            searchResultParam.getCommodityResultParam().setIsHidden(ProfileManager.VERSION);
            interfaceC1186810gse.search(false, true, searchResultParam, false);
        }
    }

    @Override // X.AbstractC1186690gsS, X.AbstractViewOnClickListenerC1187620gtx, android.view.View.OnClickListener
    public final void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LJJIJIIJIL(this, view);
        } else {
            OperateMonitor.onClick(view, C1187610gtw.class.getName());
            LJJIJIIJIL(this, view);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1187610gtw(View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.yyo);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.f = (EditText) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.hp8);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.g = (EditText) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.line);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.j = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
    }

    public static String LJJIJL(Double d) {
        if (d == null) {
            return "";
        }
        try {
            NumberFormat numberFormat = NumberFormat.getInstance();
            numberFormat.setMaximumFractionDigits(2);
            numberFormat.setRoundingMode(RoundingMode.HALF_UP);
            numberFormat.setGroupingUsed(false);
            String str = numberFormat.format(d.doubleValue());
            Intrinsics.checkNotNull(str);
            return str;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.fi.com3.boa.goo8", "dou1tstr", "java/lang/Exception", ProfileManager.VERSION);
            return d.toString();
        }
    }

    public static String LJJIJLIJ(Double d) throws NumberFormatException {
        if (d == null) {
            return "";
        }
        try {
            String strLJJIJL = LJJIJL(d);
            double d2 = Double.parseDouble(strLJJIJL);
            boolean z = true;
            if (d2 % 1 != 0.0d) {
                z = false;
            }
            if (z) {
                return String.valueOf((long) d2);
            }
            return strLJJIJL;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.fi.com3.boa.goo8", "forte", "java/lang/Exception", ProfileManager.VERSION);
            return "";
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x003b  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0042  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00a3 A[PHI: r4
      0x00a3: PHI (r4v3 java.lang.Number) = (r4v1 java.lang.Number), (r4v5 java.lang.Number) binds: [B:23:0x009e, B:8:0x002a] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.ss.android.ugc.aweme.discover.model.commodity.select.BaseSelectItemView
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIJ(com.ss.android.ugc.aweme.discover.model.commodity.select.RenderItem r10) throws java.lang.NumberFormatException {
        /*
            r9 = this;
            java.lang.String r0 = "renderItem"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
            super.LJIIJ(r10)
            com.ss.android.ugc.aweme.discover.model.commodity.select.SelectItemStatus r8 = r10.getCurrentStatus()
            com.ss.android.ugc.aweme.discover.model.commodity.select.BusinessItem r7 = r10.getBusinessItem()
            r6 = 0
            r5 = 100
            if (r8 == 0) goto L8c
            java.lang.Long r0 = r8.getMinInterval()
            if (r0 == 0) goto L8c
            long r0 = r0.longValue()
            double r2 = (double) r0
            double r0 = (double) r5
            double r2 = r2 / r0
            java.lang.Double r4 = java.lang.Double.valueOf(r2)
        L26:
            java.lang.Long r0 = r8.getMaxInterval()
            if (r0 == 0) goto La3
            long r0 = r0.longValue()
            double r2 = (double) r0
            double r0 = (double) r5
            double r2 = r2 / r0
            java.lang.Double r6 = java.lang.Double.valueOf(r2)
        L37:
            java.lang.String r3 = ""
            if (r4 != 0) goto L7a
            android.widget.EditText r0 = r9.f
            r0.setText(r3)
        L40:
            if (r6 != 0) goto L68
            android.widget.EditText r0 = r9.g
            r0.setText(r3)
        L47:
            android.widget.EditText r0 = r9.f
            android.text.Editable r0 = r0.getText()
            java.lang.String r0 = r0.toString()
            java.lang.Double r0 = kotlin.text.StringsKt.toDoubleOrNull(r0)
            r9.h = r0
            android.widget.EditText r0 = r9.g
            android.text.Editable r0 = r0.getText()
            java.lang.String r0 = r0.toString()
            java.lang.Double r0 = kotlin.text.StringsKt.toDoubleOrNull(r0)
            r9.i = r0
            return
        L68:
            android.widget.EditText r2 = r9.g
            double r0 = r6.doubleValue()
            java.lang.Double r0 = java.lang.Double.valueOf(r0)
            java.lang.String r0 = LJJIJL(r0)
            X.AbstractViewOnClickListenerC1187620gtx.LJIL(r2, r0)
            goto L47
        L7a:
            android.widget.EditText r2 = r9.f
            double r0 = r4.doubleValue()
            java.lang.Double r0 = java.lang.Double.valueOf(r0)
            java.lang.String r0 = LJJIJL(r0)
            X.AbstractViewOnClickListenerC1187620gtx.LJIL(r2, r0)
            goto L40
        L8c:
            if (r7 == 0) goto La1
            java.lang.Long r0 = r7.getMinInterval()
            if (r0 == 0) goto La1
            long r2 = r0.longValue()
            long r0 = (long) r5
            long r2 = r2 / r0
            java.lang.Long r4 = java.lang.Long.valueOf(r2)
        L9e:
            if (r8 == 0) goto La3
            goto L26
        La1:
            r4 = r6
            goto L9e
        La3:
            if (r7 == 0) goto L37
            java.lang.Long r0 = r7.getMaxInterval()
            if (r0 == 0) goto L37
            long r2 = r0.longValue()
            long r0 = (long) r5
            long r2 = r2 / r0
            java.lang.Long r6 = java.lang.Long.valueOf(r2)
            goto L37
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1187610gtw.LJIIJ(com.ss.android.ugc.aweme.discover.model.commodity.select.RenderItem):void");
    }

    public static void LJJIJIIJIL(C1187610gtw c1187610gtw, View view) {
        String simpleName;
        c1187610gtw.getClass();
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(c1187610gtw.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.fi.com3.boa.goo8", "com_ss_android_ugc_aweme_search_filter_component_board_GoodIntervalInputComponent_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @Override // X.AbstractViewOnClickListenerC1187620gtx
    public final void LJIJI(FilterViewModel viewModel, RenderItem renderItem) {
        String defaultBorderColor;
        String defaultBgColor;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(renderItem, "renderItem");
        super.LJIJI(viewModel, renderItem);
        Integer uiMode = renderItem.getUiMode();
        if (uiMode != null) {
            int iIntValue = uiMode.intValue();
            try {
                EditText editText = this.f;
                Context context = editText.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                editText.setTextColor(C1184560gp1.LIZIZ(context, R.color.TextPrimary, iIntValue, false));
                EditText editText2 = this.f;
                Context context2 = editText2.getContext();
                Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                editText2.setHintTextColor(C1184560gp1.LIZIZ(context2, R.color.__res_0x7f060187, iIntValue, false));
                EditText editText3 = this.g;
                Context context3 = this.f.getContext();
                Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
                editText3.setTextColor(C1184560gp1.LIZIZ(context3, R.color.TextPrimary, iIntValue, false));
                EditText editText4 = this.g;
                Context context4 = this.f.getContext();
                Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
                editText4.setHintTextColor(C1184560gp1.LIZIZ(context4, R.color.__res_0x7f060187, iIntValue, false));
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.fi.com3.boa.goo8", "bi", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        FilterViewModel filterViewModel = this.b;
        if (filterViewModel != null && filterViewModel.C && renderItem.getFilterBoardNewStyle()) {
            View view = this.j;
            Context context5 = this.a.getContext();
            Intrinsics.checkNotNullExpressionValue(context5, "getContext(...)");
            view.setBackgroundColor(C1180830gj0.LIZ(R.color.__res_0x7f061855, context5, renderItem.getUiMode()));
        }
        FilterViewModel filterViewModel2 = this.b;
        if (filterViewModel2 != null && filterViewModel2.C) {
            StyleItem styleItem = renderItem.getStyleItem();
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setCornerRadius(DuxUnitExtensionKt.dp2px(18));
            int iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 0.5f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            Context context6 = this.a.getContext();
            Intrinsics.checkNotNullExpressionValue(context6, "getContext(...)");
            if (styleItem != null) {
                defaultBorderColor = styleItem.getDefaultBorderColor();
            } else {
                defaultBorderColor = null;
            }
            gradientDrawable.setStroke(iRoundToInt, C1187100gt7.LIZ(R.color.__res_0x7f060156, context6, null, defaultBorderColor));
            Context context7 = this.a.getContext();
            Intrinsics.checkNotNullExpressionValue(context7, "getContext(...)");
            if (styleItem != null) {
                defaultBgColor = styleItem.getDefaultBgColor();
            } else {
                defaultBgColor = null;
            }
            gradientDrawable.setColor(C1187100gt7.LIZ(R.color.__res_0x7f060018, context7, null, defaultBgColor));
            this.f.setBackground(gradientDrawable);
            this.g.setBackground(gradientDrawable);
        } else {
            Integer uiMode2 = renderItem.getUiMode();
            if (uiMode2 != null) {
                int iIntValue2 = uiMode2.intValue();
                try {
                    EditText editText5 = this.f;
                    Context context8 = editText5.getContext();
                    Intrinsics.checkNotNullExpressionValue(context8, "getContext(...)");
                    editText5.setBackground(C1184560gp1.LIZJ(R.drawable.__res_0x7f085508, iIntValue2, context8));
                    EditText editText6 = this.g;
                    Context context9 = this.f.getContext();
                    Intrinsics.checkNotNullExpressionValue(context9, "getContext(...)");
                    editText6.setBackground(C1184560gp1.LIZJ(R.drawable.__res_0x7f085508, iIntValue2, context9));
                } catch (Exception e2) {
                    CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.sea.fi.com3.boa.goo8", "seinpteba", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        }
        this.f.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: X.0guV
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view2, boolean z) throws NumberFormatException {
                if (z) {
                    EditText v = this.a.f;
                    Intrinsics.checkNotNullParameter(v, "v");
                    C1413505Yk.LIZ = new WeakReference<>(v);
                    return;
                }
                this.a.LJJIJIL();
            }
        });
        this.g.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: X.0guW
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view2, boolean z) throws NumberFormatException {
                if (z) {
                    EditText v = this.a.g;
                    Intrinsics.checkNotNullParameter(v, "v");
                    C1413505Yk.LIZ = new WeakReference<>(v);
                    return;
                }
                this.a.LJJIJIL();
            }
        });
        this.f.setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: X.0guX
            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) throws NumberFormatException {
                if (i == 6) {
                    this.a.LJJIJIL();
                    this.a.f.clearFocus();
                    return false;
                }
                return false;
            }
        });
        this.g.setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: X.0guY
            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) throws NumberFormatException {
                if (i == 6) {
                    this.a.LJJIJIL();
                    this.a.g.clearFocus();
                    return false;
                }
                return false;
            }
        });
        if (Build.VERSION.SDK_INT >= 29) {
            EditText editText7 = this.f;
            editText7.setTextCursorDrawable(ContextCompat.getDrawable(editText7.getContext(), R.drawable.__res_0x7f0854a4));
            EditText editText8 = this.g;
            editText8.setTextCursorDrawable(ContextCompat.getDrawable(editText8.getContext(), R.drawable.__res_0x7f0854a4));
        }
        EditText editText9 = this.f;
        if (editText9 != null) {
            TimonTransmit.android_view_View_post(editText9, new Runnable() { // from class: X.0guF
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    String string;
                    CharSequence hint;
                    EditText editText10 = this.a.f;
                    if (editText10 != null && (hint = editText10.getHint()) != null) {
                        string = hint.toString();
                    } else {
                        string = null;
                    }
                    Paint paint = new Paint();
                    paint.setTextSize(this.a.f.getTextSize());
                    float width = (this.a.f.getWidth() - paint.measureText(string)) / 2;
                    if (width < 0.0f) {
                        width = 0.0f;
                    }
                    EditText editText11 = this.a.f;
                    if (editText11 != null) {
                        editText11.setGravity(8388627);
                    }
                    EditText editText12 = this.a.f;
                    if (editText12 != null) {
                        editText12.setPadding((int) width, 0, 0, 0);
                    }
                }
            });
        }
        EditText editText10 = this.g;
        if (editText10 != null) {
            TimonTransmit.android_view_View_post(editText10, new Runnable() { // from class: X.0guG
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    String string;
                    CharSequence hint;
                    EditText editText11 = this.a.g;
                    if (editText11 != null && (hint = editText11.getHint()) != null) {
                        string = hint.toString();
                    } else {
                        string = null;
                    }
                    Paint paint = new Paint();
                    paint.setTextSize(this.a.g.getTextSize());
                    float width = (this.a.g.getWidth() - paint.measureText(string)) / 2;
                    if (width < 0.0f) {
                        width = 0.0f;
                    }
                    EditText editText12 = this.a.g;
                    if (editText12 != null) {
                        editText12.setGravity(8388627);
                    }
                    EditText editText13 = this.a.g;
                    if (editText13 != null) {
                        editText13.setPadding((int) width, 0, 0, 0);
                    }
                }
            });
        }
        EditText editText11 = this.f;
        final EditText editText12 = this.f;
        editText11.addTextChangedListener(new TextWatcher(editText12) { // from class: X.05fp
            public final EditText a;
            public final int b;
            public final int c;

            @Override // android.text.TextWatcher
            public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            @Override // android.text.TextWatcher
            public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            {
                Intrinsics.checkNotNullParameter(editText12, "editText");
                this.a = editText12;
                this.b = 8;
                this.c = 2;
            }

            public final void LIZ(Editable editable) {
                String string;
                CharSequence hint;
                String string2;
                if (editable != null && (string2 = editable.toString()) != null && string2.length() != 0) {
                    EditText editText13 = this.a;
                    if (editText13 != null) {
                        editText13.setGravity(17);
                    }
                    EditText editText14 = this.a;
                    if (editText14 != null) {
                        editText14.setPadding(0, 0, 0, 0);
                        return;
                    }
                    return;
                }
                EditText editText15 = this.a;
                if (editText15 != null && (hint = editText15.getHint()) != null) {
                    string = hint.toString();
                } else {
                    string = null;
                }
                Paint paint = new Paint();
                paint.setTextSize(this.a.getTextSize());
                float width = (this.a.getWidth() - paint.measureText(string)) / 2;
                EditText editText16 = this.a;
                if (editText16 != null) {
                    editText16.setGravity(8388627);
                }
                if (width < 0.0f) {
                    width = 0.0f;
                }
                EditText editText17 = this.a;
                if (editText17 == null) {
                    return;
                }
                editText17.setPadding((int) width, 0, 0, 0);
            }

            @Override // android.text.TextWatcher
            public final void afterTextChanged(Editable editable) {
                Intrinsics.checkNotNullParameter(editable, "editable");
                try {
                    String string = editable.toString();
                    this.a.removeTextChangedListener(this);
                    this.a.setFilters(new InputFilter.LengthFilter[]{new InputFilter.LengthFilter(this.b)});
                    if (!StringsKt__StringsKt.contains$default((CharSequence) string, (CharSequence) ".", false, 2, (Object) null)) {
                        this.a.setFilters(new InputFilter.LengthFilter[]{new InputFilter.LengthFilter(this.b + 1 + this.c)});
                        int length = string.length();
                        int i = this.b;
                        if (length > i) {
                            string = string.substring(0, i);
                            Intrinsics.checkNotNullExpressionValue(string, "substring(...)");
                            editable.replace(0, editable.length(), StringsKt__StringsKt.trim((CharSequence) string).toString());
                        }
                    } else {
                        this.a.setFilters(new InputFilter.LengthFilter[]{new InputFilter.LengthFilter(this.b + 1 + this.c)});
                        if ((string.length() - 1) - StringsKt__StringsKt.indexOf$default((CharSequence) string, ".", 0, false, 6, (Object) null) > this.c) {
                            string = string.substring(0, StringsKt__StringsKt.indexOf$default((CharSequence) string, ".", 0, false, 6, (Object) null) + this.c + 1);
                            Intrinsics.checkNotNullExpressionValue(string, "substring(...)");
                            editable.replace(0, editable.length(), StringsKt__StringsKt.trim((CharSequence) string).toString());
                        }
                    }
                    if (Intrinsics.areEqual(StringsKt__StringsKt.trim((CharSequence) string).toString(), ".")) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append('0');
                        sb.append(string);
                        string = StringBuilderCache.release(sb);
                        editable.replace(0, editable.length(), StringsKt__StringsKt.trim((CharSequence) string).toString());
                    }
                    if (StringsKt__StringsJVMKt.startsWith$default(string, "0", false, 2, null) && StringsKt__StringsKt.trim((CharSequence) string).toString().length() > 1) {
                        String strSubstring = string.substring(1, 2);
                        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                        if (!Intrinsics.areEqual(strSubstring, ".")) {
                            editable.replace(0, editable.length(), "0");
                        }
                    }
                    LIZ(editable);
                    this.a.addTextChangedListener(this);
                } catch (Exception e3) {
                    CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.sea.fi.com3.boa.goo48", "aftecha1", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        EditText editText13 = this.g;
        final EditText editText14 = this.g;
        editText13.addTextChangedListener(new TextWatcher(editText14) { // from class: X.05fp
            public final EditText a;
            public final int b;
            public final int c;

            @Override // android.text.TextWatcher
            public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            @Override // android.text.TextWatcher
            public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            {
                Intrinsics.checkNotNullParameter(editText14, "editText");
                this.a = editText14;
                this.b = 8;
                this.c = 2;
            }

            public final void LIZ(Editable editable) {
                String string;
                CharSequence hint;
                String string2;
                if (editable != null && (string2 = editable.toString()) != null && string2.length() != 0) {
                    EditText editText132 = this.a;
                    if (editText132 != null) {
                        editText132.setGravity(17);
                    }
                    EditText editText142 = this.a;
                    if (editText142 != null) {
                        editText142.setPadding(0, 0, 0, 0);
                        return;
                    }
                    return;
                }
                EditText editText15 = this.a;
                if (editText15 != null && (hint = editText15.getHint()) != null) {
                    string = hint.toString();
                } else {
                    string = null;
                }
                Paint paint = new Paint();
                paint.setTextSize(this.a.getTextSize());
                float width = (this.a.getWidth() - paint.measureText(string)) / 2;
                EditText editText16 = this.a;
                if (editText16 != null) {
                    editText16.setGravity(8388627);
                }
                if (width < 0.0f) {
                    width = 0.0f;
                }
                EditText editText17 = this.a;
                if (editText17 == null) {
                    return;
                }
                editText17.setPadding((int) width, 0, 0, 0);
            }

            @Override // android.text.TextWatcher
            public final void afterTextChanged(Editable editable) {
                Intrinsics.checkNotNullParameter(editable, "editable");
                try {
                    String string = editable.toString();
                    this.a.removeTextChangedListener(this);
                    this.a.setFilters(new InputFilter.LengthFilter[]{new InputFilter.LengthFilter(this.b)});
                    if (!StringsKt__StringsKt.contains$default((CharSequence) string, (CharSequence) ".", false, 2, (Object) null)) {
                        this.a.setFilters(new InputFilter.LengthFilter[]{new InputFilter.LengthFilter(this.b + 1 + this.c)});
                        int length = string.length();
                        int i = this.b;
                        if (length > i) {
                            string = string.substring(0, i);
                            Intrinsics.checkNotNullExpressionValue(string, "substring(...)");
                            editable.replace(0, editable.length(), StringsKt__StringsKt.trim((CharSequence) string).toString());
                        }
                    } else {
                        this.a.setFilters(new InputFilter.LengthFilter[]{new InputFilter.LengthFilter(this.b + 1 + this.c)});
                        if ((string.length() - 1) - StringsKt__StringsKt.indexOf$default((CharSequence) string, ".", 0, false, 6, (Object) null) > this.c) {
                            string = string.substring(0, StringsKt__StringsKt.indexOf$default((CharSequence) string, ".", 0, false, 6, (Object) null) + this.c + 1);
                            Intrinsics.checkNotNullExpressionValue(string, "substring(...)");
                            editable.replace(0, editable.length(), StringsKt__StringsKt.trim((CharSequence) string).toString());
                        }
                    }
                    if (Intrinsics.areEqual(StringsKt__StringsKt.trim((CharSequence) string).toString(), ".")) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append('0');
                        sb.append(string);
                        string = StringBuilderCache.release(sb);
                        editable.replace(0, editable.length(), StringsKt__StringsKt.trim((CharSequence) string).toString());
                    }
                    if (StringsKt__StringsJVMKt.startsWith$default(string, "0", false, 2, null) && StringsKt__StringsKt.trim((CharSequence) string).toString().length() > 1) {
                        String strSubstring = string.substring(1, 2);
                        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                        if (!Intrinsics.areEqual(strSubstring, ".")) {
                            editable.replace(0, editable.length(), "0");
                        }
                    }
                    LIZ(editable);
                    this.a.addTextChangedListener(this);
                } catch (Exception e3) {
                    CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.sea.fi.com3.boa.goo48", "aftecha1", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
    }
}
