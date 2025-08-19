package X;

import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.livesdkapi.depend.model.live.episode.TopicToast;
import com.bytedance.android.livesdkapi.depend.model.live.episode.VSToolbarConfigData;
import com.bytedance.android.livesdkapi.depend.model.live.episode.VSToolbarConfigData__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0AC9, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0AC9 {
    public static VSToolbarConfigData LIZ(FlexDataNode dataNode) {
        List<TopicToast> arrayList;
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        VSToolbarConfigData vSToolbarConfigData = new VSToolbarConfigData();
        ((ReflectiveFlexDataNode) vSToolbarConfigData.getDataNode()).setupFieldValueMapFrom(dataNode);
        VSToolbarConfigData__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = VSToolbarConfigData__ProtoDecoder.meta_dynamic_icon;
        if (dataNode.contains(interfaceC21252217zR)) {
            vSToolbarConfigData.dynamicIcon = (IImageModel) dataNode.get(interfaceC21252217zR);
        }
        InterfaceC21252217zR interfaceC21252217zR2 = VSToolbarConfigData__ProtoDecoder.meta_display_type;
        if (dataNode.contains(interfaceC21252217zR2)) {
            vSToolbarConfigData.displayType = ((Integer) dataNode.get(interfaceC21252217zR2)).intValue();
        }
        InterfaceC21252217zR interfaceC21252217zR3 = VSToolbarConfigData__ProtoDecoder.meta_bottom_icon;
        if (dataNode.contains(interfaceC21252217zR3)) {
            vSToolbarConfigData.bottomIcon = (IImageModel) dataNode.get(interfaceC21252217zR3);
        }
        InterfaceC21252217zR interfaceC21252217zR4 = VSToolbarConfigData__ProtoDecoder.meta_icon;
        if (dataNode.contains(interfaceC21252217zR4)) {
            vSToolbarConfigData.icon = (IImageModel) dataNode.get(interfaceC21252217zR4);
        }
        InterfaceC21252217zR interfaceC21252217zR5 = VSToolbarConfigData__ProtoDecoder.meta_toolbar_type;
        if (dataNode.contains(interfaceC21252217zR5)) {
            vSToolbarConfigData.type = ((Integer) dataNode.get(interfaceC21252217zR5)).intValue();
        }
        InterfaceC21252217zR interfaceC21252217zR6 = VSToolbarConfigData__ProtoDecoder.meta_dynamic_bottom_icon;
        if (dataNode.contains(interfaceC21252217zR6)) {
            vSToolbarConfigData.dynamicBottomIcon = (IImageModel) dataNode.get(interfaceC21252217zR6);
        }
        InterfaceC21252217zR interfaceC21252217zR7 = VSToolbarConfigData__ProtoDecoder.meta_jump_schema;
        if (dataNode.contains(interfaceC21252217zR7)) {
            vSToolbarConfigData.schema = (String) dataNode.get(interfaceC21252217zR7);
        }
        InterfaceC21252217zR interfaceC21252217zR8 = VSToolbarConfigData__ProtoDecoder.meta_icon_vertical;
        if (dataNode.contains(interfaceC21252217zR8)) {
            vSToolbarConfigData.iconVertical = (IImageModel) dataNode.get(interfaceC21252217zR8);
        }
        InterfaceC21252217zR interfaceC21252217zR9 = VSToolbarConfigData__ProtoDecoder.meta_toast_list;
        if (dataNode.contains(interfaceC21252217zR9)) {
            arrayList = (List) dataNode.get(interfaceC21252217zR9);
        } else {
            if (vSToolbarConfigData.toastList == null) {
                arrayList = new ArrayList<>();
            }
            return vSToolbarConfigData;
        }
        vSToolbarConfigData.toastList = arrayList;
        return vSToolbarConfigData;
    }
}
