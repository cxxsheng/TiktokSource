package com.bytedance.android.live.pushstream;

import X.C062V;
import X.C1487450ohY;
import X.C1487500ohd;
import X.C1631590sS2;
import X.C2359291HGy;
import X.C630750Ohq;
import X.C631100OiP;
import X.C944660aa5;
import X.InterfaceC1487540ohh;
import X.InterfaceC630960OiB;
import X.InterfaceC631080OiN;
import X.InterfaceC912590ZkM;
import Y.AConsumerS102S0100000_15;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.monitor.NewBroadcastMonitor;
import com.bytedance.android.live.feature.api.FeatureType;
import com.bytedance.android.live.feature.api.IFeatureService;
import com.bytedance.android.live.performance.api.IPerfToolsService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.log.ILiveLogger;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.sharedpref.LivePluginProperties;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.avframework.livestreamv2.ILiveStream;
import io.reactivex.android.schedulers.AndroidSchedulers;
import java.util.Iterator;
import java.util.concurrent.TimeUnit;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS899S0100000_15;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes8.dex */
public final class LiveStream4$infoListener$1 implements ILiveStream.ILiveStreamInfoListener {
    public final /* synthetic */ LiveStream4 a;

    public LiveStream4$infoListener$1(LiveStream4 liveStream4) {
        this.a = liveStream4;
    }

    @Override // com.ss.avframework.livestreamv2.ILiveStream.ILiveStreamInfoListener
    public final /* synthetic */ void onInfo(int i, int i2, String str) {
        ILiveStream.ILiveStreamInfoListener.CC.$default$onInfo(this, i, i2, str);
    }

    @Override // com.ss.avframework.livestreamv2.ILiveStream.ILiveStreamInfoListener
    public final void onInfo(final int i, int i2, final int i3) {
        String str;
        int i4;
        LiveStream4 liveStream4 = this.a;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onInfo:code1:");
        sb.append(i);
        sb.append(",code2:");
        sb.append(i2);
        sb.append(",code3:");
        sb.append(i3);
        StringBuilderCache.release(sb);
        liveStream4.getClass();
        final LiveStream4 liveStream42 = this.a;
        liveStream42.LJIJJLI.post(new Runnable() { // from class: com.bytedance.android.live.pushstream.LiveStream4$infoListener$1.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                InterfaceC912590ZkM featureManager;
                int i5 = i;
                if (i5 != 2) {
                    if (i5 != 3) {
                        if (i5 != 5) {
                            if (i5 != 6) {
                                if (i5 != 11) {
                                    if (i5 != 13) {
                                        if (i5 != 15) {
                                            if (i5 != 30) {
                                                if (i5 != 102) {
                                                    if (i5 == 103) {
                                                        LiveStream4 liveStream43 = liveStream42;
                                                        int i6 = i3;
                                                        liveStream43.LJIILL = i6;
                                                        InterfaceC631080OiN interfaceC631080OiN = liveStream43.LJIIL;
                                                        if (interfaceC631080OiN != null) {
                                                            interfaceC631080OiN.onInfo(i6 / 1000.0f);
                                                        }
                                                        IFeatureService iFeatureService = (IFeatureService) ServiceManager.getService(IFeatureService.class);
                                                        if (iFeatureService != null && (featureManager = iFeatureService.getFeatureManager()) != null) {
                                                            featureManager.LJIILL("real_transport_bitrate", Integer.valueOf(i3), FeatureType.DYNAMIC);
                                                        }
                                                        IPerfToolsService iPerfToolsService = C630750Ohq.LIZ;
                                                        return;
                                                    }
                                                    return;
                                                }
                                                LiveStream4 liveStream44 = liveStream42;
                                                int i7 = i3;
                                                liveStream44.LJIILJJIL = i7;
                                                InterfaceC631080OiN interfaceC631080OiN2 = liveStream44.LJIIL;
                                                if (interfaceC631080OiN2 != null) {
                                                    interfaceC631080OiN2.onInfo(i7 / 1000.0f);
                                                }
                                                IPerfToolsService iPerfToolsService2 = C630750Ohq.LIZ;
                                                return;
                                            }
                                            liveStream42.LIZJ.LIZIZ = 1;
                                            ILiveLogger iLiveLoggerLIZLLL = C2359291HGy.LIZLLL();
                                            long jCurrentTimeMillis = System.currentTimeMillis();
                                            Long lLIZ = LivePluginProperties.CURRENT_PREVIEW_START_LIVE_BUTTON_CLICK_TIME.LIZ();
                                            Intrinsics.checkNotNullExpressionValue(lLIZ, "getValue(...)");
                                            iLiveLoggerLIZLLL.sendLogAsync("livesdk_anchor_perf_monitor", MapsKt__MapsKt.mapOf(TuplesKt.to(Scene.SCENE_SERVICE, LiveMode.VIDEO.sceneName), TuplesKt.to("duration", String.valueOf(jCurrentTimeMillis - lLIZ.longValue())), TuplesKt.to("stage", "start_live_first_frame_load_time")), Room.class);
                                            if (!C062V.LIZ.getValue().booleanValue()) {
                                                return;
                                            }
                                            RxBus.LIZJ().LIZ(new Object() { // from class: X.0OiO
                                            });
                                            return;
                                        }
                                        LiveStream4 liveStream45 = liveStream42;
                                        liveStream45.LJIIZILJ = true;
                                        InterfaceC631080OiN interfaceC631080OiN3 = liveStream45.LJIIL;
                                        if (interfaceC631080OiN3 == null) {
                                            return;
                                        }
                                        interfaceC631080OiN3.onReconnect();
                                        return;
                                    }
                                    long jCurrentTimeMillis2 = System.currentTimeMillis();
                                    LiveStream4 liveStream46 = liveStream42;
                                    if (jCurrentTimeMillis2 - liveStream46.LJIJI <= 5000) {
                                        return;
                                    }
                                    liveStream46.LJIJI = System.currentTimeMillis();
                                    InterfaceC631080OiN interfaceC631080OiN4 = liveStream42.LJIIL;
                                    if (interfaceC631080OiN4 == null) {
                                        return;
                                    }
                                    interfaceC631080OiN4.onNetworkLow();
                                    return;
                                }
                                LiveStream4 liveStream47 = liveStream42;
                                if (liveStream47.LJIIZILJ) {
                                    liveStream47.LJIIZILJ = false;
                                    InterfaceC631080OiN interfaceC631080OiN5 = liveStream47.LJIIL;
                                    if (interfaceC631080OiN5 != null) {
                                        interfaceC631080OiN5.onReconnected();
                                    }
                                }
                                long jCurrentTimeMillis3 = System.currentTimeMillis();
                                LiveStream4 liveStream48 = liveStream42;
                                if (jCurrentTimeMillis3 - liveStream48.LJIJI <= 5000) {
                                    return;
                                }
                                liveStream48.LJIJI = System.currentTimeMillis();
                                InterfaceC631080OiN interfaceC631080OiN6 = liveStream42.LJIIL;
                                if (interfaceC631080OiN6 == null) {
                                    return;
                                }
                                interfaceC631080OiN6.onNetworkLow();
                                return;
                            }
                            liveStream42.LIZJ.LIZIZ = 2;
                            RxBus.LIZJ().LIZ(new C631100OiP());
                            return;
                        }
                        LiveStream4 liveStream49 = liveStream42;
                        liveStream49.LIZJ.LIZIZ = 1;
                        liveStream49.LJJIJLIJ = C1631590sS2.LIZIZ(0L, 3L, TimeUnit.SECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS102S0100000_15((Function1) new ALambdaS899S0100000_15(liveStream42, 312), 136));
                        return;
                    }
                    LiveStream4 liveStream410 = liveStream42;
                    int i8 = liveStream410.LJIILIIL;
                    if (i8 == -1) {
                        return;
                    }
                    liveStream410.LJJIIZ(i8, null);
                    liveStream42.LJIILIIL = -1;
                    return;
                }
                ALogger.i("LiveStream4TAG", "MSG_INFO_STARTED_PUBLISH");
                InterfaceC631080OiN interfaceC631080OiN7 = liveStream42.LJIIL;
                if (interfaceC631080OiN7 == null) {
                    return;
                }
                interfaceC631080OiN7.onStreamStart();
            }
        });
        Integer numValueOf = Integer.valueOf(i2);
        Integer numValueOf2 = Integer.valueOf(i3);
        if (i != 11) {
            if (i != 27) {
                if (i != 30) {
                    if (i == 201) {
                        str = "NOTIFY_TOGGLE_CAMERA";
                    } else {
                        switch (i) {
                            case 4:
                                str = "VIDEO_STARTING_CAPTURE";
                                break;
                            case 5:
                                str = "VIDEO_STARTED_CAPTURE";
                                break;
                            case 6:
                                str = "VIDEO_STOPED_CAPTURE";
                                break;
                            case 7:
                                str = "AUDIO_STARTING_CAPTURE";
                                break;
                            case 8:
                                str = "AUDIO_STARTED_CAPTURE";
                                break;
                            case 9:
                                str = "AUDIO_STOPED_CAPTURE";
                                break;
                        }
                    }
                } else {
                    str = "CAPTURE_FIRST_FRAME";
                }
            } else {
                str = "RESOLUTION_CHANGED";
            }
        } else {
            str = "RTMP_CONNECTED";
        }
        if (i != 11) {
            if (i != 30) {
                if (i != 201) {
                    switch (i) {
                        case 4:
                        case 7:
                            i4 = 1;
                            break;
                        case 5:
                        case 8:
                            i4 = 2;
                            break;
                        case 6:
                        case 9:
                            i4 = 5;
                            break;
                        default:
                            i4 = 0;
                            break;
                    }
                } else {
                    i4 = 8;
                }
            } else {
                i4 = 9;
            }
        } else {
            i4 = 4;
        }
        C944660aa5 c944660aa5LIZJ = NewBroadcastMonitor.LIZJ(NewBroadcastMonitor.SERVICE.SERVICE_STREAM_ON_INFO_CODE, null, null, null);
        c944660aa5LIZJ.LJIILIIL(0);
        c944660aa5LIZJ.LIZJ(String.valueOf(i4));
        c944660aa5LIZJ.LJIIIIZZ(str, "code1");
        c944660aa5LIZJ.LJIIIIZZ(str, "status_msg");
        if (numValueOf != null) {
            c944660aa5LIZJ.LJIIIIZZ(Integer.valueOf(numValueOf.intValue()), "code2");
        }
        if (numValueOf2 != null) {
            c944660aa5LIZJ.LJIIIIZZ(Integer.valueOf(numValueOf2.intValue()), "code3");
        }
        c944660aa5LIZJ.LIZ().LIZ();
        if (i != 5) {
            if (i != 6) {
                if (i != 8) {
                    if (i == 9) {
                        NewBroadcastMonitor.LIZJ(NewBroadcastMonitor.SERVICE.SERVICE_STOP_AUDIO_CAPTURE, null, null, null);
                    }
                } else {
                    NewBroadcastMonitor.LJIIIZ(NewBroadcastMonitor.SERVICE.SERVICE_START_AUDIO_CAPTURE);
                }
            } else {
                NewBroadcastMonitor.LJIIIZ(NewBroadcastMonitor.SERVICE.SERVICE_STOP_VIDEO_CAPTURE);
            }
        } else {
            NewBroadcastMonitor.LJIIIZ(NewBroadcastMonitor.SERVICE.SERVICE_START_VIDEO_CAPTURE);
        }
        InterfaceC630960OiB interfaceC630960OiB = this.a.LIZ.LJIJJ;
        LiveStream4.LJJII(i, i2, i3);
        interfaceC630960OiB.i();
        this.a.getClass();
        LiveStream4.LJJII(i, i2, i3);
        ILiveStream.ILiveStreamInfoListener iLiveStreamInfoListener = this.a.LJFF;
        if (iLiveStreamInfoListener != null) {
            iLiveStreamInfoListener.onInfo(i, i2, i3);
        }
        Iterator<ILiveStream.ILiveStreamInfoListener> it = this.a.LJII.iterator();
        while (it.hasNext()) {
            it.next().onInfo(i, i2, i3);
        }
        if (i != 5) {
            if (i != 6) {
                if (i == 32) {
                    C1487500ohd.LJFF(this.a.hashCode(), i2);
                    return;
                }
                return;
            }
            InterfaceC1487540ohh interfaceC1487540ohh = C1487450ohY.LIZJ;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(this.a.hashCode());
            sb2.append(" MSG_INFO_VIDEO_STOPED_CAPTURE, code2=");
            sb2.append(i2);
            sb2.append(", code3=");
            sb2.append(i3);
            interfaceC1487540ohh.LIZ(StringBuilderCache.release(sb2));
            C1487500ohd.LJI(this.a.hashCode(), 0);
            return;
        }
        InterfaceC1487540ohh interfaceC1487540ohh2 = C1487450ohY.LIZJ;
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append(this.a.hashCode());
        sb3.append(" MSG_INFO_VIDEO_STARTED_CAPTURE, code2=");
        sb3.append(i2);
        sb3.append(", code3=");
        sb3.append(i3);
        interfaceC1487540ohh2.LIZ(StringBuilderCache.release(sb3));
        if (i2 != 0 && 4 != i2 && 5 != i2) {
            C1487500ohd.LJI(this.a.hashCode(), 1);
        } else {
            C1487500ohd.LJI(this.a.hashCode(), 0);
        }
        ILiveLogger iLiveLoggerLIZLLL = C2359291HGy.LIZLLL();
        long jCurrentTimeMillis = System.currentTimeMillis();
        PluginProperty<Long> pluginProperty = LivePluginProperties.CURRENT_PREVIEW_START_LIVE_BUTTON_CLICK_TIME;
        Long lLIZ = pluginProperty.LIZ();
        Intrinsics.checkNotNullExpressionValue(lLIZ, "getValue(...)");
        iLiveLoggerLIZLLL.sendLog("livesdk_live_room_preview_loading_duration", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("duration", String.valueOf(jCurrentTimeMillis - lLIZ.longValue()))), new Object[0]);
        ILiveLogger iLiveLoggerLIZLLL2 = C2359291HGy.LIZLLL();
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        Long lLIZ2 = pluginProperty.LIZ();
        Intrinsics.checkNotNullExpressionValue(lLIZ2, "getValue(...)");
        iLiveLoggerLIZLLL2.sendLog("livesdk_anchor_perf_monitor", MapsKt__MapsKt.mapOf(TuplesKt.to(Scene.SCENE_SERVICE, LiveMode.VIDEO.sceneName), TuplesKt.to("duration", String.valueOf(jCurrentTimeMillis2 - lLIZ2.longValue())), TuplesKt.to("stage", "anchor_beauty_load_time")), new Object[0]);
    }
}
