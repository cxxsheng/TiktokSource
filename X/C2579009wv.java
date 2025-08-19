package X;

import com.bytedance.android.livesdkapi.depend.model.live.PublishItemTextExtraInfo;
import com.bytedance.android.livesdkapi.depend.model.live.PublishItemTextExtraInfo__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.09wv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2579009wv {
    public static InterfaceC21248117ym LIZIZ() {
        return PublishItemTextExtraInfo__ProtoDecoder.META;
    }

    public static PublishItemTextExtraInfo LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        PublishItemTextExtraInfo publishItemTextExtraInfo = new PublishItemTextExtraInfo();
        PublishItemTextExtraInfo__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = PublishItemTextExtraInfo__ProtoDecoder.meta_user_id;
        if (dataNode.contains(interfaceC21252217zR)) {
            publishItemTextExtraInfo.userId = (String) dataNode.get(interfaceC21252217zR);
        }
        InterfaceC21252217zR interfaceC21252217zR2 = PublishItemTextExtraInfo__ProtoDecoder.meta_start;
        if (dataNode.contains(interfaceC21252217zR2)) {
            publishItemTextExtraInfo.start = ((Integer) dataNode.get(interfaceC21252217zR2)).intValue();
        }
        InterfaceC21252217zR interfaceC21252217zR3 = PublishItemTextExtraInfo__ProtoDecoder.meta_stop;
        if (dataNode.contains(interfaceC21252217zR3)) {
            publishItemTextExtraInfo.stop = ((Integer) dataNode.get(interfaceC21252217zR3)).intValue();
        }
        InterfaceC21252217zR interfaceC21252217zR4 = PublishItemTextExtraInfo__ProtoDecoder.meta_type;
        if (dataNode.contains(interfaceC21252217zR4)) {
            publishItemTextExtraInfo.type = ((Integer) dataNode.get(interfaceC21252217zR4)).intValue();
        }
        return publishItemTextExtraInfo;
    }
}
