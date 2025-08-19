package com.bytedance.android.live.room;

import com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget;
import com.bytedance.android.live.utility.ServiceLookup;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;

@ServiceLookup("com.bytedance.android.livesdk.microom.MicRoomService")
/* loaded from: classes34.dex */
public interface IMicRoomService extends IMiddlewareMicRoomService {
    boolean disableReEnterRoomForLinkGuest();

    String getChangeTypeForLog();

    Class<? extends LiveRecyclableWidget> getMicRoomAnchorGrabMicWidget();

    Class<? extends LiveRecyclableWidget> getMicRoomAnchorTimeControlWidget();

    Class<? extends LiveRecyclableWidget> getMicRoomAnchorWidget();

    Class<? extends LiveRecyclableWidget> getMicRoomAudienceControlWidget();

    Class<? extends LiveRecyclableWidget> getMicRoomBackUpRoomWidget();

    Class<? extends LiveRecyclableWidget> getMicRoomCenterCountDownWidget();

    Class<? extends LiveRecyclableWidget> getMicRoomCountDownWidget();

    Class<? extends LiveRecyclableWidget> getMicRoomEnterOfficialWidget();

    String getMicRoomJumpType();

    Class<? extends LiveRecyclableWidget> getMicRoomOfficialInfoWidget();

    Class<? extends LiveRecyclableWidget> getNormalRoomMicListWidget();

    Class<? extends LiveRecyclableWidget> getNormalRoomShowListWidget();

    boolean isPseudoLiving();

    void setAnchorDisable(boolean z);

    void setAnchorMicRoomStatus(int i);

    void setMicRoomJumpType(String str);

    void setPseudoLiving(boolean z);

    boolean willNext(IRoom iRoom);
}
