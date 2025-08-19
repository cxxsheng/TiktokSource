package com.bytedance.android.livesdk.interactivity.api;

import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget;
import com.bytedance.android.live.utility.ServiceLookup;

@ServiceLookup("com.bytedance.android.livesdk.interactivity.api.GroupLiveService")
/* loaded from: classes34.dex */
public interface IGroupLiveService extends IService {
    String getAnchorIdBeforeJump();

    Class<? extends LiveRecyclableWidget> getCollaborateWidgetClass();

    long getRoomIdBeforeJump();

    void setAnchorIdBeforeJump(String str);

    void setRoomIdBeforeJump(long j);
}
