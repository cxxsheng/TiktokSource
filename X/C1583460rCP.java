package X;

import com.bytedance.android.livesdk.interactivity.api.publicscreen.api.AudienceMsgOptPanel__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0rCP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1583460rCP {
    public static C1583490rCS LIZ(FlexDataNode dataNode) {
        List<C1583910rD8> arrayList;
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        C1583490rCS c1583490rCS = new C1583490rCS();
        AudienceMsgOptPanel__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = AudienceMsgOptPanel__ProtoDecoder.meta_item_list;
        if (dataNode.contains(interfaceC21252217zR)) {
            arrayList = (List) dataNode.get(interfaceC21252217zR);
        } else {
            if (c1583490rCS.a == null) {
                arrayList = new ArrayList<>();
            }
            return c1583490rCS;
        }
        c1583490rCS.a = arrayList;
        return c1583490rCS;
    }
}
