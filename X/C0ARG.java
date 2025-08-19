package X;

import com.bytedance.android.livesdk.gift.model.GameGiftData__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ARG, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0ARG {
    public static C0ARF LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        C0ARF c0arf = new C0ARF();
        GameGiftData__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = GameGiftData__ProtoDecoder.meta_data;
        if (dataNode.contains(interfaceC21252217zR)) {
            c0arf.LIZ = (C0ASP) dataNode.get(interfaceC21252217zR);
        }
        return c0arf;
    }
}
