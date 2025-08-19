package X;

import com.bytedance.android.live.liveinteract.plantform.model.InviteSearchData;
import com.bytedance.android.live.liveinteract.plantform.model.InviteSearchData__ProtoDecoder;
import com.bytedance.android.live.liveinteract.plantform.model.LinkPlayerInfo;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ALd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C265300ALd {
    public static InterfaceC21248117ym LIZIZ() {
        return InviteSearchData__ProtoDecoder.META;
    }

    public static InviteSearchData LIZ(FlexDataNode dataNode) {
        List<LinkPlayerInfo> arrayList;
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        InviteSearchData inviteSearchData = new InviteSearchData();
        ((ReflectiveFlexDataNode) inviteSearchData.getDataNode()).setupFieldValueMapFrom(dataNode);
        InviteSearchData__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = InviteSearchData__ProtoDecoder.meta_user;
        if (dataNode.contains(interfaceC21252217zR)) {
            arrayList = (List) dataNode.get(interfaceC21252217zR);
        } else {
            if (inviteSearchData.mPlayerInfo == null) {
                arrayList = new ArrayList<>();
            }
            return inviteSearchData;
        }
        inviteSearchData.mPlayerInfo = arrayList;
        return inviteSearchData;
    }
}
