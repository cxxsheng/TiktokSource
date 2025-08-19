package X;

import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.user.ProfilePoiInfo;
import com.bytedance.android.live.base.model.user.ProfilePoiInfo__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0aqN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C954760aqN {
    public static ProfilePoiInfo LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        ProfilePoiInfo profilePoiInfo = new ProfilePoiInfo();
        ProfilePoiInfo__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = ProfilePoiInfo__ProtoDecoder.meta_is_poi_enabled;
        if (dataNode.contains(interfaceC21252217zR)) {
            profilePoiInfo.poiPermission = ((Boolean) dataNode.get(interfaceC21252217zR)).booleanValue();
        }
        InterfaceC21252217zR interfaceC21252217zR2 = ProfilePoiInfo__ProtoDecoder.meta_poi_id;
        if (dataNode.contains(interfaceC21252217zR2)) {
            profilePoiInfo.poiId = ((Long) dataNode.get(interfaceC21252217zR2)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR3 = ProfilePoiInfo__ProtoDecoder.meta_poi_name;
        if (dataNode.contains(interfaceC21252217zR3)) {
            profilePoiInfo.poiName = (String) dataNode.get(interfaceC21252217zR3);
        }
        InterfaceC21252217zR interfaceC21252217zR4 = ProfilePoiInfo__ProtoDecoder.meta_poi_id_str;
        if (dataNode.contains(interfaceC21252217zR4)) {
            profilePoiInfo.poiIdStr = (String) dataNode.get(interfaceC21252217zR4);
        }
        InterfaceC21252217zR interfaceC21252217zR5 = ProfilePoiInfo__ProtoDecoder.meta_content;
        if (dataNode.contains(interfaceC21252217zR5)) {
            profilePoiInfo.content = (String) dataNode.get(interfaceC21252217zR5);
        }
        InterfaceC21252217zR interfaceC21252217zR6 = ProfilePoiInfo__ProtoDecoder.meta_city;
        if (dataNode.contains(interfaceC21252217zR6)) {
            profilePoiInfo.city = (String) dataNode.get(interfaceC21252217zR6);
        }
        InterfaceC21252217zR interfaceC21252217zR7 = ProfilePoiInfo__ProtoDecoder.meta_jump_schema;
        if (dataNode.contains(interfaceC21252217zR7)) {
            profilePoiInfo.jumpSchema = (String) dataNode.get(interfaceC21252217zR7);
        }
        InterfaceC21252217zR interfaceC21252217zR8 = ProfilePoiInfo__ProtoDecoder.meta_icon;
        if (dataNode.contains(interfaceC21252217zR8)) {
            profilePoiInfo.icon = (IImageModel) dataNode.get(interfaceC21252217zR8);
        }
        return profilePoiInfo;
    }
}
