package X;

import com.bytedance.android.livesdk.chatroom.model.interact.SingingChallengeRtcInfo;
import com.bytedance.android.livesdk.chatroom.model.interact.SingingChallengeRtcInfo__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0AIm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C264610AIm {
    public static InterfaceC21248117ym LIZIZ() {
        return SingingChallengeRtcInfo__ProtoDecoder.META;
    }

    public static SingingChallengeRtcInfo LIZ(FlexDataNode dataNode) {
        Map<Long, String> linkedHashMap;
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        SingingChallengeRtcInfo singingChallengeRtcInfo = new SingingChallengeRtcInfo();
        ((ReflectiveFlexDataNode) singingChallengeRtcInfo.getDataNode()).setupFieldValueMapFrom(dataNode);
        SingingChallengeRtcInfo__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = SingingChallengeRtcInfo__ProtoDecoder.meta_rtc_info_map;
        if (dataNode.contains(interfaceC21252217zR)) {
            linkedHashMap = (Map) dataNode.get(interfaceC21252217zR);
        } else {
            if (singingChallengeRtcInfo.rtcInfoMap == null) {
                linkedHashMap = new LinkedHashMap<>();
            }
            return singingChallengeRtcInfo;
        }
        singingChallengeRtcInfo.rtcInfoMap = linkedHashMap;
        return singingChallengeRtcInfo;
    }
}
