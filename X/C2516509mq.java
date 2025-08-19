package X;

import com.bytedance.android.livesdk.livead.model.EntranceVisiableResponse__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.09mq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2516509mq {
    public static C2516609mr LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        C2516609mr c2516609mr = new C2516609mr();
        EntranceVisiableResponse__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = EntranceVisiableResponse__ProtoDecoder.meta_disable_entrance;
        if (dataNode.contains(interfaceC21252217zR)) {
            c2516609mr.LIZ = ((Boolean) dataNode.get(interfaceC21252217zR)).booleanValue();
        }
        return c2516609mr;
    }
}
