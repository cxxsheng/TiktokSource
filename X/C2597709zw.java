package X;

import com.bytedance.android.live.base.model.message.LikeCount__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.09zw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2597709zw {
    public static InterfaceC21248117ym LIZIZ() {
        return LikeCount__ProtoDecoder.META;
    }

    public static C2598009zz LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        C2598009zz c2598009zz = new C2598009zz();
        LikeCount__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = LikeCount__ProtoDecoder.meta_count;
        if (dataNode.contains(interfaceC21252217zR)) {
            c2598009zz.LIZ = (Long) dataNode.get(interfaceC21252217zR);
        }
        InterfaceC21252217zR interfaceC21252217zR2 = LikeCount__ProtoDecoder.meta_version;
        if (dataNode.contains(interfaceC21252217zR2)) {
            c2598009zz.LIZIZ = (Long) dataNode.get(interfaceC21252217zR2);
        }
        return c2598009zz;
    }
}
