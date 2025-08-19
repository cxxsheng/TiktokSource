package X;

import com.bytedance.android.live.liveinteract.videotalk.emoji.model.EmojiTag__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0AJw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C264970AJw {
    public static InterfaceC21248117ym LIZIZ() {
        return EmojiTag__ProtoDecoder.META;
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [X.0AJx, X.0AJy] */
    public static C264990AJy LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        ?? r2 = new AbstractC264980AJx() { // from class: X.0AJy
        };
        EmojiTag__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = EmojiTag__ProtoDecoder.meta_content;
        if (dataNode.contains(interfaceC21252217zR)) {
            r2.LIZ = (String) dataNode.get(interfaceC21252217zR);
        }
        return r2;
    }
}
