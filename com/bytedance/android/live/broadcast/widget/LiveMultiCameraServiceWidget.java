package com.bytedance.android.live.broadcast.widget;

import X.C04YG;
import X.C0BVD;
import X.C0BVO;
import X.C0C5F;
import X.C1713006gX;
import X.C297850BfA;
import X.C303250Bns;
import X.C916080Zpz;
import X.C944660aa5;
import X.InterfaceC1162204Zt;
import X.InterfaceC1162704Zy;
import X.InterfaceC1702406ep;
import X.InterfaceC303280Bnv;
import Y.ACListenerS241S0200000_5;
import Y.AConsumerS94S0100000_6;
import android.content.Context;
import android.view.TextureView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.broadcast.LiveMultiCameraRtcManager;
import com.bytedance.android.live.broadcast.com.bytedance.android.live.broadcast.api.CommonMultiCameraApi;
import com.bytedance.android.live.broadcast.com.bytedance.android.live.broadcast.model.AudioLayout;
import com.bytedance.android.live.broadcast.com.bytedance.android.live.broadcast.model.MixLayout;
import com.bytedance.android.live.broadcast.com.bytedance.android.live.broadcast.model.VideoLayout;
import com.bytedance.android.live.broadcast.widget.LiveMultiCameraServiceWidget;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.monitor.NewBroadcastMonitor;
import com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.live.room.api.ssposter.util.QrCodeConfigHelper;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.padutils.PadOrientationHelperKt;
import com.bytedance.android.livesdk.widget.LiveDialog;
import com.bytedance.android.livesdkapi.depend.message.CameraDirectorNotifyMessage;
import com.bytedance.android.livesdkapi.depend.message.DeviceViewMessage;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.livesdkapi.depend.message.RTCInfo;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.crash.Npth;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.KVData;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.ugc.live.sdk.message.data.IMessage;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import com.ss.ugc.live.sdk.message.interfaces.OnMessageListener;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.schedulers.Schedulers;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.TuplesKt;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS355S0000000_3;
import kotlin.jvm.internal.ALambdaS132S1100000_6;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final class LiveMultiCameraServiceWidget extends LiveRecyclableWidget implements OnMessageListener, Observer<KVData> {
    public CompositeDisposable a;
    public DeviceViewMessage c;
    public final LiveMultiCameraRtcManager b = new LiveMultiCameraRtcManager(null);
    public final String d = "LiveMultiCameraServiceWidget";
    public final String e = "本机";
    public final C303250Bns f = new InterfaceC303280Bnv() { // from class: X.0Bns
        @Override // X.InterfaceC303280Bnv
        public final void LIZ(String[] strArr, int[] iArr) {
        }

        @Override // X.InterfaceC303280Bnv
        public final void onError(int i) {
        }

        @Override // X.InterfaceC303280Bnv
        public final void onInfo(int i, Object... params) {
            InterfaceC1702406ep<C0C5F> interfaceC1702406epBm1;
            C0C5F value;
            Object orNull;
            String str;
            InterfaceC1162204Zt<Room> room;
            Room value2;
            InterfaceC1702406ep<C0C5F> interfaceC1702406epBm12;
            C0C5F value3;
            String userId;
            String deviceModel;
            RTCInfo rtcInfo;
            Object[] objArr;
            Intrinsics.checkNotNullParameter(params, "params");
            String string = null;
            if (i != 4) {
                if (i == 11) {
                    try {
                        Object obj = params[0];
                        if ((obj instanceof Object[]) && (objArr = (Object[]) obj) != null) {
                            orNull = ArraysKt___ArraysKt.getOrNull(objArr, 0);
                        } else {
                            orNull = null;
                        }
                        if (orNull instanceof String) {
                            str = (String) orNull;
                        } else {
                            str = null;
                        }
                        String str2 = this.LIZ.d;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("MSG_INFO_FIRST_REMOTE_VIDEO：");
                        sb.append(str);
                        ALogger.d(str2, StringBuilderCache.release(sb));
                        C04YG c04yg = RoomContext.R9;
                        RoomContext roomContextLIZLLL = C04YG.LIZLLL(c04yg, null, 0L, 3);
                        if (roomContextLIZLLL != null && (interfaceC1702406epBm12 = roomContextLIZLLL.Bm1()) != null && (value3 = interfaceC1702406epBm12.getValue()) != null && value3.LIZIZ && QrCodeConfigHelper.LIZIZ(str)) {
                            DeviceViewMessage deviceViewMessage = this.LIZ.c;
                            if (deviceViewMessage != null && (rtcInfo = deviceViewMessage.getRtcInfo()) != null) {
                                userId = rtcInfo.getUserId();
                            } else {
                                userId = null;
                            }
                            if (Intrinsics.areEqual(str, userId)) {
                                String str3 = this.LIZ.d;
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("switchCurrentView：");
                                sb2.append(str);
                                ALogger.d(str3, StringBuilderCache.release(sb2));
                                LiveMultiCameraServiceWidget liveMultiCameraServiceWidget = this.LIZ;
                                Intrinsics.checkNotNull(str);
                                DeviceViewMessage deviceViewMessage2 = this.LIZ.c;
                                if (deviceViewMessage2 == null || (deviceModel = deviceViewMessage2.getDeviceModel()) == null) {
                                    deviceModel = "";
                                }
                                DataCenter dataCenter = liveMultiCameraServiceWidget.dataCenter;
                                if (dataCenter != null) {
                                    dataCenter.lambda$put$1("data_switch_camera_view", new String[]{str, deviceModel});
                                }
                                liveMultiCameraServiceWidget.b.LJFF = str;
                                this.LIZ.c = null;
                            }
                        }
                        RoomContext roomContextLIZLLL2 = C04YG.LIZLLL(c04yg, null, 0L, 3);
                        if (roomContextLIZLLL2 != null && (room = roomContextLIZLLL2.getRoom()) != null && (value2 = room.getValue()) != null) {
                            string = Long.valueOf(value2.getRoomId()).toString();
                        }
                        C944660aa5 c944660aa5LIZJ = NewBroadcastMonitor.LIZJ(NewBroadcastMonitor.SERVICE.ANCHOR_MULTICAMERA_SUBBROADCAST_RTC_JOIN, string, null, "subBroadcast");
                        c944660aa5LIZJ.LJIIIIZZ("mainDevice", "device_type");
                        c944660aa5LIZJ.LJIIIIZZ(str, "rtcUid");
                        c944660aa5LIZJ.LIZ().LIZ();
                        return;
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.l.bro.w.LiveMultiCameraServiceWidget$rtcEventListener$1", "oi", "java/lang/Exception", ProfileManager.VERSION);
                        ALogger.e(this.LIZ.d, String.valueOf(e.getMessage()));
                        return;
                    }
                }
                return;
            }
            ALogger.d(this.LIZ.d, "MSG_INFO_START_SUCCEED");
            try {
                LiveMultiCameraServiceWidget liveMultiCameraServiceWidget2 = this.LIZ;
                LiveMultiCameraRtcManager liveMultiCameraRtcManager = liveMultiCameraServiceWidget2.b;
                if (liveMultiCameraServiceWidget2.context != null) {
                    String rtcUid = liveMultiCameraRtcManager.LJ;
                    TextureView textureView = new TextureView(liveMultiCameraServiceWidget2.context);
                    Intrinsics.checkNotNullParameter(rtcUid, "rtcUid");
                    liveMultiCameraRtcManager.LIZIZ.put(rtcUid, textureView);
                } else {
                    ALogger.d(liveMultiCameraServiceWidget2.d, "insertCameraView error：context.resources is null");
                }
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.b.a.l.bro.w.LiveMultiCameraServiceWidget$rtcEventListener$1", "oi", "java/lang/Exception", ProfileManager.VERSION);
                String str4 = this.LIZ.d;
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("insertCameraView：");
                sb3.append(e2);
                ALogger.d(str4, StringBuilderCache.release(sb3));
            }
            RoomContext roomContextLIZLLL3 = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
            if (roomContextLIZLLL3 != null && (interfaceC1702406epBm1 = roomContextLIZLLL3.Bm1()) != null && (value = interfaceC1702406epBm1.getValue()) != null && value.LIZIZ) {
                LiveMultiCameraServiceWidget liveMultiCameraServiceWidget3 = this.LIZ;
                if (liveMultiCameraServiceWidget3.c == null) {
                    liveMultiCameraServiceWidget3.Ig(0L);
                }
            }
        }
    };

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onInit(Object[] objArr) {
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onUnload() {
        InterfaceC1162704Zy<C0BVO> interfaceC1162704ZyPo1;
        CompositeDisposable compositeDisposable = this.a;
        if (compositeDisposable != null) {
            compositeDisposable.dispose();
        }
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, this.dataCenter, 0L, 2);
        if (roomContextLIZLLL != null && (interfaceC1162704ZyPo1 = roomContextLIZLLL.po1()) != null) {
            interfaceC1162704ZyPo1.setValue(null);
        }
        Npth.removeTag("LiveMultiCameraType");
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        String key;
        InterfaceC1162204Zt<Room> room;
        Room value;
        KVData kVData = (KVData) obj;
        if (kVData != null) {
            key = kVData.getKey();
        } else {
            key = null;
        }
        if (Intrinsics.areEqual(key, "cmd_stop_live_broadcast")) {
            this.b.LIZIZ();
            RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
            if (roomContextLIZLLL != null && (room = roomContextLIZLLL.getRoom()) != null && (value = room.getValue()) != null) {
                long roomId = value.getRoomId();
                C1713006gX.LIZLLL().getClass();
                ((CommonMultiCameraApi) LiveClient.get().getService(CommonMultiCameraApi.class)).deleteView(Long.valueOf(roomId), "", 3, null).timeout(5L, TimeUnit.SECONDS).subscribeOn(Schedulers.io());
            }
        }
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onLoad(Object[] objArr) {
        InterfaceC1702406ep<IMessageManager> interfaceC1702406epLJIIL;
        IMessageManager value;
        InterfaceC1162704Zy<C0BVO> interfaceC1162704ZyPo1;
        this.a = new CompositeDisposable();
        this.dataCenter.observe("cmd_stop_live_broadcast", this);
        C04YG c04yg = RoomContext.R9;
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(c04yg, this.dataCenter, 0L, 2);
        if (roomContextLIZLLL != null && (interfaceC1162704ZyPo1 = roomContextLIZLLL.po1()) != null) {
            interfaceC1162704ZyPo1.setValue(this.b);
        }
        RoomContext roomContextLIZLLL2 = C04YG.LIZLLL(c04yg, null, 0L, 3);
        if (roomContextLIZLLL2 != null && (interfaceC1702406epLJIIL = roomContextLIZLLL2.LJIIL()) != null && (value = interfaceC1702406epLJIIL.getValue()) != null) {
            value.addMessageListener(MessageType.LIVE_MULTI_CAMERA_DIRECTOR.getIntType(), this);
            LiveMultiCameraRtcManager liveMultiCameraRtcManager = this.b;
            if (liveMultiCameraRtcManager != null) {
                liveMultiCameraRtcManager.LJIIIIZZ(this.f);
            }
        }
    }

    public final void Ig(Long l) {
        InterfaceC1162204Zt<Room> room;
        Room value;
        LiveMultiCameraRtcManager liveMultiCameraRtcManager = this.b;
        Long l2 = liveMultiCameraRtcManager.LJIIIIZZ;
        String str = liveMultiCameraRtcManager.LJ;
        if (l2 != null && str != null && str.length() != 0) {
            Long lValueOf = null;
            RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
            if (roomContextLIZLLL != null && (room = roomContextLIZLLL.getRoom()) != null && (value = room.getValue()) != null) {
                lValueOf = Long.valueOf(value.getRoomId());
            }
            String strLIZIZ = C916080Zpz.LIZIZ(new MixLayout(CollectionsKt__CollectionsJVMKt.listOf(new VideoLayout(l2.longValue())), CollectionsKt__CollectionsJVMKt.listOf(new AudioLayout(l2.longValue(), 1.0f))));
            C1713006gX.LIZLLL().getClass();
            RxUtilKt.LIZIZ(((CommonMultiCameraApi) LiveClient.get().getService(CommonMultiCameraApi.class)).switchView(lValueOf, l, l2, strLIZIZ, 3).timeout(9L, TimeUnit.SECONDS, Observable.error(new RuntimeException("load time out"))).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS132S1100000_6(this, str, 2), 16), new AConsumerS94S0100000_6((Function1) AFLambdaS355S0000000_3.get$arr$(20), 16)), this.a);
            return;
        }
        ToastUtil.centerToast(R.string.__res_0x7f11adf9);
    }

    @Override // com.ss.ugc.live.sdk.message.interfaces.OnMessageListener
    public final void onMessage(IMessage iMessage) {
        DataCenter dataCenter;
        RTCInfo rtcInfo;
        String userId;
        String deviceModel;
        String rtcExtraInfo;
        String userId2;
        Long viewId;
        String string;
        InterfaceC1162204Zt<Room> room;
        Room value;
        InterfaceC1702406ep<C0C5F> interfaceC1702406epBm1;
        C0C5F value2;
        DeviceViewMessage currentDeviceView;
        RTCInfo rtcInfo2;
        RTCInfo rtcInfo3;
        if (iMessage instanceof CameraDirectorNotifyMessage) {
            CameraDirectorNotifyMessage cameraDirectorNotifyMessage = (CameraDirectorNotifyMessage) iMessage;
            Integer status = cameraDirectorNotifyMessage.getStatus();
            boolean z = true;
            if (status != null && status.intValue() == 1) {
                DataCenter dataCenter2 = this.dataCenter;
                if (dataCenter2 != null) {
                    dataCenter2.lambda$put$1("data_multi_camera_stauts_visiable", Boolean.TRUE);
                }
                String str = this.d;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("mainDeviceJoinRtcRoom:");
                sb.append(this.b.LJI);
                ALogger.d(str, StringBuilderCache.release(sb));
                if (!this.b.LJI) {
                    Npth.addTags(MapsKt__MapsJVMKt.mapOf(TuplesKt.to("LiveMultiCameraType", "Anchor")));
                    DeviceViewMessage mainDeviceView = cameraDirectorNotifyMessage.getMainDeviceView();
                    if (mainDeviceView != null && (rtcInfo3 = mainDeviceView.getRtcInfo()) != null) {
                        rtcExtraInfo = rtcInfo3.getRtcExtraInfo();
                    } else {
                        rtcExtraInfo = null;
                    }
                    DeviceViewMessage mainDeviceView2 = cameraDirectorNotifyMessage.getMainDeviceView();
                    if (mainDeviceView2 != null && (rtcInfo2 = mainDeviceView2.getRtcInfo()) != null) {
                        userId2 = rtcInfo2.getUserId();
                    } else {
                        userId2 = null;
                    }
                    List listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{rtcExtraInfo, userId2});
                    if (!(listListOf instanceof Collection) || !listListOf.isEmpty()) {
                        Iterator it = listListOf.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                break;
                            } else if (it.next() == null) {
                                z = false;
                                break;
                            }
                        }
                    }
                    ALogger.d(this.d, "allNotNull:" + z);
                    if (z) {
                        LiveMultiCameraRtcManager liveMultiCameraRtcManager = this.b;
                        DataCenter dataCenter3 = this.dataCenter;
                        Intrinsics.checkNotNull(rtcExtraInfo);
                        Intrinsics.checkNotNull(userId2);
                        DeviceViewMessage mainDeviceView3 = cameraDirectorNotifyMessage.getMainDeviceView();
                        if (mainDeviceView3 != null) {
                            viewId = mainDeviceView3.getViewId();
                        } else {
                            viewId = null;
                        }
                        liveMultiCameraRtcManager.LIZJ(dataCenter3, rtcExtraInfo, userId2, viewId);
                        C04YG c04yg = RoomContext.R9;
                        RoomContext roomContextLIZLLL = C04YG.LIZLLL(c04yg, null, 0L, 3);
                        if (roomContextLIZLLL != null && (interfaceC1702406epBm1 = roomContextLIZLLL.Bm1()) != null && (value2 = interfaceC1702406epBm1.getValue()) != null && value2.LIZIZ && (currentDeviceView = cameraDirectorNotifyMessage.getCurrentDeviceView()) != null) {
                            this.c = currentDeviceView;
                        }
                        RoomContext roomContextLIZLLL2 = C04YG.LIZLLL(c04yg, this.dataCenter, 0L, 2);
                        if (roomContextLIZLLL2 != null && (room = roomContextLIZLLL2.getRoom()) != null && (value = room.getValue()) != null) {
                            string = Long.valueOf(value.getRoomId()).toString();
                        } else {
                            string = null;
                        }
                        C944660aa5 c944660aa5LIZJ = NewBroadcastMonitor.LIZJ(NewBroadcastMonitor.SERVICE.ANCHOR_MULTICAMERA_SUBBROADCAST_RTC_JOIN, string, null, "subBroadcast");
                        c944660aa5LIZJ.LJIIIIZZ("mainDevice", "device_type");
                        c944660aa5LIZJ.LJIIIIZZ(userId2, "rtcUid");
                        c944660aa5LIZJ.LIZ().LIZ();
                        return;
                    }
                    return;
                }
                return;
            }
            Integer status2 = cameraDirectorNotifyMessage.getStatus();
            if (status2 == null || status2.intValue() != 2) {
                return;
            }
            DeviceViewMessage subDeviceView = cameraDirectorNotifyMessage.getSubDeviceView();
            if (subDeviceView != null && (rtcInfo = subDeviceView.getRtcInfo()) != null && (userId = rtcInfo.getUserId()) != null) {
                if (Intrinsics.areEqual(userId, this.b.LJFF)) {
                    if (this.b.LJI) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        DeviceViewMessage subDeviceView2 = cameraDirectorNotifyMessage.getSubDeviceView();
                        if (subDeviceView2 == null || (deviceModel = subDeviceView2.getDeviceModel()) == null) {
                            deviceModel = "当前设备";
                        }
                        sb2.append(deviceModel);
                        sb2.append("已断开连接");
                        String strRelease = StringBuilderCache.release(sb2);
                        C0BVD c0bvdLIZ = C0BVD.LIZ();
                        Context context = this.context;
                        c0bvdLIZ.getClass();
                        LiveDialog.Builder builder = new LiveDialog.Builder(context, 10);
                        C297850BfA c297850BfA = builder.LIZ;
                        c297850BfA.LJIIJJI = false;
                        c297850BfA.LIZJ = strRelease;
                        c297850BfA.LIZLLL = "观众暂时无法看到画面，点击「确认」恢复显示本机画面直播";
                        builder.LIZJ(0, "确认", new ACListenerS241S0200000_5(this, cameraDirectorNotifyMessage, 0));
                        builder.LIZLLL(0, true);
                        builder.LJII();
                    }
                } else {
                    String toast = cameraDirectorNotifyMessage.getToast();
                    if (toast != null) {
                        PadOrientationHelperKt.centerToast(toast);
                    }
                }
            }
            Long connectedNum = cameraDirectorNotifyMessage.getConnectedNum();
            if ((connectedNum != null && connectedNum.longValue() > 0) || (dataCenter = this.dataCenter) == null) {
                return;
            }
            dataCenter.lambda$put$1("data_multi_camera_stauts_visiable", Boolean.FALSE);
        }
    }
}
