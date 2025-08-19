package X;

import com.bytedance.locallife.tempo2.node.BaseProtoNode;
import com.bytedance.locallife.tempo2.node.ProtoComponentNode;
import com.bytedance.locallife.tempo2.node.ProtoIfNode;
import com.bytedance.locallife.tempo2.node.ProtoNode;
import com.bytedance.locallife.tempo2.node.ProtoRepeatNode;
import com.bytedance.locallife.tempo2.node.ProtoVarNode;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yeE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1869790yeE {
    public static String LIZIZ(ProtoNode protoNode) {
        if (protoNode instanceof BaseProtoNode) {
            return "node";
        }
        if (protoNode instanceof ProtoIfNode) {
            return "if";
        }
        if (protoNode instanceof ProtoRepeatNode) {
            return "repeat";
        }
        if (protoNode instanceof ProtoComponentNode) {
            return "customComponent";
        }
        if (protoNode instanceof ProtoVarNode) {
            return "var";
        }
        return "unknown";
    }

    public static Map LIZ(Map dataOrProps, Map map) {
        Intrinsics.checkNotNullParameter(dataOrProps, "dataOrProps");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (map != null && !map.isEmpty()) {
            linkedHashMap.putAll(map);
        }
        linkedHashMap.putAll(dataOrProps);
        return linkedHashMap;
    }
}
