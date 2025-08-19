package X;

import com.bytedance.android.livesdkapi.depend.model.live.episode.CommentColor;
import com.bytedance.android.livesdkapi.depend.model.live.episode.CommentColor__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0AAl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C262520AAl {
    public static CommentColor LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        CommentColor commentColor = new CommentColor();
        CommentColor__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = CommentColor__ProtoDecoder.meta_color;
        if (dataNode.contains(interfaceC21252217zR)) {
            commentColor.mColor = (String) dataNode.get(interfaceC21252217zR);
        }
        InterfaceC21252217zR interfaceC21252217zR2 = CommentColor__ProtoDecoder.meta_name;
        if (dataNode.contains(interfaceC21252217zR2)) {
            commentColor.mColorName = (String) dataNode.get(interfaceC21252217zR2);
        }
        return commentColor;
    }
}
