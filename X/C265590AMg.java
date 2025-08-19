package X;

import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.livesdkapi.depend.model.live.MvpListInfo_MvpExtra__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0AMg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C265590AMg {
    public static InterfaceC21248117ym LIZIZ() {
        return MvpListInfo_MvpExtra__ProtoDecoder.META;
    }

    public static C265600AMh LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        C265600AMh c265600AMh = new C265600AMh();
        MvpListInfo_MvpExtra__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = MvpListInfo_MvpExtra__ProtoDecoder.meta_open_id;
        if (dataNode.contains(interfaceC21252217zR)) {
            c265600AMh.LIZ = (String) dataNode.get(interfaceC21252217zR);
        }
        InterfaceC21252217zR interfaceC21252217zR2 = MvpListInfo_MvpExtra__ProtoDecoder.meta_score;
        if (dataNode.contains(interfaceC21252217zR2)) {
            c265600AMh.LIZIZ = ((Long) dataNode.get(interfaceC21252217zR2)).intValue();
        }
        InterfaceC21252217zR interfaceC21252217zR3 = MvpListInfo_MvpExtra__ProtoDecoder.meta_nickname;
        if (dataNode.contains(interfaceC21252217zR3)) {
            c265600AMh.LIZJ = (String) dataNode.get(interfaceC21252217zR3);
        }
        InterfaceC21252217zR interfaceC21252217zR4 = MvpListInfo_MvpExtra__ProtoDecoder.meta_avatar_thumb;
        if (dataNode.contains(interfaceC21252217zR4)) {
            c265600AMh.LIZLLL = (ImageModel) dataNode.get(interfaceC21252217zR4);
        }
        return c265600AMh;
    }
}
