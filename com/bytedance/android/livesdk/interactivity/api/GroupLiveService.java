package com.bytedance.android.livesdk.interactivity.api;

import com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget;
import com.bytedance.android.livesdk.interactivity.grouplive.CollaborateWidget;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public class GroupLiveService implements IGroupLiveService {
    public String anchorIdBeforeJump = "";
    public long roomIdBeforeJump;

    @Override // com.bytedance.android.livesdk.interactivity.api.IGroupLiveService
    public String getAnchorIdBeforeJump() {
        return this.anchorIdBeforeJump;
    }

    @Override // com.bytedance.android.livesdk.interactivity.api.IGroupLiveService
    public Class<? extends LiveRecyclableWidget> getCollaborateWidgetClass() {
        return CollaborateWidget.class;
    }

    @Override // com.bytedance.android.livesdk.interactivity.api.IGroupLiveService
    public long getRoomIdBeforeJump() {
        return this.roomIdBeforeJump;
    }

    @Override // com.bytedance.android.livesdk.interactivity.api.IGroupLiveService
    public void setRoomIdBeforeJump(long j) {
        this.roomIdBeforeJump = j;
    }

    @Override // com.bytedance.android.livesdk.interactivity.api.IGroupLiveService
    public void setAnchorIdBeforeJump(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.anchorIdBeforeJump = str;
    }
}
