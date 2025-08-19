package X;

import android.os.Message;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.broadcast.BroadcastService;
import com.bytedance.android.live.broadcast.monitor.LiveBroadcastBaseMonitor;
import com.bytedance.android.live.broadcast.utils.LiveStreamCallbackImpl;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.room.IRoomService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdk.config.setting.NewShellFragmentConfig;
import com.bytedance.android.livesdk.config.setting.NewStartLiveFragmentConfig;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdkapi.depend.live.ILiveRoomService;
import com.bytedance.android.livesdkapi.depend.model.live.LiveCoreSDKData;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.StreamUrl;
import com.bytedance.android.livesdkapi.service.ILiveUxTracer;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.collection.WeakHandler;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.avframework.livestreamv2.ILiveStream;
import java.util.Arrays;
import java.util.HashMap;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0QJi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C672510QJi implements ILiveStream.ILiveStreamInfoListener, WeakHandler.IHandler {
    public final InterfaceC639450Ovs a;
    public final DataCenter b;
    public final LiveMode c;
    public final InterfaceC631080OiN d;
    public boolean e;
    public boolean f;
    public boolean g;
    public final long h;
    public final WeakHandler i;
    public Function1<? super Boolean, Unit> j;
    public C0QKI k;
    public final RunnableC672520QJj l;

    /* renamed from: m, reason: collision with root package name */
    public C0QCN f2019m;

    @Override // com.bytedance.common.utility.collection.WeakHandler.IHandler
    public final void handleMsg(Message message) {
    }

    @Override // com.ss.avframework.livestreamv2.ILiveStream.ILiveStreamInfoListener
    public final /* synthetic */ void onInfo(int i, int i2, String str) {
        ILiveStream.ILiveStreamInfoListener.CC.$default$onInfo(this, i, i2, str);
    }

    public final void LIZ() {
        if (!new SSettingKey<Boolean>() { // from class: X.0QJk
            {
                Boolean bool = Boolean.TRUE;
            }
        }.getValue().booleanValue()) {
            return;
        }
        QmiHandler.removeCallbacks2(this.i, this.l);
        this.i.postDelayed(this.l, this.h);
    }

    public final void LIZIZ(boolean z) {
        DataCenter dataCenter = this.b;
        if (dataCenter == null) {
            return;
        }
        Object obj = dataCenter.get("data_live_core_video_started_capture", (String) Boolean.FALSE);
        Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        if (z && !zBooleanValue) {
            this.b.lambda$put$1("data_live_core_video_started_capture", Boolean.valueOf(z));
        }
    }

    @Override // com.ss.avframework.livestreamv2.ILiveStream.ILiveStreamInfoListener
    public final void onInfo(int i, int i2, final int i3) {
        boolean z;
        boolean z2;
        Room currentRoom;
        StreamUrl streamUrl;
        LiveCoreSDKData liveCoreSDKData;
        LiveCoreSDKData.PushData pushData;
        boolean z3 = true;
        if (i != 5) {
            if (i != 6) {
                if (i != 8) {
                    if (i != 9) {
                        if (i != 11) {
                            if (i != 16) {
                                if (i != 30) {
                                    if (i != 36) {
                                        if (i != 101) {
                                            if (i != 104) {
                                                if (i == 105) {
                                                    String str = String.format("%.2f", Arrays.copyOf(new Object[]{Float.valueOf(i2 / 100)}, 1));
                                                    Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                                                    HashMap map = new HashMap();
                                                    map.put("is_anchor", "true");
                                                    map.put("video_analysis_ti", str);
                                                    C2359291HGy.LIZLLL().sendLogAsync("livesdk_live_user_picture_vqscore_report", map, Room.class);
                                                    return;
                                                }
                                                return;
                                            }
                                            String str2 = String.format("%.2f", Arrays.copyOf(new Object[]{Float.valueOf(i2 / 100)}, 1));
                                            Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
                                            HashMap map2 = new HashMap();
                                            map2.put("is_anchor", "true");
                                            map2.put("video_analysis_si", str2);
                                            C2359291HGy.LIZLLL().sendLogAsync("livesdk_live_user_picture_vqscore_report", map2, Room.class);
                                            return;
                                        }
                                        this.i.post(new Runnable() { // from class: X.0Oux
                                            public CallbackRunnable _d_p;

                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                InterfaceC631080OiN interfaceC631080OiN = this.a.d;
                                                if (interfaceC631080OiN != null) {
                                                    interfaceC631080OiN.onNetworkStatus(i3);
                                                }
                                            }
                                        });
                                        return;
                                    }
                                    InterfaceC631080OiN interfaceC631080OiN = this.d;
                                    if (interfaceC631080OiN == null) {
                                        return;
                                    }
                                    if (i2 != 1) {
                                        z3 = false;
                                    }
                                    interfaceC631080OiN.reportBroadcastSilent(z3);
                                    return;
                                }
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("MSG_INFO_CAPTURE_FIRST_FRAME ");
                                sb.append(this.e);
                                sb.append(' ');
                                sb.append(i2);
                                ALogger.d("LiveStreamInfoListener", StringBuilderCache.release(sb));
                                ILiveRoomService iLiveRoomService = (ILiveRoomService) ServiceManager.getService(IRoomService.class);
                                if (iLiveRoomService != null && (currentRoom = iLiveRoomService.getCurrentRoom()) != null && (streamUrl = currentRoom.getStreamUrl()) != null && (liveCoreSDKData = streamUrl.getLiveCoreSDKData()) != null && (pushData = liveCoreSDKData.pushData) != null && !pushData.preSchedule) {
                                    z2 = true;
                                } else {
                                    z2 = false;
                                }
                                LiveBroadcastBaseMonitor.LIZIZ(this.c, "first_frame_captured", !z2);
                                if (!this.e) {
                                    return;
                                }
                                long jCurrentTimeMillis = System.currentTimeMillis();
                                RxBus.LIZJ().LIZ(new C0CMH());
                                HashMap map3 = new HashMap();
                                String strLIZ = C1133304Oq.LIZ(this.c);
                                map3.put("live_type", strLIZ);
                                map3.put("capture_first_frame", String.valueOf(jCurrentTimeMillis));
                                C2359291HGy.LIZLLL().sendLog("livesdk_performance_anchor_create_room_duration", map3, new Object[0]);
                                IService iServiceLJIIJ = ServiceManager.LJIIJ(ILiveUxTracer.class);
                                Intrinsics.checkNotNullExpressionValue(iServiceLJIIJ, "requireService(...)");
                                ILiveUxTracer iLiveUxTracer = (ILiveUxTracer) iServiceLJIIJ;
                                if (iLiveUxTracer.getTimeStamp("start_live", "start") <= 0) {
                                    return;
                                }
                                iLiveUxTracer.recordTimeStamp("start_live", "end");
                                long sceneDurationMs = iLiveUxTracer.getSceneDurationMs("start_live", "start", "end");
                                HashMap map4 = new HashMap();
                                map4.put("live_type", strLIZ);
                                map4.put("duration", String.valueOf(sceneDurationMs));
                                map4.put("is_new", String.valueOf(iLiveUxTracer.getArgument("new_anchor")));
                                map4.put("is_pre_verify", String.valueOf(iLiveUxTracer.getArgument("interrupt_verify")));
                                iLiveUxTracer.reset();
                                C2359291HGy.LIZLLL().sendLog("livesdk_performance_anchor_live_create_duration_moniter", map4, new Object[0]);
                                return;
                            }
                            if (i3 != 5 || i2 != 5 || !((Boolean) this.b.get("data_is_need_wait_encoder_format_changed_msg", (String) Boolean.FALSE)).booleanValue()) {
                                return;
                            }
                            this.b.lambda$put$1("cdm_video_encoder_format_changed", Boolean.TRUE);
                            return;
                        }
                        HashMap map5 = new HashMap();
                        map5.put("live_type", C1133304Oq.LIZ(this.c));
                        map5.put("rtmp_connected", String.valueOf(System.currentTimeMillis()));
                        C2359291HGy.LIZLLL().sendLog("livesdk_performance_anchor_create_room_duration", map5, new Object[0]);
                        return;
                    }
                    this.f = false;
                    LIZ();
                    return;
                }
                this.f = true;
                LIZ();
                return;
            }
            ALogger.d("LiveStreamInfoListener", "MSG_INFO_VIDEO_STOPED_CAPTURE");
            this.e = false;
            LIZ();
            LIZIZ(this.e);
            return;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("MSG_INFO_VIDEO_STARTED_CAPTURE ");
        sb2.append(i2);
        ALogger.d("LiveStreamInfoListener", StringBuilderCache.release(sb2));
        this.e = true;
        LIZ();
        LIZIZ(this.e);
        long jCurrentTimeMillis2 = System.currentTimeMillis() - C1445270nbW.LJ;
        if (jCurrentTimeMillis2 > 0) {
            z = true;
        } else {
            z = false;
        }
        if (jCurrentTimeMillis2 >= ImSdkSlowDbOpCostLimitSettings.DEFAULT) {
            z3 = false;
        }
        if (!(z & z3)) {
            return;
        }
        HashMap map6 = new HashMap();
        map6.put("is_live", ProfileManager.VERSION);
        map6.put(Scene.SCENE_SERVICE, "camera");
        map6.put("live_type", C1133304Oq.LIZ(LiveMode.VIDEO));
        map6.put("duration", String.valueOf(jCurrentTimeMillis2));
        C2359291HGy.LIZLLL().sendLog("livesdk_performance_anchor_bhv_monitor", map6, new Object[0]);
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [X.0QJj] */
    public C672510QJi(InterfaceC639450Ovs interfaceC639450Ovs, DataCenter dataCenter, LiveMode liveMode, LiveStreamCallbackImpl liveStreamCallbackImpl, final C0QK2 c0qk2) {
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        this.a = interfaceC639450Ovs;
        this.b = dataCenter;
        this.c = liveMode;
        this.d = liveStreamCallbackImpl;
        this.h = 200L;
        WeakHandler weakHandler = new WeakHandler(this);
        QmiHandler.setName2(weakHandler, "LiveStreamInfoListener_<init>_mWeakHandler");
        this.i = weakHandler;
        this.l = new Runnable() { // from class: X.0QJj
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                boolean z;
                C672510QJi c672510QJi = this.a;
                if (c672510QJi.e && c672510QJi.f) {
                    z = true;
                } else {
                    z = false;
                }
                if (z != c672510QJi.g) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("onRecordEnableChanged,enable=");
                    sb.append(z);
                    ALogger.d("LiveStreamInfoListener", StringBuilderCache.release(sb));
                    this.a.getClass();
                    if (NewShellFragmentConfig.LIZ()) {
                        C672510QJi c672510QJi2 = this.a;
                        C0QKI c0qki = c672510QJi2.k;
                        InterfaceC638270Oty interfaceC638270OtyLJ = null;
                        if (c0qki != null && c0qki.LJ(InterfaceC672660QJx.class, c672510QJi2) != null) {
                            C672510QJi c672510QJi3 = this.a;
                            C0QKI c0qki2 = c672510QJi3.k;
                            if (c0qki2 != null) {
                                interfaceC638270OtyLJ = c0qki2.LJ(InterfaceC672660QJx.class, c672510QJi3);
                            }
                            InterfaceC672660QJx interfaceC672660QJx = (InterfaceC672660QJx) interfaceC638270OtyLJ;
                            if (interfaceC672660QJx != null) {
                                interfaceC672660QJx.switchRecordEnable(z);
                            }
                        } else {
                            C0QK2 c0qk22 = c0qk2;
                            if (c0qk22 != null) {
                                c0qk22.switchRecordEnable(z);
                            }
                        }
                    } else {
                        C0QK2 c0qk23 = c0qk2;
                        if (c0qk23 != null) {
                            c0qk23.switchRecordEnable(z);
                        }
                    }
                    C672510QJi c672510QJi4 = this.a;
                    c672510QJi4.g = z;
                    Lazy lazy = NewStartLiveFragmentConfig.LIZ;
                    if (NewStartLiveFragmentConfig.LIZ(c672510QJi4.c)) {
                        Function1<? super Boolean, Unit> function1 = this.a.j;
                        if (function1 != null) {
                            function1.invoke(Boolean.valueOf(z));
                        }
                        this.a.g = z;
                    }
                }
            }
        };
        BroadcastService.Companion.getClass();
        this.f2019m = ((C1454900nr3) BroadcastService.diComponent).LIZ().LIZ.LJIIJ.get();
    }
}
