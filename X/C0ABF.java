package X;

import com.bytedance.android.livesdkapi.depend.model.live.episode.VsTopicInfo_TimePoint__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ABF, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0ABF {
    public static C0ABG LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        C0ABG c0abg = new C0ABG();
        VsTopicInfo_TimePoint__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = VsTopicInfo_TimePoint__ProtoDecoder.meta_start;
        if (dataNode.contains(interfaceC21252217zR)) {
            c0abg.LIZIZ = ((Long) dataNode.get(interfaceC21252217zR)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR2 = VsTopicInfo_TimePoint__ProtoDecoder.meta_duration;
        if (dataNode.contains(interfaceC21252217zR2)) {
            c0abg.LIZ = ((Long) dataNode.get(interfaceC21252217zR2)).longValue();
        }
        return c0abg;
    }
}
