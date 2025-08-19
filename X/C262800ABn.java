package X;

import com.bytedance.android.livesdk.vscore_impl.component.multicamera.linkedroom.util.VSGetCameraInfoData__ProtoDecoder;
import com.bytedance.android.livesdkapi.depend.model.live.episode.VSCameraInfo;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ABn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C262800ABn {
    public static C262810ABo LIZ(FlexDataNode dataNode) {
        List<VSCameraInfo> arrayList;
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        C262810ABo c262810ABo = new C262810ABo();
        VSGetCameraInfoData__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = VSGetCameraInfoData__ProtoDecoder.meta_entry_linked_room_sub_title_text;
        if (dataNode.contains(interfaceC21252217zR)) {
            c262810ABo.LIZLLL = (String) dataNode.get(interfaceC21252217zR);
        }
        InterfaceC21252217zR interfaceC21252217zR2 = VSGetCameraInfoData__ProtoDecoder.meta_entry_linked_room_title_text;
        if (dataNode.contains(interfaceC21252217zR2)) {
            c262810ABo.LIZIZ = (String) dataNode.get(interfaceC21252217zR2);
        }
        InterfaceC21252217zR interfaceC21252217zR3 = VSGetCameraInfoData__ProtoDecoder.meta_entry_multi_camera_title_text;
        if (dataNode.contains(interfaceC21252217zR3)) {
            c262810ABo.LIZJ = (String) dataNode.get(interfaceC21252217zR3);
        }
        InterfaceC21252217zR interfaceC21252217zR4 = VSGetCameraInfoData__ProtoDecoder.meta_entry_multi_camera_sub_title_text;
        if (dataNode.contains(interfaceC21252217zR4)) {
            c262810ABo.LJ = (String) dataNode.get(interfaceC21252217zR4);
        }
        InterfaceC21252217zR interfaceC21252217zR5 = VSGetCameraInfoData__ProtoDecoder.meta_vs_camera_infos;
        if (dataNode.contains(interfaceC21252217zR5)) {
            arrayList = (List) dataNode.get(interfaceC21252217zR5);
        } else {
            if (c262810ABo.LIZ == null) {
                arrayList = new ArrayList<>();
            }
            return c262810ABo;
        }
        c262810ABo.LIZ = arrayList;
        return c262810ABo;
    }
}
