package X;

import com.bytedance.android.ec.yata.common.biz.IYaTaInstance;
import com.bytedance.android.ec.yata.common.protocol.YataProtocol;
import com.bytedance.android.ec.yata.common.protocol.data.NodeData;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

/* renamed from: X.0E3G, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0E3G {
    public final Map<String, NodeData> LIZ = new LinkedHashMap();
    public final IYaTaInstance LIZIZ;
    public final YataProtocol LIZJ;

    public final Object[] LIZLLL() {
        return new Object[]{this.LIZIZ, this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0E3G) {
            return CheckNpe.checkEqual(((C0E3G) obj).LIZLLL(), LIZLLL());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZLLL());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("AdjustProcessContext:%s,%s", LIZLLL());
    }

    public final Map<String, NodeData> LIZJ() {
        Map<String, NodeData> data = this.LIZJ.getData();
        if (data != null) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Map.Entry<String, NodeData> entry : data.entrySet()) {
                if (this.LIZIZ.LJIIZILJ(entry.getKey()) != null) {
                    linkedHashMap.put(entry.getKey(), entry.getValue());
                }
            }
            return linkedHashMap;
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LIZ() {
        LinkedHashMap linkedHashMap = (LinkedHashMap) this.LIZ;
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            Map<String, NodeData> data = this.LIZJ.getData();
            if (data != 0) {
                data.put(entry.getKey(), entry.getValue());
            }
        }
        C0E6O<String> c0e6o = this.LIZIZ.LJIILL.LIZLLL;
        Set setKeySet = linkedHashMap.keySet();
        c0e6o.LIZIZ.lock();
        c0e6o.LIZJ.addAll(setKeySet);
        c0e6o.LIZIZ.unlock();
    }

    public final NodeData LIZIZ(String str) {
        NodeData nodeData;
        NodeData nodeDataLIZJ = (NodeData) ((LinkedHashMap) this.LIZ).get(str);
        if (nodeDataLIZJ == null) {
            Map<String, NodeData> data = this.LIZJ.getData();
            if (data != null && (nodeData = data.get(str)) != null) {
                nodeDataLIZJ = nodeData.LIZJ(2);
                if (nodeDataLIZJ != null) {
                    this.LIZ.put(str, nodeDataLIZJ);
                }
            } else {
                return null;
            }
        }
        return nodeDataLIZJ;
    }

    public C0E3G(IYaTaInstance iYaTaInstance, YataProtocol yataProtocol) {
        this.LIZIZ = iYaTaInstance;
        this.LIZJ = yataProtocol;
    }
}
