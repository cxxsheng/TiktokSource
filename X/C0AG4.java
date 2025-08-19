package X;

import com.bytedance.android.live.base.model.user.FansGroupInfo;
import com.bytedance.android.live.base.model.user.FansGroupInfo__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0AG4, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0AG4 {
    public static InterfaceC21248117ym LIZIZ() {
        return FansGroupInfo__ProtoDecoder.META;
    }

    public static FansGroupInfo LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        FansGroupInfo fansGroupInfo = new FansGroupInfo();
        ((ReflectiveFlexDataNode) fansGroupInfo.getDataNode()).setupFieldValueMapFrom(dataNode);
        FansGroupInfo__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = FansGroupInfo__ProtoDecoder.meta_list_fans_group_url;
        if (dataNode.contains(interfaceC21252217zR)) {
            fansGroupInfo.fansGroupUrl = (String) dataNode.get(interfaceC21252217zR);
        }
        return fansGroupInfo;
    }
}
