package X;

import com.bytedance.android.livesdkapi.depend.model.live.LowPcuGuideData;
import com.bytedance.android.livesdkapi.depend.model.live.LowPcuGuideData__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0A1G, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0A1G {
    public static InterfaceC21248117ym LIZIZ() {
        return LowPcuGuideData__ProtoDecoder.META;
    }

    public static LowPcuGuideData LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        LowPcuGuideData lowPcuGuideData = new LowPcuGuideData();
        LowPcuGuideData__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = LowPcuGuideData__ProtoDecoder.meta_guide_text;
        if (dataNode.contains(interfaceC21252217zR)) {
            lowPcuGuideData.guideText = (String) dataNode.get(interfaceC21252217zR);
        }
        InterfaceC21252217zR interfaceC21252217zR2 = LowPcuGuideData__ProtoDecoder.meta_status;
        if (dataNode.contains(interfaceC21252217zR2)) {
            lowPcuGuideData.status = ((Long) dataNode.get(interfaceC21252217zR2)).intValue();
        }
        InterfaceC21252217zR interfaceC21252217zR3 = LowPcuGuideData__ProtoDecoder.meta_enable_backup;
        if (dataNode.contains(interfaceC21252217zR3)) {
            lowPcuGuideData.enableBackup = ((Boolean) dataNode.get(interfaceC21252217zR3)).booleanValue();
        }
        InterfaceC21252217zR interfaceC21252217zR4 = LowPcuGuideData__ProtoDecoder.meta_delay_time;
        if (dataNode.contains(interfaceC21252217zR4)) {
            lowPcuGuideData.delayTime = ((Long) dataNode.get(interfaceC21252217zR4)).intValue();
        }
        return lowPcuGuideData;
    }
}
