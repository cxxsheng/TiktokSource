package X;

import com.bytedance.android.livesdk.message.model.KtvMusic;
import com.bytedance.android.livesdk.message.model.LinkMicAudienceKtvMessage;
import com.bytedance.android.livesdk.message.model.LinkMicAudienceKtvMessage_ListInfoData__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0A0G, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0A0G {
    public static InterfaceC21248117ym LIZIZ() {
        return LinkMicAudienceKtvMessage_ListInfoData__ProtoDecoder.META;
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [X.0A0I, com.bytedance.android.livesdk.message.model.LinkMicAudienceKtvMessage$ListInfo] */
    public static C0A0I LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        ?? r2 = new LinkMicAudienceKtvMessage.ListInfo() { // from class: X.0A0I
        };
        LinkMicAudienceKtvMessage_ListInfoData__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = LinkMicAudienceKtvMessage_ListInfoData__ProtoDecoder.meta_music;
        if (dataNode.contains(interfaceC21252217zR)) {
            r2.mMusic = (KtvMusic) dataNode.get(interfaceC21252217zR);
        }
        InterfaceC21252217zR interfaceC21252217zR2 = LinkMicAudienceKtvMessage_ListInfoData__ProtoDecoder.meta_is_self_seeing;
        if (dataNode.contains(interfaceC21252217zR2)) {
            r2.LIZ = ((Boolean) dataNode.get(interfaceC21252217zR2)).booleanValue();
        }
        return r2;
    }
}
