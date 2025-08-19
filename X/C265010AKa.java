package X;

import com.bytedance.android.livesdkapi.depend.model.live.room.dsl.BackendDslInfo;
import com.bytedance.android.livesdkapi.depend.model.live.room.dsl.BackendDsls;
import com.bytedance.android.livesdkapi.depend.model.live.room.dsl.BackendDsls__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0AKa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C265010AKa {
    public static InterfaceC21248117ym LIZIZ() {
        return BackendDsls__ProtoDecoder.META;
    }

    public static BackendDsls LIZ(FlexDataNode dataNode) {
        List<BackendDslInfo> arrayList;
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        BackendDsls backendDsls = new BackendDsls();
        BackendDsls__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = BackendDsls__ProtoDecoder.meta_dsls;
        if (dataNode.contains(interfaceC21252217zR)) {
            arrayList = (List) dataNode.get(interfaceC21252217zR);
        } else {
            if (backendDsls.cardList == null) {
                arrayList = new ArrayList<>();
            }
            return backendDsls;
        }
        backendDsls.cardList = arrayList;
        return backendDsls;
    }
}
