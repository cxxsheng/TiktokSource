package X;

import com.bytedance.android.livesdk.message.model.LinkMicBigEventMessage;
import com.bytedance.android.livesdk.message.model.LinkMicBigEventMessage_SwitchSongVolumeContent__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.09zN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2594209zN {
    public static InterfaceC21248117ym LIZIZ() {
        return LinkMicBigEventMessage_SwitchSongVolumeContent__ProtoDecoder.META;
    }

    public static LinkMicBigEventMessage.SwitchSongVolumeContent LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        LinkMicBigEventMessage.SwitchSongVolumeContent switchSongVolumeContent = new LinkMicBigEventMessage.SwitchSongVolumeContent();
        ((ReflectiveFlexDataNode) switchSongVolumeContent.getDataNode()).setupFieldValueMapFrom(dataNode);
        LinkMicBigEventMessage_SwitchSongVolumeContent__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = LinkMicBigEventMessage_SwitchSongVolumeContent__ProtoDecoder.meta_singer_volume;
        if (dataNode.contains(interfaceC21252217zR)) {
            switchSongVolumeContent.singer_volume = ((Long) dataNode.get(interfaceC21252217zR)).intValue();
        }
        InterfaceC21252217zR interfaceC21252217zR2 = LinkMicBigEventMessage_SwitchSongVolumeContent__ProtoDecoder.meta_accompaniment_volume;
        if (dataNode.contains(interfaceC21252217zR2)) {
            switchSongVolumeContent.accompaniment_volume = ((Long) dataNode.get(interfaceC21252217zR2)).intValue();
        }
        InterfaceC21252217zR interfaceC21252217zR3 = LinkMicBigEventMessage_SwitchSongVolumeContent__ProtoDecoder.meta_chorus_singers_volume;
        if (dataNode.contains(interfaceC21252217zR3)) {
            switchSongVolumeContent.chorus_singers_volume = ((Long) dataNode.get(interfaceC21252217zR3)).intValue();
        }
        return switchSongVolumeContent;
    }
}
