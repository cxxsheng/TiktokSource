package X;

import com.bytedance.android.livesdk.announce.AnnouncementVideo;
import com.bytedance.android.livesdk.announce.AnnouncementVideo__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0AMI, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0AMI {
    public static InterfaceC21248117ym LIZIZ() {
        return AnnouncementVideo__ProtoDecoder.META;
    }

    public static AnnouncementVideo LIZ(FlexDataNode dataNode) {
        List<String> arrayList;
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        AnnouncementVideo announcementVideo = new AnnouncementVideo();
        AnnouncementVideo__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = AnnouncementVideo__ProtoDecoder.meta_item_id;
        if (dataNode.contains(interfaceC21252217zR)) {
            announcementVideo.itemId = ((Long) dataNode.get(interfaceC21252217zR)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR2 = AnnouncementVideo__ProtoDecoder.meta_cover_urls;
        if (dataNode.contains(interfaceC21252217zR2)) {
            arrayList = (List) dataNode.get(interfaceC21252217zR2);
        } else {
            if (announcementVideo.coverUrls == null) {
                arrayList = new ArrayList<>();
            }
            return announcementVideo;
        }
        announcementVideo.coverUrls = arrayList;
        return announcementVideo;
    }
}
