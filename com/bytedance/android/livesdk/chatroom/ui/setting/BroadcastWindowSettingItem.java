package com.bytedance.android.livesdk.chatroom.ui.setting;

import X.C04YG;
import X.C07RT;
import X.C0WAJ;
import X.C1566205xx;
import X.C1621630sBy;
import X.C1904207Rd;
import X.C1905207Rn;
import X.C289910BHu;
import X.InterfaceC1162204Zt;
import X.InterfaceC1450060njF;
import android.content.Context;
import com.bytedance.android.live.broadcast.api.IBroadcastService;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.roommanage.LiveRoomManageAppLogger;
import com.bytedance.android.livesdk.sharedpref.LivePluginProperties;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.ss.android.ugc.aweme.R;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.ALambdaS887S0100000_3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class BroadcastWindowSettingItem extends C1904207Rd {
    public final boolean r;

    /* JADX WARN: Illegal instructions before constructor call */
    public BroadcastWindowSettingItem() {
        boolean zLIZ;
        boolean z;
        boolean zLIZ2;
        InterfaceC1162204Zt<Room> room;
        String strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f11a064);
        Intrinsics.checkNotNullExpressionValue(strLJJIII, "getString(...)");
        String strLJJIII2 = C1621630sBy.LJJIII(R.string.__res_0x7f11a067);
        Intrinsics.checkNotNullExpressionValue(strLJJIII2, "getString(...)");
        C0WAJ c0waj = C1566205xx.LIZ;
        InterfaceC1450060njF interfaceC1450060njFBroadcastFloatWindowManager = ((IBroadcastService) c0waj.LIZIZ(IBroadcastService.class)).broadcastFloatWindowManager();
        if (interfaceC1450060njFBroadcastFloatWindowManager != null) {
            zLIZ = interfaceC1450060njFBroadcastFloatWindowManager.LIZ();
        } else {
            zLIZ = false;
        }
        if (zLIZ && LivePluginProperties.LIVE_BROADCAST_WINDOW_CLICK.LIZ().booleanValue()) {
            z = true;
        } else {
            z = false;
        }
        PluginProperty<Boolean> pluginProperty = LivePluginProperties.BROADCAST_WINDOW_TIPS_SHOW;
        Boolean boolLIZ = pluginProperty.LIZ();
        Intrinsics.checkNotNullExpressionValue(boolLIZ, "getValue(...)");
        super(z, boolLIZ.booleanValue(), false, strLJJIII, strLJJIII2, null, 112);
        C289910BHu.LJ(pluginProperty, Boolean.FALSE);
        InterfaceC1450060njF interfaceC1450060njFBroadcastFloatWindowManager2 = ((IBroadcastService) c0waj.LIZIZ(IBroadcastService.class)).broadcastFloatWindowManager();
        if (interfaceC1450060njFBroadcastFloatWindowManager2 != null) {
            zLIZ2 = interfaceC1450060njFBroadcastFloatWindowManager2.LIZ();
        } else {
            zLIZ2 = false;
        }
        boolean z2 = zLIZ2 && LivePluginProperties.LIVE_BROADCAST_WINDOW_CLICK.LIZ().booleanValue();
        if (z2 != this.r) {
            Room value = null;
            RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
            if (roomContextLIZLLL != null && (room = roomContextLIZLLL.getRoom()) != null) {
                value = room.getValue();
            }
            LiveRoomManageAppLogger.LIZ(value, false, this.j, zLIZ2);
        }
        this.r = z2;
    }

    @Override // X.C1904207Rd
    public final void LIZLLL(C07RT holder, boolean z) {
        boolean zLIZ;
        Disposable disposable;
        InterfaceC1162204Zt<Room> room;
        Intrinsics.checkNotNullParameter(holder, "holder");
        this.n = z;
        holder.getClass();
        C1905207Rn.i2(holder, this);
        InterfaceC1450060njF interfaceC1450060njFBroadcastFloatWindowManager = ((IBroadcastService) ServiceManager.LJIIJ(IBroadcastService.class)).broadcastFloatWindowManager();
        if (interfaceC1450060njFBroadcastFloatWindowManager != null) {
            zLIZ = interfaceC1450060njFBroadcastFloatWindowManager.LIZ();
        } else {
            zLIZ = false;
        }
        Room value = null;
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
        if (roomContextLIZLLL != null && (room = roomContextLIZLLL.getRoom()) != null) {
            value = room.getValue();
        }
        LiveRoomManageAppLogger.LIZ(value, true, z, zLIZ);
        if (!z) {
            PluginProperty<Boolean> pluginProperty = LivePluginProperties.LIVE_BROADCAST_WINDOW_CLICK;
            Boolean bool = Boolean.FALSE;
            pluginProperty.getClass();
            C289910BHu.LJ(pluginProperty, bool);
            LiveRoomManageAppLogger.LIZ(value, false, false, zLIZ);
            return;
        }
        PluginProperty<Boolean> pluginProperty2 = LivePluginProperties.LIVE_BROADCAST_WINDOW_CLICK;
        Boolean bool2 = Boolean.TRUE;
        pluginProperty2.getClass();
        C289910BHu.LJ(pluginProperty2, bool2);
        PluginProperty<Long> pluginProperty3 = LivePluginProperties.LIVE_BROADCAST_WINDOW_ENABLE_TIME;
        Long lValueOf = Long.valueOf(System.currentTimeMillis());
        pluginProperty3.getClass();
        C289910BHu.LJ(pluginProperty3, lValueOf);
        if (!zLIZ) {
            ToastUtil.centerToast(R.string.__res_0x7f1191a3);
            Disposable disposable2 = this.o;
            if (disposable2 != null && !disposable2.isDisposed() && (disposable = this.o) != null) {
                disposable.dispose();
            }
            Context context = holder.e.getContext();
            Observable<Long> observableSubscribeOn = Observable.timer(2L, TimeUnit.SECONDS).observeOn(AndroidSchedulers.mainThread()).subscribeOn(Schedulers.io());
            Intrinsics.checkNotNullExpressionValue(observableSubscribeOn, "subscribeOn(...)");
            this.o = RxUtilKt.LJII(observableSubscribeOn, new ALambdaS887S0100000_3(context, 538));
            return;
        }
        LiveRoomManageAppLogger.LIZ(value, false, true, zLIZ);
    }
}
