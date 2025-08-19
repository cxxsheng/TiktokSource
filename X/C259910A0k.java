package X;

import com.bytedance.android.livesdk.message.model.CrossLinkGuideAudioBubbleAnimationContent__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0A0k, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C259910A0k {
    public static InterfaceC21248117ym LIZIZ() {
        return CrossLinkGuideAudioBubbleAnimationContent__ProtoDecoder.META;
    }

    public static C259920A0l LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        C259920A0l c259920A0l = new C259920A0l();
        CrossLinkGuideAudioBubbleAnimationContent__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = CrossLinkGuideAudioBubbleAnimationContent__ProtoDecoder.meta_show_time_ms;
        if (dataNode.contains(interfaceC21252217zR)) {
            c259920A0l.LIZ = (Long) dataNode.get(interfaceC21252217zR);
        }
        return c259920A0l;
    }
}
