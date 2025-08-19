package com.bytedance.android.livesdk.interactivity.api;

import X.AbstractC1608460rqj;
import X.AbstractC1608470rqk;
import X.AbstractC1608480rql;
import X.AbstractC1609490rsO;
import X.InterfaceC1608350rqY;
import X.InterfaceC1608440rqh;
import X.InterfaceC1608450rqi;
import X.InterfaceC1608500rqn;
import X.InterfaceC1609120rrn;
import X.InterfaceC1609200rrv;
import X.InterfaceC1609480rsN;
import X.InterfaceC957390auc;
import X.InterfaceC958000avb;
import android.content.Context;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget;
import com.bytedance.android.live.utility.ServiceLookup;
import com.bytedance.android.livesdk.chatroom.MiddlewareRoomContext;
import com.bytedance.ies.sdk.widgets.DataCenter;

@ServiceLookup("com.bytedance.android.livesdk.interactivity.api.DiggService")
/* loaded from: classes27.dex */
public interface IBaseDiggService extends IService {
    Class<? extends LiveRecyclableWidget> digAccessibilityWidget();

    InterfaceC1609200rrv getDefaultTapController(Context context, InterfaceC1609120rrn interfaceC1609120rrn);

    InterfaceC958000avb getLikeView(Context context, DataCenter dataCenter);

    boolean needPerformHapticFeedback(DataCenter dataCenter, long j);

    AbstractC1608480rql provideDiggAvatarAnimationController(InterfaceC1608440rqh interfaceC1608440rqh);

    AbstractC1609490rsO provideDiggCountFlipperLayoutController(InterfaceC1609480rsN interfaceC1609480rsN);

    InterfaceC957390auc provideDiggHandler(long j, String str, String str2);

    AbstractC1608460rqj provideDiggHeartAnimationController(InterfaceC1608450rqi interfaceC1608450rqi);

    AbstractC1608470rqk provideDiggThankAnimationController(InterfaceC1608500rqn interfaceC1608500rqn);

    InterfaceC1608350rqY provideDoubleLikeManager(MiddlewareRoomContext middlewareRoomContext);
}
