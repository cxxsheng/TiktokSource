package X;

import com.bytedance.android.livesdk.interactivity.api.publicscreen.api.AIClone;
import com.bytedance.android.livesdk.interactivity.api.publicscreen.api.AICloneConvItem;
import com.bytedance.android.livesdk.interactivity.api.publicscreen.api.AIClone__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ACM, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0ACM {
    public static AIClone LIZ(FlexDataNode dataNode) {
        List<AICloneConvItem> arrayList;
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        AIClone aIClone = new AIClone();
        AIClone__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = AIClone__ProtoDecoder.meta_ai_conv_list;
        if (dataNode.contains(interfaceC21252217zR)) {
            arrayList = (List) dataNode.get(interfaceC21252217zR);
        } else {
            if (aIClone.aiCloneList == null) {
                arrayList = new ArrayList<>();
            }
            return aIClone;
        }
        aIClone.aiCloneList = arrayList;
        return aIClone;
    }
}
