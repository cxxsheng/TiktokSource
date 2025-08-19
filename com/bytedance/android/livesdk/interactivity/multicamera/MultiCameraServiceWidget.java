package com.bytedance.android.livesdk.interactivity.multicamera;

import X.C059N;
import X.C0C7H;
import X.C1673506aA;
import X.C1674706aM;
import X.C1683606bn;
import X.C1810806wJ;
import X.C274780Aj3;
import X.C289860BHp;
import X.C441660HDl;
import X.InterfaceC1583400rCJ;
import X.InterfaceC1683706bo;
import X.InterfaceC1698806eF;
import Y.AConsumerS91S0100000_3;
import android.content.Context;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.core.utils.DataCenterMiddlewareExKt;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.multicamera.CameraInfo;
import com.bytedance.android.live.multicamera.MultiCameraInfoList;
import com.bytedance.android.live.platformplayer.subcamera.SubStreamState;
import com.bytedance.android.livesdk.chatroom.event.BroadcastPauseEvent;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar_behavior.command.IconBubbleCommand;
import com.bytedance.android.livesdk.chatroom.widget.MiddlewareRoomRecyclableWidget;
import com.bytedance.android.livesdk.interactivity.multicamera.MultiCameraServiceWidget;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdk.log.filter.ILiveLogFilter;
import com.bytedance.android.livesdk.log.filter.IMiddlewareRoomFilter;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdkapi.depend.model.live.IBaseStreamUrl;
import com.bytedance.android.livesdkapi.depend.model.live.ILiveToolbarData;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.IToolbarComponentData;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.eventbus.ChangeCameraStreamEvent;
import com.bytedance.android.livesdkapi.toolbar.ToolbarBehaviorData;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.KVData;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS299S0000000_3;
import kotlin.jvm.internal.ALambdaS476S0200000_3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class MultiCameraServiceWidget extends MiddlewareRoomRecyclableWidget implements C059N, Observer<KVData> {
    public MultiCameraInfoList a;
    public CameraInfo b;
    public CameraInfo c;
    public CameraInfo d;
    public Disposable f;
    public final Map<Integer, InterfaceC1683706bo> e = new LinkedHashMap();
    public final C1810806wJ g = new InterfaceC1698806eF() { // from class: X.06wJ
        @Override // X.InterfaceC1698806eF
        public final void onChanged(Object obj) {
            Long lValueOf;
            Long lValueOf2;
            Integer num = (Integer) obj;
            if (num != null && num.intValue() == 2) {
                CameraInfo cameraInfo = this.a.b;
                if (cameraInfo != null) {
                    lValueOf = Long.valueOf(cameraInfo.getCameraId());
                } else {
                    lValueOf = null;
                }
                CameraInfo cameraInfo2 = this.a.d;
                if (cameraInfo2 != null) {
                    lValueOf2 = Long.valueOf(cameraInfo2.getCameraId());
                } else {
                    lValueOf2 = null;
                }
                if (!Intrinsics.areEqual(lValueOf, lValueOf2)) {
                    this.a.Wc();
                    C441660HDl.LIZ("Put CMD_CURRENT_SUB_CAMERA_EXIT_LINK_ONLINE");
                    DataCenter dataCenter = this.a.dataCenter;
                    if (dataCenter != null) {
                        dataCenter.lambda$put$1("cmd_current_sub_camera_exit_online", Boolean.TRUE);
                    }
                    Disposable disposable = this.a.f;
                    if (disposable != null) {
                        disposable.dispose();
                    }
                    MultiCameraServiceWidget multiCameraServiceWidget = this.a;
                    multiCameraServiceWidget.f = null;
                    multiCameraServiceWidget.b = multiCameraServiceWidget.d;
                    multiCameraServiceWidget.c = null;
                    multiCameraServiceWidget.Ig();
                }
            }
        }
    };
    public final Lazy h = LazyKt__LazyJVMKt.lazy(AFLambdaS299S0000000_3.get$arr$(301));
    public final Lazy i = LazyKt__LazyJVMKt.lazy(AFLambdaS299S0000000_3.get$arr$(302));

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onInit(Object[] objArr) {
    }

    @Override // com.bytedance.android.livesdk.chatroom.widget.MiddlewareRoomRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onStart() {
        super.onStart();
    }

    public final void Ig() {
        ILiveLogFilter filter = MiddlewareLiveLogger.inst().getFilter(IRoom.class);
        if (filter != null && (filter instanceof IMiddlewareRoomFilter)) {
            ((IMiddlewareRoomFilter) filter).setCurrentCameraInfo(this.b);
        }
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter != null) {
            dataCenter.lambda$put$1("cmd_current_camera_info", this.b);
        }
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onUnload() {
        InterfaceC1583400rCJ interfaceC1583400rCJLIZ = C1674706aM.LIZ(this.dataCenter, this.dataContext);
        if (interfaceC1583400rCJLIZ != null) {
            interfaceC1583400rCJLIZ.g5().setValue(null);
        }
        C0C7H.LJIIJ().LJIIIZ(this.g);
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter != null) {
            dataCenter.removeObserver(this);
        }
        Disposable disposable = this.f;
        if (disposable != null) {
            disposable.dispose();
        }
        this.f = null;
        ((LinkedHashMap) this.e).clear();
        this.b = null;
        this.a = null;
        this.d = null;
        Ig();
    }

    @Override // X.C059N
    public final void Wc() {
        IRoom iRoomMiddlewareRoom;
        long roomId;
        DataCenter dataCenter = this.dataCenter;
        IBaseStreamUrl streamUrl = null;
        if (dataCenter != null) {
            iRoomMiddlewareRoom = DataCenterMiddlewareExKt.middlewareRoom(dataCenter);
        } else {
            iRoomMiddlewareRoom = null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Exit Sub Camera:");
        sb.append(this.b);
        sb.append(", Switch To Main Camera:");
        sb.append(this.d);
        C441660HDl.LIZ(StringBuilderCache.release(sb));
        CameraInfo cameraInfo = this.d;
        if (cameraInfo != null) {
            ChangeCameraStreamEvent changeCameraStreamEvent = new ChangeCameraStreamEvent();
            changeCameraStreamEvent.setCameraId(cameraInfo.getCameraId());
            changeCameraStreamEvent.setStreamId(cameraInfo.getStreamId());
            changeCameraStreamEvent.setCameraType(cameraInfo.getCameraType());
            changeCameraStreamEvent.setCameraLoadingText(cameraInfo.getSwitchingText());
            changeCameraStreamEvent.setCameraScene(cameraInfo.getCameraScene());
            if (iRoomMiddlewareRoom != null) {
                streamUrl = iRoomMiddlewareRoom.getStreamUrl();
            }
            changeCameraStreamEvent.setStreamUrl(streamUrl);
            if (iRoomMiddlewareRoom != null) {
                roomId = iRoomMiddlewareRoom.getRoomId();
            } else {
                roomId = 0;
            }
            changeCameraStreamEvent.LJFF = roomId;
            this.c = cameraInfo;
            RxBus.LIZJ().LIZ(changeCameraStreamEvent);
        }
    }

    @Override // X.C059N
    public final void f0() {
        String string;
        C441660HDl.LIZ("showMultiCameraToolbarGuide");
        if (((Boolean) ((C289860BHp) this.h.getValue()).LIZ()).booleanValue()) {
            Context context = this.context;
            if (context == null || (string = context.getString(R.string.__res_0x7f11a6f3)) == null) {
                string = "";
            }
            C1673506aA.LJFF().LIZLLL(ToolbarButton.MULTI_CAMERA, new IconBubbleCommand(string, null, null, 5, null, null, 0, 0, MapsKt__MapsKt.emptyMap(), 1, null, null, null));
            ((C289860BHp) this.h.getValue()).LIZIZ(Boolean.FALSE);
        }
    }

    @Override // X.C059N
    public final void h6() {
        List<CameraInfo> camerasInfo;
        Integer numValueOf;
        Long lValueOf;
        Long lValueOf2;
        MultiCameraInfoList multiCameraInfoList;
        List<CameraInfo> camerasInfo2;
        CameraInfo cameraInfo;
        Pair pair;
        List<CameraInfo> camerasInfo3;
        Integer bizType;
        IRoom iRoomMiddlewareRoom;
        long roomId;
        String str;
        BroadcastPauseEvent broadcastPauseEvent;
        int i;
        Object objLast;
        List<CameraInfo> camerasInfo4;
        MultiCameraInfoList multiCameraInfoList2 = this.a;
        IBaseStreamUrl streamUrl = null;
        if (multiCameraInfoList2 != null) {
            camerasInfo = multiCameraInfoList2.getCamerasInfo();
        } else {
            camerasInfo = null;
        }
        CameraInfo cameraInfo2 = this.b;
        CameraInfo cameraInfo3 = this.d;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("cameraInfo Size:");
        if (camerasInfo != null) {
            numValueOf = Integer.valueOf(camerasInfo.size());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        sb.append(", Curr Camera Id:");
        if (cameraInfo2 != null) {
            lValueOf = Long.valueOf(cameraInfo2.getCameraId());
        } else {
            lValueOf = null;
        }
        sb.append(lValueOf);
        sb.append(" Main Camera Id:");
        if (cameraInfo3 != null) {
            lValueOf2 = Long.valueOf(cameraInfo3.getCameraId());
        } else {
            lValueOf2 = null;
        }
        sb.append(lValueOf2);
        C441660HDl.LIZ(StringBuilderCache.release(sb));
        if (this.c == null && (multiCameraInfoList = this.a) != null && (camerasInfo2 = multiCameraInfoList.getCamerasInfo()) != null && camerasInfo2.size() >= 2) {
            CameraInfo cameraInfo4 = this.b;
            CameraInfo cameraInfo5 = this.d;
            if (cameraInfo4 != null && cameraInfo5 != null) {
                if (cameraInfo4.getCameraId() != cameraInfo5.getCameraId()) {
                    Boolean bool = Boolean.TRUE;
                    MultiCameraInfoList multiCameraInfoList3 = this.a;
                    if (multiCameraInfoList3 != null && (camerasInfo4 = multiCameraInfoList3.getCamerasInfo()) != null) {
                        objLast = CollectionsKt___CollectionsKt.last((List<? extends Object>) camerasInfo4);
                    } else {
                        objLast = null;
                    }
                    pair = TuplesKt.to(bool, objLast);
                } else {
                    Boolean bool2 = Boolean.FALSE;
                    MultiCameraInfoList multiCameraInfoList4 = this.a;
                    if (multiCameraInfoList4 != null && (camerasInfo3 = multiCameraInfoList4.getCamerasInfo()) != null) {
                        cameraInfo = camerasInfo3.get(0);
                    } else {
                        cameraInfo = null;
                    }
                    pair = TuplesKt.to(bool2, cameraInfo);
                }
                boolean zBooleanValue = ((Boolean) pair.getFirst()).booleanValue();
                CameraInfo cameraInfo6 = (CameraInfo) pair.getSecond();
                if (!zBooleanValue) {
                    DataCenter dataCenter = this.dataCenter;
                    if (dataCenter != null && (broadcastPauseEvent = (BroadcastPauseEvent) dataCenter.get("data_broadcast_pause_state", (String) null)) != null && ((i = broadcastPauseEvent.LIZ) == 1 || i == 2)) {
                        ToastUtil.centerToast(R.string.__res_0x7f1191b2);
                        return;
                    } else if (C0C7H.LJIIJ().LJIIL()) {
                        ToastUtil.centerToast(R.string.__res_0x7f11a76f);
                        return;
                    }
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("Switch To Camera:");
                sb2.append(cameraInfo6);
                C441660HDl.LIZ(StringBuilderCache.release(sb2));
                if (cameraInfo6 == null) {
                    return;
                }
                Map<Integer, InterfaceC1683706bo> map = this.e;
                MultiCameraInfoList multiCameraInfoList5 = this.a;
                if (multiCameraInfoList5 != null) {
                    bizType = multiCameraInfoList5.getBizType();
                } else {
                    bizType = null;
                }
                InterfaceC1683706bo interfaceC1683706bo = (InterfaceC1683706bo) ((LinkedHashMap) map).get(bizType);
                if (interfaceC1683706bo != null) {
                    Context context = getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    if (interfaceC1683706bo.LIZ(zBooleanValue, cameraInfo4, cameraInfo6, context)) {
                        return;
                    }
                }
                DataCenter dataCenter2 = this.dataCenter;
                if (dataCenter2 != null) {
                    iRoomMiddlewareRoom = DataCenterMiddlewareExKt.middlewareRoom(dataCenter2);
                } else {
                    iRoomMiddlewareRoom = null;
                }
                this.c = cameraInfo6;
                ChangeCameraStreamEvent changeCameraStreamEvent = new ChangeCameraStreamEvent();
                changeCameraStreamEvent.setCameraId(cameraInfo6.getCameraId());
                changeCameraStreamEvent.setStreamId(cameraInfo6.getStreamId());
                changeCameraStreamEvent.setCameraType(cameraInfo6.getCameraType());
                changeCameraStreamEvent.setCameraLoadingText(cameraInfo6.getSwitchingText());
                changeCameraStreamEvent.setCameraScene(cameraInfo6.getCameraScene());
                if (iRoomMiddlewareRoom != null) {
                    streamUrl = iRoomMiddlewareRoom.getStreamUrl();
                }
                changeCameraStreamEvent.setStreamUrl(streamUrl);
                if (iRoomMiddlewareRoom != null) {
                    roomId = iRoomMiddlewareRoom.getRoomId();
                } else {
                    roomId = 0;
                }
                changeCameraStreamEvent.LJFF = roomId;
                RxBus.LIZJ().LIZ(changeCameraStreamEvent);
                DataCenter dataCenter3 = this.dataCenter;
                if (dataCenter3 != null) {
                    dataCenter3.lambda$put$1("cmd_enter_sub_camera_time", Long.valueOf(System.currentTimeMillis()));
                }
                int cameraScene = cameraInfo6.getCameraScene();
                MiddlewareLiveLogger middlewareLiveLoggerInst = MiddlewareLiveLogger.inst();
                Pair[] pairArr = new Pair[2];
                pairArr[0] = TuplesKt.to("entrance_action_type", "click");
                if (cameraScene == 1) {
                    str = ProfileManager.VERSION;
                } else {
                    str = "0";
                }
                pairArr[1] = TuplesKt.to("is_vr_multicamera", str);
                middlewareLiveLoggerInst.sendLog("livesdk_live_multicamera_entrance", MapsKt__MapsKt.mapOf(pairArr), IRoom.class, C274780Aj3.class);
            }
        }
    }

    @Override // X.C059N
    public final void w4(C1683606bn callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.e.put(1, callback);
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        ToolbarBehaviorData toolbarBehaviorData;
        int i;
        Integer bizType;
        long cameraId;
        List<CameraInfo> camerasInfo;
        Integer bizType2;
        String str;
        String str2;
        String str3;
        Map<String, String> map;
        Map<String, String> map2;
        Map<String, String> map3;
        String switchSuccessToast;
        String switchSuccessToast2;
        KVData kVData = (KVData) obj;
        if (kVData != null) {
            String key = kVData.getKey();
            int iHashCode = key.hashCode();
            if (iHashCode != -435307162) {
                if (iHashCode == 795622401 && key.equals("cmd_current_sub_camera_state")) {
                    Object data = kVData.getData();
                    if (data instanceof SubStreamState.SubStreamOut) {
                        Disposable disposable = this.f;
                        if (disposable != null) {
                            disposable.dispose();
                        }
                        this.f = null;
                        CameraInfo cameraInfo = this.c;
                        this.b = cameraInfo;
                        this.c = null;
                        if (cameraInfo != null && (switchSuccessToast2 = cameraInfo.getSwitchSuccessToast()) != null && switchSuccessToast2.length() > 0) {
                            ToastUtil.centerToast(switchSuccessToast2);
                        }
                    } else if (data instanceof SubStreamState.SubStreamError) {
                        Disposable disposable2 = this.f;
                        if (disposable2 != null) {
                            disposable2.dispose();
                        }
                        this.f = null;
                        this.c = null;
                    } else if (data instanceof SubStreamState.SubStreamLoading) {
                        Disposable disposable3 = this.f;
                        if (disposable3 != null) {
                            disposable3.dispose();
                        }
                        this.f = null;
                    } else {
                        CameraInfo cameraInfo2 = this.c;
                        this.b = cameraInfo2;
                        this.c = null;
                        if (cameraInfo2 != null && (switchSuccessToast = cameraInfo2.getSwitchSuccessToast()) != null && switchSuccessToast.length() > 0) {
                            ToastUtil.centerToast(switchSuccessToast);
                        }
                        MultiCameraInfoList multiCameraInfoList = this.a;
                        if (multiCameraInfoList != null && (bizType2 = multiCameraInfoList.getBizType()) != null && bizType2.intValue() == 1 && ((Boolean) ((C289860BHp) this.i.getValue()).LIZ()).booleanValue()) {
                            IconBubbleCommand iconBubbleCommand = new IconBubbleCommand(this.context.getString(R.string.__res_0x7f11a6f2), null, null, 5, null, null, 0, 0, MapsKt__MapsKt.emptyMap(), 1, null, null, null);
                            this.f = Observable.timer(10L, TimeUnit.SECONDS).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS476S0200000_3(this, iconBubbleCommand, 110), 521));
                            int i2 = iconBubbleCommand.LIZLLL * 1000;
                            HashMap map4 = new HashMap();
                            ILiveLogFilter filter = MiddlewareLiveLogger.inst().getFilter(C274780Aj3.class);
                            if (filter == null || (map3 = filter.getMap()) == null || (str = map3.get("action_type")) == null) {
                                str = "";
                            }
                            if (filter == null || (map2 = filter.getMap()) == null || (str2 = map2.get("enter_from_merge")) == null) {
                                str2 = "";
                            }
                            if (filter == null || (map = filter.getMap()) == null || (str3 = map.get("enter_method")) == null) {
                                str3 = "";
                            }
                            map4.put("enter_from_merge", str2);
                            map4.put("enter_method", str3);
                            map4.put("room_id", "null");
                            map4.put("anchor_id", "");
                            map4.put("action_type", str);
                            map4.put("duration", String.valueOf(i2));
                            map4.put("bubble_type", "退出VR");
                            MiddlewareLiveLogger.inst().sendLog("livesdk_live_vr_bubble_show", map4, new Object[0]);
                        }
                    }
                    Ig();
                    return;
                }
                return;
            }
            if (!key.equals("cmd_specific_behavior_un_loaded") || (toolbarBehaviorData = (ToolbarBehaviorData) kVData.getData()) == null || toolbarBehaviorData.LIZLLL != 42 || toolbarBehaviorData.LIZIZ) {
                return;
            }
            MultiCameraInfoList multiCameraInfoList2 = this.a;
            if (multiCameraInfoList2 != null && (camerasInfo = multiCameraInfoList2.getCamerasInfo()) != null) {
                camerasInfo.clear();
            }
            CameraInfo cameraInfo3 = this.d;
            if (cameraInfo3 != null) {
                CameraInfo cameraInfo4 = this.b;
                if (cameraInfo4 != null) {
                    cameraId = cameraInfo4.getCameraId();
                } else {
                    cameraId = 0;
                }
                if (cameraId == cameraInfo3.getCameraId()) {
                    return;
                }
            }
            MultiCameraInfoList multiCameraInfoList3 = this.a;
            if (multiCameraInfoList3 != null && (bizType = multiCameraInfoList3.getBizType()) != null && bizType.intValue() == 1) {
                i = R.string.__res_0x7f11a6f5;
            } else {
                i = R.string.__res_0x7f11a6f4;
            }
            ToastUtil.centerToast(i);
            Wc();
        }
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onLoad(Object[] objArr) {
        boolean z;
        String str;
        DataCenter dataCenter;
        List<CameraInfo> camerasInfo;
        IRoom iRoomMiddlewareRoom;
        ILiveToolbarData toolbarData;
        List<IToolbarComponentData> toolbarDataList;
        Object next;
        String extraData;
        InterfaceC1583400rCJ interfaceC1583400rCJLIZ = C1674706aM.LIZ(this.dataCenter, this.dataContext);
        if (interfaceC1583400rCJLIZ != null) {
            interfaceC1583400rCJLIZ.g5().setValue(this);
        }
        DataCenter dataCenter2 = this.dataCenter;
        CameraInfo cameraInfo = null;
        if (dataCenter2 != null && (iRoomMiddlewareRoom = DataCenterMiddlewareExKt.middlewareRoom(dataCenter2)) != null && (toolbarData = iRoomMiddlewareRoom.getToolbarData()) != null && (toolbarDataList = toolbarData.getToolbarDataList()) != null) {
            Iterator<T> it = toolbarDataList.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (((IToolbarComponentData) next).getId() == 42) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            IToolbarComponentData iToolbarComponentData = (IToolbarComponentData) next;
            if (iToolbarComponentData != null && (extraData = iToolbarComponentData.getExtraData()) != null) {
                this.a = (MultiCameraInfoList) GsonProtectorUtils.fromJson(new Gson(), extraData, MultiCameraInfoList.class);
            }
        }
        MultiCameraInfoList multiCameraInfoList = this.a;
        if (multiCameraInfoList != null && (camerasInfo = multiCameraInfoList.getCamerasInfo()) != null && camerasInfo.size() > 1) {
            cameraInfo = (CameraInfo) CollectionsKt___CollectionsKt.last((List) camerasInfo);
        }
        this.b = cameraInfo;
        this.d = cameraInfo;
        DataCenter dataCenter3 = this.dataCenter;
        if (dataCenter3 != null) {
            dataCenter3.lambda$put$1("cmd_current_camera_info", cameraInfo);
        }
        MultiCameraInfoList multiCameraInfoList2 = this.a;
        if (multiCameraInfoList2 != null && (dataCenter = this.dataCenter) != null) {
            dataCenter.lambda$put$1("cmd_multicamera_biz_type", multiCameraInfoList2.getBizType());
        }
        if (this.a != null) {
            Integer num = (Integer) this.dataCenter.get("cmd_multicamera_biz_type", (String) (-1));
            if (num != null && num.intValue() == 1) {
                z = true;
            } else {
                z = false;
            }
            MiddlewareLiveLogger middlewareLiveLoggerInst = MiddlewareLiveLogger.inst();
            Pair[] pairArr = new Pair[2];
            pairArr[0] = TuplesKt.to("entrance_action_type", "show");
            if (z) {
                str = ProfileManager.VERSION;
            } else {
                str = "0";
            }
            pairArr[1] = TuplesKt.to("is_vr_multicamera", str);
            middlewareLiveLoggerInst.sendLog("livesdk_live_multicamera_entrance", MapsKt__MapsKt.mapOf(pairArr), Room.class, C274780Aj3.class);
        }
        Ig();
        DataCenter dataCenter4 = this.dataCenter;
        if (dataCenter4 != null) {
            dataCenter4.observe("cmd_current_sub_camera_state", this);
            dataCenter4.observe("cmd_specific_behavior_un_loaded", this);
        }
        C0C7H.LJIIJ().LJI(this.g);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MultiCameraServiceWidget onLoad CurrCamera:");
        sb.append(this.b);
        C441660HDl.LIZ(StringBuilderCache.release(sb));
    }
}
