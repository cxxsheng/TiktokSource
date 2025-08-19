package com.bytedance.android.live.room;

import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.core.tetris.widgets.LiveWidget;
import com.bytedance.android.live.utility.ServiceLookup;

@ServiceLookup("com.bytedance.android.livesdk.module.HighlightAnnouncementService")
/* loaded from: classes25.dex */
public interface IHighlightAnnouncementService extends IService {
    Class<? extends LiveWidget> getAnchorAnnouncementHighlightWidget();

    Class<? extends LiveWidget> getAudienceAnnouncementHighlightWidget();
}
