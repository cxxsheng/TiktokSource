package X;

import com.bytedance.android.live.base.model.ShortTouchArea;
import com.bytedance.android.livesdkapi.depend.model.ShortTouchResponseData__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0AKF, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0AKF {
    public static InterfaceC21248117ym LIZIZ() {
        return ShortTouchResponseData__ProtoDecoder.META;
    }

    public static C0AKG LIZ(FlexDataNode dataNode) {
        List<ShortTouchArea> arrayList;
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        C0AKG c0akg = new C0AKG();
        ShortTouchResponseData__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = ShortTouchResponseData__ProtoDecoder.meta_short_touch_area;
        if (dataNode.contains(interfaceC21252217zR)) {
            arrayList = (List) dataNode.get(interfaceC21252217zR);
        } else {
            if (c0akg.LIZ == null) {
                arrayList = new ArrayList<>();
            }
            return c0akg;
        }
        c0akg.LIZ = arrayList;
        return c0akg;
    }
}
