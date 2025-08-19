package X;

import com.bytedance.android.livesdkapi.depend.model.live.PSSelectedMessageInfo;
import com.bytedance.android.livesdkapi.depend.model.live.PSSelectedMessageInfo__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0AJi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C264830AJi {
    public static InterfaceC21248117ym LIZIZ() {
        return PSSelectedMessageInfo__ProtoDecoder.META;
    }

    public static PSSelectedMessageInfo LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        PSSelectedMessageInfo pSSelectedMessageInfo = new PSSelectedMessageInfo();
        PSSelectedMessageInfo__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = PSSelectedMessageInfo__ProtoDecoder.meta_status;
        if (dataNode.contains(interfaceC21252217zR)) {
            pSSelectedMessageInfo.status = ((Long) dataNode.get(interfaceC21252217zR)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR2 = PSSelectedMessageInfo__ProtoDecoder.meta_mode;
        if (dataNode.contains(interfaceC21252217zR2)) {
            pSSelectedMessageInfo.mode = ((Long) dataNode.get(interfaceC21252217zR2)).longValue();
        }
        return pSSelectedMessageInfo;
    }
}
