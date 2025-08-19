package X;

import com.bytedance.android.livesdk.dynamicstrategy.api.entity.Int64Node__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0s8m, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1619650s8m {
    public static C1619320s8F LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        C1619320s8F c1619320s8F = new C1619320s8F();
        Int64Node__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = Int64Node__ProtoDecoder.meta_value;
        if (dataNode.contains(interfaceC21252217zR)) {
            c1619320s8F.LIZ = ((Long) dataNode.get(interfaceC21252217zR)).longValue();
        }
        return c1619320s8F;
    }
}
