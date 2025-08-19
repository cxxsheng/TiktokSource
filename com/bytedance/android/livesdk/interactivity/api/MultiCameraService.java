package com.bytedance.android.livesdk.interactivity.api;

import com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget;
import com.bytedance.android.livesdk.interactivity.multicamera.MultiCameraServiceWidget;

/* loaded from: classes34.dex */
public class MultiCameraService implements IMultiCameraService {
    @Override // com.bytedance.android.livesdk.interactivity.api.IMultiCameraService
    public Class<? extends LiveRecyclableWidget> getMultiCameraServiceWidget() {
        return MultiCameraServiceWidget.class;
    }
}
