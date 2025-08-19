package X;

import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.livesdkapi.depend.model.live.episode.ItemComment;
import com.bytedance.android.livesdkapi.depend.model.live.episode.ItemComment__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0AC4, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0AC4 {
    public static ItemComment LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        ItemComment itemComment = new ItemComment();
        ItemComment__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = ItemComment__ProtoDecoder.meta_item_comment_icon_dark;
        if (dataNode.contains(interfaceC21252217zR)) {
            itemComment.commentIconDark = (IImageModel) dataNode.get(interfaceC21252217zR);
        }
        InterfaceC21252217zR interfaceC21252217zR2 = ItemComment__ProtoDecoder.meta_item_comment_icon_light;
        if (dataNode.contains(interfaceC21252217zR2)) {
            itemComment.commentIconLight = (IImageModel) dataNode.get(interfaceC21252217zR2);
        }
        return itemComment;
    }
}
