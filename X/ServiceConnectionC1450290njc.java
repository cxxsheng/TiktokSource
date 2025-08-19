package X;

import Y.AConsumerS117S0100000_30;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.SystemClock;
import android.view.ViewGroup;
import com.bytedance.android.live.base.model.user.UserIdCompat;
import com.bytedance.android.live.broadcast.api.gamepromote.IGameRoomSaveState;
import com.bytedance.android.live.broadcast.api.monitor.game.CoreLinkTrace;
import com.bytedance.android.live.broadcast.bgbroadcast.BgBroadcastServiceImpl;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.monitor.BaseMonitor;
import com.bytedance.android.live.core.monitor.LiveTracingMonitor;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.utils.RoomMessageParams;
import com.bytedance.android.livesdk.widgetdescriptor.loadstrategy.LiveComponentStrategySwitch;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.RoomTag;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.WidgetManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0njc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public class ServiceConnectionC1450290njc implements ServiceConnection {
    public AsyncContext _async_context;
    public final /* synthetic */ C1450730nkK a;

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        boolean zReplay = CallbackContextCarrier.replay(this._async_context);
        try {
            LIZ(iBinder);
        } finally {
            CallbackContextCarrier.restore(zReplay);
        }
    }

    public ServiceConnectionC1450290njc(C1450730nkK c1450730nkK) {
        this.a = c1450730nkK;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) throws JSONException {
        String idStr;
        Room room = this.a.N;
        if (room != null && (idStr = room.getIdStr()) != null) {
            JSONObject jSONObject = new JSONObject();
            C1448770nhA.LJIJI = false;
            BaseMonitor.LJIILJJIL(jSONObject, "room_id", idStr);
            BaseMonitor.LJIILJJIL(jSONObject, "stop_from", "service_disconnect");
            C1448770nhA.LIZ(jSONObject);
            C936910aNa.LJIIJJI("ttlive_anchor_screenshot_track", 1005, null, jSONObject);
        }
        CoreLinkTrace.LJIIIIZZ(LiveMode.SCREEN_RECORD, "game_broadcast_core_trace_service_disconnected");
        C1450730nkK c1450730nkK = this.a;
        c1450730nkK.e = false;
        c1450730nkK.K = null;
        c1450730nkK.s = null;
        ((InterfaceC918970Zue) Observable.just(1).observeOn(AndroidSchedulers.mainThread()).as(C1634230sWI.LIZLLL(this.a))).LIZ(new AConsumerS117S0100000_30(this, 72));
        Runnable runnable = this.a.M;
        if (runnable != null) {
            runnable.run();
        }
    }

    public final void LIZ(IBinder iBinder) throws JSONException, SecurityException {
        String idStr;
        String idStr2;
        String idStr3;
        String idStr4;
        Room room = this.a.N;
        if (room != null && (idStr4 = room.getIdStr()) != null) {
            JSONObject jSONObject = new JSONObject();
            C1448770nhA.LJIJI = true;
            BaseMonitor.LJIILJJIL(jSONObject, "room_id", idStr4);
            BaseMonitor.LJIILIIL(jSONObject, "continue_room", C1448770nhA.LJIILJJIL);
            BaseMonitor.LJIILIIL(jSONObject, "broadcast_times", C1448770nhA.LJIILL);
            long jUptimeMillis = SystemClock.uptimeMillis() - C1448770nhA.LJII;
            C1448770nhA.LIZ(jSONObject);
            C936910aNa.LJIIJ("ttlive_anchor_screenshot_track", 1002, jUptimeMillis, jSONObject);
        }
        Room room2 = this.a.N;
        if (room2 != null && (idStr3 = room2.getIdStr()) != null) {
            JSONObject jSONObject2 = new JSONObject();
            BaseMonitor.LJIILJJIL(jSONObject2, "room_id", idStr3);
            BaseMonitor.LJIILIIL(jSONObject2, "continue_room", C1448580ngr.LJIILL);
            BaseMonitor.LJIILIIL(jSONObject2, "broadcast_times", C1448580ngr.LJIILLIIL);
            LiveTracingMonitor.LJIIIIZZ("ttlive_anchor_gamelive_track", C1448580ngr.LIZ, 1002, SystemClock.uptimeMillis() - C1448580ngr.LJIIIIZZ, jSONObject2);
        }
        ALogger.i("BgBroadcastFragment", "SaveInstance BgBroadcastFragment: onServiceConnected");
        C1450730nkK c1450730nkK = this.a;
        c1450730nkK.e = true;
        if (c1450730nkK.f3348O == null) {
            ALogger.i("BgBroadcastFragment", "SaveInstance BgBroadcastFragment: showInteractionFragment dataCenter == null");
            return;
        }
        if (!c1450730nkK.d) {
            ALogger.i("BgBroadcastFragment", "SaveInstance BgBroadcastFragment: showInteractionFragment !hasStartService");
            return;
        }
        c1450730nkK.K = (AbstractBinderC1450780nkP) iBinder;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SaveInstance BgBroadcastFragment:isLiveFinished");
        sb.append(this.a.K.isLiveFinished());
        ALogger.i("BgBroadcastFragment", StringBuilderCache.release(sb));
        if (this.a.K.isLiveFinished()) {
            ALogger.d("BgBroadcastFragment", "room close onServiceConnected isLiveFinished");
            this.a.OV(false);
        } else {
            C1450730nkK c1450730nkK2 = this.a;
            c1450730nkK2.y = Boolean.FALSE;
            c1450730nkK2.K.setLiveStatusListener(new C1450310nje(this));
            AbstractC1450760nkN abstractC1450760nkN = this.a.W;
            if (abstractC1450760nkN != null && abstractC1450760nkN.LIZ()) {
                C1450730nkK c1450730nkK3 = this.a;
                AbstractC1450760nkN abstractC1450760nkN2 = c1450730nkK3.W;
                if (abstractC1450760nkN2 instanceof C1451990nmM) {
                    c1450730nkK3.K.startStream(abstractC1450760nkN2.LIZLLL());
                }
            }
            C1450730nkK c1450730nkK4 = this.a;
            if (c1450730nkK4.N != null) {
                DataCenter dataCenter = c1450730nkK4.f3348O;
                if (dataCenter != null) {
                    String str = null;
                    if (dataCenter.get("data_message_manager", (String) null) == null) {
                        if (this.a.f3350Y == LiveMode.SCREEN_RECORD) {
                            str = RoomTag.SCREEN_SHOT.roomTag;
                        }
                        RoomMessageParams.Builder builder = new RoomMessageParams.Builder();
                        builder.setRoomId(this.a.N.getId());
                        builder.setAnchor(true);
                        builder.setMedia(false);
                        builder.setRoomTag(str);
                        builder.setWrdsManager(C1461740o25.LJFF(this.a.N.getId(), this.a.getDataContext()));
                        String ownerUserIdString = this.a.N.getOwnerUserIdString();
                        builder.LIZIZ = ownerUserIdString;
                        UserIdCompat.CC.toAwemeUserId(ownerUserIdString);
                        builder.setSupportDispatchControl(LiveComponentStrategySwitch.enableAnchorStrategy());
                        RoomMessageParams roomMessageParamsBuild = builder.build();
                        Context context = this.a.getContext();
                        if (context != null || (context = C442650HHg.LIZ()) != null) {
                            C1DHJ c1dhjLIZ = C1407680mct.LIZ(context, roomMessageParamsBuild);
                            this.a.f3348O.lambda$put$1("data_message_manager", c1dhjLIZ);
                            this.a.getDataContext().LJIIL().LIZLLL(c1dhjLIZ);
                        }
                    }
                }
                ((IGameRoomSaveState) C1566205xx.LIZ.LIZIZ(IGameRoomSaveState.class)).E(this.a.N);
            }
            C1450730nkK c1450730nkK5 = this.a;
            if (c1450730nkK5.isViewValid() && c1450730nkK5.f3348O != null && c1450730nkK5.W != null) {
                C1448770nhA.LJIIIZ = SystemClock.uptimeMillis();
                C1448580ngr.LJIIJ = SystemClock.uptimeMillis();
                c1450730nkK5.f3348O.lambda$put$1("data_room", c1450730nkK5.N);
                RoomContext dataContext = c1450730nkK5.getDataContext();
                dataContext.getRoom().setValue(c1450730nkK5.N);
                if (c1450730nkK5.N.welfareProjectInfo != null) {
                    dataContext.Eo1().setValue(c1450730nkK5.N.welfareProjectInfo);
                }
                C1783506ru c1783506ru = new C1783506ru();
                dataContext.qm1().setValue(c1783506ru);
                C1783606rv c1783606rv = C1783506ru.d;
                Map<String, String> map = c1450730nkK5.N.anchorAbMap;
                c1783606rv.getClass();
                C1783606rv.LIZLLL(c1783506ru, map);
                C0QK2 c0qk2 = c1450730nkK5.Q;
                if (c0qk2 != null) {
                    c0qk2.m0();
                }
                Room room3 = c1450730nkK5.N;
                if (room3 != null && (idStr2 = room3.getIdStr()) != null) {
                    JSONObject jSONObject3 = new JSONObject();
                    BaseMonitor.LJIILJJIL(jSONObject3, "room_id", idStr2);
                    BaseMonitor.LJIILIIL(jSONObject3, "continue_room", C1448770nhA.LJIILJJIL);
                    BaseMonitor.LJIILIIL(jSONObject3, "broadcast_times", C1448770nhA.LJIILL);
                    long jUptimeMillis2 = SystemClock.uptimeMillis();
                    C1448770nhA.LJIIJ = jUptimeMillis2;
                    C936910aNa.LJIIJ("ttlive_anchor_screenshot_track", 1003, jUptimeMillis2 - C1448770nhA.LJIIIZ, jSONObject3);
                    C936910aNa.LJIIJ("ttlive_anchor_screenshot_track", 1004, C1448770nhA.LJIIJ - C1448770nhA.LJI, jSONObject3);
                }
                Room room4 = c1450730nkK5.N;
                if (room4 != null && (idStr = room4.getIdStr()) != null) {
                    JSONObject jSONObject4 = new JSONObject();
                    BaseMonitor.LJIILJJIL(jSONObject4, "room_id", idStr);
                    BaseMonitor.LJIILIIL(jSONObject4, "continue_room", C1448580ngr.LJIILL);
                    BaseMonitor.LJIILIIL(jSONObject4, "broadcast_times", C1448580ngr.LJIILLIIL);
                    long jUptimeMillis3 = SystemClock.uptimeMillis();
                    C1448580ngr.LJIIJJI = jUptimeMillis3;
                    LiveTracingMonitor.EventModule eventModule = C1448580ngr.LIZ;
                    LiveTracingMonitor.LJIIIIZZ("ttlive_anchor_gamelive_track", eventModule, 1003, jUptimeMillis3 - C1448580ngr.LJIIJ, jSONObject4);
                    LiveTracingMonitor.LJIIIIZZ("ttlive_anchor_gamelive_track", eventModule, 1004, C1448580ngr.LJIIJJI - C1448580ngr.LJII, jSONObject4);
                }
            }
        }
        C1450730nkK c1450730nkK6 = this.a;
        AbstractBinderC1450780nkP abstractBinderC1450780nkP = c1450730nkK6.K;
        if (abstractBinderC1450780nkP instanceof BgBroadcastServiceImpl) {
            ((BgBroadcastServiceImpl) abstractBinderC1450780nkP).setLiveStreamCallback(c1450730nkK6);
            ((BgBroadcastServiceImpl) this.a.K).setOnLiveStreamReadyCallback(new Runnable() { // from class: X.0njd
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C1450730nkK c1450730nkK7 = this.a.a;
                    c1450730nkK7.s = ((BgBroadcastServiceImpl) c1450730nkK7.K).getLiveStream();
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("load capture widget, liveStream = ");
                    sb2.append(this.a.a.s);
                    ALogger.i("BgBroadcastFragment", StringBuilderCache.release(sb2));
                    C1450730nkK c1450730nkK8 = this.a.a;
                    if (c1450730nkK8.s == null) {
                        return;
                    }
                    c1450730nkK8.r = new C638140Otl(c1450730nkK8.s);
                    C1450730nkK c1450730nkK9 = this.a.a;
                    WidgetManager widgetManagerOf = WidgetManager.of(c1450730nkK9, c1450730nkK9.getView());
                    widgetManagerOf.setDataCenter(this.a.a.f3348O);
                    widgetManagerOf.load((ViewGroup) this.a.a.getView(), this.a.a.r, !C672390QIw.LIZ.getValue().booleanValue());
                    Runnable runnable = this.a.a.L;
                    if (runnable != null) {
                        runnable.run();
                    }
                }
            });
        }
        CoreLinkTrace.LJIIIIZZ(LiveMode.SCREEN_RECORD, "game_broadcast_core_trace_service_connected");
        C1450730nkK c1450730nkK7 = this.a;
        Intent intent = c1450730nkK7.f3349X;
        if (intent != null) {
            c1450730nkK7.JV(intent, "service");
        }
        C1450730nkK c1450730nkK8 = this.a;
        c1450730nkK8.K.setInterceptor(c1450730nkK8.v);
    }
}
