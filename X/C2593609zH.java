package X;

import com.bytedance.android.livesdk.message.model.KtvMusic;
import com.bytedance.android.livesdk.message.model.LinkMicBigEventMessage;
import com.bytedance.android.livesdk.message.model.LinkMicBigEventMessage_PrepareDownloadSongMaterialsContent__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.09zH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2593609zH {
    public static InterfaceC21248117ym LIZIZ() {
        return LinkMicBigEventMessage_PrepareDownloadSongMaterialsContent__ProtoDecoder.META;
    }

    public static LinkMicBigEventMessage.PrepareDownloadSongMaterialsContent LIZ(FlexDataNode dataNode) {
        List<KtvMusic> arrayList;
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        LinkMicBigEventMessage.PrepareDownloadSongMaterialsContent prepareDownloadSongMaterialsContent = new LinkMicBigEventMessage.PrepareDownloadSongMaterialsContent();
        ((ReflectiveFlexDataNode) prepareDownloadSongMaterialsContent.getDataNode()).setupFieldValueMapFrom(dataNode);
        LinkMicBigEventMessage_PrepareDownloadSongMaterialsContent__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = LinkMicBigEventMessage_PrepareDownloadSongMaterialsContent__ProtoDecoder.meta_music_list;
        if (dataNode.contains(interfaceC21252217zR)) {
            arrayList = (List) dataNode.get(interfaceC21252217zR);
        } else {
            if (prepareDownloadSongMaterialsContent.musicList == null) {
                arrayList = new ArrayList<>();
            }
            return prepareDownloadSongMaterialsContent;
        }
        prepareDownloadSongMaterialsContent.musicList = arrayList;
        return prepareDownloadSongMaterialsContent;
    }
}
