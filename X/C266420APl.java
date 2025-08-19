package X;

import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.base.model.follow.ScheduledLiveItem;
import com.bytedance.android.live.base.model.follow.ScheduledLiveItem__ProtoDecoder;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0APl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C266420APl {
    public static InterfaceC21248117ym LIZIZ() {
        return ScheduledLiveItem__ProtoDecoder.META;
    }

    public static ScheduledLiveItem LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        ScheduledLiveItem scheduledLiveItem = new ScheduledLiveItem();
        ScheduledLiveItem__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = ScheduledLiveItem__ProtoDecoder.meta_user_id;
        if (dataNode.contains(interfaceC21252217zR)) {
            scheduledLiveItem.userId = ((Long) dataNode.get(interfaceC21252217zR)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR2 = ScheduledLiveItem__ProtoDecoder.meta_sec_uid;
        if (dataNode.contains(interfaceC21252217zR2)) {
            scheduledLiveItem.secUid = (String) dataNode.get(interfaceC21252217zR2);
        }
        InterfaceC21252217zR interfaceC21252217zR3 = ScheduledLiveItem__ProtoDecoder.meta_avatar;
        if (dataNode.contains(interfaceC21252217zR3)) {
            scheduledLiveItem.avatar = (ImageModel) dataNode.get(interfaceC21252217zR3);
        }
        InterfaceC21252217zR interfaceC21252217zR4 = ScheduledLiveItem__ProtoDecoder.meta_right_text;
        if (dataNode.contains(interfaceC21252217zR4)) {
            scheduledLiveItem.nextScheduledTime = (String) dataNode.get(interfaceC21252217zR4);
        }
        InterfaceC21252217zR interfaceC21252217zR5 = ScheduledLiveItem__ProtoDecoder.meta_nickname;
        if (dataNode.contains(interfaceC21252217zR5)) {
            scheduledLiveItem.nickName = (String) dataNode.get(interfaceC21252217zR5);
        }
        InterfaceC21252217zR interfaceC21252217zR6 = ScheduledLiveItem__ProtoDecoder.meta_open_id;
        if (dataNode.contains(interfaceC21252217zR6)) {
            scheduledLiveItem.openUserId = (String) dataNode.get(interfaceC21252217zR6);
        }
        InterfaceC21252217zR interfaceC21252217zR7 = ScheduledLiveItem__ProtoDecoder.meta_announcement_content;
        if (dataNode.contains(interfaceC21252217zR7)) {
            scheduledLiveItem.announcementContent = (String) dataNode.get(interfaceC21252217zR7);
        }
        InterfaceC21252217zR interfaceC21252217zR8 = ScheduledLiveItem__ProtoDecoder.meta_scheduled_text;
        if (dataNode.contains(interfaceC21252217zR8)) {
            scheduledLiveItem.scheduledText = (String) dataNode.get(interfaceC21252217zR8);
        }
        InterfaceC21252217zR interfaceC21252217zR9 = ScheduledLiveItem__ProtoDecoder.meta_under_name_text;
        if (dataNode.contains(interfaceC21252217zR9)) {
            scheduledLiveItem.lastFinishTime = (String) dataNode.get(interfaceC21252217zR9);
        }
        InterfaceC21252217zR interfaceC21252217zR10 = ScheduledLiveItem__ProtoDecoder.meta_room_data;
        if (dataNode.contains(interfaceC21252217zR10)) {
            scheduledLiveItem.room = (Room) dataNode.get(interfaceC21252217zR10);
        }
        return scheduledLiveItem;
    }
}
