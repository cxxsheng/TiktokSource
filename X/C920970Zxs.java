package X;

import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.base.model.user.UserAttr;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.uikit.base.LiveFlavorUtils;
import com.bytedance.android.livesdk.chatroom.newcontainer.business.common.logger.absevent.AbsLiveRoomLoggerEvent;
import com.bytedance.android.livesdk.chatroom.room.RoomSession;
import com.bytedance.android.livesdk.chatroom.utils.VrUtils;
import com.bytedance.android.livesdk.log.ILiveLogger;
import com.bytedance.android.livesdk.log.model.LiveAdLog;
import com.bytedance.android.livesdk.log.model.LiveSearchLog;
import com.bytedance.android.livesdk.log.model.LiveShareLog;
import com.bytedance.android.livesdk.record.admin.AdminRecordManager;
import com.bytedance.android.livesdk.vscore_api.paid.PaidSceneEnum;
import com.bytedance.android.livesdk.vscore_api.paidlive.PaidSceneState;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Zxs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C920970Zxs extends AbsLiveRoomLoggerEvent {
    public final TransmitHandler LIZLLL;
    public boolean LJ;
    public boolean LJFF;
    public boolean LJI;
    public final RunnableC920950Zxq LJII;

    @Override // com.bytedance.android.livesdk.chatroom.newcontainer.business.common.logger.absevent.AbsLiveRoomLoggerEvent
    public final void LJIIIZ() {
        this.LIZLLL.post(this.LJII);
    }

    @Override // com.bytedance.android.livesdk.chatroom.newcontainer.business.common.logger.absevent.AbsLiveRoomLoggerEvent
    public final void LJIIJJI() {
        QmiHandler.removeCallbacksAndMessages2(this.LIZLLL, null);
    }

    @Override // com.bytedance.android.livesdk.chatroom.newcontainer.business.common.logger.absevent.AbsLiveRoomLoggerEvent
    public final void LJIIIIZZ() {
        this.LJ = true;
        QmiHandler.removeCallbacksAndMessages2(this.LIZLLL, null);
    }

    @Override // com.bytedance.android.livesdk.chatroom.newcontainer.business.common.logger.absevent.AbsLiveRoomLoggerEvent
    public final void LJIIJ() {
        this.LJFF = true;
        this.LIZLLL.post(this.LJII);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v5, types: [X.0Zxq] */
    public C920970Zxs(final C920930Zxo liveRoomLoggerV2, RoomSession session) {
        super(liveRoomLoggerV2, session);
        Intrinsics.checkNotNullParameter(liveRoomLoggerV2, "liveRoomLoggerV2");
        Intrinsics.checkNotNullParameter(session, "session");
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "LivesdkOneMinEvent_<init>_mHandler");
        this.LIZLLL = transmitHandler;
        this.LJFF = true;
        this.LJII = new Runnable() { // from class: X.0Zxq
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                long duration;
                String str;
                boolean zBooleanValue;
                Room room;
                User user;
                UserAttr userAttr;
                Boolean bool;
                PaidSceneState value;
                C920970Zxs c920970Zxs = this.a;
                if (!c920970Zxs.LJ && !c920970Zxs.LJI) {
                    duration = 60000;
                } else {
                    duration = 60000 - (liveRoomLoggerV2.getDuration() % 60000);
                    C920970Zxs c920970Zxs2 = this.a;
                    if (c920970Zxs2.LJ) {
                        c920970Zxs2.LJ = false;
                    }
                    if (c920970Zxs2.LJI) {
                        c920970Zxs2.LJI = false;
                    }
                }
                this.a.LIZLLL.postDelayed(this, duration);
                C920970Zxs c920970Zxs3 = this.a;
                if (!c920970Zxs3.LJFF && duration == 60000) {
                    InterfaceC1162204Zt<PaidSceneState> interfaceC1162204ZtNg = C07NN.LIZLLL(c920970Zxs3.LIZIZ.LJI).ng(PaidSceneEnum.ALL);
                    if (interfaceC1162204ZtNg != null && (value = interfaceC1162204ZtNg.getValue()) != null && value.isTempWatchEnd()) {
                        return;
                    }
                    HashMap map = new HashMap();
                    if (this.a.LJ()) {
                        str = "thirdparty";
                    } else {
                        str = "general";
                    }
                    map.put("streaming_type", str);
                    map.put("growth_deepevent", ProfileManager.VERSION);
                    map.put("is_vr_machine", VrUtils.LJIIJJI(this.a.LIZIZ.LJI));
                    C921040Zxz.LIZ("search_id", this.a.LIZIZ().getString("search_id", ""), map);
                    C921040Zxz.LIZ("search_result_id", this.a.LIZIZ().getString("extra_search_result_id", ""), map);
                    C921040Zxz.LIZ("list_item_id", this.a.LIZIZ().getString("list_item_id", ""), map);
                    C921040Zxz.LIZ("vs_session_id", this.a.LIZIZ().getString("vs_session_id", ""), map);
                    C921040Zxz.LIZ("bar_type", this.a.LIZIZ().getString("bar_type"), map);
                    C921040Zxz.LIZ("is_ecom", this.a.LIZIZ().getString("is_ecom", ""), map);
                    DataCenter dataCenter = AdminRecordManager.LIZLLL.get();
                    if (dataCenter != null && (bool = (Boolean) dataCenter.get("data_is_anchor", (String) Boolean.FALSE)) != null) {
                        zBooleanValue = bool.booleanValue();
                    } else {
                        zBooleanValue = true;
                    }
                    if (zBooleanValue) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("userWatchLiveOneMinute isAnchor : ");
                        sb.append(zBooleanValue);
                        ALogger.d("AdminRecordManager", StringBuilderCache.release(sb));
                    } else {
                        DataCenter dataCenter2 = AdminRecordManager.LIZLLL.get();
                        if (dataCenter2 != null && (room = (Room) dataCenter2.get("data_room", (String) null)) != null) {
                            if (C1952607e5.LJFF(room, zBooleanValue) && LiveFlavorUtils.isDouyin) {
                                AdminRecordManager adminRecordManager = AdminRecordManager.LIZ;
                                DataCenter dataCenter3 = AdminRecordManager.LIZLLL.get();
                                adminRecordManager.getClass();
                                if (dataCenter3 != null && (user = (User) dataCenter3.get("data_user_in_room", (String) null)) != null && (userAttr = user.getUserAttr()) != null && userAttr.isAdmin()) {
                                    AdminRecordManager.LJIIJ();
                                }
                            } else {
                                ALogger.d("AdminRecordManager", "userWatchLiveOneMinute record function need enable");
                            }
                        }
                    }
                    ILiveLogger iLiveLoggerLIZLLL = C2359291HGy.LIZLLL();
                    C274780Aj3 c274780Aj3 = new C274780Aj3();
                    c274780Aj3.LIZ = "live_view";
                    c274780Aj3.LIZIZ = "live_detail";
                    LiveSearchLog liveSearchLog = new LiveSearchLog();
                    liveSearchLog.setRoomId(this.a.LIZIZ.LJIIL);
                    iLiveLoggerLIZLLL.sendLog("livesdk_watch_onemin", map, LiveShareLog.class, c274780Aj3, Room.class, liveSearchLog, LiveAdLog.inst());
                    C921280ZyN.LIZ(2);
                    return;
                }
                c920970Zxs3.LJFF = false;
            }
        };
    }
}
