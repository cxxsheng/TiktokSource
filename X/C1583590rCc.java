package X;

import com.bytedance.android.livesdk.interactivity.api.publicscreen.api.FrequentChatInfo__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0rCc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1583590rCc {
    public static C1583600rCd LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        C1583600rCd c1583600rCd = new C1583600rCd();
        FrequentChatInfo__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = FrequentChatInfo__ProtoDecoder.meta_describe_text;
        if (dataNode.contains(interfaceC21252217zR)) {
            c1583600rCd.LIZIZ = (String) dataNode.get(interfaceC21252217zR);
        }
        InterfaceC21252217zR interfaceC21252217zR2 = FrequentChatInfo__ProtoDecoder.meta_title;
        if (dataNode.contains(interfaceC21252217zR2)) {
            c1583600rCd.LIZ = (String) dataNode.get(interfaceC21252217zR2);
        }
        return c1583600rCd;
    }
}
