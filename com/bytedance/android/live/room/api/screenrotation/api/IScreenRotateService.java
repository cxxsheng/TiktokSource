package com.bytedance.android.live.room.api.screenrotation.api;

import X.C04KD;
import X.C04L5;
import X.C04L6;
import X.C07N6;
import X.C07VR;
import X.C1627510sLS;
import X.InterfaceC1903207Qt;
import X.InterfaceC1903307Qu;
import com.bytedance.android.live.utility.ServiceLookup;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdkapi.util.IScreenRotateMonitor;
import com.bytedance.ies.sdk.widgets.DataCenter;
import io.reactivex.disposables.Disposable;
import kotlin.jvm.functions.Function1;

@ServiceLookup("com.bytedance.android.live.screenrotate.ScreenRotateService")
/* loaded from: classes34.dex */
public interface IScreenRotateService extends IMiddlewareScreenRotateService {
    C04L5 configHandler();

    InterfaceC1903207Qt entranceVisibleNotify();

    C1627510sLS initRotateContext(DataCenter dataCenter, RoomContext roomContext);

    C04L6 paidLiveRotateInterceptor();

    Disposable registerGlobalOnConfigChanged(C07N6 c07n6);

    Disposable registerOnConfigChanged(DataCenter dataCenter, C07N6 c07n6);

    void registerRotateHandler(C04KD c04kd);

    void registerRotateInterceptor(C04L6 c04l6);

    C07VR rotateContext(DataCenter dataCenter);

    C04KD rotateHandler();

    C04L6 rotateInterceptor();

    IScreenRotateMonitor rotateMonitor(DataCenter dataCenter);

    InterfaceC1903307Qu rotateSession(DataCenter dataCenter, RoomContext roomContext);

    void unregisterOnConfigChanged(DataCenter dataCenter, C07N6 c07n6);

    void unregisterOnGlobalConfigChanged(C07N6 c07n6);

    void unregisterRotateHandler(C04KD c04kd);

    void unregisterRotateInterceptor(C04L6 c04l6);

    <R> R useContext(RoomContext roomContext, DataCenter dataCenter, Function1<? super C07VR, ? extends R> function1);
}
