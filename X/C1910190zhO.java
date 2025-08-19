package X;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.aweme.dito.Dito;
import com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView;
import com.bytedance.ies.ugc.aweme.dito.core.adapter.DitoViewHolderFactory;
import com.bytedance.ies.ugc.aweme.dito.core.manager.DitoViewProviderManager;
import com.bytedance.ies.ugc.aweme.dito.core.viewmodel.DitoViewModel;
import com.bytedance.ies.ugc.aweme.dito.data.DitoNode;
import com.bytedance.ies.ugc.aweme.dito.log.error.DITO_VIEW_HAS_PARENT;
import com.bytedance.ies.ugc.aweme.dito.log.error.DITO_VIEW_NULL;
import com.bytedance.ies.ugc.aweme.dito.model.BaseDitoModel;
import com.bytedance.ies.ugc.aweme.dito.utils.DitoExtUtilsKt;
import com.bytedance.ies.ugc.aweme.dito.utils.DitoUIUtils;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS510S0200000_37;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0zhO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1910190zhO {
    public final DitoViewModel LIZ;
    public final DitoViewProviderManager LIZIZ;
    public final DitoViewHolderFactory LIZJ;
    public final Map<String, View> LIZLLL;
    public final Map<String, View> LJ;
    public final Map<String, View> LJFF;
    public final Map<String, View> LJI;
    public final boolean LJII;
    public final ConcurrentHashMap<String, BaseDitoView<?>> LJIIIIZZ;

    public C1910190zhO(DitoViewModel viewModel) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        this.LIZ = viewModel;
        this.LIZIZ = new DitoViewProviderManager();
        this.LIZJ = new DitoViewHolderFactory();
        this.LIZLLL = new LinkedHashMap();
        this.LJ = new LinkedHashMap();
        this.LJFF = new LinkedHashMap();
        this.LJI = new LinkedHashMap();
        Dito dito = Dito.LIZ;
        this.LJII = Dito.LIZJ().getEnablePreloadDitoBodyView();
        this.LJIIIIZZ = new ConcurrentHashMap<>();
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    public final Map<String, View> LIZIZ(String str) {
        switch (str.hashCode()) {
            case -1332194002:
                if (str.equals("background")) {
                    return this.LJFF;
                }
                break;
            case -1268861541:
                if (str.equals("footer")) {
                    return this.LJI;
                }
                break;
            case -1221270899:
                if (str.equals("header")) {
                    return this.LIZLLL;
                }
                break;
            case 97526364:
                if (str.equals("float")) {
                    return this.LJ;
                }
                break;
        }
        return new LinkedHashMap();
    }

    public final int LIZLLL(BaseDitoModel<?> baseDitoModel) {
        int iIntValue;
        int iIntValue2 = 0;
        if (baseDitoModel == null) {
            return 0;
        }
        DitoViewHolderFactory ditoViewHolderFactory = this.LIZJ;
        ditoViewHolderFactory.getClass();
        DitoNode ditoNode = baseDitoModel.LIZIZ.LIZ;
        if (ditoNode == null) {
            return -1;
        }
        if (ditoNode.getMultiColumn()) {
            Pair pair = (Pair) ((LinkedHashMap) ditoViewHolderFactory.LIZ).get("list");
            if (pair == null) {
                return -1;
            }
            iIntValue = ((Number) pair.getFirst()).intValue();
        } else {
            Pair pair2 = (Pair) ((LinkedHashMap) ditoViewHolderFactory.LIZ).get("default");
            if (pair2 == null) {
                return -1;
            }
            iIntValue = ((Number) pair2.getFirst()).intValue();
        }
        String strLJFF = baseDitoModel.LJFF();
        if (!ditoViewHolderFactory.LIZJ.containsKey(strLJFF)) {
            Map<String, Integer> map = ditoViewHolderFactory.LIZJ;
            int i = ditoViewHolderFactory.LIZLLL;
            ditoViewHolderFactory.LIZLLL = i + 1;
            map.put(strLJFF, Integer.valueOf(i));
        }
        Integer num = (Integer) ((LinkedHashMap) ditoViewHolderFactory.LIZJ).get(strLJFF);
        if (num != null) {
            iIntValue2 = num.intValue();
        }
        int i2 = ((-1073741824) & iIntValue) | (iIntValue2 & 1073741823);
        baseDitoModel.LJIIIIZZ(i2);
        return i2;
    }

    public final BaseDitoView<?> LIZJ(Context context, C1910320zhb c1910320zhb, BaseDitoModel<?> model) {
        String subType;
        String subType2;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(model, "model");
        if (c1910320zhb == null) {
            return null;
        }
        Iterator it = ((List) this.LIZIZ.LIZJ.getValue()).iterator();
        while (it.hasNext()) {
            BaseDitoView<?> baseDitoViewLIZJ = ((InterfaceC944803fv) it.next()).LIZJ(context, c1910320zhb, this.LIZ, model);
            if (baseDitoViewLIZJ != null) {
                return baseDitoViewLIZJ;
            }
        }
        DitoViewModel ditoViewModel = this.LIZ;
        DITO_VIEW_NULL dito_view_null = DITO_VIEW_NULL.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("创建");
        DitoNode ditoNode = c1910320zhb.LIZ;
        if (ditoNode != null) {
            subType = ditoNode.getSubType();
        } else {
            subType = null;
        }
        sb.append(subType);
        sb.append("失败");
        String strRelease = StringBuilderCache.release(sb);
        Pair[] pairArr = new Pair[2];
        DitoNode ditoNode2 = c1910320zhb.LIZ;
        if (ditoNode2 != null) {
            subType2 = ditoNode2.getSubType();
        } else {
            subType2 = null;
        }
        pairArr[0] = TuplesKt.to("node_sub_type", subType2);
        pairArr[1] = TuplesKt.to("node_tag", c1910320zhb.LIZIZ);
        DitoExtUtilsKt.LJIIJ(ditoViewModel, dito_view_null, strRelease, MapsKt__MapsKt.mutableMapOf(pairArr), null, null);
        return null;
    }

    public final void LIZ(ViewGroup viewGroup, String type, List list) {
        BaseDitoView baseDitoView;
        View view;
        List<View> children;
        ViewGroup viewGroup2;
        BaseDitoView<?> baseDitoViewLIZJ;
        boolean z;
        ViewGroup viewGroup3;
        String subType;
        BaseDitoView baseDitoView2;
        Intrinsics.checkNotNullParameter(type, "type");
        if (viewGroup == null) {
            return;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(viewGroup);
        if (list != null && !list.isEmpty()) {
            Map<String, View> mapLIZIZ = LIZIZ(type);
            Iterator<Map.Entry<String, View>> it = mapLIZIZ.entrySet().iterator();
            while (it.hasNext()) {
                View value = it.next().getValue();
                if (value instanceof BaseDitoView) {
                    baseDitoView2 = (BaseDitoView) value;
                } else {
                    Object objFirstOrNull = CollectionsKt___CollectionsKt.firstOrNull((List<? extends Object>) DitoUIUtils.INSTANCE.getChildren(value));
                    if (objFirstOrNull instanceof BaseDitoView) {
                        baseDitoView2 = (BaseDitoView) objFirstOrNull;
                    }
                }
                if (baseDitoView2 != null) {
                    baseDitoView2.LJJJJJL();
                }
            }
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            int size = list.size();
            for (int i = 0; i < size; i++) {
                BaseDitoModel<?> baseDitoModel = (BaseDitoModel) list.get(i);
                String strLJFF = baseDitoModel.LJFF();
                if (strLJFF != null) {
                    C1910320zhb c1910320zhb = baseDitoModel.LIZIZ;
                    c1910320zhb.getClass();
                    String strLJIIJ = C1910320zhb.LJIIJ(c1910320zhb);
                    if (!Intrinsics.areEqual(strLJIIJ, "header") && !Intrinsics.areEqual(strLJIIJ, "footer")) {
                        view = mapLIZIZ.get(strLJFF);
                    } else {
                        View view2 = mapLIZIZ.get(strLJFF);
                        if (view2 != null && (children = DitoUIUtils.INSTANCE.getChildren(view2)) != null) {
                            view = (View) CollectionsKt___CollectionsKt.firstOrNull((List) children);
                            if (view != null) {
                                ViewParent parent = view.getParent();
                                if ((parent instanceof ViewGroup) && (viewGroup2 = (ViewGroup) parent) != null) {
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup2, view);
                                }
                            }
                        } else {
                            view = null;
                        }
                    }
                    if ((view instanceof BaseDitoView) && !linkedHashSet.contains(view)) {
                        baseDitoViewLIZJ = (BaseDitoView) view;
                        baseDitoViewLIZJ.LJJIJIIJI(baseDitoModel, i);
                    } else {
                        Context context = viewGroup.getContext();
                        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                        baseDitoViewLIZJ = LIZJ(context, baseDitoModel.LIZIZ, baseDitoModel);
                        if (baseDitoViewLIZJ != null) {
                            baseDitoViewLIZJ.LJJIJIIJI(baseDitoModel, i);
                        }
                    }
                    ViewParent parent2 = baseDitoViewLIZJ.getParent();
                    if ((parent2 instanceof ViewGroup) && (viewGroup3 = (ViewGroup) parent2) != null) {
                        DitoViewModel ditoViewModel = this.LIZ;
                        DITO_VIEW_HAS_PARENT dito_view_has_parent = DITO_VIEW_HAS_PARENT.LIZ;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(baseDitoModel.LIZIZ.LIZIZ);
                        sb.append("父容器异常");
                        String strRelease = StringBuilderCache.release(sb);
                        Pair[] pairArr = new Pair[2];
                        DitoNode ditoNode = baseDitoModel.LIZIZ.LIZ;
                        if (ditoNode != null) {
                            subType = ditoNode.getSubType();
                        } else {
                            subType = null;
                        }
                        pairArr[0] = TuplesKt.to("node_sub_type", subType);
                        pairArr[1] = TuplesKt.to("node_tag", baseDitoModel.LIZIZ.LIZIZ);
                        DitoExtUtilsKt.LJIIJ(ditoViewModel, dito_view_has_parent, strRelease, MapsKt__MapsKt.mutableMapOf(pairArr), null, null);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup3, baseDitoViewLIZJ);
                    }
                    linkedHashSet.add(baseDitoViewLIZJ);
                    if (!Intrinsics.areEqual(strLJIIJ, "header") && !Intrinsics.areEqual(strLJIIJ, "footer")) {
                        viewGroup.addView(baseDitoViewLIZJ);
                        mapLIZIZ.put(strLJFF, baseDitoViewLIZJ);
                    } else {
                        Context context2 = baseDitoViewLIZJ.getContext();
                        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                        C2220671Bp0 c2220671Bp0 = new C2220671Bp0(context2);
                        c2220671Bp0.addView(baseDitoViewLIZJ);
                        ViewGroup.LayoutParams layoutParams = baseDitoViewLIZJ.getLayoutParams();
                        layoutParams.width = -1;
                        layoutParams.height = -2;
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(baseDitoViewLIZJ, layoutParams);
                        viewGroup.addView(c2220671Bp0);
                        mapLIZIZ.put(strLJFF, c2220671Bp0);
                        DitoUIUtils ditoUIUtils = DitoUIUtils.INSTANCE;
                        C1910320zhb c1910320zhb2 = baseDitoModel.LIZIZ;
                        Map<String, List<String>> mapLIZIZ2 = this.LIZ.LIZIZ();
                        C1910070zhC c1910070zhC = this.LIZ.LJIIJ().LJIILLIIL;
                        if (c1910070zhC != null && c1910070zhC.LIZIZ) {
                            z = true;
                        } else {
                            z = false;
                        }
                        ALambdaS510S0200000_37 aLambdaS510S0200000_37 = new ALambdaS510S0200000_37(this, (C1910190zhO) baseDitoModel, (BaseDitoModel<?>) 23);
                        ditoUIUtils.getClass();
                        DitoUIUtils.LIZ(c2220671Bp0, c1910320zhb2, 1, 0, mapLIZIZ2, z, aLambdaS510S0200000_37);
                    }
                    DitoUIUtils ditoUIUtils2 = DitoUIUtils.INSTANCE;
                    C1910320zhb c1910320zhb3 = baseDitoModel.LIZIZ;
                    Map<String, List<String>> mapLIZIZ3 = this.LIZ.LIZIZ();
                    DitoViewModel ditoViewModel2 = this.LIZ;
                    ALambdaS510S0200000_37 aLambdaS510S0200000_372 = new ALambdaS510S0200000_37(this, (C1910190zhO) baseDitoModel, (BaseDitoModel<?>) 24);
                    ditoUIUtils2.getClass();
                    DitoUIUtils.LIZIZ(baseDitoViewLIZJ, c1910320zhb3, mapLIZIZ3, ditoViewModel2, aLambdaS510S0200000_372);
                }
            }
            ArrayList arrayList = new ArrayList();
            for (Map.Entry<String, View> entry : mapLIZIZ.entrySet()) {
                View value2 = entry.getValue();
                if (value2.getParent() == null) {
                    if ((value2 instanceof BaseDitoView) && (baseDitoView = (BaseDitoView) value2) != null) {
                        baseDitoView.onDestroy();
                    }
                    arrayList.add(entry.getKey());
                }
            }
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                mapLIZIZ.remove(it2.next());
            }
        }
    }
}
