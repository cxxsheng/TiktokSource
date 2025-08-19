package X;

import com.bytedance.android.livesdk.message.model.ag.VideoCardSize;
import com.bytedance.android.livesdk.message.model.ag.VideoCardSize__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.09XG, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C09XG {
    public static InterfaceC21248117ym LIZIZ() {
        return VideoCardSize__ProtoDecoder.META;
    }

    public static VideoCardSize LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        VideoCardSize videoCardSize = new VideoCardSize();
        VideoCardSize__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = VideoCardSize__ProtoDecoder.meta_height;
        if (dataNode.contains(interfaceC21252217zR)) {
            videoCardSize.height = ((Long) dataNode.get(interfaceC21252217zR)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR2 = VideoCardSize__ProtoDecoder.meta_width;
        if (dataNode.contains(interfaceC21252217zR2)) {
            videoCardSize.width = ((Long) dataNode.get(interfaceC21252217zR2)).longValue();
        }
        return videoCardSize;
    }
}
