package X;

import android.content.Context;
import android.view.View;
import com.ss.android.mannor.api.bridgecontext.MannorContextProviderFactory;
import com.ss.android.mannor_data.model.ComponentData;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.18zK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21506318zK extends AbstractC21494718xS {
    @Override // X.InterfaceC1519340pWz
    public final String getName() {
        return "mannor.moveComponents";
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    public final void LIZJ(JSONObject params) {
        C21505818zF c21505818zF;
        Context context;
        ArrayList arrayList;
        C21505818zF c21505818zF2;
        View viewRealView;
        InterfaceC21506818zP interfaceC21506818zP;
        InterfaceC877700YOn interfaceC877700YOnLJIIJ;
        Object key;
        InterfaceC21506818zP interfaceC21506818zP2;
        InterfaceC877700YOn interfaceC877700YOnLJIIJ2;
        String componentId;
        Intrinsics.checkNotNullParameter(params, "params");
        MannorContextProviderFactory mannorContextProviderFactory = this.LIZ;
        if (mannorContextProviderFactory != null && (c21505818zF = (C21505818zF) mannorContextProviderFactory.LIZIZ(C21505818zF.class)) != null && (context = c21505818zF.LIZ) != null) {
            JSONArray jSONArrayOptJSONArray = params.optJSONArray("target_views");
            if (jSONArrayOptJSONArray == null) {
                arrayList = null;
            } else {
                arrayList = new ArrayList();
                int length = jSONArrayOptJSONArray.length();
                for (int i = 0; i < length; i++) {
                    String strOptString = jSONArrayOptJSONArray.optString(i);
                    Intrinsics.checkNotNullExpressionValue(strOptString, "this.optString(i)");
                    arrayList.add(strOptString);
                }
            }
            ArrayList arrayList2 = new ArrayList();
            MannorContextProviderFactory mannorContextProviderFactory2 = this.LIZ;
            if (mannorContextProviderFactory2 == null) {
                c21505818zF2 = null;
            } else {
                c21505818zF2 = (C21505818zF) mannorContextProviderFactory2.LIZIZ(C21505818zF.class);
            }
            if (arrayList != null) {
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    String componentId2 = (String) it.next();
                    if (c21505818zF2 != null) {
                        InterfaceC21508618zh interfaceC21508618zh = c21505818zF2.LJIIJJI;
                        if (interfaceC21508618zh != null) {
                            viewRealView = interfaceC21508618zh.z1(componentId2);
                            if (viewRealView == null) {
                                if (c21505818zF2 == null) {
                                }
                            } else {
                                arrayList2.add(viewRealView);
                            }
                        }
                        Map<String, InterfaceC21506818zP> map = c21505818zF2.LJIIIIZZ;
                        if (map != null) {
                            Intrinsics.checkNotNullParameter(componentId2, "componentId");
                            Map<String, ComponentData> map2 = c21505818zF2.LJI;
                            if (map2 != null) {
                                for (Map.Entry entry : ((LinkedHashMap) map2).entrySet()) {
                                    ComponentData.LayoutInformation layoutInformation = ((ComponentData) entry.getValue()).getLayoutInformation();
                                    if (layoutInformation == null) {
                                        componentId = null;
                                    } else {
                                        componentId = layoutInformation.getComponentId();
                                    }
                                    if (Intrinsics.areEqual(componentId, componentId2)) {
                                        key = entry.getKey();
                                        break;
                                    }
                                }
                                key = null;
                                interfaceC21506818zP2 = (InterfaceC21506818zP) ((LinkedHashMap) map).get(key);
                                if (interfaceC21506818zP2 == null && (interfaceC877700YOnLJIIJ2 = interfaceC21506818zP2.LJIIJ()) != null) {
                                    viewRealView = interfaceC877700YOnLJIIJ2.realView();
                                    if (viewRealView == null) {
                                        if (c21505818zF2 == null) {
                                        }
                                    } else {
                                        arrayList2.add(viewRealView);
                                    }
                                }
                            } else {
                                key = null;
                                interfaceC21506818zP2 = (InterfaceC21506818zP) ((LinkedHashMap) map).get(key);
                                if (interfaceC21506818zP2 == null) {
                                }
                            }
                        }
                        Map<String, InterfaceC21506818zP> map3 = c21505818zF2.LJIIIIZZ;
                        if (map3 != null && (interfaceC21506818zP = (InterfaceC21506818zP) ((LinkedHashMap) map3).get(componentId2)) != null && (interfaceC877700YOnLJIIJ = interfaceC21506818zP.LJIIJ()) != null && (viewRealView = interfaceC877700YOnLJIIJ.realView()) != null) {
                            arrayList2.add(viewRealView);
                        }
                    }
                }
            }
            String strOptString2 = params.optString("animation");
            if (strOptString2 == null) {
            }
            switch (strOptString2.hashCode()) {
                case -1436079576:
                    if (strOptString2.equals("right_in")) {
                        Iterator it2 = arrayList2.iterator();
                        while (it2.hasNext()) {
                            View view = (View) it2.next();
                            C10789043s.LIZJ(view, 200L, view.getAlpha(), 1.0f);
                            C10789043s.LIZLLL(view, view.getTranslationX(), 0.0f);
                        }
                        break;
                    }
                    break;
                case -838981718:
                    if (strOptString2.equals("up_out")) {
                        Iterator it3 = arrayList2.iterator();
                        while (it3.hasNext()) {
                            View view2 = (View) it3.next();
                            C10789043s.LIZJ(view2, 200L, view2.getAlpha(), 0.0f);
                            C10789043s.LJ(view2, 200L, view2.getTranslationY(), -C04BY.LIZ(context, 20.0f));
                        }
                        break;
                    }
                    break;
                case -593323609:
                    if (strOptString2.equals("alpha_ion")) {
                        Iterator it4 = arrayList2.iterator();
                        while (it4.hasNext()) {
                            View view3 = (View) it4.next();
                            C10789043s.LIZJ(view3, 290L, view3.getAlpha(), 1.0f);
                        }
                        break;
                    }
                    break;
                case -593317651:
                    if (strOptString2.equals("alpha_out")) {
                        Iterator it5 = arrayList2.iterator();
                        while (it5.hasNext()) {
                            View view4 = (View) it5.next();
                            C10789043s.LIZJ(view4, 290L, view4.getAlpha(), 0.0f);
                        }
                        break;
                    }
                    break;
                case 111483209:
                    if (strOptString2.equals("up_in")) {
                        Iterator it6 = arrayList2.iterator();
                        while (it6.hasNext()) {
                            View view5 = (View) it6.next();
                            C10789043s.LIZJ(view5, 290L, view5.getAlpha(), 1.0f);
                            C10789043s.LJ(view5, 290L, view5.getTranslationY(), 0.0f);
                        }
                        break;
                    }
                    break;
                case 1427431985:
                    if (strOptString2.equals("down_out")) {
                        Iterator it7 = arrayList2.iterator();
                        while (it7.hasNext()) {
                            View view6 = (View) it7.next();
                            C10789043s.LIZJ(view6, 290L, view6.getAlpha(), 0.0f);
                            C10789043s.LJ(view6, 290L, view6.getTranslationY(), C04BY.LIZ(context, 15.0f));
                        }
                        break;
                    }
                    break;
                case 1718756118:
                    if (strOptString2.equals("left_out")) {
                        Iterator it8 = arrayList2.iterator();
                        while (it8.hasNext()) {
                            View view7 = (View) it8.next();
                            C10789043s.LIZJ(view7, 200L, view7.getAlpha(), 0.0f);
                            C10789043s.LIZLLL(view7, view7.getTranslationX(), -context.getResources().getDisplayMetrics().widthPixels);
                        }
                        break;
                    }
                    break;
                case 1847161314:
                    if (strOptString2.equals("down_in")) {
                        Iterator it9 = arrayList2.iterator();
                        while (it9.hasNext()) {
                            View view8 = (View) it9.next();
                            C10789043s.LIZJ(view8, 200L, view8.getAlpha(), 1.0f);
                            C10789043s.LJ(view8, 200L, view8.getTranslationY(), 0.0f);
                        }
                        break;
                    }
                    break;
            }
        }
    }

    @Override // X.AbstractC21494718xS, X.InterfaceC1519340pWz
    public final void LIZIZ(InterfaceC21510018zv component, JSONObject params, InterfaceC1565110qio iReturn) {
        Intrinsics.checkNotNullParameter(component, "component");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(iReturn, "iReturn");
        super.LIZIZ(component, params, iReturn);
        LIZJ(params);
    }
}
