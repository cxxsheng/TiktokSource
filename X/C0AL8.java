package X;

import com.bytedance.android.live.base.model.user.ProfileStyleParamsInUser__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0AL8, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0AL8 {
    public static InterfaceC21248117ym LIZIZ() {
        return ProfileStyleParamsInUser__ProtoDecoder.META;
    }

    public static C0AL9 LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        C0AL9 c0al9 = new C0AL9();
        ProfileStyleParamsInUser__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = ProfileStyleParamsInUser__ProtoDecoder.meta_smart_switch;
        if (dataNode.contains(interfaceC21252217zR)) {
            c0al9.LIZIZ = ((Long) dataNode.get(interfaceC21252217zR)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR2 = ProfileStyleParamsInUser__ProtoDecoder.meta_profile_style;
        if (dataNode.contains(interfaceC21252217zR2)) {
            c0al9.LIZ = ((Long) dataNode.get(interfaceC21252217zR2)).longValue();
        }
        return c0al9;
    }
}
