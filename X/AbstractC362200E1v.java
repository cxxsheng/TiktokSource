package X;

import com.bytedance.android.ec.yata.common.biz.IYaTaInstance;
import com.bytedance.android.ec.yata.common.protocol.Strategy;
import com.bytedance.android.ec.yata.common.protocol.YataProtocol;
import com.bytedance.android.ec.yata.common.protocol.data.NodeData;
import com.bytedance.android.ec.yata.store.core.YataState;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0E1v, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public abstract class AbstractC362200E1v implements InterfaceC362210E1w {
    public void LIZIZ(C357680DtT c357680DtT) {
    }

    public void LIZJ(C357680DtT c357680DtT) {
    }

    public void LIZLLL() {
    }

    public void LJ() {
    }

    @Override // X.InterfaceC362210E1w
    public final void LIZ(YataState yataState, Strategy strategy, IYaTaInstance iYaTaInstance, List<? extends C0E6Y> list) {
        NodeData nodeData;
        Map<String, Object> mapLJI;
        Map<String, Object> map;
        NodeData nodeDataLIZJ;
        YataProtocol yataProtocolLIZIZ;
        LJ();
        if (list != null) {
            for (C0E6Y c0e6y : list) {
                if (c0e6y.LJII()) {
                    C357680DtT c357680DtT = new C357680DtT(iYaTaInstance, c0e6y, yataState, strategy);
                    LIZIZ(c357680DtT);
                    InterfaceC363410E6m nodeInfo = c0e6y.getNodeInfo();
                    if (nodeInfo != null && (nodeData = nodeInfo.getNodeData()) != null && (mapLJI = nodeData.LJI()) != null && (map = c357680DtT.LIZJ) != null && !map.isEmpty()) {
                        Iterator it = ((LinkedHashMap) map).entrySet().iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                break;
                            }
                            Map.Entry entry = (Map.Entry) it.next();
                            if (!Intrinsics.areEqual(mapLJI.get(entry.getKey()), entry.getValue())) {
                                InterfaceC363410E6m nodeInfo2 = c357680DtT.LJ.getNodeInfo();
                                NodeData nodeData2 = c357680DtT.LJ.getNodeInfo().getNodeData();
                                if (nodeData2 != null) {
                                    nodeDataLIZJ = nodeData2.LIZJ(2);
                                } else {
                                    nodeDataLIZJ = null;
                                }
                                nodeInfo2.LJ(nodeDataLIZJ);
                                NodeData nodeData3 = c357680DtT.LJ.getNodeInfo().getNodeData();
                                if (nodeData3 != null) {
                                    nodeData3.LJIILL(c357680DtT.LIZJ);
                                }
                                YataState yataState2 = c357680DtT.LJFF;
                                if (yataState2 != null && (yataProtocolLIZIZ = yataState2.LIZIZ()) != null) {
                                    yataProtocolLIZIZ.LJJIFFI(c357680DtT.LIZ(), c357680DtT.LJ.getNodeInfo().getNodeData());
                                }
                                ((LinkedHashMap) c357680DtT.LIZJ).clear();
                                C0E6O<String> c0e6o = c357680DtT.LIZLLL.LJIILL.LIZLLL;
                                String strLJIJJ = c357680DtT.LJ.LJIJJ();
                                c0e6o.LIZIZ.lock();
                                c0e6o.LIZJ.add(strLJIJJ);
                                c0e6o.LIZIZ.unlock();
                            }
                        }
                    }
                    LIZJ(c357680DtT);
                }
            }
        }
        LIZLLL();
    }
}
