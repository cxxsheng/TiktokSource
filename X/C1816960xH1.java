package X;

import Y.AConsumerS123S0100000_36;
import Y.AFunctionS445S0100000_12;
import Y.AOSubscribeS763S0100000_12;
import android.os.Looper;
import android.os.Message;
import com.GlobalProxyLancet;
import com.bytedance.android.xferrari.network.ResultData;
import com.bytedance.android.xferrari.network.XQNameValuePair;
import com.bytedance.android.xferrari.network.XQNetworkUtils;
import com.bytedance.android.xr.ab.XrAbnormalTerminalOptExp;
import com.bytedance.android.xr.business.config.RtcConfig;
import com.bytedance.android.xr.business.network.ws.XrWsHttpMixManager;
import com.bytedance.android.xr.business.sync.model.RoomInfoSyncData;
import com.bytedance.android.xr.business.sync.model.RoomInfoSyncType;
import com.bytedance.android.xr.business.sync.model.RoomSyncByVersionData;
import com.bytedance.android.xr.business.sync.model.SyncDataWrapper;
import com.bytedance.android.xr.business.sync.model.SyncInfoContent;
import com.bytedance.android.xr.business.sync.model.SyncType;
import com.bytedance.android.xr.business.user.XrUserManager;
import com.bytedance.android.xr.chatroom.data.server.RoomDataConvertUtils;
import com.bytedance.android.xr.chatroom.data.server.ServerRoom;
import com.bytedance.android.xr.group.room.RoomUpdateReason;
import com.bytedance.android.xr.group.room.XrRoomInfo;
import com.bytedance.android.xr.log.XrRtcLogger;
import com.bytedance.android.xr.xrsdk_api.model.Individual;
import com.bytedance.android.xr.xrsdk_api.model.VoipInfoV2;
import com.bytedance.android.xr.xrsdk_api.model.VoipStatus;
import com.bytedance.android.xr.xrsdk_api.model.XrMsgChannel;
import com.bytedance.android.xr.xrsdk_api.model.XrMsgModel;
import com.bytedance.android.xr.xrsdk_api.model.XrMsgType;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.google.gson.reflect.TypeToken;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import io.reactivex.plugins.RxJavaPlugins;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS378S0000000_20;
import kotlin.jvm.internal.AFLambdaS383S0000000_25;
import kotlin.jvm.internal.ALambdaS896S0100000_12;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* renamed from: X.0xH1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1816960xH1 {
    public final XrRoomInfo LIZ;
    public final HandlerC1816880xGt LIZIZ;
    public volatile Disposable LIZJ;
    public final RunnableC1816870xGs LIZLLL;

    /* JADX WARN: Code restructure failed: missing block: B:27:0x00b1, code lost:
    
        if ((!com.bytedance.android.xr.business.manager.xr.XRLiveCoreController.w.isEmpty()) == false) goto L28;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:100:0x01d3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final long LIZ() {
        /*
            Method dump skipped, instructions count: 502
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1816960xH1.LIZ():long");
    }

    public C1816960xH1(XrRoomInfo roomInfo) {
        long version;
        Intrinsics.checkNotNullParameter(roomInfo, "roomInfo");
        this.LIZ = roomInfo;
        final Looper looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper();
        TransmitHandler transmitHandler = new TransmitHandler(looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper) { // from class: X.0xGt
            @Override // android.os.Handler
            public final void handleMessage(Message message) {
                try {
                    StackCarrier.replay(message);
                    LJI(message);
                } finally {
                    StackCarrier.restore();
                }
            }

            public final void LJI(Message msg) {
                long jLongValue;
                String roomId;
                C1816900xGv roomMetaData;
                Long lLJIILL;
                Intrinsics.checkNotNullParameter(msg, "msg");
                super.handleMessage(msg);
                XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("syncHandler, handleMessage = ");
                sb.append(msg.what);
                C1822560xQ3.LIZLLL(xrRtcLogger, null, "RoomInfoSyncManagerTag", StringBuilderCache.release(sb), 1);
                int i = msg.what;
                if (i != 0) {
                    if (i == 1) {
                        this.r.LIZLLL.run();
                        return;
                    }
                    return;
                }
                ServerRoom serverRoom = this.r.LIZ.LIZJ;
                long version2 = 0;
                if (serverRoom != null && (roomMetaData = serverRoom.getRoomMetaData()) != null && (lLJIILL = roomMetaData.LJIILL()) != null) {
                    jLongValue = lLJIILL.longValue();
                } else {
                    jLongValue = 0;
                }
                ServerRoom serverRoom2 = this.r.LIZ.LIZJ;
                if (serverRoom2 != null) {
                    roomId = serverRoom2.getRoomId();
                } else {
                    roomId = null;
                }
                ServerRoom serverRoom3 = this.r.LIZ.LIZJ;
                if (serverRoom3 != null) {
                    version2 = serverRoom3.getVersion();
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("sendInfoRunnable, roomId = ");
                sb2.append(roomId);
                sb2.append(", receive_version = ");
                sb2.append(this.r.LIZLLL.a);
                sb2.append(", version = ");
                sb2.append(version2);
                C1822560xQ3.LIZLLL(xrRtcLogger, null, "RoomInfoSyncManagerTag", StringBuilderCache.release(sb2), 1);
                if (roomId == null || roomId.length() == 0 || jLongValue <= this.r.LIZLLL.a) {
                    return;
                }
                Intrinsics.checkNotNullParameter(roomId, "roomId");
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("sendRoomInfoSync support = true, roomId = ");
                sb3.append(roomId);
                sb3.append(", version = ");
                sb3.append(version2);
                xrRtcLogger.LJI("XrSyncInfoCenter", StringBuilderCache.release(sb3));
                ArrayList arrayList = new ArrayList();
                int value = SyncType.ROOM_INFO.getValue();
                String json = GsonUtil.toJson(new RoomInfoSyncData(RoomInfoSyncType.UPDATE_BY_VERSION.getValue(), GsonUtil.toJson(new RoomSyncByVersionData(version2, null))));
                Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
                arrayList.add(new SyncDataWrapper(value, json));
                C1815600xEp.LIZLLL(XrMsgChannel.RTM, roomId, null, new XrMsgModel(C500380Jd3.LIZ(), Integer.valueOf(XrMsgType.SYNC.getValue()), GsonUtil.toJson(new SyncInfoContent(String.valueOf(XrUserManager.LIZJ()), roomId, arrayList, null)), null));
                this.r.LIZLLL.LIZ(jLongValue);
            }
        };
        QmiHandler.setName2(transmitHandler, "RoomInfoSyncManager_<init>");
        this.LIZIZ = (HandlerC1816880xGt) transmitHandler;
        RunnableC1816870xGs runnableC1816870xGs = new RunnableC1816870xGs(this);
        ServerRoom serverRoom = roomInfo.LIZJ;
        if (serverRoom != null) {
            version = serverRoom.getVersion();
        } else {
            version = 0;
        }
        runnableC1816870xGs.LIZ(version);
        this.LIZLLL = runnableC1816870xGs;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0045  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZIZ(java.lang.String r7) {
        /*
            r6 = this;
            com.bytedance.android.xr.log.XrRtcLogger r5 = com.bytedance.android.xr.log.XrRtcLogger.LIZ
            java.lang.String r4 = "RoomInfoSyncManagerTag"
            java.lang.StringBuilder r2 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "onReceiveSyncAction, old_version = "
            r2.append(r0)
            com.bytedance.android.xr.group.room.XrRoomInfo r0 = r6.LIZ
            com.bytedance.android.xr.chatroom.data.server.ServerRoom r0 = r0.LIZJ
            r1 = 0
            if (r0 == 0) goto L35
            X.0xGv r0 = r0.getRoomMetaData()
            if (r0 == 0) goto L35
            java.lang.Long r0 = r0.LJIILL()
        L1e:
            r2.append(r0)
            java.lang.String r0 = ", ext = "
            r2.append(r0)
            r2.append(r7)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r2)
            r3 = 1
            X.C1822560xQ3.LIZLLL(r5, r1, r4, r0, r3)
            X.0xGs r1 = r6.LIZLLL
            monitor-enter(r1)
            goto L37
        L35:
            r0 = r1
            goto L1e
        L37:
            monitor-enter(r1)     // Catch: java.lang.Throwable -> L55
            r0 = 0
            r1.b = r0     // Catch: java.lang.Throwable -> L52
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L55
            monitor-exit(r1)
            X.0xGt r0 = r6.LIZIZ
            boolean r0 = com.bytedance.qmi.handler.base.QmiHandler.hasMessages2(r0, r3)
            if (r0 == 0) goto L4a
            X.0xGt r0 = r6.LIZIZ
            com.bytedance.qmi.handler.base.QmiHandler.removeMessages2(r0, r3)
        L4a:
            X.0xGt r2 = r6.LIZIZ
            r0 = 500(0x1f4, double:2.47E-321)
            r2.sendEmptyMessageDelayed(r3, r0)
            return
        L52:
            r0 = move-exception
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L55
            throw r0     // Catch: java.lang.Throwable -> L55
        L55:
            r0 = move-exception
            monitor-exit(r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1816960xH1.LIZIZ(java.lang.String):void");
    }

    public static void LJ(final C1816960xH1 c1816960xH1) {
        c1816960xH1.getClass();
        RxJavaPlugins.LIZLLL(new AConsumerS123S0100000_36((Function1) AFLambdaS378S0000000_20.get$arr$(24), 4));
        long jLIZ = c1816960xH1.LIZ();
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("startSyncRoomInfoByPull, disposable = ");
        sb.append(c1816960xH1.LIZJ);
        sb.append(", interval = ");
        sb.append(jLIZ);
        xrRtcLogger.LJI("RoomInfoSyncManagerTag", StringBuilderCache.release(sb));
        if (c1816960xH1.LIZJ == null) {
            final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
            booleanRef.element = true;
            final boolean z = false;
            c1816960xH1.LIZJ = Observable.create(new AOSubscribeS763S0100000_12(c1816960xH1, 4)).retryWhen(new AFunctionS445S0100000_12((Function1) new ALambdaS896S0100000_12(c1816960xH1, 53), 2)).subscribeOn(Schedulers.io()).doOnError(new AConsumerS123S0100000_36((Function1) AFLambdaS383S0000000_25.get$arr$(199), 4)).observeOn(AndroidSchedulers.mainThread()).subscribe(new Consumer() { // from class: X.0xH3
                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    if (!booleanRef.element || z) {
                        c1816960xH1.LJFF("polling", null);
                    }
                    booleanRef.element = false;
                }
            }, new AConsumerS123S0100000_36((Function1) AFLambdaS383S0000000_25.get$arr$(CameraPositionSearchWaitTime.DEFAULT), 4));
        }
    }

    public final void LIZJ(long j, String str) {
        Long lLJIILL;
        long jLongValue;
        Long serverRoomVersion;
        C1816900xGv roomMetaData;
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onReceiveSyncVersion, old_version = ");
        ServerRoom serverRoom = this.LIZ.LIZJ;
        if (serverRoom != null && (roomMetaData = serverRoom.getRoomMetaData()) != null) {
            lLJIILL = roomMetaData.LJIILL();
        } else {
            lLJIILL = null;
        }
        sb.append(lLJIILL);
        sb.append(", new_version = ");
        sb.append(j);
        sb.append(", synced_version = ");
        sb.append(this.LIZLLL.a);
        sb.append(", ext = ");
        sb.append(str);
        C1822560xQ3.LIZLLL(xrRtcLogger, null, "RoomInfoSyncManagerTag", StringBuilderCache.release(sb), 1);
        if (this.LIZLLL.a >= j) {
            return;
        }
        this.LIZLLL.LIZ(j);
        ServerRoom serverRoom2 = this.LIZ.LIZJ;
        if (serverRoom2 != null && (serverRoomVersion = serverRoom2.getServerRoomVersion()) != null) {
            jLongValue = serverRoomVersion.longValue();
        } else {
            jLongValue = 0;
        }
        if (jLongValue <= j && !QmiHandler.hasMessages2(this.LIZIZ, 1)) {
            sendEmptyMessageDelayed(1, 500L);
        }
    }

    public final void LJFF(String str, final Function1 function1) {
        C1816900xGv roomMetaData;
        C1816900xGv roomMetaData2;
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updateRoomInfoByPull, from = ");
        sb.append(str);
        sb.append(", voipInfo?.call_info = ");
        ServerRoom serverRoom = this.LIZ.LIZJ;
        if (serverRoom != null) {
            roomMetaData = serverRoom.getRoomMetaData();
        } else {
            roomMetaData = null;
        }
        sb.append(roomMetaData);
        C1822560xQ3.LIZLLL(xrRtcLogger, null, "RoomInfoSyncManagerTag", StringBuilderCache.release(sb), 1);
        ServerRoom serverRoom2 = this.LIZ.LIZJ;
        if (serverRoom2 != null && (roomMetaData2 = serverRoom2.getRoomMetaData()) != null) {
            C364701Na c364701Na = new C364701Na(roomMetaData2.LJIIL(), roomMetaData2.LJIILL());
            AbstractC1816510xGI<ResultData<VoipInfoV2>> abstractC1816510xGI = new AbstractC1816510xGI<ResultData<VoipInfoV2>>() { // from class: X.0xGP
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(false);
                }

                @Override // X.AbstractC1816510xGI, com.bytedance.android.xferrari.network.INetworkCallBack
                public final void onError(C1824690xTU errorData, List<? extends XQNameValuePair> list) {
                    Intrinsics.checkNotNullParameter(errorData, "errorData");
                    super.onError(errorData, list);
                    XrRtcLogger xrRtcLogger2 = XrRtcLogger.LIZ;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("updateRoomInfoByPull onError ");
                    sb2.append(errorData);
                    Integer numValueOf = null;
                    C1822560xQ3.LIZLLL(xrRtcLogger2, null, "RoomInfoSyncManagerTag", StringBuilderCache.release(sb2), 1);
                    int i = errorData.LIZ;
                    if (i == 9963 || i == 9996) {
                        if (XrAbnormalTerminalOptExp.LIZ()) {
                            numValueOf = Integer.valueOf(VoipStatus.TERMINATED.getValue());
                        }
                        C1814420xCv c1814420xCv = new C1814420xCv(false, null, numValueOf, "391", "update_room_error", 2);
                        AbstractC1814990xDq abstractC1814990xDq = this.LIZIZ.LIZ.LJJIIZ;
                        if (abstractC1814990xDq != null) {
                            abstractC1814990xDq.LIZIZ(c1814420xCv);
                        }
                    }
                }

                @Override // X.AbstractC1816510xGI, com.bytedance.android.xferrari.network.INetworkCallBack
                public final void onSuccess(Object obj, List list) {
                    VoipInfoV2 voipInfoV2;
                    Individual individual;
                    Integer numLJIIIIZZ;
                    C1816900xGv roomMetaData3;
                    String strLJIILJJIL;
                    ResultData resultData = (ResultData) obj;
                    XrRtcLogger xrRtcLogger2 = XrRtcLogger.LIZ;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("updateRoomInfoByPull onSuccess ");
                    sb2.append(resultData);
                    C1822560xQ3.LIZLLL(xrRtcLogger2, null, "RoomInfoSyncManagerTag", StringBuilderCache.release(sb2), 1);
                    if (resultData != null && (voipInfoV2 = (VoipInfoV2) resultData.getData()) != null) {
                        C1816960xH1 c1816960xH1 = this.LIZIZ;
                        Function1<ServerRoom, Unit> function12 = function1;
                        ServerRoom serverRoom3 = c1816960xH1.LIZ.LIZJ;
                        if (serverRoom3 != null) {
                            individual = serverRoom3.getIndividual();
                        } else {
                            individual = null;
                        }
                        voipInfoV2.setIndividual(individual);
                        ServerRoom serverRoom4 = c1816960xH1.LIZ.LIZJ;
                        if (serverRoom4 != null && (roomMetaData3 = serverRoom4.getRoomMetaData()) != null && (strLJIILJJIL = roomMetaData3.LJIILJJIL()) != null) {
                            XrWsHttpMixManager xrWsHttpMixManager = XrWsHttpMixManager.LIZ;
                            numLJIIIIZZ = XrWsHttpMixManager.LJIIIIZZ(strLJIILJJIL);
                        } else {
                            numLJIIIIZZ = null;
                        }
                        voipInfoV2.setAction_type(numLJIIIIZZ);
                        ServerRoom serverRoomLIZLLL = RoomDataConvertUtils.LIZLLL(voipInfoV2);
                        if (function12 != null) {
                            function12.invoke(serverRoomLIZLLL);
                        }
                        c1816960xH1.LIZ.LJJJJLI(serverRoomLIZLLL, RoomUpdateReason.PULL, null);
                    }
                }
            };
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("pullXrApiV3 ");
            sb2.append(c364701Na);
            C1822560xQ3.LIZLLL(xrRtcLogger, "XrApiManager", StringBuilderCache.release(sb2), null, 4);
            Lazy lazy = XQNetworkUtils.LIZ;
            XQNetworkUtils.LJFF(RtcConfig.LJIIJJI, "/im/voip/room/polling/v1/", new ArrayList(), c364701Na, abstractC1816510xGI, new TypeToken<ResultData<VoipInfoV2>>() { // from class: X.0xH5
            }.getType(), false, 192);
        }
    }

    public static void LIZLLL(C1816960xH1 c1816960xH1, Function1 function1, int i) {
        boolean z;
        if ((i & 1) != 0) {
            z = true;
        } else {
            z = false;
        }
        if ((i & 2) != 0) {
            function1 = null;
        }
        c1816960xH1.getClass();
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("resetSyncRoomInfoByPull, disposable = ");
        sb.append(c1816960xH1.LIZJ);
        C1822560xQ3.LIZLLL(xrRtcLogger, null, "RoomInfoSyncManagerTag", StringBuilderCache.release(sb), 1);
        if (c1816960xH1.LIZJ != null) {
            Disposable disposable = c1816960xH1.LIZJ;
            if (disposable != null) {
                disposable.dispose();
            }
            c1816960xH1.LIZJ = null;
            LJ(c1816960xH1);
        }
        if (z) {
            c1816960xH1.LJFF("resetSyncRoomInfoByPull", function1);
        }
    }
}
