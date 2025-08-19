package X;

import com.bytedance.android.livesdk.message.model.MediaLiveReplayVidMessage__ProtoDecoder;
import com.bytedance.android.livesdkapi.message.CommonMessageData;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.09a2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2437109a2 {
    public static InterfaceC21248117ym LIZIZ() {
        return MediaLiveReplayVidMessage__ProtoDecoder.META;
    }

    public static C2437209a3 LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        C2437209a3 c2437209a3 = new C2437209a3();
        MediaLiveReplayVidMessage__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = MediaLiveReplayVidMessage__ProtoDecoder.meta_vid;
        if (dataNode.contains(interfaceC21252217zR)) {
            c2437209a3.a = (String) dataNode.get(interfaceC21252217zR);
        }
        InterfaceC21252217zR interfaceC21252217zR2 = MediaLiveReplayVidMessage__ProtoDecoder.meta_common;
        if (dataNode.contains(interfaceC21252217zR2)) {
            c2437209a3.baseMessage = (CommonMessageData) dataNode.get(interfaceC21252217zR2);
        }
        return c2437209a3;
    }
}
