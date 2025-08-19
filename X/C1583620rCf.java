package X;

import com.bytedance.android.live.base.model.message.IText;
import com.bytedance.android.livesdk.interactivity.api.entity.RiskAdviseSyncData;
import com.bytedance.android.livesdk.interactivity.api.entity.RiskAdviseSyncData__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0rCf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1583620rCf {
    public static RiskAdviseSyncData LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        RiskAdviseSyncData riskAdviseSyncData = new RiskAdviseSyncData();
        RiskAdviseSyncData__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = RiskAdviseSyncData__ProtoDecoder.meta_create_time;
        if (dataNode.contains(interfaceC21252217zR)) {
            riskAdviseSyncData.createTime = ((Long) dataNode.get(interfaceC21252217zR)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR2 = RiskAdviseSyncData__ProtoDecoder.meta_advise_text;
        if (dataNode.contains(interfaceC21252217zR2)) {
            riskAdviseSyncData.adviseText = (IText) dataNode.get(interfaceC21252217zR2);
        }
        return riskAdviseSyncData;
    }
}
