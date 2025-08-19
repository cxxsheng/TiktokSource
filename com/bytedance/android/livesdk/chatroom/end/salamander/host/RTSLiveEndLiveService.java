package com.bytedance.android.livesdk.chatroom.end.salamander.host;

import X.C04OO;
import X.C0BJA;
import X.C1423605ax;
import X.C1627510sLS;
import X.C1807506vm;
import X.C183P;
import X.C1IE6;
import X.C21059017Mj;
import X.C21059117Mk;
import X.C21059217Ml;
import X.C21059317Mm;
import X.C21059417Mn;
import X.C21059517Mo;
import X.C21059617Mp;
import X.C21059717Mq;
import X.C273120AgN;
import X.C274780Aj3;
import X.C276910AmU;
import X.C284030Axy;
import X.C919980ZwH;
import X.C940820aTt;
import X.C946840adb;
import X.C947000adr;
import X.C947200aeB;
import X.C947520aeh;
import X.InterfaceC1807706vo;
import X.InterfaceC944200aZL;
import X.InterfaceC947260aeH;
import Y.AConsumerS109S0100000_22;
import Y.AConsumerS143S0300000_22;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.core.app.NotificationManagerCompat;
import androidx.core.os.BundleKt;
import androidx.lifecycle.Observer;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.exception.ApiServerException;
import com.bytedance.android.live.base.model.moreliveentrance.LiveTabForceRefreshStyle;
import com.bytedance.android.live.base.model.user.IUser;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.commonui.ENABLE_PREVIEW_RECOMMEND_DRAW;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.liveinteract.api.utils.LiveSeiUtil;
import com.bytedance.android.live.room.IMiddlewareMicRoomService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.business.IMiddlewareHostBusiness;
import com.bytedance.android.livesdk.chatroom.RoomBundleUtilsKt;
import com.bytedance.android.livesdk.chatroom.api.AppointmentApi;
import com.bytedance.android.livesdk.chatroom.event.LiveEvent;
import com.bytedance.android.livesdk.chatroom.model.EndingPageAnchorInfo;
import com.bytedance.android.livesdk.chatroom.model.LiveEndInfo;
import com.bytedance.android.livesdk.live.provider.EntryInfoContainer;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdk.log.Mob;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.schema.interfaces.IBaseLiveActionHandler;
import com.bytedance.android.livesdk.utils.DouPlusUtil;
import com.bytedance.android.livesdk.utils.LiveAdTrackUtil;
import com.bytedance.android.livesdk.utils.LiveRoomEventParamUtils;
import com.bytedance.android.livesdkapi.business.ILiveDouPlusService;
import com.bytedance.android.livesdkapi.depend.model.live.OfficialChannelInfo;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.follow.IFollowPair;
import com.bytedance.android.livesdkapi.service.ILiveService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.KVData;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.miniapp_api.MicroConstants;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.MapsKt___MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS320S0000000_22;
import kotlin.jvm.internal.ALambdaS853S0100000_22;
import kotlin.jvm.internal.ALambdaS886S0100000_2;
import kotlin.jvm.internal.ALambdaS888S0100000_4;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes16.dex */
public final class RTSLiveEndLiveService implements InterfaceC947260aeH {
    public final DataCenter LIZ;
    public final CompositeDisposable LIZIZ;
    public final Context LIZJ;
    public final C947000adr LIZLLL;
    public final LinkedList<C940820aTt> LJ;
    public Bundle LJFF;
    public final List<String> LJI;
    public final List<Observer<KVData>> LJII;
    public Long LJIIIIZZ;
    public Function1<? super Long, Unit> LJIIIZ;
    public final List<Function0<Unit>> LJIIJ;
    public Function0<Unit> LJIIJJI;
    public Function0<Unit> LJIIL;
    public Function0<Unit> LJIILIIL;

    @Override // X.InterfaceC947260aeH
    public final void LJIIIZ(Function1<? super String, Unit> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
    }

    @Override // X.InterfaceC947260aeH
    public final ArrayList<String> LJIILJJIL(ArrayList<String> hideViews) {
        Intrinsics.checkNotNullParameter(hideViews, "hideViews");
        return hideViews;
    }

    @Override // X.InterfaceC947260aeH
    public final void LJIJI(Function1<? super Long, Unit> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
    }

    @Override // X.InterfaceC947260aeH
    public final C947000adr LJ() {
        return this.LIZLLL;
    }

    @Override // X.InterfaceC947260aeH
    public final int LJIILIIL() {
        int i;
        Bundle bundle = this.LJFF;
        if (bundle != null && (i = bundle.getInt("current_room_position", -1)) > 0) {
            return i;
        }
        return 0;
    }

    @Override // X.InterfaceC947260aeH
    public final void LJJ() {
        DataCenter dataCenter = this.LIZ;
        if (dataCenter != null) {
            dataCenter.lambda$put$1("cmd_live_end_countdown_to_next_room", Boolean.TRUE);
        }
    }

    public final void LJJIFFI() {
        List<Observer<KVData>> list = this.LJII;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        Iterator<Observer<KVData>> it = list.iterator();
        while (true) {
            DataCenter dataCenter = null;
            if (it.hasNext()) {
                Observer<KVData> next = it.next();
                DataCenter dataCenter2 = this.LIZ;
                if (dataCenter2 != null) {
                    dataCenter2.removeObserver(next);
                    dataCenter = dataCenter2;
                }
                arrayList.add(dataCenter);
            } else {
                this.LJIIIZ = null;
                LIZ(AFLambdaS320S0000000_22.get$arr$(430));
                LJII(AFLambdaS320S0000000_22.get$arr$(431));
                AFLambdaS320S0000000_22 aFLambdaS320S0000000_22 = AFLambdaS320S0000000_22.get$arr$(432);
                Intrinsics.checkNotNullParameter(aFLambdaS320S0000000_22, "<set-?>");
                this.LJIILIIL = aFLambdaS320S0000000_22;
                ((ArrayList) this.LJIIJ).clear();
                return;
            }
        }
    }

    @Override // X.InterfaceC947260aeH
    public final void LIZ(Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(function0, "<set-?>");
        this.LJIIJJI = function0;
    }

    @Override // X.InterfaceC947260aeH
    public final void LJII(Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(function0, "<set-?>");
        this.LJIIL = function0;
    }

    @Override // X.InterfaceC947260aeH
    public final void LIZJ(Function0<Unit> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        ((ArrayList) this.LJIIJ).add(callback);
    }

    @Override // X.InterfaceC947260aeH
    public final void LIZLLL(Function1<? super Boolean, Unit> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        DataCenter dataCenter = this.LIZ;
        if (dataCenter != null) {
            dataCenter.observe("cmd_live_end_fragment_visible", new C21059417Mn(callback));
        }
        ((ArrayList) this.LJII).add(new C21059517Mo(callback));
    }

    @Override // X.InterfaceC947260aeH
    public final void LJIILL(Function1<? super Boolean, Unit> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        DataCenter dataCenter = this.LIZ;
        if (dataCenter != null) {
            dataCenter.observe("data_is_refresh", new C21059017Mj(callback));
        }
        ((ArrayList) this.LJII).add(new C21059117Mk(callback));
    }

    @Override // X.InterfaceC947260aeH
    public final void LJIIZILJ(Function1<? super C947200aeB, Unit> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        DataCenter dataCenter = this.LIZ;
        if (dataCenter != null) {
            dataCenter.observe("data_live_end_info", new C21059617Mp(callback));
        }
        ((ArrayList) this.LJII).add(new C21059717Mq(callback));
    }

    @Override // X.InterfaceC947260aeH
    public final void LJIJJ(Function1<? super Boolean, Unit> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        DataCenter dataCenter = this.LIZ;
        if (dataCenter != null) {
            dataCenter.observe("data_is_scroll", new C21059217Ml(callback));
        }
        ((ArrayList) this.LJII).add(new C21059317Mm(callback));
    }

    @Override // X.InterfaceC947260aeH
    public final void LJIIL(Function0<Unit> callback) {
        C04OO c04oo;
        Intrinsics.checkNotNullParameter(callback, "callback");
        DataCenter dataCenter = this.LIZ;
        if (dataCenter != null && (c04oo = (C04OO) dataCenter.get("data_room_action", (String) null)) != null && c04oo.LIZ()) {
            return;
        }
        RxBus.LIZJ().LIZ(new LiveEvent(5));
        callback.invoke();
    }

    @Override // X.InterfaceC947260aeH
    public final C947520aeh LJIIJJI(Room room) throws NumberFormatException {
        int i;
        long j;
        String str;
        String str2;
        Intrinsics.checkNotNullParameter(room, "room");
        boolean zLIZIZ = C284030Axy.LIZIZ(true);
        String strLIZ = C284030Axy.LIZ(room);
        if (!C284030Axy.LIZ.isEmpty() && (str2 = C284030Axy.LIZ.get("play_numbers")) != null) {
            i = Integer.parseInt(str2);
        } else {
            i = 1;
        }
        if (!C284030Axy.LIZ.isEmpty() && (str = C284030Axy.LIZ.get("delay_time")) != null) {
            j = Long.parseLong(str);
        } else {
            j = 2000;
        }
        return new C947520aeh(zLIZIZ, strLIZ, i, j);
    }

    @Override // X.InterfaceC947260aeH
    public final boolean LJIJJLI(Object sei) {
        Object obj;
        String strOptString;
        Intrinsics.checkNotNullParameter(sei, "sei");
        try {
            Object obj2 = ((HashMap) sei).get("detail");
            if (obj2 != null && (obj = ((HashMap) obj2).get("sei")) != null) {
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.String");
                String str = (String) obj;
                if (TextUtils.isEmpty(str)) {
                    return true;
                }
                JSONObject rawSeiJsonObject = LiveSeiUtil.INSTANCE.getRawSeiJsonObject(str);
                if (!TextUtils.isEmpty(rawSeiJsonObject.optString("stream_type"))) {
                    return true;
                }
                String strOptString2 = rawSeiJsonObject.optString("app_data");
                if (strOptString2 != null && (!TextUtils.isEmpty(strOptString2)) && (strOptString = new JSONObject(strOptString2).optString(MicroConstants.Key.VERSION)) != null) {
                    if (!this.LJI.contains(strOptString)) {
                        return true;
                    }
                }
            }
            return false;
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.ch.end.sal1.hos.RTSLiveEndLiveService", "shouldShieldStreamType", "org/json/JSONException", ProfileManager.VERSION);
            return true;
        }
    }

    public final void LJJI(Room room, boolean z) {
        Long lValueOf;
        long jLongValue;
        long jLongValue2;
        Intrinsics.checkNotNullParameter(room, "room");
        ILiveService iLiveService = (ILiveService) ServiceManager.getService(ILiveService.class);
        if (iLiveService != null) {
            Long l = this.LJIIIIZZ;
            if (l != null) {
                jLongValue2 = l.longValue();
            } else {
                jLongValue2 = 0;
            }
            lValueOf = Long.valueOf(iLiveService.getNotificationOppositeValue(jLongValue2));
        } else {
            lValueOf = null;
        }
        ILiveService iLiveService2 = (ILiveService) ServiceManager.getService(ILiveService.class);
        if (iLiveService2 != null) {
            Context context = this.LIZJ;
            String anchorId = room.getAnchorId();
            if (lValueOf != null) {
                jLongValue = lValueOf.longValue();
            } else {
                jLongValue = 1;
            }
            iLiveService2.notificationSettingModify(context, anchorId, jLongValue, "others_homepage", new InterfaceC944200aZL() { // from class: X.0aTr
                @Override // X.InterfaceC944200aZL
                public final void onFailure() {
                }

                @Override // X.InterfaceC944200aZL
                public final void onSuccess(String anchorId2, long j) {
                    Intrinsics.checkNotNullParameter(anchorId2, "anchorId");
                    this.LIZ.LJIIIIZZ = Long.valueOf(j);
                    Function1<? super Long, Unit> function1 = this.LIZ.LJIIIZ;
                    if (function1 != null) {
                        function1.invoke(Long.valueOf(j));
                    }
                }
            }, z);
        }
    }

    @Override // X.InterfaceC947260aeH
    public final boolean LIZIZ(LiveEndInfo liveEndInfo, String roomId, int i) {
        Room room;
        Intrinsics.checkNotNullParameter(liveEndInfo, "liveEndInfo");
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        C1627510sLS c1627510sLSLJFF = C183P.LJFF("LiveEndTabGuideManager");
        String idStr = null;
        if (!(c1627510sLSLJFF instanceof C0BJA)) {
            c1627510sLSLJFF = null;
        }
        C0BJA c0bja = (C0BJA) c1627510sLSLJFF;
        if (c0bja != null) {
            EndingPageAnchorInfo anchorInfo = liveEndInfo.getAnchorInfo();
            if (anchorInfo != null && (room = anchorInfo.getRoom()) != null) {
                idStr = room.getIdStr();
            }
            if (c0bja.Zk1(liveEndInfo, idStr, i)) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // X.InterfaceC947260aeH
    public final void LJIIJ(Context context, Map urlParams, Map enterParams) {
        Intrinsics.checkNotNullParameter(urlParams, "urlParams");
        Intrinsics.checkNotNullParameter(enterParams, "enterParams");
        IMiddlewareHostBusiness iMiddlewareHostBusiness = (IMiddlewareHostBusiness) ServiceManager.LJIIJ(IMiddlewareHostBusiness.class);
        Pair[] pairArr = (Pair[]) MapsKt___MapsKt.toList(enterParams).toArray(new Pair[0]);
        iMiddlewareHostBusiness.enterLiveChannel(context, urlParams, "live_end", BundleKt.bundleOf((Pair[]) Arrays.copyOf(pairArr, pairArr.length)), true, true, LiveTabForceRefreshStyle.REFRESH_FULL);
    }

    @Override // X.InterfaceC947260aeH
    public final void LJFF(long j, Function0<Unit> onSuccess, Function0<Unit> onFail) {
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        Intrinsics.checkNotNullParameter(onFail, "onFail");
        ((AppointmentApi) C919980ZwH.LIZ().getService(AppointmentApi.class)).cancelAppointment(j).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS109S0100000_22((Function1) new ALambdaS886S0100000_2(onSuccess, (Function0<Unit>) 66), 55), new AConsumerS109S0100000_22((Function1) new ALambdaS888S0100000_4(onFail, (Function0<Unit>) 38), 55));
    }

    @Override // X.InterfaceC947260aeH
    public final void LJI(long j, Function0<Unit> onSuccess, Function0<Unit> onFail) {
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        Intrinsics.checkNotNullParameter(onFail, "onFail");
        ((AppointmentApi) C919980ZwH.LIZ().getService(AppointmentApi.class)).makeAppointment(j).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS109S0100000_22((Function1) new ALambdaS886S0100000_2(onSuccess, (Function0<Unit>) 67), 55), new AConsumerS109S0100000_22((Function1) new ALambdaS888S0100000_4(onFail, (Function0<Unit>) 39), 55));
    }

    @Override // X.InterfaceC947260aeH
    public final void LJIIIIZZ(String userIdStr, Room room, User user, Function1<? super Boolean, Unit> callback) {
        Intrinsics.checkNotNullParameter(userIdStr, "userIdStr");
        Intrinsics.checkNotNullParameter(room, "room");
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.LIZIZ.add(C1423605ax.LIZIZ().followStateChanged(userIdStr).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS143S0300000_22(room, user, callback, 1), RxUtil.LIZIZ));
    }

    @Override // X.InterfaceC947260aeH
    public final void LJIL(Room room, long j, boolean z, Function1 onSuccess) {
        String nickName;
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        if (room != null && this.LIZJ != null) {
            this.LJIIIIZZ = Long.valueOf(j);
            this.LJIIIZ = onSuccess;
            if (!NotificationManagerCompat.from(this.LIZJ).areNotificationsEnabled() && C946840adb.LIZ() && !z) {
                HashMap map = new HashMap();
                map.put("event_page", "live_end");
                IUser iUserAuthor = room.author();
                if (iUserAuthor != null) {
                    nickName = iUserAuthor.getNickName();
                } else {
                    nickName = null;
                }
                map.put("event_author_name", nickName);
                map.put("event_author_id", room.getAnchorId());
                MiddlewareLiveLogger.inst().sendLog("live_start_notice", map, Room.class, new C274780Aj3());
                this.LJ.add(new C940820aTt(room));
                return;
            }
            LJJI(room, true);
        }
    }

    @Override // X.InterfaceC947260aeH
    public final void LJIJ(String userIdStr, Room room, final Function1<? super Boolean, Unit> onSuccess, final Function1<? super String, Unit> onFail) throws JSONException {
        String idString;
        Intrinsics.checkNotNullParameter(userIdStr, "userIdStr");
        Intrinsics.checkNotNullParameter(room, "room");
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        Intrinsics.checkNotNullParameter(onFail, "onFail");
        new C1807506vm().LIZ(this.LIZJ, userIdStr, room, new InterfaceC1807706vo() { // from class: X.0aTq
            @Override // X.InterfaceC1807706vo
            public final void Te(IFollowPair iFollowPair) {
                onSuccess.invoke(Boolean.TRUE);
            }

            @Override // X.InterfaceC1807706vo
            public final void a6(Throwable th) {
                String string;
                Context context = this.LIZJ;
                String str = "";
                if (context == null || (string = context.getString(R.string.__res_0x7f11a152)) == null) {
                    string = "";
                }
                if (th instanceof ApiServerException) {
                    String prompt = ((ApiServerException) th).getPrompt();
                    if (prompt != null) {
                        str = prompt;
                    }
                    string = str;
                }
                onFail.invoke(string);
            }
        });
        String idString2 = null;
        if (DouPlusUtil.LIZJ(this.LIZ) && room.authorFlex() != null) {
            JSONObject jSONObject = new JSONObject();
            try {
                IUser iUserAuthor = room.author();
                if (iUserAuthor != null) {
                    idString = iUserAuthor.getIdString();
                } else {
                    idString = null;
                }
                jSONObject.put("anchor_id", idString);
                jSONObject.put("room_id", String.valueOf(room.getId()));
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.ch.end.sal1.hos.RTSLiveEndLiveService", "followAnchorInfo", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
            LiveRoomEventParamUtils.handleLiveAdExtraData(jSONObject);
            ILiveDouPlusService iLiveDouPlusService = (ILiveDouPlusService) ServiceManager.LJIIJ(ILiveDouPlusService.class);
            Mob.Extra extraObtain = Mob.Extra.obtain();
            extraObtain.putAdExtra(jSONObject);
            extraObtain.putAll(DouPlusUtil.LJ(this.LIZ));
            iLiveDouPlusService.logEvent(true, "live_ad", "follow", extraObtain.map());
        }
        if (DouPlusUtil.LIZLLL(this.LIZ) && room.authorFlex() != null) {
            JSONObject jSONObject2 = new JSONObject();
            try {
                IUser iUserAuthor2 = room.author();
                if (iUserAuthor2 != null) {
                    idString2 = iUserAuthor2.getIdString();
                }
                jSONObject2.put("anchor_id", idString2);
                jSONObject2.put("room_id", String.valueOf(room.getId()));
            } catch (JSONException e2) {
                CatcherTrace.reportThrowable(e2, "c.b.a.li.ch.end.sal1.hos.RTSLiveEndLiveService", "followAnchorInfo", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
            }
            LiveRoomEventParamUtils.handleLiveAdExtraData(jSONObject2);
            ILiveDouPlusService iLiveDouPlusService2 = (ILiveDouPlusService) ServiceManager.LJIIJ(ILiveDouPlusService.class);
            Mob.Extra extraObtain2 = Mob.Extra.obtain();
            extraObtain2.putAdExtra(jSONObject2);
            extraObtain2.putAll(DouPlusUtil.LJFF(this.LIZ));
            iLiveDouPlusService2.logEvent(true, "live_ad", "follow", extraObtain2.map());
            LiveAdTrackUtil.trackAutoEnterAdClickEvent(this.LIZ, jSONObject2);
        }
    }

    @Override // X.InterfaceC947260aeH
    public final void LJIILLIIL(Room room, LiveEndInfo liveEndInfo, Integer num, Boolean bool) {
        Bundle enterLiveExtra;
        EndingPageAnchorInfo anchorInfo;
        String string;
        String idStr;
        Room room2;
        EndingPageAnchorInfo anchorInfo2;
        Room room3;
        OfficialChannelInfo officialChannelInfo;
        User user;
        Room room4;
        User owner;
        Room room5;
        Integer value;
        if (room == null) {
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putString("enter_from", "live_end");
        bundle.putString("log_pb", room.getLog_pb());
        bundle.putString("request_id", room.getRequestId());
        bundle.putString("enter_from_merge", "live_end");
        bundle.putString("live.intent.extra.LOG_PB", room.getLog_pb());
        bundle.putString("live.intent.extra.REQUEST_ID", room.getRequestId());
        bundle.putString("enter_method", "live_cover");
        C276910AmU.LIZIZ(bundle, this.LIZ);
        String value2 = Mob.CC.getValue("enter_from_merge", MiddlewareLiveLogger.inst().getFilter(C274780Aj3.class));
        String value3 = Mob.CC.getValue("enter_method", MiddlewareLiveLogger.inst().getFilter(C274780Aj3.class));
        Bundle bundle2 = this.LJFF;
        if (bundle2 != null) {
            enterLiveExtra = RoomBundleUtilsKt.getEnterLiveExtra(bundle2);
        } else {
            enterLiveExtra = null;
        }
        int iIntValue = 0;
        if (Intrinsics.areEqual("homepage_hot", value2) && (((Intrinsics.areEqual("live_cell", value3) && (value = ENABLE_PREVIEW_RECOMMEND_DRAW.INSTANCE.getValue()) != null && value.intValue() == 1) || Intrinsics.areEqual("video_head", value3)) && enterLiveExtra != null)) {
            bundle.putBoolean("live.intent.extra.CURRENT_ROOM_IS_DRAW", enterLiveExtra.getBoolean("live.intent.extra.PRE_ROOM_IS_DRAW", false));
            bundle.putInt("live.intent.extra.CURRENT_ROOM_DRAW_TYPE", enterLiveExtra.getInt("live.intent.extra.PRE_ROOM_DRAW_TYPE", -1));
            bundle.putString("live.intent.extra.CURRENT_ROOM_INNER_URL", enterLiveExtra.getString("live.intent.extra.PRE_ROOM_INNER_URL", ""));
        }
        if (Intrinsics.areEqual("live_merge", value2)) {
            bundle.putString("live.intent.extra.LIVE_END_FIRST_REQUEST_PAGE", "live_merge");
        } else if (Intrinsics.areEqual("homepage_hot", value2) && Intrinsics.areEqual("video_head", value3)) {
            bundle.putString("live.intent.extra.LIVE_END_FIRST_REQUEST_PAGE", "feed_video_head");
        } else if (Intrinsics.areEqual("homepage_hot", value2) && Intrinsics.areEqual("live_cell", value3)) {
            bundle.putString("live.intent.extra.LIVE_END_FIRST_REQUEST_PAGE", "feed_live_cell");
        }
        String str = ProfileManager.VERSION;
        if (liveEndInfo != null) {
            if (liveEndInfo.roomInInsertList(room.getId()) && (anchorInfo = liveEndInfo.getAnchorInfo()) != null && anchorInfo.getRoom() != null) {
                EndingPageAnchorInfo anchorInfo3 = liveEndInfo.getAnchorInfo();
                if (anchorInfo3 != null && (room5 = anchorInfo3.getRoom()) != null) {
                    string = Long.valueOf(room5.getId()).toString();
                } else {
                    string = null;
                }
                EndingPageAnchorInfo anchorInfo4 = liveEndInfo.getAnchorInfo();
                if (anchorInfo4 == null || (room4 = anchorInfo4.getRoom()) == null || (owner = room4.getOwner()) == null || (idStr = owner.getIdStr()) == null) {
                    idStr = "0";
                }
                IMiddlewareMicRoomService iMiddlewareMicRoomService = (IMiddlewareMicRoomService) ServiceManager.getService(IMiddlewareMicRoomService.class);
                if (iMiddlewareMicRoomService != null) {
                    EndingPageAnchorInfo anchorInfo5 = liveEndInfo.getAnchorInfo();
                    if (anchorInfo5 != null) {
                        room2 = anchorInfo5.getRoom();
                    } else {
                        room2 = null;
                    }
                    if (iMiddlewareMicRoomService.isMicRoom(room2) && ((anchorInfo2 = liveEndInfo.getAnchorInfo()) == null || (room3 = anchorInfo2.getRoom()) == null || (officialChannelInfo = room3.officialChannelInfo) == null || (user = officialChannelInfo.channelUser) == null || (idStr = user.getIdStr()) == null)) {
                        idStr = "0";
                    }
                }
                bundle.putString("live.intent.extra.LIVE_END_IS_INSERTED", ProfileManager.VERSION);
                bundle.putString("live.intent.extra.LIVE_END_ROOM_ID", string);
                bundle.putString("live.intent.extra.LIVE_END_ANCHOR_ID", idStr);
            } else {
                bundle.putString("live.intent.extra.LIVE_END_IS_INSERTED", "0");
            }
        }
        if (Intrinsics.areEqual(bool, Boolean.TRUE)) {
            str = "0";
        }
        bundle.putString("live.intent.extra.LIVE_END_IS_AUTO_PLAY", str);
        if (num != null) {
            iIntValue = num.intValue();
        }
        bundle.putString("live.intent.extra.LIVE_END_ORDER", String.valueOf(iIntValue + 1));
        IBaseLiveActionHandler iBaseLiveActionHandler = (IBaseLiveActionHandler) ServiceManager.LJIIJ(IBaseLiveActionHandler.class);
        Context context = this.LIZJ;
        C1IE6 c1ie6 = new C1IE6();
        c1ie6.LIZ = room.getId();
        c1ie6.LJJ = room.getRequestId();
        c1ie6.LJFF = "live_end";
        c1ie6.LJIIIIZZ = "live_cover";
        c1ie6.LJJIFFI = room.getLog_pb();
        c1ie6.LJJII = room.getUserFrom();
        c1ie6.LJJIIJZLJL = room.getOrientation();
        c1ie6.LJI = "live_end";
        c1ie6.LJJIIZI = room.getOwnerUserIdString();
        c1ie6.LJJIIJ = bundle;
        c1ie6.LJJJJ = room;
        iBaseLiveActionHandler.openRoom(context, c1ie6);
        EntryInfoContainer.setEntryInfo(new C273120AgN("live_end"));
        DataCenter dataCenter = this.LIZ;
        if (dataCenter != null) {
            Object obj = dataCenter.get("is_embedded_live_room");
            if (obj == null) {
                obj = Boolean.FALSE;
            }
            if (((Boolean) obj).booleanValue()) {
                RxBus.LIZJ().LIZ(new LiveEvent(40));
            }
        }
    }

    public RTSLiveEndLiveService(DataCenter dataCenter, CompositeDisposable subscriptions, Context context, C947000adr performanceLogger, LinkedList<C940820aTt> ugDialogDataList) {
        Intrinsics.checkNotNullParameter(subscriptions, "subscriptions");
        Intrinsics.checkNotNullParameter(performanceLogger, "performanceLogger");
        Intrinsics.checkNotNullParameter(ugDialogDataList, "ugDialogDataList");
        this.LIZ = dataCenter;
        this.LIZIZ = subscriptions;
        this.LIZJ = context;
        this.LIZLLL = performanceLogger;
        this.LJ = ugDialogDataList;
        this.LJI = CollectionsKt__CollectionsKt.mutableListOf(ProfileManager.VERSION, "2", "6", "15");
        this.LJII = new ArrayList();
        this.LJIIJ = new ArrayList();
        this.LJIIJJI = AFLambdaS320S0000000_22.get$arr$(428);
        this.LJIIL = AFLambdaS320S0000000_22.get$arr$(429);
        this.LJIILIIL = new ALambdaS853S0100000_22(this, 360);
    }
}
