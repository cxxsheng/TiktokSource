package X;

import com.bytedance.android.live.base.model.user.ConsumerCentreInfo;
import com.bytedance.android.live.base.model.user.ConsumerCentreInfo__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0auB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C957120auB {
    public static ConsumerCentreInfo LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        ConsumerCentreInfo consumerCentreInfo = new ConsumerCentreInfo();
        ConsumerCentreInfo__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = ConsumerCentreInfo__ProtoDecoder.meta_schema;
        if (dataNode.contains(interfaceC21252217zR)) {
            consumerCentreInfo.schema = (String) dataNode.get(interfaceC21252217zR);
        }
        return consumerCentreInfo;
    }
}
