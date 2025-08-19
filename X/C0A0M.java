package X;

import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.livesdk.message.model.AudienceOrderSongChatContent;
import com.bytedance.android.livesdk.message.model.AudienceOrderSongChatContent__ProtoDecoder;
import com.bytedance.android.livesdkapi.message.Text;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0A0M, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0A0M {
    public static InterfaceC21248117ym LIZIZ() {
        return AudienceOrderSongChatContent__ProtoDecoder.META;
    }

    public static AudienceOrderSongChatContent LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        AudienceOrderSongChatContent audienceOrderSongChatContent = new AudienceOrderSongChatContent();
        AudienceOrderSongChatContent__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = AudienceOrderSongChatContent__ProtoDecoder.meta_user;
        if (dataNode.contains(interfaceC21252217zR)) {
            audienceOrderSongChatContent.userInfo = (IBaseUser) dataNode.get(interfaceC21252217zR);
        }
        InterfaceC21252217zR interfaceC21252217zR2 = AudienceOrderSongChatContent__ProtoDecoder.meta_display_text;
        if (dataNode.contains(interfaceC21252217zR2)) {
            audienceOrderSongChatContent.displayText = (Text) dataNode.get(interfaceC21252217zR2);
        }
        InterfaceC21252217zR interfaceC21252217zR3 = AudienceOrderSongChatContent__ProtoDecoder.meta_display_user_role;
        if (dataNode.contains(interfaceC21252217zR3)) {
            audienceOrderSongChatContent.LIZ = ((Boolean) dataNode.get(interfaceC21252217zR3)).booleanValue();
        }
        return audienceOrderSongChatContent;
    }
}
