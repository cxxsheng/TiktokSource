package X;

import com.bytedance.android.livesdkapi.depend.model.live.linker.LinkerLowBalanceForPaidLinkmicContent;
import com.bytedance.android.livesdkapi.depend.model.live.linker.LinkerLowBalanceForPaidLinkmicContent__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ALP, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0ALP {
    public static InterfaceC21248117ym LIZIZ() {
        return LinkerLowBalanceForPaidLinkmicContent__ProtoDecoder.META;
    }

    public static LinkerLowBalanceForPaidLinkmicContent LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        LinkerLowBalanceForPaidLinkmicContent linkerLowBalanceForPaidLinkmicContent = new LinkerLowBalanceForPaidLinkmicContent();
        ((ReflectiveFlexDataNode) linkerLowBalanceForPaidLinkmicContent.getDataNode()).setupFieldValueMapFrom(dataNode);
        LinkerLowBalanceForPaidLinkmicContent__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = LinkerLowBalanceForPaidLinkmicContent__ProtoDecoder.meta_toast;
        if (dataNode.contains(interfaceC21252217zR)) {
            linkerLowBalanceForPaidLinkmicContent.toast = (String) dataNode.get(interfaceC21252217zR);
        }
        return linkerLowBalanceForPaidLinkmicContent;
    }
}
