package X;

import com.bytedance.android.live.broadcast.api.model.CounteractInfo;
import com.bytedance.android.live.broadcast.api.model.CounteractInfo__ProtoDecoder;
import com.bytedance.android.live.broadcast.api.model.LiveDurationMissionInfoMessage;
import com.bytedance.android.livesdkapi.message.Text;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0o5E, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1463690o5E {
    public static CounteractInfo LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        CounteractInfo counteractInfo = new CounteractInfo();
        CounteractInfo__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = CounteractInfo__ProtoDecoder.meta_display_text;
        if (dataNode.contains(interfaceC21252217zR)) {
            counteractInfo.displayText = (Text) dataNode.get(interfaceC21252217zR);
        }
        InterfaceC21252217zR interfaceC21252217zR2 = CounteractInfo__ProtoDecoder.meta_live_duration_mission_info;
        if (dataNode.contains(interfaceC21252217zR2)) {
            counteractInfo.liveDurationMissionInfo = (LiveDurationMissionInfoMessage) dataNode.get(interfaceC21252217zR2);
        }
        InterfaceC21252217zR interfaceC21252217zR3 = CounteractInfo__ProtoDecoder.meta_popup_strategy;
        if (dataNode.contains(interfaceC21252217zR3)) {
            counteractInfo.popupStrategy = (String) dataNode.get(interfaceC21252217zR3);
        }
        return counteractInfo;
    }
}
