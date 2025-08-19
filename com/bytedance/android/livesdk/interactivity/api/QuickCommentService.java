package com.bytedance.android.livesdk.interactivity.api;

import X.C1576570r1I;
import X.C1627510sLS;
import X.InterfaceC1575530qzc;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.interactivity.quickcomment.QuickCommentWidget;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.Widget;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public class QuickCommentService implements IQuickCommentService {
    @Override // com.bytedance.android.livesdk.interactivity.api.IQuickCommentService
    public Class<? extends Widget> getQuickCommentWidgetClass() {
        return QuickCommentWidget.class;
    }

    public QuickCommentService() {
        ServiceManager.registerService(IQuickCommentService.class, this);
    }

    @Override // com.bytedance.android.livesdk.interactivity.api.IQuickCommentService
    public InterfaceC1575530qzc getQuickCommentService(C1627510sLS roomContext, DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(roomContext, "roomContext");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        return new C1576570r1I(dataCenter, roomContext);
    }
}
