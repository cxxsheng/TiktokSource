package com.bytedance.android.livesdk.chatroom.room.engine;

import X.C279740Ar3;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.bytedance.android.livesdk.room.api.IRoomLifecycleObserver;
import com.bytedance.android.livesdk.room.data.EndReason;
import com.bytedance.android.livesdk.room.data.EnterExtra;
import com.bytedance.android.livesdk.room.data.RoomError;
import com.bytedance.android.livesdkapi.depend.live.LiveRoomState;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.room.core.IRoomLogService;
import com.bytedance.android.logsdk.collect.data.ITrackData;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS141S0400000_22;
import kotlin.jvm.internal.ALambdaS166S0101000_22;
import kotlin.jvm.internal.ALambdaS547S0200000_22;
import kotlin.jvm.internal.ALambdaS853S0100000_22;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes16.dex */
public final class RoomEngine$lifecycleObserver$1 implements IRoomLifecycleObserver, ITrackData, ByteXGenericLifecycleObserver {
    public final /* synthetic */ RoomEngine a;

    @Override // com.bytedance.android.livesdk.room.api.IRoomLifecycleObserver
    public final String businessTypeV2() {
        return "default";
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
        return "a100.b8000.a2000";
    }

    @Override // com.bytedance.android.livesdk.room.api.IRoomLifecycleObserver, com.bytedance.android.logsdk.collect.data.ITrackData
    public final boolean isIgnored() {
        return false;
    }

    @Override // com.bytedance.android.livesdk.room.api.IRoomLifecycleObserver
    public final void onRoomBackgroundV2() {
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_PAUSE) {
            onPause();
        }
    }

    @Override // com.bytedance.android.livesdk.room.api.IRoomLifecycleObserver
    public final void onRoomPrepareV2() {
        this.a.getSession().LIZJ.logCore(this, "lifecycle prepare", 1, null, null);
        for (IRoomLifecycleObserver iRoomLifecycleObserver : this.a.observers) {
            LIZ(iRoomLifecycleObserver, new ALambdaS853S0100000_22(iRoomLifecycleObserver, 366));
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_PAUSE)
    public final void onPause() {
        if (!Intrinsics.areEqual(this.a.getSession().LJ.LIZJ.getValue(), Boolean.TRUE) && !C279740Ar3.LIZ(this.a.getSession().LIZIZ(), LiveRoomState.IDLE, LiveRoomState.INITIALIZED)) {
            IRoomLogService iRoomLogService = this.a.getSession().LIZJ;
            if (iRoomLogService != null) {
                iRoomLogService.logCore(this, "lifecycle pause", 1, null, null);
            }
            for (IRoomLifecycleObserver iRoomLifecycleObserver : this.a.observers) {
                LIZ(iRoomLifecycleObserver, new ALambdaS853S0100000_22(iRoomLifecycleObserver, 365));
            }
        }
    }

    public RoomEngine$lifecycleObserver$1(RoomEngine roomEngine) {
        Lifecycle lifecycle;
        this.a = roomEngine;
        Fragment fragmentInvoke = roomEngine.getSession().LJJIJL.invoke();
        if (fragmentInvoke != null && (lifecycle = fragmentInvoke.getLifecycle()) != null) {
            lifecycle.addObserver(this);
        }
    }

    @Override // com.bytedance.android.livesdk.room.api.IRoomLifecycleObserver
    public final void onOrientationChangeV2(int i) {
        IRoomLogService iRoomLogService = this.a.getSession().LIZJ;
        if (iRoomLogService != null) {
            iRoomLogService.logCore(this, "lifecycle orientation change", 1, null, null);
        }
        for (IRoomLifecycleObserver iRoomLifecycleObserver : this.a.observers) {
            LIZ(iRoomLifecycleObserver, new ALambdaS166S0101000_22(iRoomLifecycleObserver, i, 3));
        }
    }

    @Override // com.bytedance.android.livesdk.room.api.IRoomLifecycleObserver
    public final void onRoomPreloadV2(Room room) {
        Intrinsics.checkNotNullParameter(room, "room");
        IRoomLogService iRoomLogService = this.a.getSession().LIZJ;
        if (iRoomLogService != null) {
            iRoomLogService.logCore(this, "lifecycle preload", 1, null, null);
        }
        for (IRoomLifecycleObserver iRoomLifecycleObserver : this.a.observers) {
            LIZ(iRoomLifecycleObserver, new ALambdaS547S0200000_22(iRoomLifecycleObserver, room, 93));
        }
    }

    public final void LIZ(IRoomLifecycleObserver iRoomLifecycleObserver, Function0<Unit> function0) {
        try {
            function0.invoke();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.ch.r.eng.RoomEngine$lifecycleObserver$1", "safeCall", "java/lang/Exception", ProfileManager.VERSION);
            IRoomLogService iRoomLogService = this.a.getSession().LIZJ;
            if (iRoomLogService != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("lifecycle observer ");
                sb.append(iRoomLifecycleObserver.getClass().getName());
                sb.append(" error");
                iRoomLogService.logCore(this, StringBuilderCache.release(sb), 2, e, null);
            }
        }
    }

    @Override // com.bytedance.android.livesdk.room.api.IRoomLifecycleObserver
    public final void onRoomEnterV2(Room room, EnterExtra enterExtra) {
        Intrinsics.checkNotNullParameter(room, "room");
        Intrinsics.checkNotNullParameter(enterExtra, "enterExtra");
        IRoomLogService iRoomLogService = this.a.getSession().LIZJ;
        if (iRoomLogService != null) {
            iRoomLogService.logCore(this, "lifecycle enter", 1, null, null);
        }
        RoomEngine roomEngine = this.a;
        for (IRoomLifecycleObserver iRoomLifecycleObserver : roomEngine.observers) {
            LIZ(iRoomLifecycleObserver, new ALambdaS141S0400000_22(roomEngine, iRoomLifecycleObserver, room, enterExtra, 27));
        }
    }

    @Override // com.bytedance.android.livesdk.room.api.IRoomLifecycleObserver
    public final void onRoomExitV2(final long j, final String userId, final boolean z, final Room room, final RoomError error, final EndReason reason) throws JSONException {
        Intrinsics.checkNotNullParameter(userId, "userId");
        Intrinsics.checkNotNullParameter(error, "error");
        Intrinsics.checkNotNullParameter(reason, "reason");
        IRoomLogService iRoomLogService = this.a.getSession().LIZJ;
        if (iRoomLogService != null) {
            iRoomLogService.logCore(this, "lifecycle exit", 1, null, null);
        }
        for (final IRoomLifecycleObserver iRoomLifecycleObserver : this.a.observers) {
            LIZ(iRoomLifecycleObserver, new Function0<Unit>() { // from class: com.bytedance.android.livesdk.chatroom.room.engine.RoomEngine$lifecycleObserver$1$onRoomExitV2$1$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    iRoomLifecycleObserver.onRoomExitV2(j, userId, z, room, error, reason);
                    return Unit.INSTANCE;
                }
            });
        }
        this.a.mCostMonitor.LIZ("ttlive_room_observer_schedule_apm");
    }
}
