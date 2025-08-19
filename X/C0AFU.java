package X;

import com.bytedance.android.live.base.model.follow.ScheduledLive;
import com.bytedance.android.live.base.model.follow.ScheduledLiveItem;
import com.bytedance.android.live.base.model.follow.ScheduledLive__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0AFU, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0AFU {
    public static InterfaceC21248117ym LIZIZ() {
        return ScheduledLive__ProtoDecoder.META;
    }

    public static ScheduledLive LIZ(FlexDataNode dataNode) {
        List<ScheduledLiveItem> arrayList;
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        ScheduledLive scheduledLive = new ScheduledLive();
        ScheduledLive__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = ScheduledLive__ProtoDecoder.meta_list;
        if (dataNode.contains(interfaceC21252217zR)) {
            arrayList = (List) dataNode.get(interfaceC21252217zR);
        } else {
            if (scheduledLive.scheduledLiveRoomList == null) {
                arrayList = new ArrayList<>();
            }
            return scheduledLive;
        }
        scheduledLive.scheduledLiveRoomList = arrayList;
        return scheduledLive;
    }
}
