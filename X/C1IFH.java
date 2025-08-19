package X;

import com.bytedance.android.live.base.model.user.AuthorReputation;
import com.bytedance.android.live.base.model.user.AuthorReputation__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1IFH, reason: invalid class name */
/* loaded from: classes49.dex */
public final class C1IFH {
    public static AuthorReputation LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        AuthorReputation authorReputation = new AuthorReputation();
        AuthorReputation__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = AuthorReputation__ProtoDecoder.meta_text;
        if (dataNode.contains(interfaceC21252217zR)) {
            authorReputation.text = (String) dataNode.get(interfaceC21252217zR);
        }
        InterfaceC21252217zR interfaceC21252217zR2 = AuthorReputation__ProtoDecoder.meta_score;
        if (dataNode.contains(interfaceC21252217zR2)) {
            authorReputation.score = ((Double) dataNode.get(interfaceC21252217zR2)).doubleValue();
        }
        InterfaceC21252217zR interfaceC21252217zR3 = AuthorReputation__ProtoDecoder.meta_level;
        if (dataNode.contains(interfaceC21252217zR3)) {
            authorReputation.level = ((Integer) dataNode.get(interfaceC21252217zR3)).intValue();
        }
        InterfaceC21252217zR interfaceC21252217zR4 = AuthorReputation__ProtoDecoder.meta_sales;
        if (dataNode.contains(interfaceC21252217zR4)) {
            authorReputation.sales = (String) dataNode.get(interfaceC21252217zR4);
        }
        InterfaceC21252217zR interfaceC21252217zR5 = AuthorReputation__ProtoDecoder.meta_percent;
        if (dataNode.contains(interfaceC21252217zR5)) {
            authorReputation.percent = (String) dataNode.get(interfaceC21252217zR5);
        }
        InterfaceC21252217zR interfaceC21252217zR6 = AuthorReputation__ProtoDecoder.meta_recommend_count;
        if (dataNode.contains(interfaceC21252217zR6)) {
            authorReputation.recommendCount = (String) dataNode.get(interfaceC21252217zR6);
        }
        return authorReputation;
    }
}
