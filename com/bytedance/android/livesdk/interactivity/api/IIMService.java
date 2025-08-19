package com.bytedance.android.livesdk.interactivity.api;

import X.C078W;
import android.graphics.drawable.BitmapDrawable;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget;
import com.bytedance.android.live.utility.ServiceLookup;

@ServiceLookup("com.bytedance.android.livesdk.interactivity.api.IMService")
/* loaded from: classes34.dex */
public interface IIMService extends IService {
    Class<? extends LiveRecyclableWidget> getIMServiceWidget();

    C078W getImBehavior(BitmapDrawable bitmapDrawable);

    C078W getImBehaviorInMore(BitmapDrawable bitmapDrawable);

    void initServiceProxy();
}
