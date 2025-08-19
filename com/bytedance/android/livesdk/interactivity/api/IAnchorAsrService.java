package com.bytedance.android.livesdk.interactivity.api;

import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.utility.ServiceLookup;
import com.bytedance.ies.sdk.widgets.Widget;

@ServiceLookup("com.bytedance.android.livesdk.interactivity.api.AnchorAsrService")
/* loaded from: classes34.dex */
public interface IAnchorAsrService extends IService {
    Class<? extends Widget> getAnchorAsrHintWidget();

    Class<? extends Widget> getAnchorAsrServiceWidget();

    void loadPlugin();
}
