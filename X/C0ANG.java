package X;

import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.livesdkapi.depend.model.live.linker.LinkerClickScreenContent__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ANG, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0ANG {
    public static InterfaceC21248117ym LIZIZ() {
        return LinkerClickScreenContent__ProtoDecoder.META;
    }

    public static C0ANH LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        C0ANH c0anh = new C0ANH();
        LinkerClickScreenContent__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = LinkerClickScreenContent__ProtoDecoder.meta_from_user_id;
        if (dataNode.contains(interfaceC21252217zR)) {
            c0anh.LIZ = ((Long) dataNode.get(interfaceC21252217zR)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR2 = LinkerClickScreenContent__ProtoDecoder.meta_device_width;
        if (dataNode.contains(interfaceC21252217zR2)) {
            c0anh.LIZIZ = ((Long) dataNode.get(interfaceC21252217zR2)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR3 = LinkerClickScreenContent__ProtoDecoder.meta_device_height;
        if (dataNode.contains(interfaceC21252217zR3)) {
            c0anh.LIZJ = ((Long) dataNode.get(interfaceC21252217zR3)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR4 = LinkerClickScreenContent__ProtoDecoder.meta_point_x;
        if (dataNode.contains(interfaceC21252217zR4)) {
            c0anh.LIZLLL = ((Long) dataNode.get(interfaceC21252217zR4)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR5 = LinkerClickScreenContent__ProtoDecoder.meta_point_y;
        if (dataNode.contains(interfaceC21252217zR5)) {
            c0anh.LJ = ((Long) dataNode.get(interfaceC21252217zR5)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR6 = LinkerClickScreenContent__ProtoDecoder.meta_avatar_medium;
        if (dataNode.contains(interfaceC21252217zR6)) {
            c0anh.LJFF = (ImageModel) dataNode.get(interfaceC21252217zR6);
        }
        return c0anh;
    }
}
