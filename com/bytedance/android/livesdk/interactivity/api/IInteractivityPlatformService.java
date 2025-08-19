package com.bytedance.android.livesdk.interactivity.api;

import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget;
import com.bytedance.android.live.utility.ServiceLookup;

@ServiceLookup("com.bytedance.android.livesdk.interactivity.InteractivityPlatformService")
/* loaded from: classes34.dex */
public interface IInteractivityPlatformService extends IService {
    Class<? extends LiveRecyclableWidget> getIInteractivityResourceServiceWidget();
}
