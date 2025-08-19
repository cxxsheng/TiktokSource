package X;

import com.bytedance.android.livesdk.message.model.NobleEnterLeaveMessage__ProtoDecoder;
import com.bytedance.android.livesdkapi.message.CommonMessageData;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.09Yu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2433709Yu {
    public static InterfaceC21248117ym LIZIZ() {
        return NobleEnterLeaveMessage__ProtoDecoder.META;
    }

    public static C2433809Yv LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        C2433809Yv c2433809Yv = new C2433809Yv();
        NobleEnterLeaveMessage__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = NobleEnterLeaveMessage__ProtoDecoder.meta_noble_count;
        if (dataNode.contains(interfaceC21252217zR)) {
            c2433809Yv.a = ((Long) dataNode.get(interfaceC21252217zR)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR2 = NobleEnterLeaveMessage__ProtoDecoder.meta_common;
        if (dataNode.contains(interfaceC21252217zR2)) {
            c2433809Yv.baseMessage = (CommonMessageData) dataNode.get(interfaceC21252217zR2);
        }
        return c2433809Yv;
    }
}
