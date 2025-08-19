package X;

import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.liveinteract.plantform.model.ListTag;
import com.bytedance.android.live.liveinteract.plantform.model.ListTag_ListTagFriendContent__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0AJE, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0AJE {
    public static InterfaceC21248117ym LIZIZ() {
        return ListTag_ListTagFriendContent__ProtoDecoder.META;
    }

    public static ListTag.ListTagFriendContent LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        ListTag.ListTagFriendContent listTagFriendContent = new ListTag.ListTagFriendContent();
        ((ReflectiveFlexDataNode) listTagFriendContent.getDataNode()).setupFieldValueMapFrom(dataNode);
        ListTag_ListTagFriendContent__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = ListTag_ListTagFriendContent__ProtoDecoder.meta_friend_tag;
        if (dataNode.contains(interfaceC21252217zR)) {
            listTagFriendContent.friendTag = (IImageModel) dataNode.get(interfaceC21252217zR);
        }
        return listTagFriendContent;
    }
}
