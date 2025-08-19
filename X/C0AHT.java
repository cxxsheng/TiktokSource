package X;

import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.livesdk.interactivity.api.expression.ShowEmojiInfo;
import com.bytedance.android.livesdk.interactivity.api.expression.ShowEmojiInfo__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0AHT, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0AHT {
    public static InterfaceC21248117ym LIZIZ() {
        return ShowEmojiInfo__ProtoDecoder.META;
    }

    public static ShowEmojiInfo LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        ShowEmojiInfo showEmojiInfo = new ShowEmojiInfo();
        ShowEmojiInfo__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = ShowEmojiInfo__ProtoDecoder.meta_emoji_id;
        if (dataNode.contains(interfaceC21252217zR)) {
            showEmojiInfo.emojiId = ((Long) dataNode.get(interfaceC21252217zR)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR2 = ShowEmojiInfo__ProtoDecoder.meta_name;
        if (dataNode.contains(interfaceC21252217zR2)) {
            showEmojiInfo.name = (String) dataNode.get(interfaceC21252217zR2);
        }
        InterfaceC21252217zR interfaceC21252217zR3 = ShowEmojiInfo__ProtoDecoder.meta_image;
        if (dataNode.contains(interfaceC21252217zR3)) {
            showEmojiInfo.image = (ImageModel) dataNode.get(interfaceC21252217zR3);
        }
        return showEmojiInfo;
    }
}
