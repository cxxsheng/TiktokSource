package X;

import com.bytedance.android.livesdk.message.model.ag.VideoBigCard;
import com.bytedance.android.livesdk.message.model.ag.VideoBigCard_CornerMark__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.09WM, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C09WM {
    public static InterfaceC21248117ym LIZIZ() {
        return VideoBigCard_CornerMark__ProtoDecoder.META;
    }

    public static VideoBigCard.CornerMark LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        VideoBigCard.CornerMark cornerMark = new VideoBigCard.CornerMark();
        VideoBigCard_CornerMark__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = VideoBigCard_CornerMark__ProtoDecoder.meta_type;
        if (dataNode.contains(interfaceC21252217zR)) {
            cornerMark.type = ((Integer) dataNode.get(interfaceC21252217zR)).intValue();
        }
        InterfaceC21252217zR interfaceC21252217zR2 = VideoBigCard_CornerMark__ProtoDecoder.meta_show;
        if (dataNode.contains(interfaceC21252217zR2)) {
            cornerMark.show = ((Boolean) dataNode.get(interfaceC21252217zR2)).booleanValue();
        }
        return cornerMark;
    }
}
