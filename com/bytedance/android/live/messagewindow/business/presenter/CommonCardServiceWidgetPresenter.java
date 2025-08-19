package com.bytedance.android.live.messagewindow.business.presenter;

import X.C06GX;
import X.C0AE7;
import X.C0AE9;
import X.C1471830oIM;
import X.C1623960sFj;
import X.C1624220sG9;
import X.C1626230sJO;
import X.C274780Aj3;
import X.InterfaceC1162204Zt;
import X.InterfaceC1591810rPs;
import X.InterfaceC1623900sFd;
import X.InterfaceC1626120sJD;
import X.InterfaceC1626210sJM;
import Y.AConsumerS119S0100000_32;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.backend.BackendSwitchConfig;
import com.bytedance.android.live.core.setting.LiveInfraSettingKeys;
import com.bytedance.android.live.core.utils.DataCenterMiddlewareExKt;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.live.room.api.messagewindow.api.CommonCardInfoRetrofitApi;
import com.bytedance.android.live.room.api.messagewindow.model.CommonCardResponse;
import com.bytedance.android.live.room.api.messagewindow.service.dependenceproxy.IMsgWindowProxyService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdk.message.model.ICommonCardAreaMessage;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.KVData;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.ugc.live.sdk.message.data.IMessage;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import com.ss.ugc.live.sdk.message.interfaces.OnMessageListener;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import java.util.List;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS1017S0100000_32;
import kotlin.jvm.internal.ALambdaS863S0100000_32;
import kotlin.jvm.internal.ALambdaS8S0110100_32;
import kotlin.jvm.internal.ALambdaS916S0100000_32;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes27.dex */
public final class CommonCardServiceWidgetPresenter extends C06GX<InterfaceC1626120sJD> implements OnMessageListener, Observer<KVData> {
    public final DataCenter b;
    public final InterfaceC1591810rPs c;
    public IMessageManager e;
    public final CompositeDisposable d = new CompositeDisposable();
    public final List<String> f = CollectionsKt__CollectionsJVMKt.listOf("WebcastCommonCardAreaMessage");

    @Override // X.C06GX
    public final void detachView() {
        super.detachView();
        this.d.clear();
        IMessageManager iMessageManager = this.e;
        if (iMessageManager != null) {
            iMessageManager.removeMessageListener(this);
        }
    }

    public final void LJJJJLI() {
        DataCenter dataCenter = this.b;
        IMessageManager iMessageManager = null;
        if (dataCenter != null) {
            iMessageManager = (IMessageManager) dataCenter.get("data_message_manager", (String) null);
        }
        this.e = iMessageManager;
        if (iMessageManager != null) {
            for (String str : this.f) {
                IMessageManager iMessageManager2 = this.e;
                if (iMessageManager2 != null) {
                    iMessageManager2.addMessageListener(str, this);
                }
            }
        } else {
            DataCenter dataCenter2 = this.b;
            if (dataCenter2 != null) {
                dataCenter2.observe("data_message_manager", this);
            }
        }
        this.d.add(RxBus.LIZJ().LIZIZ(C1471830oIM.class).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS119S0100000_32(this, 23)));
    }

    public final void LJJJJL() {
        boolean zAreEqual;
        InterfaceC1626210sJM liveRoomBackendUtils;
        long id;
        boolean z;
        IRoom iRoomMiddlewareRoom;
        String str;
        InterfaceC1591810rPs interfaceC1591810rPs = this.c;
        if (interfaceC1591810rPs != null) {
            zAreEqual = Intrinsics.areEqual(interfaceC1591810rPs.isAnchor(), Boolean.FALSE);
        } else {
            zAreEqual = false;
        }
        if (zAreEqual) {
            InterfaceC1623900sFd interfaceC1623900sFdLIZ = C1623960sFj.LIZ();
            if (interfaceC1623900sFdLIZ != null) {
                C1624220sG9 c1624220sG9 = new C1624220sG9("livesdk_common_card_data_request");
                InterfaceC1591810rPs interfaceC1591810rPs2 = this.c;
                if (interfaceC1591810rPs2 != null && Intrinsics.areEqual(interfaceC1591810rPs2.isAnchor(), Boolean.TRUE)) {
                    str = ProfileManager.VERSION;
                } else {
                    str = "0";
                }
                c1624220sG9.LIZIZ(str, "is_anchor");
                c1624220sG9.LIZIZ("backend", Scene.SCENE_SERVICE);
                interfaceC1623900sFdLIZ.LJ(c1624220sG9.LIZ());
            }
            IMsgWindowProxyService iMsgWindowProxyService = (IMsgWindowProxyService) ServiceManager.getService(IMsgWindowProxyService.class);
            if (iMsgWindowProxyService != null && (liveRoomBackendUtils = iMsgWindowProxyService.getLiveRoomBackendUtils()) != null) {
                DataCenter dataCenter = this.b;
                if (dataCenter != null && (iRoomMiddlewareRoom = DataCenterMiddlewareExKt.middlewareRoom(dataCenter)) != null) {
                    id = iRoomMiddlewareRoom.getId();
                } else {
                    id = 0;
                }
                DataCenter dataCenter2 = this.b;
                ALambdaS863S0100000_32 aLambdaS863S0100000_32 = new ALambdaS863S0100000_32(this, 14);
                ALambdaS1017S0100000_32 aLambdaS1017S0100000_32 = new ALambdaS1017S0100000_32(this, 0);
                CompositeDisposable compositeDisposable = this.d;
                BackendSwitchConfig value = LiveInfraSettingKeys.LIVE_ROOM_BACKEND_BUSINESS_SWITCH.getValue();
                if (value != null && value.getCommonCard()) {
                    z = true;
                } else {
                    z = false;
                }
                liveRoomBackendUtils.LIZ(id, dataCenter2, CommonCardResponse.Data.class, aLambdaS863S0100000_32, aLambdaS1017S0100000_32, compositeDisposable, z, false);
                return;
            }
            return;
        }
        LJJJJZI(true);
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        String key;
        IMessageManager iMessageManager;
        KVData kVData = (KVData) obj;
        if (kVData != null && (key = kVData.getKey()) != null && key.hashCode() == -1434292000 && key.equals("data_message_manager") && (iMessageManager = (IMessageManager) kVData.getData()) != null) {
            this.e = iMessageManager;
            for (String str : this.f) {
                IMessageManager iMessageManager2 = this.e;
                if (iMessageManager2 != null) {
                    iMessageManager2.addMessageListener(str, this);
                }
            }
        }
    }

    public final void LJJJJZI(boolean z) {
        String requestId;
        long roomId;
        InterfaceC1162204Zt<IRoom> room;
        IRoom value;
        String str;
        IRoom iRoomMiddlewareRoom;
        long jCurrentTimeMillis = System.currentTimeMillis();
        JSONObject jSONObject = new JSONObject();
        DataCenter dataCenter = this.b;
        String str2 = null;
        if (dataCenter == null || (iRoomMiddlewareRoom = DataCenterMiddlewareExKt.middlewareRoom(dataCenter)) == null || (requestId = iRoomMiddlewareRoom.getRequestId()) == null) {
            requestId = null;
        }
        jSONObject.put("request_id", requestId);
        InterfaceC1623900sFd interfaceC1623900sFdLIZ = C1623960sFj.LIZ();
        if (interfaceC1623900sFdLIZ != null) {
            C1624220sG9 c1624220sG9 = new C1624220sG9("livesdk_common_card_data_request");
            InterfaceC1591810rPs interfaceC1591810rPs = this.c;
            if (interfaceC1591810rPs != null && Intrinsics.areEqual(interfaceC1591810rPs.isAnchor(), Boolean.TRUE)) {
                str = ProfileManager.VERSION;
            } else {
                str = "0";
            }
            c1624220sG9.LIZIZ(str, "is_anchor");
            c1624220sG9.LIZIZ("common_card", Scene.SCENE_SERVICE);
            interfaceC1623900sFdLIZ.LJ(c1624220sG9.LIZ());
        }
        CommonCardInfoRetrofitApi commonCardInfoRetrofitApi = (CommonCardInfoRetrofitApi) LiveClient.get().getService(CommonCardInfoRetrofitApi.class);
        InterfaceC1591810rPs interfaceC1591810rPs2 = this.c;
        if (interfaceC1591810rPs2 != null && (room = interfaceC1591810rPs2.getRoom()) != null && (value = room.getValue()) != null) {
            roomId = value.getRoomId();
        } else {
            roomId = 0;
        }
        DataCenter dataCenter2 = this.b;
        if (dataCenter2 != null) {
            str2 = (String) dataCenter2.get("data_live_room_enter_source", (String) null);
        }
        RxUtilKt.LIZIZ(RxUtilKt.LJ(commonCardInfoRetrofitApi.queryCommonCardInfo(roomId, str2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject), 1)).subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS8S0110100_32(this, z, jCurrentTimeMillis, 0), 24), new AConsumerS119S0100000_32((Function1) new ALambdaS916S0100000_32(this, 21), 24)), this.d);
    }

    @Override // com.ss.ugc.live.sdk.message.interfaces.OnMessageListener
    public final void onMessage(IMessage iMessage) {
        Integer num;
        Integer num2;
        Integer num3;
        if (iMessage != null && (iMessage instanceof ICommonCardAreaMessage)) {
            ICommonCardAreaMessage iCommonCardAreaMessage = (ICommonCardAreaMessage) iMessage;
            C0AE9 bottomRightCardData = iCommonCardAreaMessage.getBottomRightCardData();
            if (bottomRightCardData != null && (num3 = bottomRightCardData.e) != null && num3.intValue() == 1) {
                return;
            }
            int action = iCommonCardAreaMessage.getAction();
            Integer num4 = null;
            if (action != 1) {
                if (action != 2) {
                    if (action != 3) {
                        return;
                    }
                    C0AE7 commonCard = iCommonCardAreaMessage.getCommonCard();
                    if (commonCard != null && (num2 = commonCard.b) != null) {
                        num4 = num2;
                    } else {
                        C0AE9 bottomRightCardData2 = iCommonCardAreaMessage.getBottomRightCardData();
                        if (bottomRightCardData2 != null) {
                            num4 = bottomRightCardData2.a;
                        }
                    }
                    LJJJJZ(num4, "room_msg", ProfileManager.VERSION);
                    InterfaceC1626120sJD viewInterface = getViewInterface();
                    if (viewInterface == null) {
                        return;
                    }
                    viewInterface.jF(new C1626230sJO(3, iCommonCardAreaMessage));
                    return;
                }
                InterfaceC1626120sJD viewInterface2 = getViewInterface();
                if (viewInterface2 == null) {
                    return;
                }
                viewInterface2.jF(new C1626230sJO(2, iCommonCardAreaMessage));
                return;
            }
            C0AE7 commonCard2 = iCommonCardAreaMessage.getCommonCard();
            if (commonCard2 != null && (num = commonCard2.b) != null) {
                num4 = num;
            } else {
                C0AE9 bottomRightCardData3 = iCommonCardAreaMessage.getBottomRightCardData();
                if (bottomRightCardData3 != null) {
                    num4 = bottomRightCardData3.a;
                }
            }
            LJJJJZ(num4, "room_msg", ProfileManager.VERSION);
            InterfaceC1626120sJD viewInterface3 = getViewInterface();
            if (viewInterface3 == null) {
                return;
            }
            viewInterface3.jF(new C1626230sJO(1, iCommonCardAreaMessage));
        }
    }

    public CommonCardServiceWidgetPresenter(InterfaceC1591810rPs interfaceC1591810rPs, DataCenter dataCenter) {
        this.b = dataCenter;
        this.c = interfaceC1591810rPs;
    }

    public final void LJJJJLL(long j, String str) {
        InterfaceC1162204Zt<Long> interfaceC1162204ZtG2;
        InterfaceC1162204Zt<IRoom> room;
        IRoom value;
        long j2;
        InterfaceC1626210sJM liveRoomBackendUtils;
        Long apiStartTimestamp;
        InterfaceC1591810rPs interfaceC1591810rPs = this.c;
        if (interfaceC1591810rPs != null && (interfaceC1162204ZtG2 = interfaceC1591810rPs.G2()) != null) {
            long jLongValue = interfaceC1162204ZtG2.getValue().longValue();
            if (jLongValue > 0 && j > 0) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                InterfaceC1591810rPs interfaceC1591810rPs2 = this.c;
                if (interfaceC1591810rPs2 != null && (room = interfaceC1591810rPs2.getRoom()) != null && (value = room.getValue()) != null) {
                    long roomId = value.getRoomId();
                    String str2 = ProfileManager.VERSION;
                    if (Intrinsics.areEqual(str, ProfileManager.VERSION)) {
                        IMsgWindowProxyService iMsgWindowProxyService = (IMsgWindowProxyService) ServiceManager.getService(IMsgWindowProxyService.class);
                        if (iMsgWindowProxyService != null && (liveRoomBackendUtils = iMsgWindowProxyService.getLiveRoomBackendUtils()) != null && (apiStartTimestamp = liveRoomBackendUtils.getApiStartTimestamp(roomId)) != null) {
                            long jLongValue2 = apiStartTimestamp.longValue();
                            if (jLongValue2 > 0) {
                                j2 = j - jLongValue2;
                            } else {
                                return;
                            }
                        } else {
                            return;
                        }
                    } else {
                        j2 = jCurrentTimeMillis - j;
                    }
                    if (j2 > 0) {
                        MiddlewareLiveLogger middlewareLiveLoggerInst = MiddlewareLiveLogger.inst();
                        Pair[] pairArr = new Pair[5];
                        pairArr[0] = TuplesKt.to("total_time", String.valueOf(jCurrentTimeMillis - jLongValue));
                        InterfaceC1591810rPs interfaceC1591810rPs3 = this.c;
                        if (interfaceC1591810rPs3 == null || !Intrinsics.areEqual(interfaceC1591810rPs3.isAnchor(), Boolean.TRUE)) {
                            str2 = "0";
                        }
                        pairArr[1] = TuplesKt.to("is_anchor", str2);
                        pairArr[2] = TuplesKt.to("type", str);
                        pairArr[3] = TuplesKt.to("room_id", String.valueOf(roomId));
                        pairArr[4] = TuplesKt.to("api_cost_time", String.valueOf(j2));
                        middlewareLiveLoggerInst.sendLog("livesdk_common_card_api_cost_time", MapsKt__MapsKt.mapOf(pairArr), IRoom.class, C274780Aj3.class);
                    }
                }
            }
        }
    }

    public final void LJJJJZ(Integer num, String str, String str2) {
        String str3;
        String string;
        InterfaceC1623900sFd interfaceC1623900sFdLIZ = C1623960sFj.LIZ();
        if (interfaceC1623900sFdLIZ != null) {
            C1624220sG9 c1624220sG9 = new C1624220sG9("livesdk_common_card_data_received");
            InterfaceC1591810rPs interfaceC1591810rPs = this.c;
            if (interfaceC1591810rPs != null && Intrinsics.areEqual(interfaceC1591810rPs.isAnchor(), Boolean.TRUE)) {
                str3 = ProfileManager.VERSION;
            } else {
                str3 = "0";
            }
            c1624220sG9.LIZIZ(str3, "is_anchor");
            if (num == null || (string = num.toString()) == null) {
                string = GeckoXAdapter.INVALID_BUCKET_ID;
            }
            c1624220sG9.LIZIZ(string, "type");
            c1624220sG9.LIZIZ(str2, "result");
            c1624220sG9.LIZIZ(str, Scene.SCENE_SERVICE);
            interfaceC1623900sFdLIZ.LJ(c1624220sG9.LIZ());
        }
    }
}
