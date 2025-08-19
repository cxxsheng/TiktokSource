package X;

import com.bytedance.android.live.base.model.user.PoiInfo;
import com.bytedance.android.live.base.model.user.PoiInfo__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0AQd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C266600AQd {
    public static InterfaceC21248117ym LIZIZ() {
        return PoiInfo__ProtoDecoder.META;
    }

    public static PoiInfo LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        PoiInfo poiInfo = new PoiInfo();
        PoiInfo__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = PoiInfo__ProtoDecoder.meta_poi_id_str;
        if (dataNode.contains(interfaceC21252217zR)) {
            poiInfo.poiIdStr = (String) dataNode.get(interfaceC21252217zR);
        }
        InterfaceC21252217zR interfaceC21252217zR2 = PoiInfo__ProtoDecoder.meta_white_user_permission;
        if (dataNode.contains(interfaceC21252217zR2)) {
            poiInfo.whiteUserPermission = ((Long) dataNode.get(interfaceC21252217zR2)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR3 = PoiInfo__ProtoDecoder.meta_poi_id;
        if (dataNode.contains(interfaceC21252217zR3)) {
            poiInfo.poiId = ((Long) dataNode.get(interfaceC21252217zR3)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR4 = PoiInfo__ProtoDecoder.meta_is_poi_enabled;
        if (dataNode.contains(interfaceC21252217zR4)) {
            poiInfo.poiPermission = ((Boolean) dataNode.get(interfaceC21252217zR4)).booleanValue();
        }
        InterfaceC21252217zR interfaceC21252217zR5 = PoiInfo__ProtoDecoder.meta_poi_name;
        if (dataNode.contains(interfaceC21252217zR5)) {
            poiInfo.poiName = (String) dataNode.get(interfaceC21252217zR5);
        }
        InterfaceC21252217zR interfaceC21252217zR6 = PoiInfo__ProtoDecoder.meta_follower_count_permission;
        if (dataNode.contains(interfaceC21252217zR6)) {
            poiInfo.followerCountPermission = ((Long) dataNode.get(interfaceC21252217zR6)).longValue();
        }
        return poiInfo;
    }
}
