package X;

import com.bytedance.android.livesdk.announce.AnnouncementVideo;
import com.bytedance.android.livesdk.announce.AnnouncementVideoList;
import com.bytedance.android.livesdk.announce.AnnouncementVideoList__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0AMH, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0AMH {
    public static InterfaceC21248117ym LIZIZ() {
        return AnnouncementVideoList__ProtoDecoder.META;
    }

    public static AnnouncementVideoList LIZ(FlexDataNode dataNode) {
        List<AnnouncementVideo> arrayList;
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        AnnouncementVideoList announcementVideoList = new AnnouncementVideoList();
        AnnouncementVideoList__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = AnnouncementVideoList__ProtoDecoder.meta_video_list;
        if (dataNode.contains(interfaceC21252217zR)) {
            arrayList = (List) dataNode.get(interfaceC21252217zR);
        } else {
            if (announcementVideoList.videoList == null) {
                arrayList = new ArrayList<>();
            }
            return announcementVideoList;
        }
        announcementVideoList.videoList = arrayList;
        return announcementVideoList;
    }
}
