package X;

import com.bytedance.android.live.recharge.platform.model.WalletInfo__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17nA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21176117nA {
    public static C21186717os LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        C21186717os c21186717os = new C21186717os();
        WalletInfo__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = WalletInfo__ProtoDecoder.meta_diamond;
        if (dataNode.contains(interfaceC21252217zR)) {
            c21186717os.LIZ = ((Long) dataNode.get(interfaceC21252217zR)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR2 = WalletInfo__ProtoDecoder.meta_money;
        if (dataNode.contains(interfaceC21252217zR2)) {
            c21186717os.LIZIZ = ((Long) dataNode.get(interfaceC21252217zR2)).longValue();
        }
        return c21186717os;
    }
}
