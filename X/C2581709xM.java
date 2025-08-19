package X;

import com.bytedance.android.livesdk.interactivity.comment.frequentchat.model.RecommendChatResponseData__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.09xM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2581709xM {
    public static C2581809xN LIZ(FlexDataNode dataNode) {
        List<String> arrayList;
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        C2581809xN c2581809xN = new C2581809xN();
        RecommendChatResponseData__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = RecommendChatResponseData__ProtoDecoder.meta_recommend_content_list;
        if (dataNode.contains(interfaceC21252217zR)) {
            arrayList = (List) dataNode.get(interfaceC21252217zR);
        } else {
            if (c2581809xN.LIZ == null) {
                arrayList = new ArrayList<>();
            }
            return c2581809xN;
        }
        c2581809xN.LIZ = arrayList;
        return c2581809xN;
    }
}
