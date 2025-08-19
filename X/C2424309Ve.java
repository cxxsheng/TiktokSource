package X;

import com.bytedance.android.livesdk.message.model.PermissionCheckTriggerSyncData__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.09Ve, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2424309Ve {
    public static InterfaceC21248117ym LIZIZ() {
        return PermissionCheckTriggerSyncData__ProtoDecoder.META;
    }

    public static C1884407Jn LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        C1884407Jn c1884407Jn = new C1884407Jn();
        PermissionCheckTriggerSyncData__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = PermissionCheckTriggerSyncData__ProtoDecoder.meta_trigger;
        if (dataNode.contains(interfaceC21252217zR)) {
            c1884407Jn.LIZ = ((Long) dataNode.get(interfaceC21252217zR)).intValue();
        }
        InterfaceC21252217zR interfaceC21252217zR2 = PermissionCheckTriggerSyncData__ProtoDecoder.meta_max_delay_time;
        if (dataNode.contains(interfaceC21252217zR2)) {
            c1884407Jn.LIZIZ = ((Long) dataNode.get(interfaceC21252217zR2)).longValue();
        }
        return c1884407Jn;
    }
}
