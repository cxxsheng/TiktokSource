package X;

import com.bytedance.android.livesdkapi.depend.model.live.LiveDSLModel;
import com.bytedance.android.livesdkapi.depend.model.live.room.dsl.BackendDslInfo;
import com.bytedance.android.livesdkapi.depend.model.live.room.dsl.BackendDslInfo__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0AKb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C265020AKb {
    public static InterfaceC21248117ym LIZIZ() {
        return BackendDslInfo__ProtoDecoder.META;
    }

    public static BackendDslInfo LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        BackendDslInfo backendDslInfo = new BackendDslInfo();
        BackendDslInfo__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = BackendDslInfo__ProtoDecoder.meta_dsl_info;
        if (dataNode.contains(interfaceC21252217zR)) {
            backendDslInfo.detail = (LiveDSLModel) dataNode.get(interfaceC21252217zR);
        }
        InterfaceC21252217zR interfaceC21252217zR2 = BackendDslInfo__ProtoDecoder.meta_loc_info;
        if (dataNode.contains(interfaceC21252217zR2)) {
            backendDslInfo.position = (String) dataNode.get(interfaceC21252217zR2);
        }
        return backendDslInfo;
    }
}
