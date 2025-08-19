package X;

import com.bytedance.android.ec.yata.common.log.YaTaLog;
import com.bytedance.android.ec.yata.common.protocol.data.NodeData;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.0E6Y, reason: invalid class name */
/* loaded from: classes53.dex */
public abstract class C0E6Y implements InterfaceC363420E6n {
    public final String LIZ;
    public final InterfaceC363410E6m LIZIZ;
    public final InterfaceC363080E5f LIZJ;

    @Deprecated(message = "业务禁止使用，走IRenderObject封装的接口方法")
    public static /* synthetic */ void LJJII() {
    }

    public abstract C0E6Y LJIIIIZZ();

    public final InterfaceC363080E5f LJIJJLI() {
        return this.LIZJ;
    }

    @Override // X.InterfaceC363420E6n
    public String getKey() {
        return this.LIZ;
    }

    public final InterfaceC363410E6m getNodeInfo() {
        return this.LIZIZ;
    }

    public final C363290E6a LJIIJJI() {
        return this.LIZIZ.LIZ();
    }

    public final NodeData LJIILIIL() {
        return this.LIZIZ.getNodeData();
    }

    public final Map<String, Object> LJIIZILJ() {
        return this.LIZIZ.LIZLLL();
    }

    public final String LJIJJ() {
        return getKey();
    }

    public final boolean LJJI() {
        return this.LIZIZ.LIZIZ();
    }

    public final Map<String, Object> LJIIL() {
        NodeData nodeData = this.LIZIZ.getNodeData();
        if (nodeData != null) {
            return nodeData.LJI();
        }
        return null;
    }

    public final C0E5Z LJIILJJIL() {
        NodeData nodeData = this.LIZIZ.getNodeData();
        if (nodeData != null) {
            return nodeData.LJIIIIZZ();
        }
        return null;
    }

    public final Map<String, Object> LJIILLIIL() {
        NodeData nodeData = this.LIZIZ.getNodeData();
        if (nodeData != null) {
            return nodeData.getFields();
        }
        return null;
    }

    public final String LJIJ() {
        NodeData nodeData = this.LIZIZ.getNodeData();
        if (nodeData != null) {
            return nodeData.LJIIJ();
        }
        return null;
    }

    public final String LJIJI() {
        NodeData nodeData = this.LIZIZ.getNodeData();
        if (nodeData != null) {
            return nodeData.LJIIL();
        }
        return null;
    }

    public final Map<String, Object> LJIIJ() {
        Map<String, Object> mapLJIILLIIL = LJIILLIIL();
        Map<String, Object> mapLJIIZILJ = LJIIZILJ();
        if (mapLJIILLIIL == null && mapLJIIZILJ == null) {
            return null;
        }
        HashMap map = new HashMap();
        if (mapLJIILLIIL != null) {
            map.putAll(mapLJIILLIIL);
        }
        if (mapLJIIZILJ != null) {
            map.put("global", mapLJIIZILJ);
        }
        return map;
    }

    public final void LJJIII() {
        Map<String, List<C363060E5d>> mapLJII;
        NodeData nodeData = this.LIZIZ.getNodeData();
        if (nodeData != null && (mapLJII = nodeData.LJII()) != null) {
            mapLJII.remove("AfterRender");
        }
    }

    public final boolean LJII() {
        C0E5Z c0e5zLJIILJJIL;
        if (this.LIZJ.LIZ().LJIILJJIL.LJIILJJIL || (c0e5zLJIILJJIL = LJIILJJIL()) == null || !c0e5zLJIILJJIL.LJIIZILJ() || LJIILLIIL() != null) {
            return true;
        }
        return false;
    }

    public final boolean LJIL() {
        boolean z;
        Map<String, List<C363060E5d>> mapLJII;
        List<C363060E5d> list;
        NodeData nodeData = this.LIZIZ.getNodeData();
        if (nodeData != null && (mapLJII = nodeData.LJII()) != null && (list = mapLJII.get("AfterRender")) != null && !list.isEmpty()) {
            z = false;
        } else {
            z = true;
        }
        return !z;
    }

    public final boolean LJJ() {
        boolean z;
        Map<String, List<C363060E5d>> mapLJII;
        List<C363060E5d> list;
        NodeData nodeData = this.LIZIZ.getNodeData();
        if (nodeData != null && (mapLJII = nodeData.LJII()) != null && (list = mapLJII.get("AutoExposure")) != null && !list.isEmpty()) {
            z = false;
        } else {
            z = true;
        }
        return !z;
    }

    public final List<C0E77> LJIIIZ() {
        ArrayList arrayList = new ArrayList();
        for (InterfaceC363420E6n interfaceC363420E6n : getChildren()) {
            if (!(interfaceC363420E6n instanceof C0E6Y)) {
                YaTaLog.INSTANCE.getClass();
                YaTaLog.LIZIZ("IRenderObject", "IRenderObject的children一定全部都是IRenderObject类型才正确");
            } else if ((interfaceC363420E6n instanceof C0E77) && ((C0E6Y) interfaceC363420E6n).LJJIFFI()) {
                arrayList.add(interfaceC363420E6n);
            } else {
                arrayList.addAll(((C0E6Y) interfaceC363420E6n).LJIIIZ());
            }
        }
        return arrayList;
    }

    public final boolean LJJIFFI() {
        String strLJIJI;
        if (!(this instanceof C0E77) || (strLJIJI = LJIJI()) == null || strLJIJI.length() == 0) {
            return false;
        }
        C0E5Z c0e5zLJIILJJIL = LJIILJJIL();
        if (c0e5zLJIILJJIL != null && c0e5zLJIILJJIL.LJIIZILJ()) {
            if (this.LIZJ.LIZ().LJIILJJIL.LJIILJJIL) {
                Map<String, Object> mapLJIILLIIL = LJIILLIIL();
                if (mapLJIILLIIL == null || mapLJIILLIIL.isEmpty() || (mapLJIILLIIL.size() == 1 && mapLJIILLIIL.containsKey("custom"))) {
                    return false;
                }
            } else if (LJIILLIIL() == null) {
                return false;
            }
        }
        return true;
    }

    @Override // X.InterfaceC363420E6n
    public void LIZLLL(Function1<? super InterfaceC363420E6n, Unit> function1) {
        C363300E6b.LIZIZ(this, function1);
    }

    @Override // X.InterfaceC363420E6n
    public void LJFF(Function1<? super InterfaceC363420E6n, Unit> function1) {
        C363300E6b.LIZJ(this, function1);
    }

    @Deprecated(message = "SDK内部API")
    public final boolean LJJIIJ(Map<String, ? extends Object> map) {
        NodeData nodeData = this.LIZIZ.getNodeData();
        if (nodeData != null) {
            nodeData.LJIILL(map);
            return true;
        }
        return true;
    }

    public final /* synthetic */ <T> T LJIILL(String str) {
        NodeData nodeData = getNodeInfo().getNodeData();
        if (nodeData != null) {
            Intrinsics.reifiedOperationMarker(4, "T");
            T t2 = (T) nodeData.LJIIIZ(str, Reflection.getOrCreateKotlinClass(Object.class));
            Intrinsics.reifiedOperationMarker(2, "T");
            return t2;
        }
        return null;
    }

    public void LJI(InterfaceC363420E6n interfaceC363420E6n, int i) {
        C363300E6b.LIZ(this, interfaceC363420E6n, i);
    }

    public C0E6Y(String str, InterfaceC363410E6m interfaceC363410E6m, InterfaceC363080E5f interfaceC363080E5f) {
        this.LIZ = str;
        this.LIZIZ = interfaceC363410E6m;
        this.LIZJ = interfaceC363080E5f;
    }
}
