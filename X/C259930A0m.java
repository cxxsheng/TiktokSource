package X;

import com.bytedance.android.live.base.model.message.IText;
import com.bytedance.android.livesdk.message.model.CrossLinkGuideBubbleContent__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0A0m, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C259930A0m {
    public static InterfaceC21248117ym LIZIZ() {
        return CrossLinkGuideBubbleContent__ProtoDecoder.META;
    }

    public static C259940A0n LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        C259940A0n c259940A0n = new C259940A0n();
        CrossLinkGuideBubbleContent__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = CrossLinkGuideBubbleContent__ProtoDecoder.meta_text;
        if (dataNode.contains(interfaceC21252217zR)) {
            c259940A0n.LIZ = (IText) dataNode.get(interfaceC21252217zR);
        }
        InterfaceC21252217zR interfaceC21252217zR2 = CrossLinkGuideBubbleContent__ProtoDecoder.meta_schema;
        if (dataNode.contains(interfaceC21252217zR2)) {
            c259940A0n.LIZIZ = (String) dataNode.get(interfaceC21252217zR2);
        }
        return c259940A0n;
    }
}
