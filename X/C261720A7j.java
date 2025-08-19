package X;

import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.livesdk.interactivity.like.api.DiggIconResult__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0A7j, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C261720A7j {
    public static C261730A7k LIZ(FlexDataNode dataNode) {
        List<ImageModel> arrayList;
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        C261730A7k c261730A7k = new C261730A7k();
        DiggIconResult__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = DiggIconResult__ProtoDecoder.meta_icons;
        if (dataNode.contains(interfaceC21252217zR)) {
            arrayList = (List) dataNode.get(interfaceC21252217zR);
        } else {
            if (c261730A7k.LIZ == null) {
                arrayList = new ArrayList<>();
            }
            return c261730A7k;
        }
        c261730A7k.LIZ = arrayList;
        return c261730A7k;
    }
}
