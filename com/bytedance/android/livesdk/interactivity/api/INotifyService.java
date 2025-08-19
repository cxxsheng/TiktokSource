package com.bytedance.android.livesdk.interactivity.api;

import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget;
import com.bytedance.android.live.utility.ServiceLookup;

@ServiceLookup("com.bytedance.android.livesdk.interactivity.api.NotifyService")
/* loaded from: classes34.dex */
public interface INotifyService extends IService {
    Class<? extends LiveRecyclableWidget> getNotifyWidgetClass();
}
