package X;

import com.bytedance.android.livesdk.message.model.KtvMusic;
import com.bytedance.android.livesdk.message.model.LinkMicAudienceKtvMessage;
import com.bytedance.android.livesdk.message.model.LinkMicAudienceKtvMessage_ListInfo__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0A0H, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0A0H {
    public static InterfaceC21248117ym LIZIZ() {
        return LinkMicAudienceKtvMessage_ListInfo__ProtoDecoder.META;
    }

    public static LinkMicAudienceKtvMessage.ListInfo LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        LinkMicAudienceKtvMessage.ListInfo listInfo = new LinkMicAudienceKtvMessage.ListInfo();
        LinkMicAudienceKtvMessage_ListInfo__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = LinkMicAudienceKtvMessage_ListInfo__ProtoDecoder.meta_music;
        if (dataNode.contains(interfaceC21252217zR)) {
            listInfo.mMusic = (KtvMusic) dataNode.get(interfaceC21252217zR);
        }
        InterfaceC21252217zR interfaceC21252217zR2 = LinkMicAudienceKtvMessage_ListInfo__ProtoDecoder.meta_is_self_seeing;
        if (dataNode.contains(interfaceC21252217zR2)) {
            listInfo.LIZ = ((Boolean) dataNode.get(interfaceC21252217zR2)).booleanValue();
        }
        return listInfo;
    }
}
