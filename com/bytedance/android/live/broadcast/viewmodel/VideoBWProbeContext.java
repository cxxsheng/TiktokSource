package com.bytedance.android.live.broadcast.viewmodel;

import X.C0QJ1;
import X.C1139204Qx;
import X.C1445810ncO;
import X.C1446170ncy;
import X.C1463560o51;
import X.C1566205xx;
import X.C1949807dd;
import X.C2359291HGy;
import X.C279740Ar3;
import X.C289910BHu;
import X.C302980BnR;
import X.InterfaceC1162704Zy;
import Y.AConsumerS117S0100000_30;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.live.broadcast.api.PushBetterCdnApi;
import com.bytedance.android.live.broadcast.api.model.IResolutionInfoService;
import com.bytedance.android.live.broadcast.api.model.RoomCreateInfo;
import com.bytedance.android.live.broadcast.api.monitor.VideoProbeLogUtil;
import com.bytedance.android.live.broadcast.preview.AnchorVideoResolutionImpl;
import com.bytedance.android.live.broadcast.preview.StartLiveViewModel;
import com.bytedance.android.live.broadcast.preview.base.PreviewDataContext;
import com.bytedance.android.live.broadcast.utils.VideoProbeTraceUtil;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.NetworkUtils;
import com.bytedance.android.live.core.utils.TimeUtils;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.livesdk.chatroom.ui.ProbeResult;
import com.bytedance.android.livesdk.chatroom.ui.ProbeState;
import com.bytedance.android.livesdk.config.AnchorBwProbeResolutionResult;
import com.bytedance.android.livesdk.config.PreviewVideoBWProbeConfig;
import com.bytedance.android.livesdk.config.PreviewVideoBWTestConfig;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.sharedpref.LivePluginProperties;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.avframework.livestreamv2.core.LiveCoreUploadBWProbe;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.lang.ref.WeakReference;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS328S0000000_30;
import kotlin.jvm.internal.ALambdaS914S0100000_30;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes25.dex */
public final class VideoBWProbeContext extends PreviewDataContext {
    public static final PreviewVideoBWProbeConfig M = C1949807dd.LIZ.getValue();
    public FragmentActivity e;
    public boolean f;
    public C0QJ1 g;
    public int i;
    public C1463560o51 k;
    public int n;
    public boolean o;
    public boolean p;
    public Disposable u;
    public LiveCoreUploadBWProbe v;
    public boolean w;
    public LiveMode h = LiveMode.VIDEO;
    public ProbeState j = ProbeState.NONE;
    public String l = "";

    /* renamed from: m, reason: collision with root package name */
    public String f5669m = "";
    public String q = "empty";
    public String r = "";
    public String s = "";

    /* renamed from: t, reason: collision with root package name */
    public ReProbeFlag f5670t = ReProbeFlag.FIRST_START;
    public WeakReference<RoomCreateInfo> x = new WeakReference<>(null);
    public final Lazy y = LazyKt__LazyJVMKt.lazy(AFLambdaS328S0000000_30.get$arr$(182));
    public final String z = "0";
    public final String A = ProfileManager.VERSION;
    public final String B = "2";
    public final String C = "3";
    public final String D = "100";
    public final int E = 3;
    public final int F = 100;
    public final int G = 101;
    public final int H = 999;
    public final String I = "488999";

    /* renamed from: J, reason: collision with root package name */
    public final String f5668J = "489000";
    public final String K = "489001";
    public final String L = "489002";

    public final void release() {
        this.o = true;
        gl1(ProbeState.RELEASE);
        fl1(true);
        LiveCoreUploadBWProbe liveCoreUploadBWProbe = this.v;
        if (liveCoreUploadBWProbe != null) {
            liveCoreUploadBWProbe.release();
        }
        Disposable disposable = this.u;
        if (disposable != null) {
            disposable.dispose();
        }
        C0QJ1 c0qj1 = this.g;
        if (c0qj1 != null) {
            c0qj1.stop();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:109:0x01e3  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x0243  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x02a2  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x00f2 A[EDGE_INSN: B:184:0x00f2->B:49:0x00f2 BREAK  A[LOOP:2: B:151:0x029c->B:186:?], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:80:0x019c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void el1() {
        /*
            Method dump skipped, instructions count: 817
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.broadcast.viewmodel.VideoBWProbeContext.el1():void");
    }

    public final void gl1(ProbeState probeState) {
        AnchorVideoResolutionImpl anchorVideoResolutionImpl;
        this.j = probeState;
        ProbeResult probeResult = new ProbeResult(probeState, this.f5669m);
        Object objLIZIZ = C1566205xx.LIZ.LIZIZ(IResolutionInfoService.class);
        if ((objLIZIZ instanceof AnchorVideoResolutionImpl) && (anchorVideoResolutionImpl = (AnchorVideoResolutionImpl) objLIZIZ) != null) {
            anchorVideoResolutionImpl.h = probeResult;
        }
        RxBus.LIZJ().LIZ(probeResult);
        ProbeState state = this.j;
        Intrinsics.checkNotNullParameter(state, "state");
        Lazy lazy = VideoProbeLogUtil.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("result state is ");
        sb.append(probeResult.getState());
        VideoProbeLogUtil.LIZ(StringBuilderCache.release(sb));
    }

    public final void fl1(boolean z) throws JSONException {
        ProbeState probeState = this.j;
        ProbeState probeState2 = ProbeState.STOP;
        if (C279740Ar3.LIZ(probeState, probeState2, ProbeState.SUCCESS, ProbeState.NONE)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("cur state is ");
            sb.append(this.j);
            sb.append(" , not need to stop");
            VideoProbeLogUtil.LIZ(StringBuilderCache.release(sb));
            return;
        }
        gl1(probeState2);
        Disposable disposable = this.u;
        if (disposable != null) {
            disposable.dispose();
        }
        Boolean value = new SSettingKey<Boolean>() { // from class: X.0OmK
            {
                Boolean bool = Boolean.TRUE;
            }
        }.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        if (value.booleanValue()) {
            if (this.p) {
                this.p = false;
                LiveCoreUploadBWProbe liveCoreUploadBWProbe = this.v;
                if (liveCoreUploadBWProbe != null) {
                    liveCoreUploadBWProbe.stopBWTest();
                }
                ALogger.i("VideoBWProbeTAG", "上报stop埋点");
                Lazy lazy = VideoProbeTraceUtil.LIZ;
                VideoProbeTraceUtil.LIZIZ(al1(this.E, this.L, "", false, false));
                if (C1446170ncy.LIZIZ()) {
                    VideoProbeTraceUtil.LIZJ(VideoProbeTraceUtil.StatusCode.USER_STOP, 0, "");
                    return;
                }
                return;
            }
            return;
        }
        if (!z) {
            return;
        }
        LiveCoreUploadBWProbe liveCoreUploadBWProbe2 = this.v;
        if (liveCoreUploadBWProbe2 != null) {
            liveCoreUploadBWProbe2.stopBWTest();
        }
        if (!this.p) {
            return;
        }
        ALogger.i("VideoBWProbeTAG", "上报stop埋点");
        Lazy lazy2 = VideoProbeTraceUtil.LIZ;
        VideoProbeTraceUtil.LIZIZ(al1(this.E, this.L, "", false, false));
        if (!C1446170ncy.LIZIZ()) {
            return;
        }
        VideoProbeTraceUtil.LIZJ(VideoProbeTraceUtil.StatusCode.USER_STOP, 0, "");
    }

    public final void dl1(LiveMode liveMode) {
        boolean z;
        InterfaceC1162704Zy<C1445810ncO> interfaceC1162704ZyHm1;
        if (liveMode != null) {
            this.h = liveMode;
            if (C1139204Qx.LIZ[liveMode.ordinal()] == 1) {
                if (!this.o) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("mode update ");
                    sb.append(liveMode);
                    VideoProbeLogUtil.LIZ(StringBuilderCache.release(sb));
                    this.w = true;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("retryTimes 是 ");
                    sb2.append(this.i);
                    VideoProbeLogUtil.LIZ(StringBuilderCache.release(sb2));
                    ProbeState probeState = this.j;
                    ProbeState probeState2 = ProbeState.START;
                    if (probeState != probeState2 && probeState != ProbeState.SUCCESS) {
                        if (!NetworkUtils.LJ(this.e)) {
                            VideoProbeLogUtil.LIZ("net work is not available");
                            return;
                        }
                        LiveMode liveMode2 = this.h;
                        LiveMode liveMode3 = LiveMode.VIDEO;
                        if (liveMode2 != liveMode3) {
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append("cur live mode is forbiden ");
                            sb3.append(this.h);
                            VideoProbeLogUtil.LIZ(StringBuilderCache.release(sb3));
                            return;
                        }
                        if (this.f5670t == ReProbeFlag.NULL) {
                            return;
                        }
                        if (this.i < 2) {
                            if (new SSettingKey<PreviewVideoBWTestConfig>() { // from class: X.0nf5
                                {
                                    new PreviewVideoBWTestConfig(false, false, 3, null);
                                    new PreviewVideoBWTestConfig(false, false, 3, null);
                                }
                            }.getValue().getInfinite()) {
                                VideoProbeLogUtil.LIZ("limit debug hasExceededLimit return false");
                            } else {
                                PluginProperty<AnchorBwProbeResolutionResult> pluginProperty = LivePluginProperties.LIVE_ANCHOR_VIDEO_PREVIEW_RESOLUTION_BW_PROBE;
                                AnchorBwProbeResolutionResult anchorBwProbeResolutionResultLIZ = pluginProperty.LIZ();
                                long probeTimestamp = anchorBwProbeResolutionResultLIZ.getProbeTimestamp();
                                int probeTimes = anchorBwProbeResolutionResultLIZ.getProbeTimes();
                                if (probeTimestamp != 0 && probeTimes != 0) {
                                    if (TimeUtils.isToday(probeTimestamp)) {
                                        PreviewVideoBWProbeConfig previewVideoBWProbeConfig = M;
                                        if (probeTimes >= previewVideoBWProbeConfig.getProbeMaxTimes()) {
                                            StringBuilder sb4 = StringBuilderCache.get();
                                            sb4.append("limit probeTimes:");
                                            sb4.append(probeTimes);
                                            sb4.append(" max:");
                                            sb4.append(previewVideoBWProbeConfig.getProbeMaxTimes());
                                            VideoProbeLogUtil.LIZ(StringBuilderCache.release(sb4));
                                            z = true;
                                        }
                                    }
                                    if (!TimeUtils.isToday(probeTimestamp)) {
                                        AnchorBwProbeResolutionResult anchorBwProbeResolutionResultLIZ2 = pluginProperty.LIZ();
                                        C289910BHu.LJ(pluginProperty, anchorBwProbeResolutionResultLIZ2.copy(anchorBwProbeResolutionResultLIZ2.LIZ, 1, anchorBwProbeResolutionResultLIZ2.LIZJ, anchorBwProbeResolutionResultLIZ2.LIZLLL));
                                    }
                                    StringBuilder sb5 = StringBuilderCache.get();
                                    sb5.append("limit probeTimes:");
                                    sb5.append(probeTimes);
                                    sb5.append(" probeTimestamp:");
                                    sb5.append(probeTimestamp);
                                    sb5.append(" max:");
                                    sb5.append(PreviewBWProbeContext.y.getProbeMaxTimes());
                                    VideoProbeLogUtil.LIZ(StringBuilderCache.release(sb5));
                                } else {
                                    StringBuilder sb6 = StringBuilderCache.get();
                                    sb6.append("limit probeTimes:");
                                    sb6.append(probeTimestamp);
                                    sb6.append(" probeTimes:");
                                    sb6.append(probeTimes);
                                    VideoProbeLogUtil.LIZ(StringBuilderCache.release(sb6));
                                }
                            }
                            z = false;
                        } else {
                            z = true;
                        }
                        if (z) {
                            Lazy lazy = VideoProbeTraceUtil.LIZ;
                            Map<String, String> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("status_code", ProfileManager.VERSION), TuplesKt.to("live_type", "douyin_live"));
                            if (mapMutableMapOf == null) {
                                mapMutableMapOf = new LinkedHashMap<>();
                            }
                            VideoProbeTraceUtil.LIZ(mapMutableMapOf);
                            C2359291HGy.LIZLLL().sendLog("livesdk_live_take_auto_nettesting", mapMutableMapOf, new Object[0]);
                            if (C1446170ncy.LIZIZ()) {
                                VideoProbeTraceUtil.LJ(VideoProbeTraceUtil.StatusCode.EXCEED_LIMIT, new JSONObject());
                            }
                            VideoProbeLogUtil.LIZ("is out of limit");
                            return;
                        }
                        this.i++;
                        Lazy lazy2 = VideoProbeTraceUtil.LIZ;
                        Map<String, String> mapMutableMapOf2 = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("status_code", "0"), TuplesKt.to("live_type", UGCMonitor.TYPE_VIDEO));
                        if (mapMutableMapOf2 == null) {
                            mapMutableMapOf2 = new LinkedHashMap<>();
                        }
                        VideoProbeTraceUtil.LIZ(mapMutableMapOf2);
                        C2359291HGy.LIZLLL().sendLog("livesdk_live_take_auto_nettesting", mapMutableMapOf2, new Object[0]);
                        VideoProbeLogUtil.LIZ("开始自动测速的第一步");
                        gl1(probeState2);
                        this.k = null;
                        this.l = "";
                        PreviewDataContext.c.getClass();
                        StartLiveViewModel startLiveViewModel = (StartLiveViewModel) C302980BnR.LIZ(StartLiveViewModel.class);
                        if (startLiveViewModel != null && (interfaceC1162704ZyHm1 = startLiveViewModel.hm1()) != null) {
                            interfaceC1162704ZyHm1.setValue(null);
                        }
                        Disposable disposable = this.u;
                        if (disposable != null) {
                            disposable.dispose();
                        }
                        if (C1446170ncy.LIZIZ()) {
                            VideoProbeTraceUtil.LJ(VideoProbeTraceUtil.StatusCode.SPEED_TEST_START, new JSONObject());
                        }
                        this.u = ((PushBetterCdnApi) LiveClient.get().getService(PushBetterCdnApi.class)).getPushStreamSpeedTestResult("", "", LiveMode.convertLiveModeToLong(liveMode3), "2").subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 316), 170), new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 317), 170));
                        return;
                    }
                    StringBuilder sb7 = StringBuilderCache.get();
                    sb7.append(this.h);
                    sb7.append(" probe has started");
                    VideoProbeLogUtil.LIZ(StringBuilderCache.release(sb7));
                    return;
                }
                return;
            }
            if (!this.w) {
                return;
            }
            StringBuilder sb8 = StringBuilderCache.get();
            sb8.append("mode update ");
            sb8.append(liveMode);
            VideoProbeLogUtil.LIZ(StringBuilderCache.release(sb8));
            fl1(true);
        }
    }

    public final boolean cl1(C1463560o51 c1463560o51, String str) {
        if (c1463560o51.a.length() != 0 && c1463560o51.g.length() != 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("stream info key:");
            sb.append(c1463560o51.a);
            VideoProbeLogUtil.LIZ(StringBuilderCache.release(sb));
            this.k = c1463560o51;
            this.l = c1463560o51.a;
            return true;
        }
        VideoProbeLogUtil.LIZ("出错了，speed_test接口返回的 preview stream info is null");
        if (C1446170ncy.LIZIZ()) {
            Lazy lazy = VideoProbeTraceUtil.LIZ;
            VideoProbeTraceUtil.LJFF(VideoProbeTraceUtil.StatusCode.SPEED_TEST_FAILED, c1463560o51.a, c1463560o51.g, c1463560o51.b, c1463560o51.e, c1463560o51.d, str);
        }
        gl1(ProbeState.ERROR);
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00ff  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.Map<java.lang.String, java.lang.String> al1(int r11, java.lang.String r12, java.lang.String r13, boolean r14, boolean r15) {
        /*
            Method dump skipped, instructions count: 257
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.broadcast.viewmodel.VideoBWProbeContext.al1(int, java.lang.String, java.lang.String, boolean, boolean):java.util.Map");
    }
}
