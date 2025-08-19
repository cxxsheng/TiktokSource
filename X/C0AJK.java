package X;

import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.liveinteract.plantform.model.ListTag;
import com.bytedance.android.live.liveinteract.plantform.model.ListTag_ListTagFansContent__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0AJK, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0AJK {
    public static InterfaceC21248117ym LIZIZ() {
        return ListTag_ListTagFansContent__ProtoDecoder.META;
    }

    public static ListTag.ListTagFansContent LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        ListTag.ListTagFansContent listTagFansContent = new ListTag.ListTagFansContent();
        ((ReflectiveFlexDataNode) listTagFansContent.getDataNode()).setupFieldValueMapFrom(dataNode);
        ListTag_ListTagFansContent__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = ListTag_ListTagFansContent__ProtoDecoder.meta_fans_tag;
        if (dataNode.contains(interfaceC21252217zR)) {
            listTagFansContent.fansTag = (IImageModel) dataNode.get(interfaceC21252217zR);
        }
        return listTagFansContent;
    }
}
