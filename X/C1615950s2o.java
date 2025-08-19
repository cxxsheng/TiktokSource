package X;

import Y.AActionS4S0300100_32;
import Y.AConsumerS119S0100000_32;
import Y.AConsumerS48S0400000_32;
import com.bytedance.android.live.browser.jsbridge.base.GetMessageBoardDataResultModel;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.JsonUtil;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.msgboard.VSMsgBoardCommentListSyncData;
import com.bytedance.android.livesdk.chatroom.vs_base.base.ReplayDataContext;
import com.bytedance.android.livesdk.interactivity.service.wrds.WRDSSettingItem;
import com.bytedance.android.livesdk.vs.model.VSRoomLog;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.episode.Episode;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.web.jsbridge2.CallContext;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.xiaomi.mipush.sdk.Constants;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS8S0400100_32;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0s2o, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1615950s2o extends AbstractC1411950mjm<C1615970s2q, GetMessageBoardDataResultModel> {
    public List<String> a;

    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void invoke(Object obj, CallContext context) {
        InterfaceC1702406ep<Object> interfaceC1702406epSl1;
        InterfaceC1607800rpf value;
        InterfaceC1702406ep<InterfaceC1607800rpf> interfaceC1702406epCo1;
        Observable<List<String>> observableIW0;
        Observable<List<String>> observableObserveOn;
        Observable<List<String>> observableDoFinally;
        List<String> list;
        Observable<List<String>> observableIW02;
        ReplayDataContext replayDataContextLJFF;
        C1615970s2q params = (C1615970s2q) obj;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(context, "context");
        long jCurrentTimeMillis = System.currentTimeMillis();
        List<String> listLIZ = params.LIZ();
        this.a = listLIZ;
        if (listLIZ != null && !listLIZ.isEmpty()) {
            GetMessageBoardDataResultModel getMessageBoardDataResultModel = new GetMessageBoardDataResultModel();
            getMessageBoardDataResultModel.LIZJ(new C1615960s2p());
            getMessageBoardDataResultModel.LIZIZ(GetMessageBoardDataResultModel.Code.Success);
            InterfaceC1753706n6 interfaceC1753706n6LIZJ = C1756906nc.LIZJ();
            Observable<String> observableEt = null;
            if (interfaceC1753706n6LIZJ != null && (replayDataContextLJFF = interfaceC1753706n6LIZJ.LJFF(null)) != null) {
                interfaceC1702406epSl1 = replayDataContextLJFF.sl1();
            } else {
                interfaceC1702406epSl1 = null;
            }
            if (!(interfaceC1702406epSl1 instanceof InterfaceC1702406ep) || interfaceC1702406epSl1 == null || (value = (InterfaceC1607800rpf) interfaceC1702406epSl1.getValue()) == null) {
                RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
                if (roomContextLIZLLL != null && (interfaceC1702406epCo1 = roomContextLIZLLL.Co1()) != null) {
                    value = interfaceC1702406epCo1.getValue();
                } else {
                    value = null;
                }
            }
            List<String> list2 = this.a;
            if (list2 != null && !list2.isEmpty() && (list = this.a) != null && (!(list instanceof Collection) || !list.isEmpty())) {
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    if (Intrinsics.areEqual(StringsKt__StringsKt.trim((CharSequence) it.next()).toString(), "dressInfo")) {
                        if (value != null) {
                            observableIW02 = value.iW0();
                            observableEt = value.et();
                        } else {
                            observableIW02 = null;
                        }
                        Observable.mergeDelayError(observableIW02, observableEt).doFinally(new AActionS4S0300100_32(this, getMessageBoardDataResultModel, jCurrentTimeMillis, params, 0)).subscribe(new AConsumerS48S0400000_32(this, getMessageBoardDataResultModel, value, jCurrentTimeMillis, params, 0), new AConsumerS119S0100000_32((Function1) new ALambdaS8S0400100_32(this, getMessageBoardDataResultModel, value, jCurrentTimeMillis, params, 0), 5));
                        return;
                    }
                }
            }
            if (value != null && (observableIW0 = value.iW0()) != null && (observableObserveOn = observableIW0.observeOn(AndroidSchedulers.mainThread())) != null && (observableDoFinally = observableObserveOn.doFinally(new AActionS4S0300100_32(this, getMessageBoardDataResultModel, jCurrentTimeMillis, params, 1))) != null) {
                observableDoFinally.subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS8S0400100_32(this, getMessageBoardDataResultModel, value, jCurrentTimeMillis, params, 1), 5), new AConsumerS119S0100000_32((Function1) new ALambdaS8S0400100_32(this, getMessageBoardDataResultModel, value, jCurrentTimeMillis, params, 2), 5));
                return;
            }
            return;
        }
        finishWithFailure();
    }

    public static void LJIIIZ(long j, String str, List list) {
        Room value;
        String strJoinToString$default;
        InterfaceC1162704Zy<Episode> episode;
        InterfaceC1162204Zt<Room> room;
        HashMap map = new HashMap();
        Map<String, String> map2 = C2359291HGy.LIZLLL().getFilter(C274780Aj3.class).getMap();
        if (map2 != null) {
            map.putAll(map2);
        }
        Episode value2 = null;
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
        if (roomContextLIZLLL != null && (room = roomContextLIZLLL.getRoom()) != null) {
            value = room.getValue();
        } else {
            value = null;
        }
        InterfaceC1725406iX interfaceC1725406iXLIZLLL = C1756906nc.LIZLLL(null);
        if (interfaceC1725406iXLIZLLL != null && (episode = ((ReplayDataContext) interfaceC1725406iXLIZLLL).getEpisode()) != null) {
            value2 = episode.getValue();
        }
        if (value != null) {
            Map<String, String> map3 = C2359291HGy.LIZLLL().getFilter(C274780Aj3.class).getMap();
            if (map3 != null) {
                map.putAll(map3);
            }
            Map<String, String> map4 = C2359291HGy.LIZLLL().getFilter(Room.class).getMap();
            if (map4 != null) {
                map.putAll(map4);
            }
            map.putAll(VSRoomLog.LJJIL.buildVSRoomLog(value).LIZIZ());
            map.put("room_type", "live");
        }
        if (value2 != null) {
            map.putAll(AnonymousClass0758.LIZ(value2).LIZ());
            map.putAll(new C18354070r().LIZ());
            map.put("room_type", "replay");
            map.put("replay_id", String.valueOf(value2.getIdExt()));
        }
        String str2 = "";
        if (str == null) {
            str = "";
        }
        map.put("request_from", str);
        map.put("request_jsb_duration", String.valueOf(System.currentTimeMillis() - j));
        if (list != null && (strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(list, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null)) != null) {
            str2 = strJoinToString$default;
        }
        map.put("keys", str2);
        C2359291HGy.LIZLLL().sendLogNoPrefix("live_vs_get_message_board_data", map, new Object[0]);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static void LJIIIIZZ(GetMessageBoardDataResultModel getMessageBoardDataResultModel, InterfaceC1607800rpf interfaceC1607800rpf, List list) {
        InterfaceC1702406ep<C1943407cb> interfaceC1702406epAZ;
        C1943407cb value;
        WRDSSettingItem wRDSSettingItem;
        C1615960s2p c1615960s2pLIZ;
        C1615960s2p c1615960s2pLIZ2;
        InterfaceC1162704Zy<String> interfaceC1162704ZyC00;
        C1615960s2p c1615960s2pLIZ3;
        InterfaceC1702406ep<String> extra;
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                String str = (String) it.next();
                VSMsgBoardCommentListSyncData vSMsgBoardCommentListSyncData = null;
                value = null;
                String value2 = null;
                value = null;
                String value3 = null;
                String strSe0 = null;
                List<String> listN31 = null;
                vSMsgBoardCommentListSyncData = null;
                vSMsgBoardCommentListSyncData = null;
                vSMsgBoardCommentListSyncData = null;
                switch (str.hashCode()) {
                    case -1526972682:
                        if (str.equals("uiConfig") && (c1615960s2pLIZ3 = getMessageBoardDataResultModel.LIZ()) != null) {
                            if (interfaceC1607800rpf != null && (extra = interfaceC1607800rpf.getExtra()) != null) {
                                value2 = extra.getValue();
                            }
                            c1615960s2pLIZ3.LJ(value2);
                            break;
                        } else {
                            break;
                        }
                    case -851474765:
                        if (str.equals("likeRelation") && (c1615960s2pLIZ2 = getMessageBoardDataResultModel.LIZ()) != null) {
                            if (interfaceC1607800rpf != null && (interfaceC1162704ZyC00 = interfaceC1607800rpf.C00()) != null) {
                                value3 = interfaceC1162704ZyC00.getValue();
                            }
                            c1615960s2pLIZ2.LIZJ(value3);
                            break;
                        } else {
                            break;
                        }
                        break;
                    case -695505019:
                        if (str.equals("dressInfo") && (c1615960s2pLIZ = getMessageBoardDataResultModel.LIZ()) != null) {
                            if (interfaceC1607800rpf != null) {
                                strSe0 = interfaceC1607800rpf.Se0();
                            }
                            c1615960s2pLIZ.LIZIZ(strSe0);
                            break;
                        } else {
                            break;
                        }
                    case 182934705:
                        if (!str.equals("selfCommentList")) {
                            break;
                        } else {
                            try {
                                C1615960s2p c1615960s2pLIZ4 = getMessageBoardDataResultModel.LIZ();
                                if (c1615960s2pLIZ4 != null) {
                                    if (interfaceC1607800rpf != null) {
                                        listN31 = interfaceC1607800rpf.n31();
                                    }
                                    c1615960s2pLIZ4.LIZLLL(JsonUtil.toJSONString(listN31));
                                    break;
                                } else {
                                    break;
                                }
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.b.a.l.bro1.j.new.get8", "dokey1act", "java/lang/Exception", ProfileManager.VERSION);
                                ALogger.e("GetMessageBoardDataMethod", e.getMessage());
                                break;
                            }
                        }
                    case 2103298973:
                        if (!str.equals("commentList")) {
                            break;
                        } else {
                            try {
                                C1615960s2p c1615960s2pLIZ5 = getMessageBoardDataResultModel.LIZ();
                                if (c1615960s2pLIZ5 != null) {
                                    if (interfaceC1607800rpf != null && (interfaceC1702406epAZ = interfaceC1607800rpf.aZ()) != null && (value = interfaceC1702406epAZ.getValue()) != null && (wRDSSettingItem = (WRDSSettingItem) value.c.LIZ(value, C1943407cb.d[0])) != null) {
                                        vSMsgBoardCommentListSyncData = (VSMsgBoardCommentListSyncData) wRDSSettingItem.LIZJ();
                                    }
                                    c1615960s2pLIZ5.LIZ(JsonUtil.toJSONString(vSMsgBoardCommentListSyncData));
                                    break;
                                } else {
                                    break;
                                }
                            } catch (Exception e2) {
                                CatcherTrace.reportThrowable(e2, "c.b.a.l.bro1.j.new.get8", "dokey1act", "java/lang/Exception", ProfileManager.VERSION);
                                ALogger.e("GetMessageBoardDataMethod", e2.getMessage());
                                break;
                            }
                        }
                        break;
                }
            }
        }
    }
}
