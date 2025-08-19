package com.bytedance.android.livesdk.interactivity.api;

import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.utility.ServiceLookup;
import com.bytedance.ies.sdk.widgets.Widget;

@ServiceLookup("com.bytedance.android.livesdk.interactivity.api.IPSContainerService")
/* loaded from: classes27.dex */
public interface IPSContainerService extends IService {
    Class<? extends Widget> getPublicScreenBottomPlaceHolder();
}
