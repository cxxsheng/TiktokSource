package X;

import com.bytedance.android.livesdkapi.depend.model.live.room.BizErrInfo;
import com.bytedance.android.livesdkapi.depend.model.live.room.BizErrInfo__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ANi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C265870ANi {
    public static InterfaceC21248117ym LIZIZ() {
        return BizErrInfo__ProtoDecoder.META;
    }

    public static BizErrInfo LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        BizErrInfo bizErrInfo = new BizErrInfo();
        BizErrInfo__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = BizErrInfo__ProtoDecoder.meta_err_code;
        if (dataNode.contains(interfaceC21252217zR)) {
            bizErrInfo.errorCode = ((Long) dataNode.get(interfaceC21252217zR)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR2 = BizErrInfo__ProtoDecoder.meta_err_msg;
        if (dataNode.contains(interfaceC21252217zR2)) {
            bizErrInfo.errorMsg = (String) dataNode.get(interfaceC21252217zR2);
        }
        return bizErrInfo;
    }
}
