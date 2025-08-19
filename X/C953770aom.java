package X;

import com.bytedance.android.live.base.model.user.HonorWallUi;
import com.bytedance.android.live.base.model.user.HonorWallUi__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0aom, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C953770aom {
    public static HonorWallUi LIZ(FlexDataNode dataNode) {
        Map<Integer, HonorWallUi.HonorWallBg> linkedHashMap;
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        HonorWallUi honorWallUi = new HonorWallUi();
        HonorWallUi__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = HonorWallUi__ProtoDecoder.meta_bgs;
        if (dataNode.contains(interfaceC21252217zR)) {
            linkedHashMap = (Map) dataNode.get(interfaceC21252217zR);
        } else {
            if (honorWallUi.bgs == null) {
                linkedHashMap = new LinkedHashMap<>();
            }
            return honorWallUi;
        }
        honorWallUi.bgs = linkedHashMap;
        return honorWallUi;
    }
}
