package X;

import com.bytedance.android.livesdk.gift.platform.core.model.GiftGroupCount__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0smu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1644530smu {
    public static C1644540smv LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        C1644540smv c1644540smv = new C1644540smv();
        GiftGroupCount__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = GiftGroupCount__ProtoDecoder.meta_group_text;
        if (dataNode.contains(interfaceC21252217zR)) {
            c1644540smv.b = (String) dataNode.get(interfaceC21252217zR);
        }
        InterfaceC21252217zR interfaceC21252217zR2 = GiftGroupCount__ProtoDecoder.meta_group_count;
        if (dataNode.contains(interfaceC21252217zR2)) {
            c1644540smv.a = ((Integer) dataNode.get(interfaceC21252217zR2)).intValue();
        }
        return c1644540smv;
    }
}
