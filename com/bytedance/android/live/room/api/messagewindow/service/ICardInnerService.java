package com.bytedance.android.live.room.api.messagewindow.service;

import X.InterfaceC1623670sFG;
import X.InterfaceC1623810sFU;
import android.view.View;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.utility.ServiceLookup;

@ServiceLookup("com.bytedance.android.live.messagewindow.framework.CardInnerService")
/* loaded from: classes27.dex */
public interface ICardInnerService extends IService {
    InterfaceC1623670sFG createMsgWindowPositionAdjuster(View view);

    InterfaceC1623810sFU getMsgWindowAdjustStrategyFilter();
}
