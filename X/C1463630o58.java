package X;

import com.bytedance.android.live.broadcast.api.model.SensitiveWordsCheckResult__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0o58, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1463630o58 {
    public static C1463640o59 LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        C1463640o59 c1463640o59 = new C1463640o59();
        SensitiveWordsCheckResult__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = SensitiveWordsCheckResult__ProtoDecoder.meta_result;
        if (dataNode.contains(interfaceC21252217zR)) {
            c1463640o59.LIZ = ((Boolean) dataNode.get(interfaceC21252217zR)).booleanValue();
        }
        return c1463640o59;
    }
}
