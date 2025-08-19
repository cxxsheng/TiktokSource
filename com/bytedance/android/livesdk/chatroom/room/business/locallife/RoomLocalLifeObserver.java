package com.bytedance.android.livesdk.chatroom.room.business.locallife;

import X.C18516076x;
import android.content.Context;
import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.DataCenterExtensionsKt;
import com.bytedance.android.live.core.utils.MainThreadPostUtils;
import com.bytedance.android.livehostapi.business.IHostLiveLocalLife;
import com.bytedance.android.livesdk.chatroom.room.RoomSession;
import com.bytedance.android.livesdk.chatroom.room.business.locallife.RoomLocalLifeObserver;
import com.bytedance.android.livesdk.commerce.LiveAdViewModel;
import com.bytedance.android.livesdk.locallife.LiveLocalLifeDataViewModel;
import com.bytedance.android.livesdk.log.model.LiveAdLog;
import com.bytedance.android.livesdk.room.api.IRoomLifecycleObserver;
import com.bytedance.android.livesdk.room.data.EndReason;
import com.bytedance.android.livesdk.room.data.EnterExtra;
import com.bytedance.android.livesdk.room.data.RoomError;
import com.bytedance.android.livesdk.utils.IsNotNullOrEmptyKt;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS299S0000000_3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class RoomLocalLifeObserver implements IRoomLifecycleObserver {
    public final Context a;
    public final RoomSession b;
    public final DataCenter c;
    public final Bundle d;
    public final Lazy e;

    @Override // com.bytedance.android.livesdk.room.api.IRoomLifecycleObserver
    public final String businessTypeV2() {
        return "RoomLocalLifeObserver";
    }

    @Override // com.bytedance.android.livesdk.room.api.IRoomLifecycleObserver, com.bytedance.android.logsdk.collect.data.IEnvData
    public final Map<String, Object> getEnvData() {
        return null;
    }

    @Override // com.bytedance.android.livesdk.room.api.IRoomLifecycleObserver, com.bytedance.android.logsdk.collect.data.ITrackData
    public final Map<String, Object> getPropertyParams() {
        return null;
    }

    @Override // com.bytedance.android.livesdk.room.api.IRoomLifecycleObserver, com.bytedance.android.logsdk.collect.data.ITrackData
    public final String getSpm() {
        return null;
    }

    @Override // com.bytedance.android.livesdk.room.api.IRoomLifecycleObserver, com.bytedance.android.logsdk.collect.data.ITrackData
    public final boolean isIgnored() {
        return false;
    }

    @Override // com.bytedance.android.livesdk.room.api.IRoomLifecycleObserver
    public final void onOrientationChangeV2(int i) {
    }

    @Override // com.bytedance.android.livesdk.room.api.IRoomLifecycleObserver
    public final void onRoomBackgroundV2() {
    }

    @Override // com.bytedance.android.livesdk.room.api.IRoomLifecycleObserver
    public final void onRoomExitV2(long j, String userId, boolean z, Room room, RoomError error, EndReason reason) {
        Intrinsics.checkNotNullParameter(userId, "userId");
        Intrinsics.checkNotNullParameter(error, "error");
        Intrinsics.checkNotNullParameter(reason, "reason");
    }

    @Override // com.bytedance.android.livesdk.room.api.IRoomLifecycleObserver
    public final void onRoomPrepareV2() {
    }

    @Override // com.bytedance.android.livesdk.room.api.IRoomLifecycleObserver
    public final void onRoomPreloadV2(Room room) {
        Intrinsics.checkNotNullParameter(room, "room");
    }

    @Override // com.bytedance.android.livesdk.room.api.IRoomLifecycleObserver
    public final void onRoomEnterV2(Room room, EnterExtra enterExtra) {
        FragmentActivity fragmentActivity;
        Intrinsics.checkNotNullParameter(room, "room");
        Intrinsics.checkNotNullParameter(enterExtra, "enterExtra");
        Context context = this.a;
        if ((context instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) context) != null) {
            String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(C18516076x.LIZ(this.b));
            Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
            ((LiveAdViewModel) ViewModelProviders.of(fragmentActivity).get(LiveAdViewModel.class)).Yk1().setValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
            DataCenter dataCenter = this.b.LJI;
            if (dataCenter != null) {
                dataCenter.lambda$put$1("log_enter_params", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
            }
            ((LiveLocalLifeDataViewModel) ViewModelProviders.of(fragmentActivity).get(LiveLocalLifeDataViewModel.class)).fl1(this.b, IsNotNullOrEmptyKt.isNotNullOrEmpty(LiveAdLog.inst().getCreativeId()));
            IHostLiveLocalLife iHostLiveLocalLife = (IHostLiveLocalLife) this.e.getValue();
            if (iHostLiveLocalLife != null) {
                iHostLiveLocalLife.setLiveActivity(fragmentActivity, DataCenterExtensionsKt.LIZ(Long.valueOf(room.getId()), this.c), false);
            }
        }
    }

    public RoomLocalLifeObserver(Context context, RoomSession roomSession, DataCenter dataCenter, Bundle enterArgs) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(roomSession, "roomSession");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        Intrinsics.checkNotNullParameter(enterArgs, "enterArgs");
        this.a = context;
        this.b = roomSession;
        this.c = dataCenter;
        this.d = enterArgs;
        this.e = LazyKt__LazyJVMKt.lazy(AFLambdaS299S0000000_3.get$arr$(157));
        MainThreadPostUtils.LIZIZ(new Runnable() { // from class: X.076u
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                FragmentActivity fragmentActivity;
                IHostLiveLocalLife iHostLiveLocalLife;
                String string;
                String str = "";
                String str2 = (String) this.a.c.get("data_enter_locallife_live_params", "");
                Context context2 = this.a.a;
                if (context2 instanceof FragmentActivity) {
                    fragmentActivity = (FragmentActivity) context2;
                } else {
                    fragmentActivity = null;
                }
                if (IsNotNullOrEmptyKt.isNotNullOrEmpty(str2) && fragmentActivity != null && (iHostLiveLocalLife = (IHostLiveLocalLife) this.a.e.getValue()) != null) {
                    RoomLocalLifeObserver roomLocalLifeObserver = this.a;
                    String strLIZ = DataCenterExtensionsKt.LIZ(Long.valueOf(roomLocalLifeObserver.b.LJIIL), roomLocalLifeObserver.c);
                    RoomLocalLifeObserver roomLocalLifeObserver2 = this.a;
                    long j = roomLocalLifeObserver2.b.LJIIL;
                    Object obj = roomLocalLifeObserver2.d.get("anchor_id");
                    if (obj == null || (string = obj.toString()) == null) {
                        string = "";
                    }
                    String enterMerge = this.a.b.LJFF.getEnterMerge();
                    if (enterMerge == null) {
                        enterMerge = "";
                    }
                    String enterMethod = this.a.b.LJFF.getEnterMethod();
                    if (enterMethod != null) {
                        str = enterMethod;
                    }
                    String enterType = this.a.b.LJFF.getEnterType();
                    Intrinsics.checkNotNullExpressionValue(enterType, "<get-enterType>(...)");
                    Intrinsics.checkNotNull(str2);
                    iHostLiveLocalLife.doExtremeShelfPreload(strLIZ, fragmentActivity, j, string, enterMerge, str, enterType, str2);
                }
            }
        });
    }
}
