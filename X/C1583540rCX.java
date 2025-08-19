package X;

import com.bytedance.android.livesdk.interactivity.api.publicscreen.api.HighlightConfig__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0rCX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1583540rCX {
    public static C1583550rCY LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        C1583550rCY c1583550rCY = new C1583550rCY();
        HighlightConfig__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = HighlightConfig__ProtoDecoder.meta_pin_highlight_switch;
        if (dataNode.contains(interfaceC21252217zR)) {
            c1583550rCY.LIZ = ((Integer) dataNode.get(interfaceC21252217zR)).intValue();
        }
        return c1583550rCY;
    }
}
