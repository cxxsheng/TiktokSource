package X;

import com.bytedance.android.livesdk.chatroom.model.CheckLinkersResult;
import com.bytedance.android.livesdk.chatroom.model.CheckLinkersResult__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ALo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C265410ALo {
    public static InterfaceC21248117ym LIZIZ() {
        return CheckLinkersResult__ProtoDecoder.META;
    }

    public static CheckLinkersResult LIZ(FlexDataNode dataNode) {
        List<String> arrayList;
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        CheckLinkersResult checkLinkersResult = new CheckLinkersResult();
        ((ReflectiveFlexDataNode) checkLinkersResult.getDataNode()).setupFieldValueMapFrom(dataNode);
        CheckLinkersResult__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = CheckLinkersResult__ProtoDecoder.meta_sleep_second;
        if (dataNode.contains(interfaceC21252217zR)) {
            checkLinkersResult.sleepTime = ((Long) dataNode.get(interfaceC21252217zR)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR2 = CheckLinkersResult__ProtoDecoder.meta_linkmic_id_str;
        if (dataNode.contains(interfaceC21252217zR2)) {
            arrayList = (List) dataNode.get(interfaceC21252217zR2);
        } else {
            if (checkLinkersResult.linkMicIds == null) {
                arrayList = new ArrayList<>();
            }
            return checkLinkersResult;
        }
        checkLinkersResult.linkMicIds = arrayList;
        return checkLinkersResult;
    }
}
