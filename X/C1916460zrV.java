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
import com.bytedance.locallife.biz.common.utils.HostServiceUtilsKt;
import com.bytedance.locallife.dito.core.BaseDitoView;
import com.bytedance.locallife.dito.core.DitoFragment;
import com.bytedance.locallife.dito.core.viewmodel.DitoViewModel;
import com.bytedance.locallife.model.poi.resp.PoiDetail;
import com.bytedance.locallife.poi.dito.poi.ClickInterceptedTabLayout;
import com.bytedance.locallife.poi.dito.poi.entity.PoiDetailTagData;
import com.bytedance.locallife.poi.dito.poi.entity.PoiTag;
import com.bytedance.locallife.poi.dito.poi.entity.PoiTagOptionType;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.android.material.tabs.TabLayout;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.poi.model.PoiBundle;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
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

/* renamed from: X.0zrV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1916460zrV extends BaseDitoView<C1908990zfS> {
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

    @Override // com.bytedance.locallife.dito.core.BaseDitoView
    public final void onDestroy() {
        super.onDestroy();
        LJJJJIZL();
    }

    public final void LJJJJIZL() {
        Iterator<Disposable> it = this.H.iterator();
        while (it.hasNext()) {
            it.next().dispose();
        }
        ((ArrayList) this.H).clear();
    }

    @Override // com.bytedance.locallife.dito.core.BaseDitoView
    public final void onCreate() {
        View viewLIZ;
        DitoViewModel ditoViewModel;
        DitoFragment ditoFragment;
        C1018920cVr c1018920cVr;
        super.onCreate();
        Object obj = getDitoViewModel().A.get("inflater_manager");
        ClickInterceptedTabLayout clickInterceptedTabLayout = null;
        if ((obj instanceof C1018920cVr) && (c1018920cVr = (C1018920cVr) obj) != null) {
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "context");
            viewLIZ = c1018920cVr.LIZ(context, R.layout.__res_0x7f0d2d10, this);
        } else {
            viewLIZ = null;
        }
        addView(viewLIZ);
        if (viewLIZ != null) {
            clickInterceptedTabLayout = (ClickInterceptedTabLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZ, R.id.txs);
        }
        this.E = clickInterceptedTabLayout;
        C1908990zfS model = getModel();
        if (model != null && (ditoViewModel = model.LIZ) != null && (ditoFragment = ditoViewModel.a) != null) {
            getDataCenter().LJJIJIIJI().observe(ditoFragment, new AObjectS174S0100000_37(this, 34));
        }
    }

    @Override // com.bytedance.locallife.dito.core.BaseDitoView
    public final void LJJIL() throws Throwable {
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
        super.LJJIL();
        Object obj = getDitoViewModel().A.get("poi_bundle");
        if (obj instanceof PoiBundle) {
            poiBundle = (PoiBundle) obj;
        } else {
            poiBundle = null;
        }
        this.v = poiBundle;
        Object obj2 = getDitoViewModel().A.get("poi_detail");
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
        C1908990zfS model = getModel();
        if (model != null && (poiDetailTagDataLIZJ = model.LIZJ()) != null) {
            final List<PoiTag> poiTagDataList = poiDetailTagDataLIZJ.getPoiTagDataList();
            boolean z2 = false;
            if (poiTagDataList != null && !poiTagDataList.isEmpty()) {
                setVisibility(0);
                String displayText2 = poiTagDataList.get(0).getDisplayText();
                if (displayText2 == null) {
                    displayText2 = "";
                }
                this.y = displayText2;
                this.z = poiTagDataList.get(0).getOptionType();
                C1908990zfS model2 = getModel();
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
                            C1908990zfS model3 = getModel();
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
                                this.A = LJJJJJ(i);
                            } else {
                                i++;
                            }
                        } else {
                            i = 0;
                            C1909230zfq c1909230zfq = new C1909230zfq();
                            C1908990zfS model4 = getModel();
                            if (model4 != null && (poiDetailTagDataLIZJ2 = model4.LIZJ()) != null) {
                                selectedTabId2 = poiDetailTagDataLIZJ2.getSelectedTabId();
                            } else {
                                selectedTabId2 = null;
                            }
                            c1909230zfq.LJ("selected_tab_id", selectedTabId2);
                            PoiBundle poiBundle2 = this.v;
                            if (poiBundle2 == null || (str6 = poiBundle2.from) == null) {
                                str6 = "";
                            }
                            c1909230zfq.LJ("enter_from", str6);
                            PoiBundle poiBundle3 = this.v;
                            if (poiBundle3 == null || (str7 = poiBundle3.poiId) == null) {
                                str7 = "";
                            }
                            c1909230zfq.LJ("poi_id", str7);
                            Map<String, String> map = c1909230zfq.LIZ;
                            Intrinsics.checkNotNullExpressionValue(map, "builder.builder()");
                            C1015280cPz.LIZJ("poi_city_tab_error", map);
                        }
                    }
                } else {
                    i = 0;
                }
                getDitoViewModel().A.put("city_tab_rank", Integer.valueOf(i));
                getDitoViewModel().A.put("city_tab_name", this.y);
                getDitoViewModel().A.put("city_tab_option_type", Integer.valueOf(this.z));
                final ArrayList arrayList = new ArrayList();
                ClickInterceptedTabLayout clickInterceptedTabLayout = this.E;
                if (clickInterceptedTabLayout != null) {
                    clickInterceptedTabLayout.removeAllTabs();
                    clickInterceptedTabLayout.setOnTabSelectedListener(new TabLayout.OnTabSelectedListener() { // from class: X.0zrU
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
                            C1908990zfS model5;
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
                            if (tab != null && (tag = tab.getTag()) != null && (tag instanceof Integer)) {
                                int size2 = arrayList.size();
                                Number number = (Number) tag;
                                int iIntValue2 = number.intValue();
                                int top = 0;
                                if (iIntValue2 >= 0 && iIntValue2 < size2) {
                                    List<C1916470zrW> list = arrayList;
                                    List<PoiTag> list2 = poiTagDataList;
                                    int i2 = 0;
                                    for (Object obj3 : list) {
                                        int i3 = i2 + 1;
                                        if (i2 < 0) {
                                            CollectionsKt__CollectionsKt.throwIndexOverflow();
                                        }
                                        ((C1916470zrW) obj3).LIZ(list2.get(i2), i2, number.intValue());
                                        i2 = i3;
                                    }
                                    C1916460zrV c1916460zrV = this;
                                    int iIntValue3 = number.intValue();
                                    PoiTag poiTag = poiTagDataList.get(number.intValue());
                                    Pair<String, Integer> value = c1916460zrV.getDataCenter().LJZI().getValue();
                                    if (value != null && value.getSecond().intValue() == 0) {
                                        return;
                                    }
                                    String strLJJJJJ = c1916460zrV.LJJJJJ(iIntValue3);
                                    if (Intrinsics.areEqual(c1916460zrV.A, strLJJJJJ)) {
                                        return;
                                    }
                                    c1916460zrV.getDataCenter().LJJJJZI(1, "pn_select_poi_common_tag").setValue(new JSONObject().put("data", poiTag));
                                    String strLIZ = C1912090zkS.LIZ(c1916460zrV.getModel());
                                    String str10 = "";
                                    if (strLIZ == null) {
                                        strLIZ = "";
                                    }
                                    c1916460zrV.getDataCenter().LJJIL().setValue(new C1909860zgr(strLJJJJJ, new ALambdaS118S1200000_37(c1916460zrV, strLIZ, poiTag, 9)));
                                    c1916460zrV.getDitoViewModel().A.put("city_tab_rank", Integer.valueOf(iIntValue3));
                                    ConcurrentHashMap<String, Object> concurrentHashMap = c1916460zrV.getDitoViewModel().A;
                                    String displayText4 = poiTag.getDisplayText();
                                    if (displayText4 == null) {
                                        displayText4 = "";
                                    }
                                    concurrentHashMap.put("city_tab_name", displayText4);
                                    c1916460zrV.getDitoViewModel().A.put("city_tab_option_type", Integer.valueOf(poiTag.getOptionType()));
                                    C1908990zfS model6 = c1916460zrV.getModel();
                                    if (model6 != null && (str9 = model6.LIZIZ.LIZIZ) != null) {
                                        C1908990zfS model7 = c1916460zrV.getModel();
                                        if (model7 != null && (ditoViewModel3 = model7.LIZ) != null) {
                                            boolValueOf = Boolean.valueOf(ditoViewModel3.LJIJ(str9));
                                        } else {
                                            boolValueOf = null;
                                        }
                                        zAreEqual = Intrinsics.areEqual(boolValueOf, Boolean.TRUE);
                                    } else {
                                        zAreEqual = false;
                                    }
                                    c1916460zrV.B = zAreEqual;
                                    if (zAreEqual && (model5 = c1916460zrV.getModel()) != null && (ditoViewModel = model5.LIZ) != null && (ditoFragment = ditoViewModel.a) != null && (recyclerView = ditoFragment.l) != null && (num = C0MF5.LIZ(recyclerView).first) != null && (iIntValue = num.intValue()) != -1) {
                                        C1908990zfS model8 = c1916460zrV.getModel();
                                        if (model8 != null && (ditoViewModel2 = model8.LIZ) != null && (ditoFragment2 = ditoViewModel2.a) != null && (recyclerView2 = ditoFragment2.l) != null && (layoutManager = recyclerView2.getLayoutManager()) != null && (viewFindViewByPosition = layoutManager.findViewByPosition(iIntValue)) != null) {
                                            top = viewFindViewByPosition.getTop();
                                        }
                                        c1916460zrV.F.put(c1916460zrV.A, Integer.valueOf(iIntValue));
                                        c1916460zrV.G.put(c1916460zrV.A, Integer.valueOf(top));
                                    }
                                    String str11 = c1916460zrV.y;
                                    String displayText5 = poiTag.getDisplayText();
                                    if (displayText5 == null) {
                                        displayText5 = "";
                                    }
                                    PoiBundle poiBundle4 = c1916460zrV.v;
                                    if (poiBundle4 != null) {
                                        C1909230zfq c1909230zfq2 = new C1909230zfq();
                                        c1909230zfq2.LJ("enter_from", "poi_page");
                                        c1909230zfq2.LJ("from_tab", str11);
                                        c1909230zfq2.LJ("to_tab", displayText5);
                                        c1909230zfq2.LIZ(c1916460zrV.x + 1, "from_tab_index");
                                        c1909230zfq2.LIZ(iIntValue3 + 1, "to_tab_index");
                                        c1909230zfq2.LJ("poi_id", poiBundle4.poiId);
                                        PoiDetail poiDetail2 = c1916460zrV.w;
                                        if (poiDetail2 != null) {
                                            backendType2 = poiDetail2.getBackendType();
                                        } else {
                                            backendType2 = null;
                                        }
                                        c1909230zfq2.LJ("poi_backend_type", backendType2);
                                        InterfaceC207658167p interfaceC207658167pLJIILL = HostServiceUtilsKt.LJIILL();
                                        PoiDetail poiDetail3 = c1916460zrV.w;
                                        if (poiDetail3 != null) {
                                            cityCode2 = poiDetail3.getCityCode();
                                        } else {
                                            cityCode2 = null;
                                        }
                                        if (interfaceC207658167pLJIILL.LIZ(cityCode2)) {
                                            str8 = ProfileManager.VERSION;
                                        } else {
                                            str8 = "0";
                                        }
                                        c1909230zfq2.LJ("poi_device_samecity", str8);
                                        c1909230zfq2.LJ("poi_enter_id", poiBundle4.sessionId);
                                        c1909230zfq2.LJ("poi_enter_page", poiBundle4.from);
                                        String str12 = poiBundle4.enterMethod;
                                        if (str12 == null && (str12 = poiBundle4.clickMethod) == null) {
                                            str12 = "";
                                        }
                                        c1909230zfq2.LJ("poi_enter_method", str12);
                                        c1909230zfq2.LJ("tab_type", "feed_tab");
                                        c1909230zfq2.LJ("tab_name", str11);
                                        C1015810cQq c1015810cQqLIZIZ = new C1015710cQg(null).LIZ().LIZIZ(new ALambdaS136S0101000_37(c1916460zrV, iIntValue3, 1));
                                        Map<String, String> map2 = c1909230zfq2.LIZ;
                                        Intrinsics.checkNotNullExpressionValue(map2, "builder.builder()");
                                        c1015810cQqLIZIZ.LIZJ("switch_tab", map2);
                                    }
                                    c1916460zrV.x = iIntValue3;
                                    String displayText6 = poiTag.getDisplayText();
                                    if (displayText6 != null) {
                                        str10 = displayText6;
                                    }
                                    c1916460zrV.y = str10;
                                    c1916460zrV.A = strLJJJJJ;
                                    c1916460zrV.D = true;
                                }
                            }
                        }
                    });
                    clickInterceptedTabLayout.setInterceptListener(new ALambdaS868S0100000_37(this, CameraPositionSearchWaitTime.DEFAULT));
                    double dMax = Math.max(24.0d - (Math.max(poiTagDataList.size() - 3, 0) * 4.0d), 4.0d);
                    int i2 = 0;
                    for (Object obj3 : poiTagDataList) {
                        int i3 = i2 + 1;
                        if (i2 < 0) {
                            CollectionsKt__CollectionsKt.throwIndexOverflow();
                        }
                        PoiTag poiTag = (PoiTag) obj3;
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(getContext()), R.layout.__res_0x7f0d2d1a, this, z2);
                        float f = (float) dMax;
                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.setPadding((int) C1878450ysC.LIZ(getContext(), f), 0, (int) C1878450ysC.LIZ(getContext(), f), 0);
                        TabLayout.Tab tabNewTab = clickInterceptedTabLayout.newTab();
                        tabNewTab.setTag(Integer.valueOf(i2));
                        tabNewTab.setCustomView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                        if (i == i2) {
                            z = true;
                        } else {
                            z = false;
                        }
                        clickInterceptedTabLayout.addTab(tabNewTab, z);
                        InterfaceC207658167p interfaceC207658167pLJIILL = HostServiceUtilsKt.LJIILL();
                        PoiDetail poiDetail2 = this.w;
                        if (poiDetail2 != null) {
                            cityCode = poiDetail2.getCityCode();
                        } else {
                            cityCode = null;
                        }
                        if (interfaceC207658167pLJIILL.LIZ(cityCode)) {
                            str = ProfileManager.VERSION;
                        } else {
                            str = "0";
                        }
                        C1909230zfq c1909230zfq2 = new C1909230zfq();
                        c1909230zfq2.LJ("enter_from", "poi_page");
                        PoiBundle poiBundle4 = this.v;
                        if (poiBundle4 != null) {
                            str2 = poiBundle4.sessionId;
                        } else {
                            str2 = null;
                        }
                        c1909230zfq2.LJ("poi_enter_id", str2);
                        PoiBundle poiBundle5 = this.v;
                        if (poiBundle5 != null) {
                            str3 = poiBundle5.poiId;
                        } else {
                            str3 = null;
                        }
                        c1909230zfq2.LJ("poi_id", str3);
                        PoiDetail poiDetail3 = this.w;
                        if (poiDetail3 != null) {
                            backendType = poiDetail3.getBackendType();
                        } else {
                            backendType = null;
                        }
                        c1909230zfq2.LJ("poi_backend_type", backendType);
                        c1909230zfq2.LJ("poi_device_samecity", str);
                        c1909230zfq2.LIZ(i3, "tab_order");
                        if (poiTag != null) {
                            displayText = poiTag.getDisplayText();
                        } else {
                            displayText = null;
                        }
                        c1909230zfq2.LJ("tab_name", displayText);
                        PoiBundle poiBundle6 = this.v;
                        if (poiBundle6 != null) {
                            str4 = poiBundle6.from;
                        } else {
                            str4 = null;
                        }
                        c1909230zfq2.LJ("poi_enter_page", str4);
                        PoiBundle poiBundle7 = this.v;
                        if (poiBundle7 == null || ((str5 = poiBundle7.enterMethod) == null && (str5 = poiBundle7.clickMethod) == null)) {
                            str5 = "";
                        }
                        c1909230zfq2.LJ("poi_enter_method", str5);
                        c1909230zfq2.LJ("tab_type", "feed_tab");
                        Map<String, String> map2 = c1909230zfq2.LIZ;
                        Intrinsics.checkNotNullExpressionValue(map2, "builder.builder()");
                        C1015280cPz.LIZJ("show_tab", map2);
                        C1916470zrW c1916470zrW = new C1916470zrW(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                        c1916470zrW.LIZ(poiTag, i2, i);
                        arrayList.add(c1916470zrW);
                        i2 = i3;
                        z2 = false;
                    }
                    return;
                }
                return;
            }
        }
        setVisibility(8);
    }

    public final String LJJJJJ(int i) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(C1916460zrV.class.getName());
        sb.append("_position_");
        sb.append(i);
        return StringBuilderCache.release(sb);
    }

    @Override // com.bytedance.locallife.dito.core.BaseDitoView, com.bytedance.locallife.dito.baseview.RoundFrameLayout, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.lo.p.dit.p.com3.PoiDetailTagDitoViewV2", "com_bytedance_locallife_poi_dito_poi_component_PoiDetailTagDitoViewV2_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1916460zrV(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.y = "";
        this.z = PoiTagOptionType.All.getValue();
        this.A = LJJJJJ(0);
        this.F = new LinkedHashMap();
        this.G = new LinkedHashMap();
        this.H = new ArrayList();
    }
}
