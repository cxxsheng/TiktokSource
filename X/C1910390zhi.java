package X;

import android.content.Context;
import android.view.View;
import com.bytedance.locallife.dito.Dito;
import com.bytedance.locallife.dito.core.BaseDitoView;
import com.bytedance.locallife.dito.core.adapter.DitoViewHolderFactory;
import com.bytedance.locallife.dito.core.manager.DitoViewProviderManager;
import com.bytedance.locallife.dito.core.viewmodel.DitoViewModel;
import com.bytedance.locallife.dito.data.DitoNode;
import com.bytedance.locallife.dito.log.error.DITO_VIEW_NULL;
import com.bytedance.locallife.dito.model.BaseDitoModel;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0zhi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1910390zhi {
    public final DitoViewModel LIZ;
    public final DitoViewProviderManager LIZIZ;
    public final DitoViewHolderFactory LIZJ;
    public final Map<String, View> LIZLLL;
    public final Map<String, View> LJ;
    public final Map<String, View> LJFF;
    public final Map<String, View> LJI;
    public final boolean LJII;
    public final ConcurrentHashMap<String, BaseDitoView<?>> LJIIIIZZ;
    public final boolean LJIIIZ;
    public final ConcurrentHashMap<String, Integer> LJIIJ;

    public final void LIZIZ(InterfaceC1908820zfB viewProvider) {
        Intrinsics.checkNotNullParameter(viewProvider, "viewProvider");
        DitoViewProviderManager ditoViewProviderManager = this.LIZIZ;
        ditoViewProviderManager.getClass();
        ((ArrayList) ditoViewProviderManager.LIZ).add(viewProvider);
        ((List) ditoViewProviderManager.LIZJ.getValue()).clear();
        List list = (List) ditoViewProviderManager.LIZJ.getValue();
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(ditoViewProviderManager.LIZ);
        arrayList.addAll((List) ditoViewProviderManager.LIZIZ.getValue());
        list.addAll(arrayList);
    }

    public C1910390zhi(DitoViewModel viewModel) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        this.LIZ = viewModel;
        this.LIZIZ = new DitoViewProviderManager();
        this.LIZJ = new DitoViewHolderFactory();
        this.LIZLLL = new LinkedHashMap();
        this.LJ = new LinkedHashMap();
        this.LJFF = new LinkedHashMap();
        this.LJI = new LinkedHashMap();
        Dito dito = Dito.LIZ;
        this.LJII = C1912680zlP.LJIIJ().getEnablePreloadDitoBodyView();
        this.LJIIIIZZ = new ConcurrentHashMap<>();
        this.LJIIIZ = C1912680zlP.LJIIJ().getEnableMobDitoViewCreate();
        this.LJIIJ = new ConcurrentHashMap<>();
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    public final Map<String, View> LIZJ(String str) {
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

    public final void LJ(BaseDitoModel<?> model) {
        C1910330zhc c1910330zhc;
        DitoNode ditoNode;
        Context context;
        BaseDitoView<?> baseDitoViewLIZLLL;
        Intrinsics.checkNotNullParameter(model, "model");
        if (!this.LJII) {
            return;
        }
        String str = model.LIZIZ.LIZIZ;
        if (str.length() == 0 || (ditoNode = (c1910330zhc = model.LIZIZ).LIZ) == null || !ditoNode.isPreloadInBody() || !Intrinsics.areEqual(C1910330zhc.LJIIIIZZ(c1910330zhc), "body") || this.LJIIIIZZ.containsKey(str) || (context = this.LIZ.a.getContext()) == null || (baseDitoViewLIZLLL = LIZLLL(context, model.LIZIZ, model)) == null) {
            return;
        }
        baseDitoViewLIZLLL.LJJIZ();
        this.LJIIIIZZ.put(str, baseDitoViewLIZLLL);
    }

    public final BaseDitoView<?> LIZLLL(Context context, C1910330zhc c1910330zhc, BaseDitoModel<?> model) {
        String subType;
        String subType2;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(model, "model");
        if (c1910330zhc == null) {
            return null;
        }
        Iterator it = ((List) this.LIZIZ.LIZJ.getValue()).iterator();
        while (it.hasNext()) {
            BaseDitoView<?> baseDitoViewLIZIZ = ((InterfaceC1908820zfB) it.next()).LIZIZ(context, c1910330zhc, this.LIZ, model);
            if (baseDitoViewLIZIZ != null) {
                if (this.LJIIIZ) {
                    String str = model.LIZIZ.LIZIZ;
                    if (str.length() > 0) {
                        Integer num = this.LJIIJ.get(str);
                        if (num == null) {
                            num = 0;
                        }
                        this.LJIIJ.put(str, Integer.valueOf(num.intValue() + 1));
                    }
                }
                return baseDitoViewLIZIZ;
            }
        }
        DitoViewModel ditoViewModel = this.LIZ;
        DITO_VIEW_NULL dito_view_null = DITO_VIEW_NULL.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("创建");
        DitoNode ditoNode = c1910330zhc.LIZ;
        if (ditoNode != null) {
            subType = ditoNode.getSubType();
        } else {
            subType = null;
        }
        sb.append(subType);
        sb.append("失败");
        String strRelease = StringBuilderCache.release(sb);
        Pair[] pairArr = new Pair[2];
        DitoNode ditoNode2 = c1910330zhc.LIZ;
        if (ditoNode2 != null) {
            subType2 = ditoNode2.getSubType();
        } else {
            subType2 = null;
        }
        pairArr[0] = TuplesKt.to("node_sub_type", subType2);
        pairArr[1] = TuplesKt.to("node_tag", c1910330zhc.LIZIZ);
        C1912220zkf.LJIIJ(ditoViewModel, dito_view_null, strRelease, MapsKt__MapsKt.mutableMapOf(pairArr), null, null);
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:71:0x01c2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(android.view.ViewGroup r25, java.lang.String r26, java.util.List r27) {
        /*
            Method dump skipped, instructions count: 529
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1910390zhi.LIZ(android.view.ViewGroup, java.lang.String, java.util.List):void");
    }
}
