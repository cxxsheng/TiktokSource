package com.bytedance.android.livesdk.interactivity.api.exitroom;

import X.C04R9;
import X.C1562705xO;
import X.InterfaceC1525205rL;
import X.InterfaceC1530505sC;
import X.InterfaceC1562805xP;
import android.content.Context;
import android.os.Bundle;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.ies.sdk.widgets.DataCenter;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes34.dex */
public interface ICloseInterceptorService extends IService {
    public static final C1562705xO Companion = new Object() { // from class: X.05xO
    };

    List<Long> cleanUgCouponInfo();

    InterfaceC1562805xP createNewQuitRoomShowInterceptor();

    InterfaceC1530505sC createQuitRoomGuideController();

    List<InterfaceC1525205rL> provideCloseRoomInterceptors(Context context, Room room, Bundle bundle);

    boolean showNewVerRoomQuitDialog(Context context, DataCenter dataCenter, Runnable runnable, InterfaceC1562805xP interfaceC1562805xP, C04R9 c04r9, Function0<Unit> function0);
}
