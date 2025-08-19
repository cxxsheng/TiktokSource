package com.bytedance.android.gamecp.common.track.filter;

import O.O;
import X.C1753206n1;
import X.C19605011gL;
import android.text.TextUtils;
import android.view.View;
import com.bytedance.android.gamecp.base.log.GameCPLogger;
import com.bytedance.android.gamecp.common.track.model.GPViewTrackData;
import com.bytedance.android.gamecp.common.utils.UtilityKotlinExtentionsKt;
import com.ss.android.ugc.aweme.R;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.ALambdaS313S0300000_39;
import kotlin.jvm.internal.ALambdaS564S0200000_39;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes35.dex */
public final class GPViewFilter extends C19605011gL<GPViewTrackData> {
    public final String LIZIZ = "GPPageFilter";
    public final int LIZJ = 10;

    public static GPViewTrackData LIZLLL(View view) {
        Object tag;
        if (view != null) {
            tag = view.getTag(R.id.jwp);
        } else {
            tag = null;
        }
        if (!(tag instanceof GPViewTrackData)) {
            return null;
        }
        return (GPViewTrackData) tag;
    }

    public final List<GPViewTrackData> LJ(View view) {
        boolean z;
        String name;
        List list;
        GPViewTrackData gPViewTrackDataLIZLLL = LIZLLL(view);
        ArrayList arrayList = new ArrayList();
        View viewLJFF = view;
        GPViewTrackData gPViewTrackDataLIZLLL2 = gPViewTrackDataLIZLLL;
        while (true) {
            if (gPViewTrackDataLIZLLL2 != null && gPViewTrackDataLIZLLL2.isRootView()) {
                z = true;
            } else {
                z = false;
            }
            name = null;
            if (z) {
                break;
            }
            if (gPViewTrackDataLIZLLL2 != null) {
                arrayList.add(0, gPViewTrackDataLIZLLL2);
            }
            if (viewLJFF == null || (viewLJFF = UtilityKotlinExtentionsKt.LJFF(viewLJFF)) == null) {
                break;
            }
            gPViewTrackDataLIZLLL2 = LIZLLL(viewLJFF);
        }
        if (gPViewTrackDataLIZLLL2 != null && gPViewTrackDataLIZLLL2.isRootView()) {
            arrayList.add(0, gPViewTrackDataLIZLLL2);
            if (arrayList.size() > 1) {
                UtilityKotlinExtentionsKt.LJI(0L, false, false, new ALambdaS564S0200000_39(view, (View) arrayList.subList(0, arrayList.size() - 1), (List<GPViewTrackData>) 38));
            }
        } else if (!view.isAttachedToWindow() || !view.isShown()) {
            Object tag = view.getTag(R.id.jwn);
            if ((tag instanceof List) && (list = (List) tag) != null && list.size() > 0) {
                arrayList.clear();
                Intrinsics.checkNotNull(list);
                arrayList.addAll(list);
                if (gPViewTrackDataLIZLLL != null) {
                    arrayList.add(gPViewTrackDataLIZLLL);
                }
                gPViewTrackDataLIZLLL2 = (GPViewTrackData) arrayList.get(0);
            }
        }
        if (gPViewTrackDataLIZLLL2 != null && gPViewTrackDataLIZLLL2.isRootView()) {
            return arrayList;
        }
        String str = this.LIZIZ;
        if (gPViewTrackDataLIZLLL != null) {
            name = gPViewTrackDataLIZLLL.getName();
        }
        GameCPLogger.LJ(str, O.C("module: ", name, ", don't set rootview trackdata, need use GamecpTracker.registerPage() 或者GamecpTracker.registerTopModule() set data"));
        return arrayList;
    }

    public final void LJFF(View view, GPViewTrackData data) {
        Intrinsics.checkNotNullParameter(data, "data");
        UtilityKotlinExtentionsKt.LJI(0L, false, false, new ALambdaS313S0300000_39(view, data, this, 19));
    }

    public final void LIZIZ(View view, HashMap<String, String> resultMap, Map<String, ? extends Object> extraAttrs, boolean z, String resultProductType) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(resultMap, "resultMap");
        Intrinsics.checkNotNullParameter(extraAttrs, "extraAttrs");
        Intrinsics.checkNotNullParameter(resultProductType, "resultProductType");
        LIZJ(view, resultMap, null, extraAttrs, z, resultProductType);
    }

    public final void LIZJ(View view, HashMap<String, String> map, HashMap<String, Object> map2, Map<String, ? extends Object> map3, boolean z, String str) {
        String str2;
        String name;
        String name2;
        Map<String, Object> attrs;
        GPViewTrackData gPViewTrackDataLIZLLL = LIZLLL(view);
        HashMap map4 = new HashMap();
        HashMap map5 = new HashMap();
        ArrayList arrayList = new ArrayList();
        new ArrayList();
        ArrayList arrayList2 = (ArrayList) LJ(view);
        if (arrayList2.size() > this.LIZJ) {
            GameCPLogger.LJ(this.LIZIZ, "GamecpTracker, exceed max view tree level 10 limit");
        }
        HashMap map6 = new HashMap();
        Iterator it = arrayList2.iterator();
        while (true) {
            str2 = "";
            if (!it.hasNext()) {
                break;
            }
            GPViewTrackData gPViewTrackData = (GPViewTrackData) it.next();
            if (gPViewTrackData.isRootView()) {
                if (true ^ gPViewTrackData.getRouterData().isEmpty()) {
                    map4.putAll(gPViewTrackData.getRouterData());
                } else {
                    map4.put("previous_page", "start_page");
                }
                if (gPViewTrackData.isPageData()) {
                    if (!Intrinsics.areEqual(gPViewTrackDataLIZLLL, gPViewTrackData)) {
                        String name3 = gPViewTrackData.getName();
                        if (name3 != null) {
                            str2 = name3;
                        }
                        map5.put("current_page", str2);
                        map6.putAll(gPViewTrackData.getAttrs());
                    }
                } else if (gPViewTrackData.isModuleData()) {
                    map5.putAll(gPViewTrackData.getLocationData());
                    if (!Intrinsics.areEqual(gPViewTrackDataLIZLLL, gPViewTrackData)) {
                        arrayList.add(gPViewTrackData.getName());
                        map6.putAll(gPViewTrackData.getAttrs());
                    }
                }
            } else if (!Intrinsics.areEqual(gPViewTrackDataLIZLLL, gPViewTrackData)) {
                arrayList.add(gPViewTrackData.getName());
                map6.putAll(gPViewTrackData.getAttrs());
            }
        }
        map5.put("current_module", arrayList);
        if (gPViewTrackDataLIZLLL != null && (attrs = gPViewTrackDataLIZLLL.getAttrs()) != null && (!attrs.isEmpty())) {
            map6.putAll(gPViewTrackDataLIZLLL.getAttrs());
        }
        if (!map3.isEmpty()) {
            map6.putAll(map3);
        }
        if (gPViewTrackDataLIZLLL == null || !gPViewTrackDataLIZLLL.getNeedReportRouterAttr()) {
            map4.remove("previous_page_attr");
            map4.remove("previous_module_attr");
        }
        if (map != null) {
            HashMap map7 = new HashMap();
            map7.put("route", C1753206n1.LIZ(map4));
            map7.put("location", C1753206n1.LIZ(map5));
            map7.put("attr", C1753206n1.LIZ(map6));
            if (gPViewTrackDataLIZLLL != null) {
                if (gPViewTrackDataLIZLLL.isPageData()) {
                    map7.put("page_name", gPViewTrackDataLIZLLL.getName());
                } else if (gPViewTrackDataLIZLLL.isModuleData()) {
                    map7.put("module_name", gPViewTrackDataLIZLLL.getName());
                }
            }
            if (z) {
                if (TextUtils.isEmpty(str)) {
                    if (gPViewTrackDataLIZLLL == null || (name2 = gPViewTrackDataLIZLLL.getName()) == null) {
                        name2 = "";
                    }
                } else {
                    name2 = str;
                }
                map7.put("product_type", name2);
                map7.remove("module_name");
                map7.remove("page_name");
            }
            map7.putAll(map);
            map.putAll(map7);
        }
        if (map2 != null) {
            HashMap map8 = new HashMap();
            map8.put("route", map4);
            map8.put("location", map5);
            map8.put("attr", map6);
            if (gPViewTrackDataLIZLLL != null) {
                if (gPViewTrackDataLIZLLL.isPageData()) {
                    map8.put("page_name", gPViewTrackDataLIZLLL.getName());
                } else if (gPViewTrackDataLIZLLL.isModuleData()) {
                    map8.put("module_name", gPViewTrackDataLIZLLL.getName());
                }
            }
            if (z) {
                if (TextUtils.isEmpty(str)) {
                    if (gPViewTrackDataLIZLLL != null && (name = gPViewTrackDataLIZLLL.getName()) != null) {
                        str2 = name;
                    }
                } else {
                    str2 = str;
                }
                map8.put("product_type", str2);
                map8.remove("module_name");
                map8.remove("page_name");
            }
            map8.putAll(map2);
            map2.putAll(map8);
        }
    }
}
