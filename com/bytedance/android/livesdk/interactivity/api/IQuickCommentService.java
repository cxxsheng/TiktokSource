package com.bytedance.android.livesdk.interactivity.api;

import X.C1627510sLS;
import X.InterfaceC1575530qzc;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.utility.ServiceLookup;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.Widget;

@ServiceLookup("com.bytedance.android.livesdk.interactivity.api.QuickCommentService")
/* loaded from: classes27.dex */
public interface IQuickCommentService extends IService {
    InterfaceC1575530qzc getQuickCommentService(C1627510sLS c1627510sLS, DataCenter dataCenter);

    Class<? extends Widget> getQuickCommentWidgetClass();
}
