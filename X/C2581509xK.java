package X;

import com.bytedance.android.livesdk.interactivity.comment.share.model.ItemShareListResponseData__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.09xK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2581509xK {
    public static C2581609xL LIZ(FlexDataNode dataNode) {
        List<C2581409xJ> arrayList;
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        C2581609xL c2581609xL = new C2581609xL();
        ItemShareListResponseData__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = ItemShareListResponseData__ProtoDecoder.meta_share_data_list;
        if (dataNode.contains(interfaceC21252217zR)) {
            arrayList = (List) dataNode.get(interfaceC21252217zR);
        } else {
            if (c2581609xL.LIZ == null) {
                arrayList = new ArrayList<>();
            }
            return c2581609xL;
        }
        c2581609xL.LIZ = arrayList;
        return c2581609xL;
    }
}
