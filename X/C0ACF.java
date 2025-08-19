package X;

import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.livesdkapi.depend.model.live.IBaseStreamUrl;
import com.bytedance.android.livesdkapi.depend.model.live.IRoomAuthStatus;
import com.bytedance.android.livesdkapi.depend.model.live.episode.CameraMatchInfo;
import com.bytedance.android.livesdkapi.depend.model.live.episode.VSCameraInfo;
import com.bytedance.android.livesdkapi.depend.model.live.episode.VSCameraInfo__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ACF, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0ACF {
    public static VSCameraInfo LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        VSCameraInfo vSCameraInfo = new VSCameraInfo();
        ((ReflectiveFlexDataNode) vSCameraInfo.getDataNode()).setupFieldValueMapFrom(dataNode);
        VSCameraInfo__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = VSCameraInfo__ProtoDecoder.meta_end_time;
        if (dataNode.contains(interfaceC21252217zR)) {
            vSCameraInfo.endTime = ((Long) dataNode.get(interfaceC21252217zR)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR2 = VSCameraInfo__ProtoDecoder.meta_camera_type;
        if (dataNode.contains(interfaceC21252217zR2)) {
            vSCameraInfo.cameraType = ((Integer) dataNode.get(interfaceC21252217zR2)).intValue();
        }
        InterfaceC21252217zR interfaceC21252217zR3 = VSCameraInfo__ProtoDecoder.meta_camera_room_auth;
        if (dataNode.contains(interfaceC21252217zR3)) {
            vSCameraInfo.cameraRoomAuth = (IRoomAuthStatus) dataNode.get(interfaceC21252217zR3);
        }
        InterfaceC21252217zR interfaceC21252217zR4 = VSCameraInfo__ProtoDecoder.meta_title;
        if (dataNode.contains(interfaceC21252217zR4)) {
            vSCameraInfo.title = (String) dataNode.get(interfaceC21252217zR4);
        }
        InterfaceC21252217zR interfaceC21252217zR5 = VSCameraInfo__ProtoDecoder.meta_stream_info;
        if (dataNode.contains(interfaceC21252217zR5)) {
            vSCameraInfo.streamUrl = (IBaseStreamUrl) dataNode.get(interfaceC21252217zR5);
        }
        InterfaceC21252217zR interfaceC21252217zR6 = VSCameraInfo__ProtoDecoder.meta_label;
        if (dataNode.contains(interfaceC21252217zR6)) {
            vSCameraInfo.label = (IImageModel) dataNode.get(interfaceC21252217zR6);
        }
        InterfaceC21252217zR interfaceC21252217zR7 = VSCameraInfo__ProtoDecoder.meta_camera_match_info;
        if (dataNode.contains(interfaceC21252217zR7)) {
            vSCameraInfo.cameraMatchInfo = (CameraMatchInfo) dataNode.get(interfaceC21252217zR7);
        }
        InterfaceC21252217zR interfaceC21252217zR8 = VSCameraInfo__ProtoDecoder.meta_cover_vertical;
        if (dataNode.contains(interfaceC21252217zR8)) {
            vSCameraInfo.verticalCover = (IImageModel) dataNode.get(interfaceC21252217zR8);
        }
        InterfaceC21252217zR interfaceC21252217zR9 = VSCameraInfo__ProtoDecoder.meta_group_id;
        if (dataNode.contains(interfaceC21252217zR9)) {
            vSCameraInfo.groupId = ((Long) dataNode.get(interfaceC21252217zR9)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR10 = VSCameraInfo__ProtoDecoder.meta_cover;
        if (dataNode.contains(interfaceC21252217zR10)) {
            vSCameraInfo.cover = (IImageModel) dataNode.get(interfaceC21252217zR10);
        }
        InterfaceC21252217zR interfaceC21252217zR11 = VSCameraInfo__ProtoDecoder.meta_camera_id_str;
        if (dataNode.contains(interfaceC21252217zR11)) {
            vSCameraInfo.cameraIdStr = (String) dataNode.get(interfaceC21252217zR11);
        }
        InterfaceC21252217zR interfaceC21252217zR12 = VSCameraInfo__ProtoDecoder.meta_style;
        if (dataNode.contains(interfaceC21252217zR12)) {
            vSCameraInfo.style = ((Integer) dataNode.get(interfaceC21252217zR12)).intValue();
        }
        InterfaceC21252217zR interfaceC21252217zR13 = VSCameraInfo__ProtoDecoder.meta_camera_id;
        if (dataNode.contains(interfaceC21252217zR13)) {
            vSCameraInfo.cameraId = ((Long) dataNode.get(interfaceC21252217zR13)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR14 = VSCameraInfo__ProtoDecoder.meta_ban_switch;
        if (dataNode.contains(interfaceC21252217zR14)) {
            vSCameraInfo.banSwitch = ((Boolean) dataNode.get(interfaceC21252217zR14)).booleanValue();
        }
        InterfaceC21252217zR interfaceC21252217zR15 = VSCameraInfo__ProtoDecoder.meta_is_subscribed;
        if (dataNode.contains(interfaceC21252217zR15)) {
            vSCameraInfo.isSubscribed = ((Boolean) dataNode.get(interfaceC21252217zR15)).booleanValue();
        }
        InterfaceC21252217zR interfaceC21252217zR16 = VSCameraInfo__ProtoDecoder.meta_start_time;
        if (dataNode.contains(interfaceC21252217zR16)) {
            vSCameraInfo.startTim = ((Long) dataNode.get(interfaceC21252217zR16)).longValue();
        }
        return vSCameraInfo;
    }
}
