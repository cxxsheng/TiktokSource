package com.bytedance.android.livesdk.interactivity;

import com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget;
import com.bytedance.android.livesdk.interactivity.api.IInteractivityPlatformService;

/* loaded from: classes27.dex */
public class InteractivityPlatformService implements IInteractivityPlatformService {
    @Override // com.bytedance.android.livesdk.interactivity.api.IInteractivityPlatformService
    public Class<? extends LiveRecyclableWidget> getIInteractivityResourceServiceWidget() {
        return InteractivityResourceServiceWidget.class;
    }
}
