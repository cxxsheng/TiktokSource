package X;

import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.base.model.vip.VipBadge;
import com.bytedance.android.live.base.model.vip.VipBadge__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0AFR, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0AFR {
    public static InterfaceC21248117ym LIZIZ() {
        return VipBadge__ProtoDecoder.META;
    }

    public static VipBadge LIZ(FlexDataNode dataNode) {
        Map<Long, ImageModel> linkedHashMap;
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        VipBadge vipBadge = new VipBadge();
        VipBadge__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = VipBadge__ProtoDecoder.meta_icons;
        if (dataNode.contains(interfaceC21252217zR)) {
            linkedHashMap = (Map) dataNode.get(interfaceC21252217zR);
        } else {
            if (vipBadge.icons == null) {
                linkedHashMap = new LinkedHashMap<>();
            }
            return vipBadge;
        }
        vipBadge.icons = linkedHashMap;
        return vipBadge;
    }
}
