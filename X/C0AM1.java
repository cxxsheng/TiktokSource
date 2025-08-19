package X;

import com.bytedance.android.livesdkapi.depend.model.live.BattleTask__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0AM1, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0AM1 {
    public static InterfaceC21248117ym LIZIZ() {
        return BattleTask__ProtoDecoder.META;
    }

    public static C0AM2 LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        C0AM2 c0am2 = new C0AM2();
        BattleTask__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = BattleTask__ProtoDecoder.meta_enable_task;
        if (dataNode.contains(interfaceC21252217zR)) {
            c0am2.LIZ = ((Boolean) dataNode.get(interfaceC21252217zR)).booleanValue();
        }
        return c0am2;
    }
}
