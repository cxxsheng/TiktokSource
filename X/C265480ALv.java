package X;

import com.bytedance.android.livesdkapi.depend.model.live.ExtraInfo__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ALv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C265480ALv {
    public static InterfaceC21248117ym LIZIZ() {
        return ExtraInfo__ProtoDecoder.META;
    }

    public static C265490ALw LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        C265490ALw c265490ALw = new C265490ALw();
        ExtraInfo__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = ExtraInfo__ProtoDecoder.meta_is_sandbox;
        if (dataNode.contains(interfaceC21252217zR)) {
            c265490ALw.LIZ = ((Boolean) dataNode.get(interfaceC21252217zR)).booleanValue();
        }
        InterfaceC21252217zR interfaceC21252217zR2 = ExtraInfo__ProtoDecoder.meta_xigua_uid;
        if (dataNode.contains(interfaceC21252217zR2)) {
            c265490ALw.LIZIZ = ((Long) dataNode.get(interfaceC21252217zR2)).longValue();
        }
        return c265490ALw;
    }
}
