package X;

import com.bytedance.android.livesdkapi.depend.model.live.pay.SubscribeMemberMark;
import com.bytedance.android.livesdkapi.depend.model.live.pay.SubscribeMemberMark__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0AAf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C262460AAf {
    public static SubscribeMemberMark LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        SubscribeMemberMark subscribeMemberMark = new SubscribeMemberMark();
        ((ReflectiveFlexDataNode) subscribeMemberMark.getDataNode()).setupFieldValueMapFrom(dataNode);
        SubscribeMemberMark__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = SubscribeMemberMark__ProtoDecoder.meta_subscribe_member_watch_free;
        if (dataNode.contains(interfaceC21252217zR)) {
            subscribeMemberMark.subscribeMemberFree = ((Boolean) dataNode.get(interfaceC21252217zR)).booleanValue();
        }
        return subscribeMemberMark;
    }
}
