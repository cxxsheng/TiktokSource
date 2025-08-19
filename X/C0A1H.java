package X;

import com.bytedance.android.live.base.model.FlexImageModel;
import com.bytedance.android.live.base.model.FlexImageModel__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0A1H, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0A1H {
    public static InterfaceC21248117ym LIZIZ() {
        return FlexImageModel__ProtoDecoder.META;
    }

    public static FlexImageModel LIZ(FlexDataNode dataNode) {
        List<String> arrayList;
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        FlexImageModel flexImageModel = new FlexImageModel();
        FlexImageModel__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = FlexImageModel__ProtoDecoder.meta_top_border_height;
        if (dataNode.contains(interfaceC21252217zR)) {
            flexImageModel.topBorderHeight = ((Long) dataNode.get(interfaceC21252217zR)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR2 = FlexImageModel__ProtoDecoder.meta_uri;
        if (dataNode.contains(interfaceC21252217zR2)) {
            flexImageModel.mUri = (String) dataNode.get(interfaceC21252217zR2);
        }
        InterfaceC21252217zR interfaceC21252217zR3 = FlexImageModel__ProtoDecoder.meta_url_list;
        if (dataNode.contains(interfaceC21252217zR3)) {
            arrayList = (List) dataNode.get(interfaceC21252217zR3);
        } else {
            if (flexImageModel.mUrls == null) {
                arrayList = new ArrayList<>();
            }
            return flexImageModel;
        }
        flexImageModel.mUrls = arrayList;
        return flexImageModel;
    }
}
