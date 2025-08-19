package X;

import com.bytedance.android.live.broadcast.api.model.LiveDurationMissionInfoMessage;
import com.bytedance.android.live.broadcast.api.model.LiveDurationMissionInfoMessage__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0o5F, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1463700o5F {
    public static LiveDurationMissionInfoMessage LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        LiveDurationMissionInfoMessage liveDurationMissionInfoMessage = new LiveDurationMissionInfoMessage();
        LiveDurationMissionInfoMessage__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = LiveDurationMissionInfoMessage__ProtoDecoder.meta_live_duration_mission_value;
        if (dataNode.contains(interfaceC21252217zR)) {
            liveDurationMissionInfoMessage.liveDurationMissionValue = (Integer) dataNode.get(interfaceC21252217zR);
        }
        InterfaceC21252217zR interfaceC21252217zR2 = LiveDurationMissionInfoMessage__ProtoDecoder.meta_live_duration_mission_diamond;
        if (dataNode.contains(interfaceC21252217zR2)) {
            liveDurationMissionInfoMessage.liveDurationMissionDiamond = (Integer) dataNode.get(interfaceC21252217zR2);
        }
        return liveDurationMissionInfoMessage;
    }
}
