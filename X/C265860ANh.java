package X;

import com.bytedance.android.livesdkapi.depend.model.live.room.BizErrInfo;
import com.bytedance.android.livesdkapi.depend.model.live.room.BizResp;
import com.bytedance.android.livesdkapi.depend.model.live.room.BizResp__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ANh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C265860ANh {
    public static InterfaceC21248117ym LIZIZ() {
        return BizResp__ProtoDecoder.META;
    }

    public static BizResp LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        BizResp bizResp = new BizResp();
        BizResp__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = BizResp__ProtoDecoder.meta_data;
        if (dataNode.contains(interfaceC21252217zR)) {
            bizResp.data = (byte[]) dataNode.get(interfaceC21252217zR);
        }
        InterfaceC21252217zR interfaceC21252217zR2 = BizResp__ProtoDecoder.meta_data_str;
        if (dataNode.contains(interfaceC21252217zR2)) {
            bizResp.jsonData = (String) dataNode.get(interfaceC21252217zR2);
        }
        InterfaceC21252217zR interfaceC21252217zR3 = BizResp__ProtoDecoder.meta_data_type;
        if (dataNode.contains(interfaceC21252217zR3)) {
            bizResp.dataType = (String) dataNode.get(interfaceC21252217zR3);
        }
        InterfaceC21252217zR interfaceC21252217zR4 = BizResp__ProtoDecoder.meta_actual_room_id;
        if (dataNode.contains(interfaceC21252217zR4)) {
            bizResp.actualRoomId = ((Long) dataNode.get(interfaceC21252217zR4)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR5 = BizResp__ProtoDecoder.meta_is_success;
        if (dataNode.contains(interfaceC21252217zR5)) {
            bizResp.isSuccess = ((Boolean) dataNode.get(interfaceC21252217zR5)).booleanValue();
        }
        InterfaceC21252217zR interfaceC21252217zR6 = BizResp__ProtoDecoder.meta_err_detail;
        if (dataNode.contains(interfaceC21252217zR6)) {
            bizResp.errorInfo = (BizErrInfo) dataNode.get(interfaceC21252217zR6);
        }
        InterfaceC21252217zR interfaceC21252217zR7 = BizResp__ProtoDecoder.meta_resp_type;
        if (dataNode.contains(interfaceC21252217zR7)) {
            bizResp.respType = ((Long) dataNode.get(interfaceC21252217zR7)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR8 = BizResp__ProtoDecoder.meta_wait_time_ms;
        if (dataNode.contains(interfaceC21252217zR8)) {
            bizResp.waitTime = ((Long) dataNode.get(interfaceC21252217zR8)).longValue();
        }
        return bizResp;
    }
}
