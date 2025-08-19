package X;

import Y.ACListenerS63S0100000_26;
import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.PopupWindow;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.discover.absettings.SearchAmbientRefactorAB;
import com.ss.android.ugc.aweme.discover.model.PopWindowViewModel;
import com.ss.android.ugc.aweme.discover.model.SearchIntermediateViewModel;
import com.ss.android.ugc.aweme.discover.model.globaldoodle.PoiClassFilterOptionStruct;
import com.ss.android.ugc.aweme.discover.model.globaldoodle.PoiOptionStruct;
import com.ss.android.ugc.aweme.helper.ambient.PropertyManager;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import com.ss.android.ugc.aweme.search.filter.FilterOption;
import com.ss.android.ugc.aweme.search.mob.ISearchCommonMobParamProvider;
import com.ss.android.ugc.aweme.search.mob.SearchCommonMobParam;
import com.ss.android.ugc.aweme.search.model.FilterSettingsModel;
import com.ss.android.ugc.aweme.search.utils.SearchTools;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import defpackage.v2;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS323S0000000_25;
import kotlin.jvm.internal.AFLambdaS324S0000000_26;
import kotlin.jvm.internal.ALambdaS551S0200000_26;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.ALambdaS910S0100000_26;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0ggw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1179550ggw extends FrameLayout implements InterfaceC1181090gjQ, C0B8B {
    public final InterfaceC1178310gew a;
    public final Lazy b;
    public final Lazy c;
    public final Lazy d;
    public final Lazy e;
    public final Lazy f;
    public final List<Long> g;
    public final SearchIntermediateViewModel h;
    public final PopWindowViewModel i;
    public final Lazy j;
    public C1179570ggy k;
    public final Lazy l;

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f2990m;
    public boolean n;
    public final ArrayList<FilterOption> o;
    public boolean p;
    public View q;
    public final List<C900900ZFt> r;
    public int s;

    /* renamed from: t, reason: collision with root package name */
    public int f2991t;

    public final int getJsFilterId() {
        return R.layout.__res_0x7f0d321e;
    }

    public final boolean getPopIsShow() {
        return this.p;
    }

    public final List<PoiClassFilterOptionStruct> LJFF() {
        return LJII(this.f2991t);
    }

    private final ImageView getFilterIcon() {
        return (ImageView) this.c.getValue();
    }

    private final List<List<PoiClassFilterOptionStruct>> getFilterSettingsList() {
        return (List) this.f.getValue();
    }

    private final DmtTextView getFilterText() {
        return (DmtTextView) this.d.getValue();
    }

    private final View getFilterTip() {
        return (View) this.e.getValue();
    }

    private final FragmentActivity getMFragmentActivity() {
        return (FragmentActivity) this.l.getValue();
    }

    private final Map<Integer, InterfaceC899920ZBz> getSettingsObserverMap() {
        return (Map) this.f2990m.getValue();
    }

    public final int getDefaultIcon() {
        if (C860140Xhx.LIZ()) {
            return R.drawable.__res_0x7f085514;
        }
        return R.drawable.__res_0x7f085511;
    }

    public final View getFilterContainer() {
        return (View) this.b.getValue();
    }

    public final InterfaceC1177850geC getFixedBackgroundOfPopupWindow() {
        return new C1177600gdn(getPopWindow().LIZLLL.LJ());
    }

    public final C1180980gjF getPopWindow() {
        return (C1180980gjF) this.j.getValue();
    }

    public final int getSelectIcon() {
        if (C860140Xhx.LIZ()) {
            return R.drawable.__res_0x7f08551b;
        }
        return R.drawable.__res_0x7f085518;
    }

    public final int getUnselectIcon() {
        if (C860140Xhx.LIZ()) {
            return R.drawable.__res_0x7f08550e;
        }
        return R.drawable.__res_0x7f08550b;
    }

    public final Long getCurrentEntranceRedDotSettings() {
        int i = this.f2991t;
        if (i >= 0 && i < ((ArrayList) this.g).size()) {
            return (Long) ((ArrayList) this.g).get(this.f2991t);
        }
        return null;
    }

    public final void LJIIZILJ() {
        List<PoiOptionStruct> list;
        this.n = false;
        List<PoiClassFilterOptionStruct> listLJFF = LJFF();
        if (listLJFF == null) {
            return;
        }
        Iterator<PoiClassFilterOptionStruct> it = listLJFF.iterator();
        while (it.hasNext() && (list = it.next().optionStructList) != null) {
            for (PoiOptionStruct poiOptionStruct : list) {
                if (!poiOptionStruct.isDefault && poiOptionStruct.isSelected) {
                    this.n = true;
                    return;
                }
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [T, kotlin.Unit] */
    public final void LJIJ() {
        int i;
        View filterTip = getFilterTip();
        if (LIZLLL()) {
            CallScope callScope = new CallScope();
            AwemePaasTargetUtilsKt.getCurrentAppTarget();
            if (!callScope.getHasMatched()) {
                callScope.getCallResult().value = Unit.INSTANCE;
            }
            callScope.getCallResult();
            i = 0;
        } else {
            i = 8;
        }
        filterTip.setVisibility(i);
    }

    public final InterfaceC1177850geC getScrollableBackgroundOfPopupWindow() {
        SmartImageView smartImageViewLJ = getPopWindow().LIZLLL.LJ();
        if (smartImageViewLJ instanceof SmartImageView) {
            final C1177810ge8 c1177810ge8 = new C1177810ge8(smartImageViewLJ);
            TimonTransmit.android_view_View_post(this, new Runnable() { // from class: X.0geg
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C1177810ge8 c1177810ge82 = c1177810ge8;
                    C1179550ggw c1179550ggw = this;
                    c1179550ggw.getClass();
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(c1179550ggw, new int[2]);
                    c1177810ge82.LJII = -(r1[1] + c1179550ggw.getHeight() + ((int) C938603ev.LIZ(20)));
                }
            });
            addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: X.0gh3
                @Override // android.view.View.OnAttachStateChangeListener
                public final void onViewDetachedFromWindow(View v) {
                    Intrinsics.checkNotNullParameter(v, "v");
                }

                @Override // android.view.View.OnAttachStateChangeListener
                public final void onViewAttachedToWindow(View view) {
                    Intrinsics.checkNotNullParameter(view, "view");
                    C1177810ge8 c1177810ge82 = c1177810ge8;
                    this.getClass();
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(view, new int[2]);
                    c1177810ge82.LJII = -(r1[1] + view.getHeight() + ((int) C938603ev.LIZ(20)));
                    this.removeOnAttachStateChangeListener(this);
                }
            });
            return c1177810ge8;
        }
        return null;
    }

    @Override // X.C0B8B
    public final void LIZ() {
        List<PoiClassFilterOptionStruct> listLJFF = LJFF();
        if (listLJFF != null) {
            Iterator<PoiClassFilterOptionStruct> it = listLJFF.iterator();
            while (it.hasNext()) {
                List<PoiOptionStruct> list = it.next().optionStructList;
                if (list != null) {
                    for (PoiOptionStruct poiOptionStruct : list) {
                        poiOptionStruct.isSelected = poiOptionStruct.isDefault;
                    }
                }
            }
            getPopWindow().LJFF(listLJFF);
            LJIIZILJ();
            LJIIL(this.n, true);
            FilterOption filterOptionLJI = LJI(this.f2991t);
            LJIILL(filterOptionLJI);
            LJIILJJIL(filterOptionLJI, listLJFF);
            this.o.set(this.f2991t, filterOptionLJI);
            InterfaceC1178310gew interfaceC1178310gew = this.a;
            FilterOption filterOption = this.o.get(this.f2991t);
            Intrinsics.checkNotNullExpressionValue(filterOption, "get(...)");
            interfaceC1178310gew.LIZ(filterOption);
        }
    }

    public final boolean LIZLLL() {
        List<PoiClassFilterOptionStruct> listLJFF = LJFF();
        if (listLJFF == null || C0YWQ.LIZ().getBoolean("search_filter_tip_click", false)) {
            return false;
        }
        Long currentEntranceRedDotSettings = getCurrentEntranceRedDotSettings();
        if (currentEntranceRedDotSettings != null) {
            long jLongValue = currentEntranceRedDotSettings.longValue();
            if (jLongValue > 0 && System.currentTimeMillis() / 1000 < jLongValue) {
                return true;
            }
        }
        Iterator<PoiClassFilterOptionStruct> it = listLJFF.iterator();
        while (it.hasNext()) {
            List<PoiOptionStruct> list = it.next().optionStructList;
            if (list != null) {
                Iterator<PoiOptionStruct> it2 = list.iterator();
                while (it2.hasNext()) {
                    if (it2.next().canShowDot()) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public final void setPopupWindowLocation(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        this.q = view;
    }

    public final FilterOption LJI(int i) {
        FilterOption filterOption = this.o.get(i);
        Intrinsics.checkNotNullExpressionValue(filterOption, "get(...)");
        return filterOption;
    }

    public final void setTabIndex(int i) {
        this.s = this.f2991t;
        this.f2991t = i;
        LJIILLIIL(i, false);
        LIZJ(i);
    }

    public final boolean LJ(int i) {
        if (i >= 0 && i < this.o.size() && i < getFilterSettingsList().size()) {
            return true;
        }
        return false;
    }

    public final List<PoiClassFilterOptionStruct> LJII(int i) {
        if (LJ(i)) {
            return getFilterSettingsList().get(i);
        }
        return null;
    }

    public final void setSearchParam(C900900ZFt searchParam) {
        Intrinsics.checkNotNullParameter(searchParam, "searchParam");
        if (LJ(this.f2991t)) {
            ((ArrayList) this.r).set(this.f2991t, searchParam);
        }
    }

    public final boolean LJIIIIZZ(int i) {
        List<PoiOptionStruct> list;
        List<PoiClassFilterOptionStruct> listLJII = LJII(i);
        if (listLJII == null) {
            return false;
        }
        Iterator<PoiClassFilterOptionStruct> it = listLJII.iterator();
        while (it.hasNext() && (list = it.next().optionStructList) != null) {
            for (PoiOptionStruct poiOptionStruct : list) {
                if (!poiOptionStruct.isDefault && poiOptionStruct.isSelected) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.w.SearchFilterView", "com_ss_android_ugc_aweme_discover_widget_SearchFilterView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LIZJ(final int i) {
        Lazy lazy = FilterSettingsModel.LIZ;
        InterfaceC899920ZBz interfaceC899920ZBz = getSettingsObserverMap().get(Integer.valueOf(i));
        if (interfaceC899920ZBz == null) {
            interfaceC899920ZBz = new InterfaceC899920ZBz() { // from class: X.0gh0
                @Override // X.InterfaceC899920ZBz
                public final void LIZ(long j, boolean z) {
                    if (z) {
                        this.LIZ.LJIIJJI(true);
                    }
                    C1179550ggw c1179550ggw = this.LIZ;
                    int i2 = i;
                    if (!c1179550ggw.LJIIIIZZ(i2)) {
                        if (i2 >= 0 && i2 < ((ArrayList) c1179550ggw.g).size()) {
                            ((ArrayList) c1179550ggw.g).set(i2, Long.valueOf(j));
                        }
                        if (c1179550ggw.LJ(i2)) {
                            c1179550ggw.o.set(i2, new FilterOption("0", "0", ""));
                            c1179550ggw.LJIILLIIL(i2, true);
                        }
                    }
                }
            };
            getSettingsObserverMap().put(Integer.valueOf(i), interfaceC899920ZBz);
        }
        String strLJ = C1165780gKj.LJ(i);
        Intrinsics.checkNotNullExpressionValue(strLJ, "getTabName(...)");
        List arrayList = (List) FilterSettingsModel.LIZIZ().get(strLJ);
        if (arrayList == null) {
            arrayList = new ArrayList();
        }
        Iterator it = arrayList.iterator();
        while (true) {
            if (it.hasNext()) {
                if (Intrinsics.areEqual(((Reference) it.next()).get(), interfaceC899920ZBz)) {
                    break;
                }
            } else {
                arrayList.add(new WeakReference(interfaceC899920ZBz));
                break;
            }
        }
        FilterSettingsModel.LIZIZ().put(strLJ, arrayList);
    }

    public final void LJIIIZ(int i) {
        if (LJIIIIZZ(this.f2991t) || i < 0) {
            return;
        }
        this.o.clear();
        getFilterSettingsList().clear();
        ((ArrayList) this.g).clear();
        int i2 = 0;
        while (true) {
            this.o.add(i2, new FilterOption("0", "0", ""));
            getFilterSettingsList().add(i2, new ArrayList());
            ((ArrayList) this.g).add(i2, 0L);
            ((ArrayList) this.r).add(i2, null);
            if (i2 == i) {
                break;
            } else {
                i2++;
            }
        }
        int i3 = 0;
        while (true) {
            LJIILLIIL(i3, false);
            LIZJ(i3);
            if (i3 != i) {
                i3++;
            } else {
                return;
            }
        }
    }

    public final void LJIILL(FilterOption filterOption) {
        Intrinsics.checkNotNullParameter(filterOption, "filterOption");
        List<PoiClassFilterOptionStruct> listLJFF = LJFF();
        if (listLJFF == null) {
            return;
        }
        filterOption.clear();
        int i = 0;
        for (Object obj : listLJFF) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            PoiClassFilterOptionStruct poiClassFilterOptionStruct = (PoiClassFilterOptionStruct) obj;
            List<PoiOptionStruct> list = poiClassFilterOptionStruct.optionStructList;
            if (list != null) {
                for (PoiOptionStruct poiOptionStruct : list) {
                    if (poiOptionStruct.isSelected) {
                        String str = poiClassFilterOptionStruct.name;
                        String str2 = "";
                        if (str == null) {
                            str = "";
                        }
                        String str3 = poiOptionStruct.value;
                        if (str3 != null) {
                            str2 = str3;
                        }
                        filterOption.putOption(str, str2);
                    }
                }
            }
            i = i2;
        }
    }

    public final void LJIIJJI(boolean z) {
        FragmentActivity fragmentActivity;
        PropertyManager propertyManager;
        FragmentActivity fragmentActivity2;
        if (z) {
            Iterator<List<PoiClassFilterOptionStruct>> it = getFilterSettingsList().iterator();
            while (it.hasNext()) {
                Iterator<PoiClassFilterOptionStruct> it2 = it.next().iterator();
                while (it2.hasNext()) {
                    List<PoiOptionStruct> list = it2.next().optionStructList;
                    if (list != null) {
                        for (PoiOptionStruct poiOptionStruct : list) {
                            poiOptionStruct.isSelected = poiOptionStruct.isDefault;
                        }
                    }
                }
            }
            LJIIZILJ();
        }
        if (C0ZDO.LIZ(getMFragmentActivity())) {
            C1179570ggy c1179570ggy = this.k;
            if (c1179570ggy != null) {
                c1179570ggy.LIZ();
            }
            C1179570ggy c1179570ggy2 = null;
            if (C0ZDO.LIZ(getContext())) {
                String str = C1165780gKj.LIZ;
                int defaultIcon = getDefaultIcon();
                int selectIcon = getSelectIcon();
                int unselectIcon = getUnselectIcon();
                int selectIcon2 = getSelectIcon();
                DmtTextView filterText = getFilterText();
                Intrinsics.checkNotNullExpressionValue(filterText, "<get-filterText>(...)");
                ImageView filterIcon = getFilterIcon();
                Intrinsics.checkNotNullExpressionValue(filterIcon, "<get-filterIcon>(...)");
                c1179570ggy2 = new C1179570ggy(defaultIcon, selectIcon, unselectIcon, selectIcon2, filterText, filterIcon);
            }
            this.k = c1179570ggy2;
            if (c1179570ggy2 != null) {
                Context context = c1179570ggy2.LIZ.getContext();
                if ((context instanceof FragmentActivity) && (fragmentActivity2 = (FragmentActivity) context) != null && C0ZIJ.LIZIZ(fragmentActivity2).a != null) {
                    PropertyManager.hl1(true, c1179570ggy2.LJIILJJIL, c1179570ggy2.LJIILL);
                }
            }
            C1179570ggy c1179570ggy3 = this.k;
            if (c1179570ggy3 != null) {
                Context context2 = c1179570ggy3.LIZ.getContext();
                if ((context2 instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) context2) != null && (propertyManager = C0ZIJ.LIZIZ(fragmentActivity).a) != null) {
                    propertyManager.Yk1(true, new InterfaceC1177720gdz[]{c1179570ggy3.LJIILJJIL, c1179570ggy3.LJIILL});
                }
            }
        } else {
            C1179570ggy c1179570ggy4 = this.k;
            if (c1179570ggy4 != null) {
                c1179570ggy4.LIZ();
            }
        }
        LJIIL(this.n, this.p);
        LJIILIIL(this.n, this.p);
    }

    @Override // X.InterfaceC1181090gjQ
    public final void LIZIZ(PoiOptionStruct struct) {
        String str;
        String str2;
        String str3;
        SearchCommonMobParam searchCommonMobParamLIZ;
        SearchCommonMobParam searchCommonMobParamLIZ2;
        String str4;
        List<PoiOptionStruct> list;
        Intrinsics.checkNotNullParameter(struct, "struct");
        if (struct.isSelected) {
            return;
        }
        struct.isSelected = true;
        int i = struct.type;
        List<PoiClassFilterOptionStruct> listLJFF = LJFF();
        if (listLJFF == null) {
            return;
        }
        if (i >= 0 && i < listLJFF.size() && (list = listLJFF.get(i).optionStructList) != null) {
            for (PoiOptionStruct poiOptionStruct : list) {
                if (!Intrinsics.areEqual(poiOptionStruct.value, struct.value)) {
                    poiOptionStruct.isSelected = false;
                }
            }
        }
        getPopWindow().LJFF(listLJFF);
        LJIIZILJ();
        LJIIL(this.n, true);
        FilterOption filterOptionLJI = LJI(this.f2991t);
        LJIILL(filterOptionLJI);
        LJIILJJIL(filterOptionLJI, listLJFF);
        this.o.set(this.f2991t, filterOptionLJI);
        InterfaceC1178310gew interfaceC1178310gew = this.a;
        FilterOption filterOption = this.o.get(this.f2991t);
        Intrinsics.checkNotNullExpressionValue(filterOption, "get(...)");
        interfaceC1178310gew.LIZ(filterOption);
        int i2 = struct.type;
        List<PoiClassFilterOptionStruct> listLJFF2 = LJFF();
        String str5 = "";
        if (listLJFF2 == null || i2 < 0 || i2 >= listLJFF2.size() || (str = listLJFF2.get(i2).logName) == null) {
            str = "";
        }
        String str6 = struct.logValue;
        if (str6 == null) {
            str6 = "";
        }
        ISearchCommonMobParamProvider iSearchCommonMobParamProviderLIZ = C1178580gfN.LIZ.LIZ();
        C900900ZFt c900900ZFt = (C900900ZFt) ((ArrayList) this.r).get(this.f2991t);
        String str7 = null;
        if (c900900ZFt != null) {
            str2 = c900900ZFt.LIZIZ;
        } else {
            str2 = null;
        }
        C882420Ycn c882420Ycn = C1972707hK.LIZ;
        if (iSearchCommonMobParamProviderLIZ != null && (searchCommonMobParamLIZ2 = iSearchCommonMobParamProviderLIZ.LIZ()) != null && (str4 = searchCommonMobParamLIZ2.LIZ) != null) {
            str5 = str4;
        }
        String strLIZIZ = c882420Ycn.LIZIZ(str5);
        if (TextUtils.equals("general_search", str2)) {
            str2 = "general";
        }
        EventMapBuilder eventMapBuilder = new EventMapBuilder();
        eventMapBuilder.appendParam("search_type", str2);
        if (c900900ZFt != null) {
            str3 = c900900ZFt.LIZ;
        } else {
            str3 = null;
        }
        eventMapBuilder.appendParam("search_keyword", str3);
        if (iSearchCommonMobParamProviderLIZ != null && (searchCommonMobParamLIZ = iSearchCommonMobParamProviderLIZ.LIZ()) != null) {
            str7 = searchCommonMobParamLIZ.LIZ;
        }
        eventMapBuilder.appendParam("search_id", str7);
        eventMapBuilder.appendParam("filter_type", str);
        eventMapBuilder.appendParam("filter_option", str6);
        eventMapBuilder.appendParam("log_pb", strLIZIZ);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("choose_search_filter", C16EO.LJJJJLL(eventMapBuilder.builder()), "com.ss.android.ugc.aweme.discover.widget.SearchFilterView", "com.ss.android.ugc.aweme.discover.widget.SearchFilterView", "mobChooseFilterEvent", "(Lcom/ss/android/ugc/aweme/discover/model/globaldoodle/PoiOptionStruct;)V", "0");
    }

    public static void LJIILJJIL(FilterOption filterOption, List list) {
        String str;
        PoiOptionStruct poiOptionStruct;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            PoiClassFilterOptionStruct poiClassFilterOptionStruct = (PoiClassFilterOptionStruct) it.next();
            String str2 = poiClassFilterOptionStruct.name;
            if (str2 == null) {
                str2 = "";
            }
            String option = filterOption.getOption(str2);
            List<PoiOptionStruct> list2 = poiClassFilterOptionStruct.optionStructList;
            if (list2 != null && (poiOptionStruct = list2.get(poiClassFilterOptionStruct.defaultIndex)) != null) {
                str = poiOptionStruct.value;
            } else {
                str = null;
            }
            if (!Intrinsics.areEqual(option, str)) {
                filterOption.setFilterSearch(true);
                return;
            }
        }
        filterOption.setFilterSearch(false);
    }

    public final void LJIILIIL(boolean z, boolean z2) {
        C1179570ggy c1179570ggy = this.k;
        if (C0ZDO.LIZ(getMFragmentActivity()) && c1179570ggy != null) {
            c1179570ggy.LIZJ(z2, z);
        } else if (!z2 && !z) {
            getFilterText().setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.__res_0x7f060198));
        } else {
            getFilterText().setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.TextPrimary));
        }
    }

    public final void LJIIJ(boolean z, boolean z2) {
        int i;
        String str;
        String str2;
        String str3;
        String str4;
        SearchCommonMobParam searchCommonMobParamLIZ;
        SearchCommonMobParam searchCommonMobParamLIZ2;
        ISearchCommonMobParamProvider iSearchCommonMobParamProviderLIZ = C1178580gfN.LIZ.LIZ();
        List<C900900ZFt> list = this.r;
        if (z || (i = this.s) == -1) {
            i = this.f2991t;
        }
        C900900ZFt c900900ZFt = (C900900ZFt) ((ArrayList) list).get(i);
        C882420Ycn c882420Ycn = C1972707hK.LIZ;
        if (iSearchCommonMobParamProviderLIZ == null || (searchCommonMobParamLIZ2 = iSearchCommonMobParamProviderLIZ.LIZ()) == null || (str = searchCommonMobParamLIZ2.LIZ) == null) {
            str = "";
        }
        String strLIZIZ = c882420Ycn.LIZIZ(str);
        EventMapBuilder eventMapBuilder = new EventMapBuilder();
        String str5 = null;
        if (iSearchCommonMobParamProviderLIZ != null && (searchCommonMobParamLIZ = iSearchCommonMobParamProviderLIZ.LIZ()) != null) {
            str2 = searchCommonMobParamLIZ.LIZ;
        } else {
            str2 = null;
        }
        eventMapBuilder.appendParam("search_id", str2);
        if (c900900ZFt != null) {
            str3 = c900900ZFt.LIZIZ;
        } else {
            str3 = null;
        }
        eventMapBuilder.appendParam("search_type", str3);
        if (c900900ZFt != null) {
            str5 = c900900ZFt.LIZ;
        }
        eventMapBuilder.appendParam("search_keyword", str5);
        eventMapBuilder.appendParam("filter_type", "by_all");
        if (z2) {
            str4 = "click_blank";
        } else if (z) {
            str4 = "open_filter";
        } else {
            str4 = "close_filter";
        }
        eventMapBuilder.appendParam("button_type", str4);
        eventMapBuilder.appendParam("log_pb", strLIZIZ);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("click_search_filter", C16EO.LJJJJLL(eventMapBuilder.builder()), "com.ss.android.ugc.aweme.discover.widget.SearchFilterView", "com.ss.android.ugc.aweme.discover.widget.SearchFilterView", "mobClickFilterEvent", "(ZZ)V", "0");
    }

    public final void LJIIL(boolean z, boolean z2) {
        if (LIZLLL()) {
            View filterContainer = getFilterContainer();
            Lazy lazy = SearchTools.LIZ;
            filterContainer.setContentDescription(SearchTools.LJIILIIL(R.string.__res_0x7f110c10));
        } else {
            View filterContainer2 = getFilterContainer();
            Lazy lazy2 = SearchTools.LIZ;
            filterContainer2.setContentDescription(SearchTools.LJIILIIL(R.string.__res_0x7f110c0c));
        }
        C1179570ggy c1179570ggy = this.k;
        if (C0ZDO.LIZ(getMFragmentActivity()) && c1179570ggy != null) {
            c1179570ggy.LIZIZ(z, z2);
            return;
        }
        if (z2) {
            if (z) {
                getFilterIcon().setImageDrawable(ContextCompat.getDrawable(getContext(), getSelectIcon()));
                return;
            } else {
                getFilterIcon().setImageDrawable(ContextCompat.getDrawable(getContext(), getUnselectIcon()));
                return;
            }
        }
        if (z) {
            getFilterIcon().setImageDrawable(ContextCompat.getDrawable(getContext(), getSelectIcon()));
        } else {
            getFilterIcon().setImageDrawable(ContextCompat.getDrawable(getContext(), getDefaultIcon()));
        }
    }

    public final void LJIILLIIL(int i, boolean z) {
        List<PoiClassFilterOptionStruct> listLJFF;
        List<PoiClassFilterOptionStruct> listLJII = LJII(i);
        if (z || listLJII == null || listLJII.isEmpty()) {
            List settings = FilterSettingsModel.LIZJ(i);
            Intrinsics.checkNotNullParameter(settings, "settings");
            ArrayList arrayList = (ArrayList) settings;
            int size = arrayList.size();
            for (int i2 = 0; i2 < size; i2++) {
                PoiClassFilterOptionStruct poiClassFilterOptionStruct = (PoiClassFilterOptionStruct) arrayList.get(i2);
                int i3 = poiClassFilterOptionStruct.defaultIndex;
                List<PoiOptionStruct> list = poiClassFilterOptionStruct.optionStructList;
                if (list != null) {
                    int i4 = 0;
                    for (Object obj : list) {
                        int i5 = i4 + 1;
                        if (i4 < 0) {
                            CollectionsKt__CollectionsKt.throwIndexOverflow();
                        }
                        PoiOptionStruct poiOptionStruct = (PoiOptionStruct) obj;
                        if (i4 == i3) {
                            poiOptionStruct.isDefault = true;
                            poiOptionStruct.isSelected = true;
                        }
                        poiOptionStruct.type = i2;
                        i4 = i5;
                    }
                }
            }
            if (LJ(i)) {
                getFilterSettingsList().set(i, CollectionsKt___CollectionsKt.toMutableList((Collection) settings));
            }
        }
        if (i == this.f2991t && (listLJFF = LJFF()) != null) {
            LJIJ();
            getPopWindow().LJFF(listLJFF);
            boolean zLJIIIIZZ = LJIIIIZZ(i);
            LJIIL(zLJIIIIZZ, getPopIsShow());
            LJIILIIL(zLJIIIIZZ, getPopIsShow());
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C1179550ggw(final Context context, InterfaceC1178310gew filterListener) {
        C1176080gbL c1176080gbL;
        MutableLiveData<Boolean> mutableLiveData;
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(filterListener, "filterListener");
        this.a = filterListener;
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, ReportExperiment.MASK_REPORT));
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 241));
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 242));
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 243));
        this.f = LazyKt__LazyJVMKt.lazy(AFLambdaS324S0000000_26.get$arr$(271));
        this.g = new ArrayList();
        this.j = LazyKt__LazyJVMKt.lazy(new ALambdaS551S0200000_26(context, this, 21));
        this.l = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 244));
        this.f2990m = LazyKt__LazyJVMKt.lazy(AFLambdaS323S0000000_25.get$arr$(198));
        this.o = new ArrayList<>();
        this.r = new ArrayList();
        this.s = -1;
        LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d321e, this);
        getPopWindow().setOnDismissListener(new PopupWindow.OnDismissListener() { // from class: X.0ggz
            @Override // android.widget.PopupWindow.OnDismissListener
            public final void onDismiss() {
                NextLiveData<Integer> nextLiveDataYl1;
                Integer value;
                this.getFilterContainer().setEnabled(true);
                C1179550ggw c1179550ggw = this;
                c1179550ggw.p = false;
                PopWindowViewModel popWindowViewModel = c1179550ggw.i;
                if (popWindowViewModel != null) {
                    popWindowViewModel.Zk1(false);
                }
                C1179550ggw c1179550ggw2 = this;
                c1179550ggw2.LJIIJ(false, c1179550ggw2.getPopWindow().LJIIJ);
                C1179550ggw c1179550ggw3 = this;
                c1179550ggw3.LJIILIIL(c1179550ggw3.LJIIIIZZ(c1179550ggw3.f2991t), false);
                C1179550ggw c1179550ggw4 = this;
                c1179550ggw4.LJIIL(c1179550ggw4.LJIIIIZZ(c1179550ggw4.f2991t), false);
                SearchIntermediateViewModel searchIntermediateViewModel = this.h;
                if (searchIntermediateViewModel != null && (nextLiveDataYl1 = searchIntermediateViewModel.yl1()) != null && (value = nextLiveDataYl1.getValue()) != null && value.intValue() == 0) {
                    Context context2 = context;
                    Intrinsics.checkNotNull(context2, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
                    C1219190his.LIZ((FragmentActivity) context2).Zk1(true);
                }
                View filterContainer = this.getFilterContainer();
                Lazy lazy = SearchTools.LIZ;
                filterContainer.announceForAccessibility(SearchTools.LJIILIIL(R.string.__res_0x7f110c0e));
            }
        });
        C1180980gjF popWindow = getPopWindow();
        popWindow.getClass();
        popWindow.LJIILJJIL = this;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(getFilterContainer(), new ACListenerS63S0100000_26(this, 13));
        C1180980gjF popWindow2 = getPopWindow();
        View filterContainer = getFilterContainer();
        popWindow2.getClass();
        if (filterContainer != null) {
            popWindow2.LJIILLIIL = new WeakReference<>(filterContainer);
        }
        LJIIL(false, false);
        LJIILIIL(false, false);
        if (context instanceof FragmentActivity) {
            FragmentActivity fragmentActivity = (FragmentActivity) context;
            this.i = (PopWindowViewModel) ViewModelProviders.of(fragmentActivity).get(PopWindowViewModel.class);
            SearchIntermediateViewModel.Companion.getClass();
            this.h = SearchIntermediateViewModel.Companion.LIZIZ(fragmentActivity);
            if (SearchAmbientRefactorAB.LIZ() && (c1176080gbL = (C1176080gbL) ViewModelProviders.of(fragmentActivity).get(C1176080gbL.class)) != null && (mutableLiveData = c1176080gbL.d) != null) {
                mutableLiveData.observe((LifecycleOwner) context, new C513810Jyi(new ALambdaS910S0100000_26(this, 111)));
            }
        }
        int iLIZ = (int) C938603ev.LIZ(12);
        setPadding(iLIZ, 0, iLIZ, 0);
        getFilterText().setVisibility(8);
    }
}
