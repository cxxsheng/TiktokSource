package X;

import com.bytedance.android.livesdkapi.depend.model.live.ShortTouchAuth;
import com.bytedance.android.livesdkapi.depend.model.live.ShortTouchAuth__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0AG9, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0AG9 {
    public static InterfaceC21248117ym LIZIZ() {
        return ShortTouchAuth__ProtoDecoder.META;
    }

    public static ShortTouchAuth LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        ShortTouchAuth shortTouchAuth = new ShortTouchAuth();
        ShortTouchAuth__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = ShortTouchAuth__ProtoDecoder.meta_commerce_lottery;
        if (dataNode.contains(interfaceC21252217zR)) {
            shortTouchAuth.commerceLottery = ((Integer) dataNode.get(interfaceC21252217zR)).intValue();
        }
        return shortTouchAuth;
    }
}
