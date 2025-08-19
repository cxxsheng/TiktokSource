package X;

import com.bytedance.android.livesdkapi.depend.model.live.room.BackendData;
import com.bytedance.android.livesdkapi.depend.model.live.room.BackendData__ProtoDecoder;
import com.bytedance.android.livesdkapi.depend.model.live.room.BizResp;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ANg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C265850ANg {
    public static InterfaceC21248117ym LIZIZ() {
        return BackendData__ProtoDecoder.META;
    }

    public static BackendData LIZ(FlexDataNode dataNode) {
        Map<String, BizResp> linkedHashMap;
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        BackendData backendData = new BackendData();
        BackendData__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = BackendData__ProtoDecoder.meta_biz_resp;
        if (dataNode.contains(interfaceC21252217zR)) {
            linkedHashMap = (Map) dataNode.get(interfaceC21252217zR);
        } else {
            if (backendData.bizResp == null) {
                linkedHashMap = new LinkedHashMap<>();
            }
            return backendData;
        }
        backendData.bizResp = linkedHashMap;
        return backendData;
    }
}
