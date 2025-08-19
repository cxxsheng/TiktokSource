package X;

import com.bytedance.android.livesdk.chatroom.model.interact.KTVLiveCoreInfo;
import com.bytedance.android.livesdk.chatroom.model.interact.KTVLiveCoreInfo__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0A6Q, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0A6Q {
    public static InterfaceC21248117ym LIZIZ() {
        return KTVLiveCoreInfo__ProtoDecoder.META;
    }

    public static KTVLiveCoreInfo LIZ(FlexDataNode dataNode) {
        Map<Long, String> linkedHashMap;
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        KTVLiveCoreInfo kTVLiveCoreInfo = new KTVLiveCoreInfo();
        ((ReflectiveFlexDataNode) kTVLiveCoreInfo.getDataNode()).setupFieldValueMapFrom(dataNode);
        KTVLiveCoreInfo__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = KTVLiveCoreInfo__ProtoDecoder.meta_live_core_info_map;
        if (dataNode.contains(interfaceC21252217zR)) {
            linkedHashMap = (Map) dataNode.get(interfaceC21252217zR);
        } else {
            if (kTVLiveCoreInfo.mLiveCoreExtInfoMap == null) {
                linkedHashMap = new LinkedHashMap<>();
            }
            return kTVLiveCoreInfo;
        }
        kTVLiveCoreInfo.mLiveCoreExtInfoMap = linkedHashMap;
        return kTVLiveCoreInfo;
    }
}
