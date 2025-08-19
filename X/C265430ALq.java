package X;

import com.bytedance.android.live.liveinteract.plantform.model.PairUser;
import com.bytedance.android.live.liveinteract.plantform.model.UpdatePairUserData;
import com.bytedance.android.live.liveinteract.plantform.model.UpdatePairUserData__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ALq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C265430ALq {
    public static InterfaceC21248117ym LIZIZ() {
        return UpdatePairUserData__ProtoDecoder.META;
    }

    public static UpdatePairUserData LIZ(FlexDataNode dataNode) {
        List<PairUser> arrayList;
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        UpdatePairUserData updatePairUserData = new UpdatePairUserData();
        ((ReflectiveFlexDataNode) updatePairUserData.getDataNode()).setupFieldValueMapFrom(dataNode);
        UpdatePairUserData__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = UpdatePairUserData__ProtoDecoder.meta_users;
        if (dataNode.contains(interfaceC21252217zR)) {
            arrayList = (List) dataNode.get(interfaceC21252217zR);
        } else {
            if (updatePairUserData.users == null) {
                arrayList = new ArrayList<>();
            }
            return updatePairUserData;
        }
        updatePairUserData.users = arrayList;
        return updatePairUserData;
    }
}
