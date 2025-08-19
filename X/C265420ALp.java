package X;

import com.bytedance.android.live.liveinteract.plantform.model.ListPairUsersData;
import com.bytedance.android.live.liveinteract.plantform.model.ListPairUsersData__ProtoDecoder;
import com.bytedance.android.live.liveinteract.plantform.model.PairUser;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ALp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C265420ALp {
    public static InterfaceC21248117ym LIZIZ() {
        return ListPairUsersData__ProtoDecoder.META;
    }

    public static ListPairUsersData LIZ(FlexDataNode dataNode) {
        List<PairUser> arrayList;
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        ListPairUsersData listPairUsersData = new ListPairUsersData();
        ((ReflectiveFlexDataNode) listPairUsersData.getDataNode()).setupFieldValueMapFrom(dataNode);
        ListPairUsersData__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = ListPairUsersData__ProtoDecoder.meta_users;
        if (dataNode.contains(interfaceC21252217zR)) {
            arrayList = (List) dataNode.get(interfaceC21252217zR);
        } else {
            if (listPairUsersData.users == null) {
                arrayList = new ArrayList<>();
            }
            return listPairUsersData;
        }
        listPairUsersData.users = arrayList;
        return listPairUsersData;
    }
}
