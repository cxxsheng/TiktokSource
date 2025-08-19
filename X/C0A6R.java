package X;

import com.bytedance.android.livesdk.chatroom.model.interact.SingingChallengeLiveCoreInfo;
import com.bytedance.android.livesdk.chatroom.model.interact.SingingChallengeLiveCoreInfo__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0A6R, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0A6R {
    public static InterfaceC21248117ym LIZIZ() {
        return SingingChallengeLiveCoreInfo__ProtoDecoder.META;
    }

    public static SingingChallengeLiveCoreInfo LIZ(FlexDataNode dataNode) {
        Map<Long, String> linkedHashMap;
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        SingingChallengeLiveCoreInfo singingChallengeLiveCoreInfo = new SingingChallengeLiveCoreInfo();
        ((ReflectiveFlexDataNode) singingChallengeLiveCoreInfo.getDataNode()).setupFieldValueMapFrom(dataNode);
        SingingChallengeLiveCoreInfo__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = SingingChallengeLiveCoreInfo__ProtoDecoder.meta_live_core_info_map;
        if (dataNode.contains(interfaceC21252217zR)) {
            linkedHashMap = (Map) dataNode.get(interfaceC21252217zR);
        } else {
            if (singingChallengeLiveCoreInfo.livecoreInfoMap == null) {
                linkedHashMap = new LinkedHashMap<>();
            }
            return singingChallengeLiveCoreInfo;
        }
        singingChallengeLiveCoreInfo.livecoreInfoMap = linkedHashMap;
        return singingChallengeLiveCoreInfo;
    }
}
