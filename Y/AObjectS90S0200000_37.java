package Y;

import X.AbstractC1913480zmh;
import X.C16WL;
import X.C16WM;
import X.C1906200zax;
import X.C1907990zdq;
import X.C1909810zgm;
import X.C2262808n1;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.ies.ugc.aweme.dito.core.viewmodel.DitoViewModel;
import com.bytedance.ies.ugc.aweme.dito.plugin.DitoLynxModelDataOptimizePlugin;
import com.bytedance.ies.ugc.aweme.dito.plugin.DitoNestedRecycleViewPlugin;
import com.bytedance.ies.ugc.aweme.dito.provider.handler.DitoLocateActionHandler;
import com.bytedance.ies.ugc.aweme.dito.utils.DitoExtUtilsKt;
import com.bytedance.locallife.dito.common.view.DitoLoadMoreModel;
import com.bytedance.locallife.dito.data.DitoActionModel;
import com.bytedance.locallife.dito.data.DitoNode;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Ref;

/* loaded from: classes32.dex */
public class AObjectS90S0200000_37 implements Observer {
    public final int $t;
    public Object l0;
    public Object l1;

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        switch (this.$t) {
            case 0:
                onChanged$0(this, obj);
                break;
            case 1:
                onChanged$1(this, obj);
                break;
            case 2:
                onChanged$2(this, obj);
                break;
            case 3:
                onChanged$3(this, obj);
                break;
            case 4:
                onChanged$4(this, obj);
                break;
            case 5:
                onChanged$5(this, obj);
                break;
        }
    }

    public static final void onChanged$2(AObjectS90S0200000_37 aObjectS90S0200000_37, Object obj) {
        C1909810zgm c1909810zgm = (C1909810zgm) obj;
        if (c1909810zgm != null && c1909810zgm.LIZIZ == 0) {
            return;
        }
        ((Ref.BooleanRef) aObjectS90S0200000_37.l0).element = true;
        ((DitoLocateActionHandler) aObjectS90S0200000_37.l1).a.g.LJJJJLI().removeObserver(aObjectS90S0200000_37);
    }

    public static final void onChanged$3(AObjectS90S0200000_37 aObjectS90S0200000_37, Object obj) {
        C1907990zdq c1907990zdq = (C1907990zdq) obj;
        if (c1907990zdq != null && c1907990zdq.LIZIZ == 0) {
            return;
        }
        ((Ref.BooleanRef) aObjectS90S0200000_37.l0).element = true;
        ((com.bytedance.locallife.dito.common.provider.handler.DitoLocateActionHandler) aObjectS90S0200000_37.l1).a.g.LJJJJLL().removeObserver(aObjectS90S0200000_37);
    }

    public static final void onChanged$1(AObjectS90S0200000_37 aObjectS90S0200000_37, Object obj) {
        C16WM c16wm;
        RecyclerView recyclerView = ((DitoViewModel) aObjectS90S0200000_37.l0).a.l;
        if ((recyclerView instanceof C16WM) && (c16wm = (C16WM) recyclerView) != null) {
            c16wm.setDitoNestedRecycleViewExtension((DitoNestedRecycleViewPlugin) aObjectS90S0200000_37.l1);
        }
        ((DitoViewModel) aObjectS90S0200000_37.l0).g.LJJII().removeObserver(aObjectS90S0200000_37);
    }

    public static final void onChanged$5(AObjectS90S0200000_37 aObjectS90S0200000_37, Object obj) {
        C16WL c16wl;
        RecyclerView recyclerView = ((com.bytedance.locallife.dito.core.viewmodel.DitoViewModel) aObjectS90S0200000_37.l0).a.l;
        if ((recyclerView instanceof C16WL) && (c16wl = (C16WL) recyclerView) != null) {
            c16wl.setDitoNestedRecycleViewExtension((com.bytedance.locallife.dito.plugin.DitoNestedRecycleViewPlugin) aObjectS90S0200000_37.l1);
        }
        ((com.bytedance.locallife.dito.core.viewmodel.DitoViewModel) aObjectS90S0200000_37.l0).g.LJJII().removeObserver(aObjectS90S0200000_37);
    }

    public static final void onChanged$4(AObjectS90S0200000_37 aObjectS90S0200000_37, Object obj) {
        C2262808n1 c2262808n1LIZJ;
        List<DitoActionModel> actions;
        Integer value = ((DitoLoadMoreModel) aObjectS90S0200000_37.l0).LJIIIZ.getValue();
        if ((value == null || value.intValue() != 0) && (c2262808n1LIZJ = ((DitoLoadMoreModel) aObjectS90S0200000_37.l0).LIZJ()) != null && c2262808n1LIZJ.LIZJ()) {
            ((DitoLoadMoreModel) aObjectS90S0200000_37.l0).LJIIIZ.setValue(0);
            com.bytedance.locallife.dito.core.viewmodel.DitoViewModel ditoViewModel = (com.bytedance.locallife.dito.core.viewmodel.DitoViewModel) aObjectS90S0200000_37.l1;
            DitoNode ditoNode = ((DitoLoadMoreModel) aObjectS90S0200000_37.l0).LIZIZ.LIZ;
            if (ditoNode != null) {
                actions = ditoNode.getActions("loadMore");
            } else {
                actions = null;
            }
            com.bytedance.locallife.dito.core.viewmodel.DitoViewModel.LIZIZ(ditoViewModel, actions, null, null, null, null, 30);
        }
    }

    public static final void onChanged$0(AObjectS90S0200000_37 aObjectS90S0200000_37, Object obj) {
        AbstractC1913480zmh abstractC1913480zmh = ((DitoLynxModelDataOptimizePlugin) aObjectS90S0200000_37.l0).e;
        if (abstractC1913480zmh != null && abstractC1913480zmh.LIZ("lynx_model_decode_cost") && !((ArrayList) ((DitoLynxModelDataOptimizePlugin) aObjectS90S0200000_37.l0).d).isEmpty()) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.putAll((ConcurrentHashMap) ((DitoViewModel) aObjectS90S0200000_37.l1).C.getValue());
            Iterator it = ((ArrayList) ((DitoLynxModelDataOptimizePlugin) aObjectS90S0200000_37.l0).d).iterator();
            long jLIZLLL = 0;
            long jLIZ = 0;
            while (it.hasNext()) {
                C1906200zax c1906200zax = (C1906200zax) it.next();
                jLIZLLL += c1906200zax.LIZLLL();
                jLIZ += c1906200zax.LIZ();
            }
            linkedHashMap.put("total_stringify_cost", Long.valueOf(jLIZLLL));
            linkedHashMap.put("total_decode_cost", Long.valueOf(jLIZ));
            linkedHashMap.put("total_cost", Long.valueOf(jLIZLLL + jLIZ));
            linkedHashMap.put("count", Integer.valueOf(((ArrayList) ((DitoLynxModelDataOptimizePlugin) aObjectS90S0200000_37.l0).d).size()));
            List<C1906200zax> list = ((DitoLynxModelDataOptimizePlugin) aObjectS90S0200000_37.l0).d;
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
            Iterator it2 = ((ArrayList) list).iterator();
            while (it2.hasNext()) {
                C1906200zax c1906200zax2 = (C1906200zax) it2.next();
                arrayList.add(TuplesKt.to(c1906200zax2.LIZIZ(), c1906200zax2));
            }
            linkedHashMap.put("details", MapsKt__MapsKt.toMap(arrayList));
            ((DitoLynxModelDataOptimizePlugin) aObjectS90S0200000_37.l0).e.LJII("lynx_model_decode_cost", DitoExtUtilsKt.LJIIZILJ(linkedHashMap), null, (DitoViewModel) aObjectS90S0200000_37.l1);
        }
        ((DitoViewModel) aObjectS90S0200000_37.l1).g.LJJLIIIJILLIZJL().removeObserver(aObjectS90S0200000_37);
    }

    public AObjectS90S0200000_37(Object obj, Object obj2, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
    }
}
