package X;

import Y.AObjectS174S0100000_37;
import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.dito.baseview.DitoStickLayout;
import com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView;
import com.bytedance.ies.ugc.aweme.dito.core.DitoFragment;
import com.bytedance.ies.ugc.aweme.dito.core.viewmodel.DitoViewModel;
import com.bytedance.ies.ugc.aweme.dito.data.DitoNode;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.android.material.tabs.TabLayout;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.dito.poi.ClickInterceptedTabLayout;
import com.ss.android.ugc.aweme.dito.poi.entity.PoiDetailTagData;
import com.ss.android.ugc.aweme.dito.poi.entity.PoiTag;
import com.ss.android.ugc.aweme.dito.poi.entity.PoiTagOptionType;
import com.ss.android.ugc.aweme.poi.model.PoiBundle;
import com.ss.android.ugc.aweme.poi.model.PoiDetail;
import defpackage.v2;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ALambdaS118S1200000_37;
import kotlin.jvm.internal.ALambdaS136S0101000_37;
import kotlin.jvm.internal.ALambdaS868S0100000_37;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0zrY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1916490zrY extends BaseDitoView<C1909060zfZ> {
    public String A;
    public boolean B;
    public boolean C;
    public boolean D;
    public ClickInterceptedTabLayout E;
    public final Map<String, Integer> F;
    public final Map<String, Integer> G;
    public final List<Disposable> H;
    public PoiBundle v;
    public PoiDetail w;
    public int x;
    public String y;
    public int z;

    @Override // com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView
    public final void onDestroy() {
        super.onDestroy();
        LJJJJZI();
    }

    public final void LJJJJZI() {
        Iterator<Disposable> it = this.H.iterator();
        while (it.hasNext()) {
            it.next().dispose();
        }
        ((ArrayList) this.H).clear();
    }

    @Override // com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView
    public final void onCreate() {
        View viewLIZ;
        DitoViewModel ditoViewModel;
        DitoFragment ditoFragment;
        C1299540joT c1299540joT;
        super.onCreate();
        Object obj = getDitoViewModel().z.get("inflater_manager");
        ClickInterceptedTabLayout clickInterceptedTabLayout = null;
        if ((obj instanceof C1299540joT) && (c1299540joT = (C1299540joT) obj) != null) {
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            viewLIZ = c1299540joT.LIZ(context, R.layout.__res_0x7f0d28a3, this);
        } else {
            viewLIZ = null;
        }
        addView(viewLIZ);
        if (viewLIZ != null) {
            clickInterceptedTabLayout = (ClickInterceptedTabLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZ, R.id.txs);
        }
        this.E = clickInterceptedTabLayout;
        C1909060zfZ model = getModel();
        if (model != null && (ditoViewModel = model.LIZ) != null && (ditoFragment = ditoViewModel.a) != null) {
            getDataCenter().LJJIJIIJI().observe(ditoFragment, new AObjectS174S0100000_37(this, 57));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v0 */
    /* JADX WARN: Type inference failed for: r10v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r10v3 */
    @Override // com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView
    public final void LJJJJI() throws Throwable {
        PoiBundle poiBundle;
        PoiDetail poiDetail;
        PoiDetailTagData poiDetailTagDataLIZJ;
        String selectedTabId;
        int i;
        boolean z;
        String cityCode;
        String str;
        String str2;
        String str3;
        String backendType;
        String displayText;
        String str4;
        String str5;
        String selectedTabId2;
        String str6;
        String str7;
        PoiDetailTagData poiDetailTagDataLIZJ2;
        String selectedTabId3;
        PoiDetailTagData poiDetailTagDataLIZJ3;
        PoiDetailTagData poiDetailTagDataLIZJ4;
        super.LJJJJI();
        Object obj = getDitoViewModel().z.get("poi_bundle");
        if (obj instanceof PoiBundle) {
            poiBundle = (PoiBundle) obj;
        } else {
            poiBundle = null;
        }
        this.v = poiBundle;
        Object obj2 = getDitoViewModel().z.get("poi_detail");
        if (obj2 instanceof PoiDetail) {
            poiDetail = (PoiDetail) obj2;
        } else {
            poiDetail = null;
        }
        this.w = poiDetail;
        if (this.C) {
            return;
        }
        this.C = true;
        C1909060zfZ model = getModel();
        if (model != null && (poiDetailTagDataLIZJ = model.LIZJ()) != null) {
            final List<PoiTag> poiTagDataList = poiDetailTagDataLIZJ.getPoiTagDataList();
            ?? r10 = 0;
            if (poiTagDataList != null && !poiTagDataList.isEmpty()) {
                setVisibility(0);
                String displayText2 = poiTagDataList.get(0).getDisplayText();
                if (displayText2 == null) {
                    displayText2 = "";
                }
                this.y = displayText2;
                this.z = poiTagDataList.get(0).getOptionType();
                C1909060zfZ model2 = getModel();
                if (model2 != null && (poiDetailTagDataLIZJ4 = model2.LIZJ()) != null) {
                    selectedTabId = poiDetailTagDataLIZJ4.getSelectedTabId();
                } else {
                    selectedTabId = null;
                }
                if (!TextUtils.isEmpty(selectedTabId)) {
                    int size = poiTagDataList.size();
                    i = 0;
                    while (true) {
                        if (i < size) {
                            String tabId = poiTagDataList.get(i).getTabId();
                            C1909060zfZ model3 = getModel();
                            if (model3 != null && (poiDetailTagDataLIZJ3 = model3.LIZJ()) != null) {
                                selectedTabId3 = poiDetailTagDataLIZJ3.getSelectedTabId();
                            } else {
                                selectedTabId3 = null;
                            }
                            if (Intrinsics.areEqual(tabId, selectedTabId3)) {
                                this.x = i;
                                String displayText3 = poiTagDataList.get(i).getDisplayText();
                                if (displayText3 == null) {
                                    displayText3 = "";
                                }
                                this.y = displayText3;
                                this.A = LJJJLIIL(i);
                            } else {
                                i++;
                            }
                        } else {
                            i = 0;
                            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                            C1909060zfZ model4 = getModel();
                            if (model4 != null && (poiDetailTagDataLIZJ2 = model4.LIZJ()) != null) {
                                selectedTabId2 = poiDetailTagDataLIZJ2.getSelectedTabId();
                            } else {
                                selectedTabId2 = null;
                            }
                            eventMapBuilderNewBuilder.appendParam("selected_tab_id", selectedTabId2);
                            PoiBundle poiBundle2 = this.v;
                            if (poiBundle2 == null || (str6 = poiBundle2.from) == null) {
                                str6 = "";
                            }
                            eventMapBuilderNewBuilder.appendParam("enter_from", str6);
                            PoiBundle poiBundle3 = this.v;
                            if (poiBundle3 == null || (str7 = poiBundle3.poiId) == null) {
                                str7 = "";
                            }
                            eventMapBuilderNewBuilder.appendParam("poi_id", str7);
                            Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
                            Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
                            C1002310c54.LIZJ("poi_city_tab_error", mapBuilder);
                        }
                    }
                } else {
                    i = 0;
                }
                getDitoViewModel().z.put("city_tab_rank", Integer.valueOf(i));
                getDitoViewModel().z.put("city_tab_name", this.y);
                getDitoViewModel().z.put("city_tab_option_type", Integer.valueOf(this.z));
                final ArrayList arrayList = new ArrayList();
                ClickInterceptedTabLayout clickInterceptedTabLayout = this.E;
                if (clickInterceptedTabLayout != null) {
                    clickInterceptedTabLayout.removeAllTabs();
                    clickInterceptedTabLayout.setOnTabSelectedListener(new TabLayout.OnTabSelectedListener() { // from class: X.0zrZ
                        @Override // com.google.android.material.tabs.TabLayout.BaseOnTabSelectedListener
                        public final void onTabReselected(TabLayout.Tab tab) {
                        }

                        @Override // com.google.android.material.tabs.TabLayout.BaseOnTabSelectedListener
                        public final void onTabUnselected(TabLayout.Tab tab) {
                        }

                        @Override // com.google.android.material.tabs.TabLayout.BaseOnTabSelectedListener
                        public final void onTabSelected(TabLayout.Tab tab) {
                            Object tag;
                            boolean zAreEqual;
                            String backendType2;
                            String cityCode2;
                            String str8;
                            C1909060zfZ model5;
                            DitoViewModel ditoViewModel;
                            DitoFragment ditoFragment;
                            RecyclerView recyclerView;
                            Integer num;
                            int iIntValue;
                            DitoViewModel ditoViewModel2;
                            DitoFragment ditoFragment2;
                            RecyclerView recyclerView2;
                            RecyclerView.LayoutManager layoutManager;
                            View viewFindViewByPosition;
                            String str9;
                            Boolean boolValueOf;
                            DitoViewModel ditoViewModel3;
                            boolean z2;
                            DitoNode ditoNode;
                            DitoStickLayout ditoStickLayoutAW;
                            if (tab != null && (tag = tab.getTag()) != null && (tag instanceof Integer)) {
                                int size2 = arrayList.size();
                                Number number = (Number) tag;
                                int iIntValue2 = number.intValue();
                                int top = 0;
                                if (iIntValue2 >= 0 && iIntValue2 < size2) {
                                    List<C1916510zra> list = arrayList;
                                    List<PoiTag> list2 = poiTagDataList;
                                    int i2 = 0;
                                    for (Object obj3 : list) {
                                        int i3 = i2 + 1;
                                        if (i2 < 0) {
                                            CollectionsKt__CollectionsKt.throwIndexOverflow();
                                        }
                                        ((C1916510zra) obj3).LIZ(list2.get(i2), i2, number.intValue());
                                        i2 = i3;
                                    }
                                    C1916490zrY c1916490zrY = this;
                                    int iIntValue3 = number.intValue();
                                    PoiTag poiTag = poiTagDataList.get(number.intValue());
                                    Pair<String, Integer> value = c1916490zrY.getDataCenter().LJZ().getValue();
                                    if (value != null && value.getSecond().intValue() == 0) {
                                        return;
                                    }
                                    String strLJJJLIIL = c1916490zrY.LJJJLIIL(iIntValue3);
                                    if (Intrinsics.areEqual(c1916490zrY.A, strLJJJLIIL)) {
                                        return;
                                    }
                                    c1916490zrY.getDataCenter().LJJJJZ(1, "pn_select_poi_common_tag").setValue(new JSONObject().put("data", poiTag));
                                    String strLIZ = C1911990zkI.LIZ(c1916490zrY.getModel());
                                    String str10 = "";
                                    if (strLIZ == null) {
                                        strLIZ = "";
                                    }
                                    c1916490zrY.getDataCenter().LJJIJLIJ().setValue(new C1909850zgq(strLJJJLIIL, new ALambdaS118S1200000_37(c1916490zrY, strLIZ, poiTag, 11)));
                                    c1916490zrY.getDitoViewModel().z.put("city_tab_rank", Integer.valueOf(iIntValue3));
                                    ConcurrentHashMap<String, Object> concurrentHashMap = c1916490zrY.getDitoViewModel().z;
                                    String displayText4 = poiTag.getDisplayText();
                                    if (displayText4 == null) {
                                        displayText4 = "";
                                    }
                                    concurrentHashMap.put("city_tab_name", displayText4);
                                    c1916490zrY.getDitoViewModel().z.put("city_tab_option_type", Integer.valueOf(poiTag.getOptionType()));
                                    C1909060zfZ model6 = c1916490zrY.getModel();
                                    if (model6 != null && (str9 = model6.LIZIZ.LIZIZ) != null) {
                                        C1909060zfZ model7 = c1916490zrY.getModel();
                                        if (model7 != null && (ditoViewModel3 = model7.LIZ) != null) {
                                            C1910320zhb c1910320zhb = (C1910320zhb) ((LinkedHashMap) ditoViewModel3.q).get(str9);
                                            if (c1910320zhb != null && (ditoNode = c1910320zhb.LIZ) != null && ditoNode.isStickNode() && (ditoStickLayoutAW = ditoViewModel3.a.aW()) != null && ditoStickLayoutAW.a.containsKey(str9)) {
                                                z2 = true;
                                            } else {
                                                z2 = false;
                                            }
                                            boolValueOf = Boolean.valueOf(z2);
                                        } else {
                                            boolValueOf = null;
                                        }
                                        zAreEqual = Intrinsics.areEqual(boolValueOf, Boolean.TRUE);
                                    } else {
                                        zAreEqual = false;
                                    }
                                    c1916490zrY.B = zAreEqual;
                                    if (zAreEqual && (model5 = c1916490zrY.getModel()) != null && (ditoViewModel = model5.LIZ) != null && (ditoFragment = ditoViewModel.a) != null && (recyclerView = ditoFragment.l) != null && (num = C0MF7.LIZ(recyclerView).first) != null && (iIntValue = num.intValue()) != -1) {
                                        C1909060zfZ model8 = c1916490zrY.getModel();
                                        if (model8 != null && (ditoViewModel2 = model8.LIZ) != null && (ditoFragment2 = ditoViewModel2.a) != null && (recyclerView2 = ditoFragment2.l) != null && (layoutManager = recyclerView2.getLayoutManager()) != null && (viewFindViewByPosition = layoutManager.findViewByPosition(iIntValue)) != null) {
                                            top = viewFindViewByPosition.getTop();
                                        }
                                        c1916490zrY.F.put(c1916490zrY.A, Integer.valueOf(iIntValue));
                                        c1916490zrY.G.put(c1916490zrY.A, Integer.valueOf(top));
                                    }
                                    String str11 = c1916490zrY.y;
                                    String displayText5 = poiTag.getDisplayText();
                                    if (displayText5 == null) {
                                        displayText5 = "";
                                    }
                                    PoiBundle poiBundle4 = c1916490zrY.v;
                                    if (poiBundle4 != null) {
                                        EventMapBuilder eventMapBuilderNewBuilder2 = EventMapBuilder.newBuilder();
                                        eventMapBuilderNewBuilder2.appendParam("enter_from", "poi_page");
                                        eventMapBuilderNewBuilder2.appendParam("from_tab", str11);
                                        eventMapBuilderNewBuilder2.appendParam("to_tab", displayText5);
                                        eventMapBuilderNewBuilder2.appendParam("from_tab_index", c1916490zrY.x + 1);
                                        eventMapBuilderNewBuilder2.appendParam("to_tab_index", iIntValue3 + 1);
                                        eventMapBuilderNewBuilder2.appendParam("poi_id", poiBundle4.poiId);
                                        PoiDetail poiDetail2 = c1916490zrY.w;
                                        if (poiDetail2 != null) {
                                            backendType2 = poiDetail2.getBackendType();
                                        } else {
                                            backendType2 = null;
                                        }
                                        eventMapBuilderNewBuilder2.appendParam("poi_backend_type", backendType2);
                                        PoiDetail poiDetail3 = c1916490zrY.w;
                                        if (poiDetail3 != null) {
                                            cityCode2 = poiDetail3.getCityCode();
                                        } else {
                                            cityCode2 = null;
                                        }
                                        if (C160M.LIZJ(cityCode2)) {
                                            str8 = ProfileManager.VERSION;
                                        } else {
                                            str8 = "0";
                                        }
                                        eventMapBuilderNewBuilder2.appendParam("poi_device_samecity", str8);
                                        eventMapBuilderNewBuilder2.appendParam("poi_enter_id", poiBundle4.sessionId);
                                        eventMapBuilderNewBuilder2.appendParam("poi_enter_page", poiBundle4.from);
                                        String str12 = poiBundle4.enterMethod;
                                        if (str12 == null && (str12 = poiBundle4.clickMethod) == null) {
                                            str12 = "";
                                        }
                                        eventMapBuilderNewBuilder2.appendParam("poi_enter_method", str12);
                                        eventMapBuilderNewBuilder2.appendParam("tab_type", "feed_tab");
                                        eventMapBuilderNewBuilder2.appendParam("tab_name", str11);
                                        C1015880cQx c1015880cQxLIZIZ = new C1001050c32(null).LIZIZ().LIZIZ(new ALambdaS136S0101000_37(c1916490zrY, iIntValue3, 5));
                                        Map<String, String> mapBuilder2 = eventMapBuilderNewBuilder2.builder();
                                        Intrinsics.checkNotNullExpressionValue(mapBuilder2, "builder(...)");
                                        c1015880cQxLIZIZ.LIZJ("switch_tab", mapBuilder2);
                                    }
                                    c1916490zrY.x = iIntValue3;
                                    String displayText6 = poiTag.getDisplayText();
                                    if (displayText6 != null) {
                                        str10 = displayText6;
                                    }
                                    c1916490zrY.y = str10;
                                    c1916490zrY.A = strLJJJLIIL;
                                    c1916490zrY.D = true;
                                }
                            }
                        }
                    });
                    clickInterceptedTabLayout.setInterceptListener(new ALambdaS868S0100000_37(this, 297));
                    double dMax = Math.max(24.0d - (Math.max(poiTagDataList.size() - 3, 0) * 4.0d), 4.0d);
                    int i2 = 0;
                    for (Object obj3 : poiTagDataList) {
                        int i3 = i2 + 1;
                        if (i2 < 0) {
                            CollectionsKt__CollectionsKt.throwIndexOverflow();
                        }
                        PoiTag poiTag = (PoiTag) obj3;
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(getContext()), R.layout.__res_0x7f0d28b2, this, r10);
                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.setPadding(UnitUtils.dp2px(dMax), r10, UnitUtils.dp2px(dMax), r10);
                        TabLayout.Tab tabNewTab = clickInterceptedTabLayout.newTab();
                        tabNewTab.setTag(Integer.valueOf(i2));
                        tabNewTab.setCustomView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                        if (i == i2) {
                            z = true;
                        } else {
                            z = false;
                        }
                        clickInterceptedTabLayout.addTab(tabNewTab, z);
                        PoiDetail poiDetail2 = this.w;
                        if (poiDetail2 != null) {
                            cityCode = poiDetail2.getCityCode();
                        } else {
                            cityCode = null;
                        }
                        if (C160M.LIZJ(cityCode)) {
                            str = ProfileManager.VERSION;
                        } else {
                            str = "0";
                        }
                        EventMapBuilder eventMapBuilderNewBuilder2 = EventMapBuilder.newBuilder();
                        eventMapBuilderNewBuilder2.appendParam("enter_from", "poi_page");
                        PoiBundle poiBundle4 = this.v;
                        if (poiBundle4 != null) {
                            str2 = poiBundle4.sessionId;
                        } else {
                            str2 = null;
                        }
                        eventMapBuilderNewBuilder2.appendParam("poi_enter_id", str2);
                        PoiBundle poiBundle5 = this.v;
                        if (poiBundle5 != null) {
                            str3 = poiBundle5.poiId;
                        } else {
                            str3 = null;
                        }
                        eventMapBuilderNewBuilder2.appendParam("poi_id", str3);
                        PoiDetail poiDetail3 = this.w;
                        if (poiDetail3 != null) {
                            backendType = poiDetail3.getBackendType();
                        } else {
                            backendType = null;
                        }
                        eventMapBuilderNewBuilder2.appendParam("poi_backend_type", backendType);
                        eventMapBuilderNewBuilder2.appendParam("poi_device_samecity", str);
                        eventMapBuilderNewBuilder2.appendParam("tab_order", i3);
                        if (poiTag != null) {
                            displayText = poiTag.getDisplayText();
                        } else {
                            displayText = null;
                        }
                        eventMapBuilderNewBuilder2.appendParam("tab_name", displayText);
                        PoiBundle poiBundle6 = this.v;
                        if (poiBundle6 != null) {
                            str4 = poiBundle6.from;
                        } else {
                            str4 = null;
                        }
                        eventMapBuilderNewBuilder2.appendParam("poi_enter_page", str4);
                        PoiBundle poiBundle7 = this.v;
                        if (poiBundle7 == null || ((str5 = poiBundle7.enterMethod) == null && (str5 = poiBundle7.clickMethod) == null)) {
                            str5 = "";
                        }
                        eventMapBuilderNewBuilder2.appendParam("poi_enter_method", str5);
                        eventMapBuilderNewBuilder2.appendParam("tab_type", "feed_tab");
                        Map<String, String> mapBuilder2 = eventMapBuilderNewBuilder2.builder();
                        Intrinsics.checkNotNullExpressionValue(mapBuilder2, "builder(...)");
                        C1002310c54.LIZJ("show_tab", mapBuilder2);
                        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                        C1916510zra c1916510zra = new C1916510zra(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                        c1916510zra.LIZ(poiTag, i2, i);
                        arrayList.add(c1916510zra);
                        i2 = i3;
                        r10 = 0;
                    }
                    return;
                }
                return;
            }
        }
        setVisibility(8);
    }

    public final String LJJJLIIL(int i) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(C1916490zrY.class.getName());
        sb.append("_position_");
        sb.append(i);
        return StringBuilderCache.release(sb);
    }

    @Override // com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView, com.bytedance.ies.ugc.aweme.dito.baseview.RoundFrameLayout, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.dit.p.com3.PoiDetailTagDitoViewV2", "com_ss_android_ugc_aweme_dito_poi_component_PoiDetailTagDitoViewV2_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1916490zrY(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.y = "";
        this.z = PoiTagOptionType.All.getValue();
        this.A = LJJJLIIL(0);
        this.F = new LinkedHashMap();
        this.G = new LinkedHashMap();
        this.H = new ArrayList();
    }
}
