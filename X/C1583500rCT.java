package X;

import com.bytedance.android.livesdk.interactivity.api.publicscreen.api.FusionEmojiBanList;
import com.bytedance.android.livesdk.interactivity.api.publicscreen.api.FusionEmojiBanList__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0rCT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1583500rCT {
    public static FusionEmojiBanList LIZ(FlexDataNode dataNode) {
        List<Long> arrayList;
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        FusionEmojiBanList fusionEmojiBanList = new FusionEmojiBanList();
        FusionEmojiBanList__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = FusionEmojiBanList__ProtoDecoder.meta_ban_list;
        if (dataNode.contains(interfaceC21252217zR)) {
            arrayList = (List) dataNode.get(interfaceC21252217zR);
        } else {
            if (fusionEmojiBanList.banList == null) {
                arrayList = new ArrayList<>();
            }
            return fusionEmojiBanList;
        }
        fusionEmojiBanList.banList = arrayList;
        return fusionEmojiBanList;
    }
}
