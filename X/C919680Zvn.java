package X;

import X.C1634230sWI;
import X.C1637570sbg;
import X.C915080ZoN;
import X.C919540ZvZ;
import X.C919680Zvn;
import X.C919700Zvp;
import X.C919790Zvy;
import X.C945080aal;
import X.InterfaceC918970Zue;
import X.InterfaceC919800Zvz;
import Y.AConsumerS109S0100000_22;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.live.core.monitor.LiveTracingMonitor;
import com.bytedance.android.live.core.setting.LiveInfraSettingKeys;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.livepullstream.api.apm.EnterRoomErrorResult;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.api.IRoomModuleService;
import com.bytedance.android.livesdk.chatroom.detail.BaseRoomFetcher;
import com.bytedance.android.livesdk.chatroom.room.RoomEnterInfo;
import com.bytedance.android.livesdk.message.linker.utils.ModelXCastToKt;
import com.bytedance.android.livesdk.room.data.RoomError;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import io.reactivex.Observable;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS906S0100000_22;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0Zvn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C919680Zvn extends AbstractC919760Zvv {
    public final AbstractC904960ZVj b;

    @Override // X.AbstractC919760Zvv, com.bytedance.android.logsdk.collect.data.ITrackData
    public final String getSpm() {
        return "FetchUserTaskV1";
    }

    @Override // X.AbstractC919760Zvv, com.bytedance.android.logsdk.collect.data.ITrackData
    public final Map<String, Object> getPropertyParams() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("room_id", Long.valueOf(this.b.LJIIL));
        return linkedHashMap;
    }

    public C919680Zvn(AbstractC904960ZVj session) {
        Intrinsics.checkNotNullParameter(session, "session");
        this.b = session;
    }

    @Override // X.AbstractC919760Zvv
    public final void LIZ(Map<String, ? extends Object> extra) throws JSONException {
        BaseRoomFetcher baseRoomFetcherNewRoomFetcher;
        InterfaceC919800Zvz taskGraphV2;
        Boolean boolValueOf;
        Intrinsics.checkNotNullParameter(extra, "extra");
        JSONObject jSONObject = new JSONObject();
        BaseRoomFetcher baseRoomFetcher = null;
        try {
            jSONObject.put("room_id", this.b.LJIIL);
            jSONObject.put("anchor_id", this.b.LJIILJJIL);
            RoomEnterInfo roomEnterInfo = this.b.LJFF;
            if (roomEnterInfo != null) {
                boolValueOf = Boolean.valueOf(roomEnterInfo.getFromNotification());
            } else {
                boolValueOf = null;
            }
            jSONObject.put("from_notification", boolValueOf);
            Object obj = this.b.LIZIZ.get("enter_from_merge");
            Object obj2 = "";
            if (obj == null) {
                obj = "";
            }
            jSONObject.put("enter_from_merge", obj);
            Object obj3 = this.b.LIZIZ.get("enter_method");
            if (obj3 != null) {
                obj2 = obj3;
            }
            jSONObject.put("enter_method", obj2);
            LiveTracingMonitor.LJIIIIZZ("ttlive_enter_room_fetch_user_monitor", LiveTracingMonitor.EventModule.ENTER_ROOM, 0, 0L, jSONObject);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.ch.r.co.ta.fet22", "rta", "java/lang/Exception", ProfileManager.VERSION);
        }
        if (!C280530AsK.LIZIZ(this.b.LJIILJJIL) && (taskGraphV2 = getTaskGraphV2()) != null) {
            RoomError roomError = new RoomError(106);
            roomError.LIZJ = "roomId is 0L";
            taskGraphV2.LIZ(C919700Zvp.class, MapsKt__MapsJVMKt.mapOf(TuplesKt.to("key_error", roomError)));
        }
        final InterfaceC919800Zvz taskGraphV22 = getTaskGraphV2();
        AbstractC904960ZVj abstractC904960ZVj = this.b;
        if (abstractC904960ZVj.LJJIFFI == null) {
            final String str = abstractC904960ZVj.LJJIIZI;
            IRoomModuleService iRoomModuleService = (IRoomModuleService) ServiceManager.getService(IRoomModuleService.class);
            if (iRoomModuleService != null && (baseRoomFetcherNewRoomFetcher = iRoomModuleService.newRoomFetcher(3, new BaseRoomFetcher.FetchListener() { // from class: com.bytedance.android.livesdk.chatroom.room.core.task.FetchUserTaskV1$startFetchUserRoom$1
                @Override // com.bytedance.android.livesdk.chatroom.detail.BaseRoomFetcher.FetchListener
                public final void LIZ(IRoom room) {
                    Intrinsics.checkNotNullParameter(room, "room");
                    C919790Zvy c919790Zvy = C919790Zvy.LIZ;
                    c919790Zvy.logRoomTask(this.LIZ, MapsKt__MapsJVMKt.mapOf(TuplesKt.to("fetched", "success")), str);
                    InterfaceC919800Zvz interfaceC919800Zvz = taskGraphV22;
                    if (interfaceC919800Zvz != null && interfaceC919800Zvz.isDestroyed()) {
                        c919790Zvy.logRoomTask(this.LIZ, MapsKt__MapsJVMKt.mapOf(TuplesKt.to("error_return_status", "task_graph destroyed")), str);
                        return;
                    }
                    if (room.getId() == 0 || !room.isPullUrlValid() || (room.getStatus() == 4 && !room.isMediaRoom())) {
                        InterfaceC919800Zvz interfaceC919800Zvz2 = taskGraphV22;
                        if (interfaceC919800Zvz2 != null) {
                            RoomError roomError2 = new RoomError(203);
                            roomError2.LIZIZ = 203;
                            roomError2.LIZJ = "fetch room by userId failure, errMsg = no room";
                            interfaceC919800Zvz2.LIZ(C919700Zvp.class, MapsKt__MapsJVMKt.mapOf(TuplesKt.to("key_error", roomError2)));
                            return;
                        }
                        return;
                    }
                    this.LIZ.b.LJIILJJIL((Room) ModelXCastToKt.toModel(room));
                    InterfaceC919800Zvz interfaceC919800Zvz3 = taskGraphV22;
                    if (interfaceC919800Zvz3 != null) {
                        interfaceC919800Zvz3.LIZ(EnterRoomTaskV1.class, MapsKt__MapsKt.emptyMap());
                    }
                    C915080ZoN value = LiveInfraSettingKeys.LIVE_BACKEND_TASK_CONFIG.getValue();
                    if (value.LIZJ()) {
                        if (value.LIZLLL() > 0) {
                            Observable observableDelay = Observable.just(Boolean.TRUE).delay(value.LIZLLL(), TimeUnit.MILLISECONDS);
                            C1637570sbg c1637570sbg = RxUtil.LIZ;
                            ((InterfaceC918970Zue) observableDelay.compose(new C945080aal()).as(C1634230sWI.LJFF(this.LIZ.b.LJ()))).LIZ(new AConsumerS109S0100000_22((Function1) new ALambdaS906S0100000_22(taskGraphV22, 177), 63));
                        } else {
                            InterfaceC919800Zvz interfaceC919800Zvz4 = taskGraphV22;
                            if (interfaceC919800Zvz4 != null) {
                                interfaceC919800Zvz4.LIZ(C919540ZvZ.class, MapsKt__MapsKt.emptyMap());
                            }
                        }
                    }
                }

                @Override // com.bytedance.android.livesdk.chatroom.detail.BaseRoomFetcher.FetchListener
                public final void onFetchFailed(int i, String errMsg, String str2) {
                    String str3;
                    Intrinsics.checkNotNullParameter(errMsg, "errMsg");
                    C919790Zvy c919790Zvy = C919790Zvy.LIZ;
                    C919680Zvn c919680Zvn = this.LIZ;
                    Pair[] pairArr = new Pair[4];
                    pairArr[0] = TuplesKt.to("error_return_status", "fetch failed");
                    pairArr[1] = TuplesKt.to("error_code", Integer.valueOf(i));
                    pairArr[2] = TuplesKt.to("error_msg", errMsg);
                    if (str2 == null) {
                        str3 = "";
                    } else {
                        str3 = str2;
                    }
                    pairArr[3] = TuplesKt.to("log_id", str3);
                    c919790Zvy.logRoomTask(c919680Zvn, MapsKt__MapsKt.mapOf(pairArr), str);
                    InterfaceC919800Zvz interfaceC919800Zvz = taskGraphV22;
                    if (interfaceC919800Zvz != null && interfaceC919800Zvz.isDestroyed()) {
                        c919790Zvy.logRoomTask(this.LIZ, MapsKt__MapsJVMKt.mapOf(TuplesKt.to("error_return_status", "task_graph destroyed")), str);
                        return;
                    }
                    MutableLiveData<EnterRoomErrorResult> enterFailed = this.LIZ.b.LJ.getEnterFailed();
                    EnterRoomErrorResult enterRoomErrorResult = new EnterRoomErrorResult();
                    enterRoomErrorResult.setErrorCode(i);
                    enterRoomErrorResult.setErrorDesc(errMsg);
                    if (str2 == null) {
                        str2 = "";
                    }
                    enterRoomErrorResult.setLogId(str2);
                    enterFailed.setValue(enterRoomErrorResult);
                    InterfaceC919800Zvz interfaceC919800Zvz2 = taskGraphV22;
                    if (interfaceC919800Zvz2 != null) {
                        RoomError roomError2 = new RoomError(i);
                        roomError2.LIZIZ = 203;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("fetch room by userId failure, errMsg = ");
                        sb.append(errMsg);
                        String strRelease = StringBuilderCache.release(sb);
                        Intrinsics.checkNotNullParameter(strRelease, "<set-?>");
                        roomError2.LIZJ = strRelease;
                        interfaceC919800Zvz2.LIZ(C919700Zvp.class, MapsKt__MapsJVMKt.mapOf(TuplesKt.to("key_error", roomError2)));
                    }
                }
            }, 0L, this.b.LJIILJJIL)) != null) {
                baseRoomFetcherNewRoomFetcher.start();
                baseRoomFetcher = baseRoomFetcherNewRoomFetcher;
            }
            abstractC904960ZVj.LJJIFFI = baseRoomFetcher;
        }
    }
}
