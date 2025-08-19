package X;

import com.bytedance.android.livesdkapi.depend.model.live.LiveCoreSDKData;
import com.bytedance.android.livesdkapi.depend.model.live.LiveCoreSDKData_Extension__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0AHI, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0AHI {
    public static InterfaceC21248117ym LIZIZ() {
        return LiveCoreSDKData_Extension__ProtoDecoder.META;
    }

    public static LiveCoreSDKData.Extension LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        LiveCoreSDKData.Extension extension = new LiveCoreSDKData.Extension();
        ((ReflectiveFlexDataNode) extension.getDataNode()).setupFieldValueMapFrom(dataNode);
        LiveCoreSDKData_Extension__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = LiveCoreSDKData_Extension__ProtoDecoder.meta_game_clip;
        if (dataNode.contains(interfaceC21252217zR)) {
            extension.gameClip = (LiveCoreSDKData.Clip) dataNode.get(interfaceC21252217zR);
        }
        InterfaceC21252217zR interfaceC21252217zR2 = LiveCoreSDKData_Extension__ProtoDecoder.meta_camera_vertical_type;
        if (dataNode.contains(interfaceC21252217zR2)) {
            extension.cameraVerticalType = ((Integer) dataNode.get(interfaceC21252217zR2)).intValue();
        }
        InterfaceC21252217zR interfaceC21252217zR3 = LiveCoreSDKData_Extension__ProtoDecoder.meta_camera_hidden;
        if (dataNode.contains(interfaceC21252217zR3)) {
            extension.cameraHidden = ((Integer) dataNode.get(interfaceC21252217zR3)).intValue();
        }
        InterfaceC21252217zR interfaceC21252217zR4 = LiveCoreSDKData_Extension__ProtoDecoder.meta_layout;
        if (dataNode.contains(interfaceC21252217zR4)) {
            extension.layout = ((Integer) dataNode.get(interfaceC21252217zR4)).intValue();
        }
        InterfaceC21252217zR interfaceC21252217zR5 = LiveCoreSDKData_Extension__ProtoDecoder.meta_multi_view_data;
        if (dataNode.contains(interfaceC21252217zR5)) {
            extension.multiViewData = (String) dataNode.get(interfaceC21252217zR5);
        }
        InterfaceC21252217zR interfaceC21252217zR6 = LiveCoreSDKData_Extension__ProtoDecoder.meta_camera_horizontal_hidden;
        if (dataNode.contains(interfaceC21252217zR6)) {
            extension.cameraHorizontalHidden = ((Integer) dataNode.get(interfaceC21252217zR6)).intValue();
        }
        InterfaceC21252217zR interfaceC21252217zR7 = LiveCoreSDKData_Extension__ProtoDecoder.meta_camera_horizontal_position;
        if (dataNode.contains(interfaceC21252217zR7)) {
            extension.cameraHorizontalPosition = (LiveCoreSDKData.CameraHorizontalPosition) dataNode.get(interfaceC21252217zR7);
        }
        InterfaceC21252217zR interfaceC21252217zR8 = LiveCoreSDKData_Extension__ProtoDecoder.meta_display_mode;
        if (dataNode.contains(interfaceC21252217zR8)) {
            extension.displayMode = ((Integer) dataNode.get(interfaceC21252217zR8)).intValue();
        }
        InterfaceC21252217zR interfaceC21252217zR9 = LiveCoreSDKData_Extension__ProtoDecoder.meta_game_room_id;
        if (dataNode.contains(interfaceC21252217zR9)) {
            extension.gameRoomIdStr = (String) dataNode.get(interfaceC21252217zR9);
        }
        InterfaceC21252217zR interfaceC21252217zR10 = LiveCoreSDKData_Extension__ProtoDecoder.meta_camera_clip;
        if (dataNode.contains(interfaceC21252217zR10)) {
            extension.cameraClip = (LiveCoreSDKData.Clip) dataNode.get(interfaceC21252217zR10);
        }
        InterfaceC21252217zR interfaceC21252217zR11 = LiveCoreSDKData_Extension__ProtoDecoder.meta_camera_horizontal_type;
        if (dataNode.contains(interfaceC21252217zR11)) {
            extension.cameraHorizontalType = ((Integer) dataNode.get(interfaceC21252217zR11)).intValue();
        }
        InterfaceC21252217zR interfaceC21252217zR12 = LiveCoreSDKData_Extension__ProtoDecoder.meta_game_hidden;
        if (dataNode.contains(interfaceC21252217zR12)) {
            extension.gameHidden = ((Integer) dataNode.get(interfaceC21252217zR12)).intValue();
        }
        InterfaceC21252217zR interfaceC21252217zR13 = LiveCoreSDKData_Extension__ProtoDecoder.meta_camera_clip_custom;
        if (dataNode.contains(interfaceC21252217zR13)) {
            extension.cameraClipCustom = (LiveCoreSDKData.Clip) dataNode.get(interfaceC21252217zR13);
        }
        return extension;
    }
}
