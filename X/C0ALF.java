package X;

import com.bytedance.android.livesdkapi.depend.model.live.PublicScreenSpeedConfig;
import com.bytedance.android.livesdkapi.depend.model.live.PublicScreenSpeedConfig__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ALF, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0ALF {
    public static InterfaceC21248117ym LIZIZ() {
        return PublicScreenSpeedConfig__ProtoDecoder.META;
    }

    public static PublicScreenSpeedConfig LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        PublicScreenSpeedConfig publicScreenSpeedConfig = new PublicScreenSpeedConfig();
        PublicScreenSpeedConfig__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = PublicScreenSpeedConfig__ProtoDecoder.meta_scroll_size;
        if (dataNode.contains(interfaceC21252217zR)) {
            publicScreenSpeedConfig.updateScrollSize = ((Integer) dataNode.get(interfaceC21252217zR)).intValue();
        }
        InterfaceC21252217zR interfaceC21252217zR2 = PublicScreenSpeedConfig__ProtoDecoder.meta_update_interval;
        if (dataNode.contains(interfaceC21252217zR2)) {
            publicScreenSpeedConfig.interval = ((Long) dataNode.get(interfaceC21252217zR2)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR3 = PublicScreenSpeedConfig__ProtoDecoder.meta_scroll_speed;
        if (dataNode.contains(interfaceC21252217zR3)) {
            publicScreenSpeedConfig.scrollSpeed = ((Integer) dataNode.get(interfaceC21252217zR3)).intValue();
        }
        InterfaceC21252217zR interfaceC21252217zR4 = PublicScreenSpeedConfig__ProtoDecoder.meta_fold_size;
        if (dataNode.contains(interfaceC21252217zR4)) {
            publicScreenSpeedConfig.updateFoldSize = ((Integer) dataNode.get(interfaceC21252217zR4)).intValue();
        }
        return publicScreenSpeedConfig;
    }
}
