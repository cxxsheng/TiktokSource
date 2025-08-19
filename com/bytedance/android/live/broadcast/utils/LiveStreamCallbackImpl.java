package com.bytedance.android.live.broadcast.utils;

import X.C04YG;
import X.C06GQ;
import X.C0BVO;
import X.C0PM0;
import X.C0QJA;
import X.C0QK2;
import X.C1132004Od;
import X.C1422740n1B;
import X.C2359291HGy;
import X.C936910aNa;
import X.InterfaceC1162704Zy;
import X.InterfaceC631080OiN;
import X.InterfaceC639450Ovs;
import X.InterfaceC672480QJf;
import Y.AConsumerS102S0100000_15;
import android.os.Bundle;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.broadcast.api.monitor.LiveStreamCodeMonitor;
import com.bytedance.android.live.broadcast.monitor.LiveBroadcastBaseMonitor;
import com.bytedance.android.live.broadcast.monitor.LiveBroadcastRoomCoreMonitor;
import com.bytedance.android.live.core.monitor.BaseMonitor;
import com.bytedance.android.live.core.monitor.NewBroadcastMonitor;
import com.bytedance.android.live.pushstream.LiveStreamCallback$CC;
import com.bytedance.android.live.room.api.IDiscoveryService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.service.IPerformanceManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.R;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS899S0100000_15;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public final class LiveStreamCallbackImpl implements InterfaceC631080OiN {
    public final InterfaceC639450Ovs a;
    public final LiveMode b;
    public final DataCenter c;
    public final C0QK2 d;
    public final Function0<C0PM0> e;
    public final InterfaceC672480QJf f;

    @Override // X.InterfaceC631080OiN
    public final void onAudioCaptureChanged(ArrayList<Bundle> arrayList) {
    }

    @Override // X.InterfaceC631080OiN
    public final void onFpsInfo(float f) {
    }

    @Override // X.InterfaceC631080OiN
    public final /* synthetic */ void onStreamEndWithReason(int i, C0QJA c0qja, int i2, String str, int i3) {
        LiveStreamCallback$CC.$default$onStreamEndWithReason(this, i, c0qja, i2, str, i3);
    }

    @Override // X.InterfaceC631080OiN
    public final void onVideoCaptureChanged(ArrayList<Bundle> arrayList) {
    }

    @Override // X.InterfaceC631080OiN
    public final void onNetworkLow() {
        NewBroadcastMonitor.LJIIJJI(NewBroadcastMonitor.SERVICE.SERVICE_ON_LIVE_STREAM_NETWORK_LOW, "LiveStreamCallbackImpl");
    }

    @Override // X.InterfaceC631080OiN
    public final void onReconnect() {
        RoomContext roomContextLIZLLL;
        InterfaceC1162704Zy<C0BVO> interfaceC1162704ZyPo1;
        C0BVO value;
        LiveStreamCodeMonitor.LIZIZ(3);
        this.d.onLiveStreamPushKbps(0.0f);
        if (!this.d.LJJJIL()) {
            if (!C06GQ.LIZ.getValue().LIZ() || (roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3)) == null || (interfaceC1162704ZyPo1 = roomContextLIZLLL.po1()) == null || (value = interfaceC1162704ZyPo1.getValue()) == null || !value.isEngineOn()) {
                C1422740n1B.LIZ(R.string.__res_0x7f11a3ff);
            }
            HashMap map = new HashMap();
            map.put(PushMessageHelper.ERROR_TYPE, ProfileManager.VERSION);
            C2359291HGy.LIZLLL().sendLog("livesdk_anchor_network_error", map, new Object[0]);
        }
    }

    @Override // X.InterfaceC631080OiN
    public final void onReconnected() {
        RoomContext roomContextLIZLLL;
        InterfaceC1162704Zy<C0BVO> interfaceC1162704ZyPo1;
        C0BVO value;
        LiveStreamCodeMonitor.LIZIZ(4);
        if (!C06GQ.LIZ.getValue().LIZ() || (roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3)) == null || (interfaceC1162704ZyPo1 = roomContextLIZLLL.po1()) == null || (value = interfaceC1162704ZyPo1.getValue()) == null || !value.isEngineOn()) {
            C1422740n1B.LIZ(R.string.__res_0x7f11a462);
        }
        HashMap map = new HashMap();
        map.put(PushMessageHelper.ERROR_TYPE, "2");
        C2359291HGy.LIZLLL().sendLog("livesdk_anchor_network_error", map, new Object[0]);
    }

    @Override // X.InterfaceC631080OiN
    public final void onStreamStart() {
        NewBroadcastMonitor.LJIIIZ(NewBroadcastMonitor.SERVICE.SERVICE_PUSH_STREAM_FIRST_STREAM);
        LiveStreamCodeMonitor.LIZIZ(2);
        ((IPerformanceManager) ServiceManager.LJIIJ(IPerformanceManager.class)).startPushStreamMonitor(UGCMonitor.TYPE_VIDEO);
        LiveBroadcastBaseMonitor.LIZIZ(this.b, "stream_started", this.d.ti());
        this.d.onSurfaceRenderReady();
        C1132004Od.LIZ.getClass();
        Observable.timer(1L, TimeUnit.SECONDS).subscribeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS102S0100000_15((Function1) new ALambdaS899S0100000_15(this, 51), 26));
        this.f.Uf();
        C04YG c04yg = RoomContext.R9;
        DataCenter dataCenter = this.c;
        c04yg.getClass();
        RoomContext roomContextLIZ = C04YG.LIZ(0L, dataCenter);
        if (roomContextLIZ != null) {
            roomContextLIZ.n7 = true;
        }
    }

    @Override // X.InterfaceC631080OiN
    public final void reportBroadcastSilent(boolean z) {
        this.f.Y2(z);
    }

    @Override // X.InterfaceC631080OiN
    public final void onNetworkStatus(int i) {
        ((IDiscoveryService) ServiceManager.LJIIJ(IDiscoveryService.class)).onNetworkStatus(i, this.c);
        C0PM0 c0pm0Invoke = this.e.invoke();
        if (c0pm0Invoke != null) {
            c0pm0Invoke.Jg(i);
        }
        LiveBroadcastRoomCoreMonitor.LIZ(i);
    }

    @Override // X.InterfaceC631080OiN
    public final void onInfo(float f) {
        IService iServiceLJIIJ = ServiceManager.LJIIJ(IPerformanceManager.class);
        Intrinsics.checkNotNullExpressionValue(iServiceLJIIJ, "requireService(...)");
        IPerformanceManager iPerformanceManager = (IPerformanceManager) iServiceLJIIJ;
        iPerformanceManager.getStreamRealFps();
        iPerformanceManager.getStreamRenderFps();
        iPerformanceManager.getVideoCaptureFps();
        this.d.onLiveStreamPushKbps(f);
        C0PM0 c0pm0Invoke = this.e.invoke();
        if (c0pm0Invoke != null) {
            c0pm0Invoke.Ig(f);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00b5  */
    @Override // X.InterfaceC631080OiN
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onStreamEnd(int r9, X.C0QJA r10) throws org.json.JSONException {
        /*
            r8 = this;
            r2 = 6
            r4 = 101(0x65, float:1.42E-43)
            r5 = 2
            r1 = 0
            java.lang.String r6 = ""
            r0 = 1
            if (r9 == r0) goto Lcb
            if (r9 == r5) goto Lc3
            r0 = 3
            if (r9 == r0) goto Lb9
            r4 = 0
            r2 = 1
            r3 = r6
            if (r9 <= 0) goto L8c
        L14:
            r0 = 2131862525(0x7f11a3fd, float:1.9358954E38)
            X.C1422740n1B.LIZ(r0)
            com.bytedance.android.live.broadcast.monitor.LiveBroadcastBaseMonitor.LJ(r4, r3, r1)
            if (r10 == 0) goto L51
            java.lang.StringBuilder r7 = com.bytedance.memoryx.StringBuilderCache.get()
            r7.append(r3)
            java.lang.String r0 = "  category_code: "
            r7.append(r0)
            int r0 = r10.LIZ
            r7.append(r0)
            java.lang.String r0 = " error_code:"
            r7.append(r0)
            int r0 = r10.LIZIZ
            r7.append(r0)
            java.lang.String r0 = " exception: "
            r7.append(r0)
            java.lang.Exception r0 = r10.LIZJ
            if (r0 == 0) goto L49
            java.lang.String r0 = r0.toString()
            if (r0 != 0) goto L4a
        L49:
            r0 = r6
        L4a:
            r7.append(r0)
            java.lang.String r3 = com.bytedance.memoryx.StringBuilderCache.release(r7)
        L51:
            r0 = 4
            com.bytedance.android.live.broadcast.monitor.LiveBroadcastBaseMonitor.LJFF(r3, r2, r0)
            com.bytedance.ies.sdk.widgets.DataCenter r0 = r8.c
            X.C1450620nk9.LIZ(r0)
            java.lang.StringBuilder r7 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "room close onStreamEnd code:"
            r7.append(r0)
            r7.append(r9)
            java.lang.String r7 = com.bytedance.memoryx.StringBuilderCache.release(r7)
            java.lang.String r0 = "LiveStreamCallbackImpl"
            com.bytedance.android.live.core.log.ALogger.d(r0, r7)
            X.0QIt r0 = X.C672360QIt.LIZ
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L82
            X.0QJf r0 = r8.f
            r0.y8()
        L82:
            X.0QK2 r0 = r8.d
            r0.LJJIIZI(r2)
            X.0QK2 r0 = r8.d
            r0.LJJJJIZL(r2)
        L8c:
            java.lang.String r2 = "live_core_stream_end_close_live"
            if (r10 == 0) goto Lb5
            int r1 = r10.LIZ
            java.lang.Exception r0 = r10.LIZJ
            if (r0 == 0) goto L9a
            java.lang.String r6 = java.lang.String.valueOf(r0)
        L9a:
            r8.LIZ(r2, r1, r6)
        L9d:
            java.util.HashMap r2 = new java.util.HashMap
            r2.<init>(r5)
            java.lang.String r1 = "errCode"
            java.lang.String r0 = java.lang.String.valueOf(r4)
            r2.put(r1, r0)
            java.lang.String r0 = "errMsg"
            r2.put(r0, r3)
            r0 = 5
            com.bytedance.android.live.broadcast.api.monitor.LiveStreamCodeMonitor.LIZIZ(r0)
            return
        Lb5:
            r8.LIZ(r2, r1, r6)
            goto L9d
        Lb9:
            r0 = 2131862528(0x7f11a400, float:1.935896E38)
            X.C1422740n1B.LIZ(r0)
            java.lang.String r3 = "broadcast error"
            goto L14
        Lc3:
            r4 = 104(0x68, float:1.46E-43)
            java.lang.String r3 = "enter background timeout"
            r2 = 110(0x6e, float:1.54E-43)
            goto L14
        Lcb:
            java.lang.String r3 = "stream push failed"
            goto L14
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.broadcast.utils.LiveStreamCallbackImpl.onStreamEnd(int, X.0QJA):void");
    }

    public final void LIZ(String str, int i, String str2) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        BaseMonitor.LJIILJJIL(jSONObject, "type", "live_core_stream_end_close_live");
        BaseMonitor.LJIIL(jSONObject, "error_code", i);
        BaseMonitor.LJIILJJIL(jSONObject, "error_msg", str2);
        C936910aNa.LJIIIIZZ("ttlive_anchor_close_room", 1, jSONObject);
        LiveBroadcastBaseMonitor.LIZ(this.b, "live_core_stream_end_close_live", i, str2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public LiveStreamCallbackImpl(InterfaceC639450Ovs liveStream, LiveMode liveMode, DataCenter dataCenter, C0QK2 mBroadcastShellFragment, Function0<? extends C0PM0> mAnchorResolutionMonitorWidget, InterfaceC672480QJf streamWidget) {
        Intrinsics.checkNotNullParameter(liveStream, "liveStream");
        Intrinsics.checkNotNullParameter(liveMode, "liveMode");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        Intrinsics.checkNotNullParameter(mBroadcastShellFragment, "mBroadcastShellFragment");
        Intrinsics.checkNotNullParameter(mAnchorResolutionMonitorWidget, "mAnchorResolutionMonitorWidget");
        Intrinsics.checkNotNullParameter(streamWidget, "streamWidget");
        this.a = liveStream;
        this.b = liveMode;
        this.c = dataCenter;
        this.d = mBroadcastShellFragment;
        this.e = mAnchorResolutionMonitorWidget;
        this.f = streamWidget;
    }
}
