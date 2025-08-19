package X;

import com.bytedance.android.ec.yata.common.protocol.Strategy;
import com.bytedance.android.ec.yata.common.protocol.data.NodeData;
import java.util.Map;

/* renamed from: X.0DtC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public class C357510DtC {
    public final C0E6Y LIZ;
    public final Strategy LIZIZ;

    public final String LIZ() {
        C0E6Y c0e6y = this.LIZ;
        if (c0e6y != null) {
            return c0e6y.LJIJJ();
        }
        return null;
    }

    public final Map<String, Object> LIZIZ() {
        InterfaceC363410E6m nodeInfo;
        NodeData nodeData;
        C0E6Y c0e6y = this.LIZ;
        if (c0e6y != null && (nodeInfo = c0e6y.getNodeInfo()) != null && (nodeData = nodeInfo.getNodeData()) != null) {
            return nodeData.getFields();
        }
        return null;
    }

    public C357510DtC(C0E6Y c0e6y, Strategy strategy) {
        this.LIZ = c0e6y;
        this.LIZIZ = strategy;
    }
}
