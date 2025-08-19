package X;

import Y.ACallableS223S0000000_30;
import Y.AConsumerS117S0100000_30;
import Y.ARunnableS366S0100000_30;
import android.bluetooth.BluetoothAdapter;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.os.Build;
import android.os.Bundle;
import android.os.SystemClock;
import android.view.SurfaceView;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.android.live.broadcast.BroadcastService;
import com.bytedance.android.live.broadcast.api.monitor.LiveStreamCodeMonitor;
import com.bytedance.android.live.broadcast.api.monitor.game.CoreLinkTrace;
import com.bytedance.android.live.broadcast.api.scope.BroadcastOnlyGlobalScope;
import com.bytedance.android.live.broadcast.bgbroadcast.BgBroadcastServiceImpl;
import com.bytedance.android.live.broadcast.bgbroadcast.game.accessibility.AccessibilityUploadManager;
import com.bytedance.android.live.broadcast.bgbroadcast.game.sensor_data.ReconnectMonitor;
import com.bytedance.android.live.broadcast.bgbroadcast.game.volume.VolumeDetector;
import com.bytedance.android.live.broadcast.liveprocast.service.LiveProGameByteSinkManager;
import com.bytedance.android.live.broadcast.monitor.LiveBroadcastBaseMonitor;
import com.bytedance.android.live.broadcast.utils.LiveBroadcastSilentHelper;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.monitor.BaseMonitor;
import com.bytedance.android.live.core.monitor.LiveTracingMonitor;
import com.bytedance.android.live.core.monitor.NewBroadcastMonitor;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.pushstream.LiveStreamCallback$CC;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.event.LiveEvent;
import com.bytedance.android.livesdk.config.HEART_BEAT_ENABLE;
import com.bytedance.android.livesdk.config.HEART_BEAT_RATE;
import com.bytedance.android.livesdk.config.setting.NewBroadcastSharedConfig;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdkapi.broadcastgame.AnchorAction;
import com.bytedance.android.livesdkapi.broadcastgame.Interceptor;
import com.bytedance.android.livesdkapi.broadcastgame.ScreenState;
import com.bytedance.android.livesdkapi.depend.model.live.LiveCoreSDKData;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.model.VolumeDetectConfig;
import com.bytedance.android.livesdkapi.service.IPerformanceManager;
import com.bytedance.android.scope.ScopeManager;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.lancet.JatoBoostLancet;
import com.ss.android.ugc.aweme.simradar.lancet.AudioManagerLancet;
import com.ss.android.ugc.aweme.simradar.lancet.LocationManagerLancet;
import com.ss.android.ugc.aweme.video.experiment.PlayerJatoHelper;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import com.ss.avframework.engine.AudioDeviceModule;
import com.ss.avframework.livestreamv2.ILiveStream;
import com.ss.avframework.livestreamv2.core.LiveCore;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0nkr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1451060nkr extends AbstractC1451100nkv implements InterfaceC631080OiN, InterfaceC630890Oi4 {
    public final TransmitHandler b;
    public final Context c;
    public InterfaceC639450Ovs d;
    public Runnable e;
    public final Room f;
    public InterfaceC631080OiN g;
    public final CompositeDisposable h;
    public long i;
    public final LiveBroadcastSilentHelper j;
    public final ReconnectMonitor k;
    public Interceptor l;

    /* renamed from: m, reason: collision with root package name */
    public InterfaceC1451300nlF f3353m;
    public Runnable n;
    public final HashSet<String> o;
    public final HashSet<String> p;
    public InterfaceC1447900nfl q;
    public InterfaceC1447920nfn r;
    public InterfaceC1447470nf4 s;

    /* renamed from: t, reason: collision with root package name */
    public Boolean f3354t;
    public int u;

    @Override // X.AbstractC1451100nkv
    public final void LIZLLL(Configuration configuration) {
    }

    @Override // X.InterfaceC631080OiN
    public final /* synthetic */ void onNetworkStatus(int i) {
        LiveStreamCallback$CC.$default$onNetworkStatus(this, i);
    }

    @Override // X.InterfaceC631080OiN
    public final /* synthetic */ void onStreamEndWithReason(int i, C0QJA c0qja, int i2, String str, int i3) {
        LiveStreamCallback$CC.$default$onStreamEndWithReason(this, i, c0qja, i2, str, i3);
    }

    @Override // X.InterfaceC631080OiN
    public final /* synthetic */ void reportBroadcastSilent(boolean z) {
        LiveStreamCallback$CC.$default$reportBroadcastSilent(this, z);
    }

    @Override // X.AbstractC1451100nkv
    public final InterfaceC639450Ovs LIZJ() {
        return this.d;
    }

    /* JADX WARN: Removed duplicated region for block: B:139:0x032d  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x0332  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x041d  */
    /* JADX WARN: Removed duplicated region for block: B:196:0x07a1  */
    /* JADX WARN: Removed duplicated region for block: B:197:0x07a4  */
    /* JADX WARN: Removed duplicated region for block: B:212:0x07e4  */
    /* JADX WARN: Removed duplicated region for block: B:215:0x07f3  */
    /* JADX WARN: Removed duplicated region for block: B:218:0x07fd  */
    /* JADX WARN: Removed duplicated region for block: B:221:0x0806  */
    /* JADX WARN: Removed duplicated region for block: B:224:0x080f  */
    /* JADX WARN: Removed duplicated region for block: B:234:0x0893  */
    /* JADX WARN: Removed duplicated region for block: B:237:0x08a6  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:240:0x08bd  */
    /* JADX WARN: Removed duplicated region for block: B:247:0x08c0 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:249:0x07ba A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00ee  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0119  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0192  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x01ed  */
    /* JADX WARN: Type inference failed for: r3v13 */
    /* JADX WARN: Type inference failed for: r3v6 */
    /* JADX WARN: Type inference failed for: r3v8, types: [boolean, int] */
    @Override // X.InterfaceC631080OiN
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onStreamEnd(int r35, X.C0QJA r36) {
        /*
            Method dump skipped, instructions count: 2286
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1451060nkr.onStreamEnd(int, X.0QJA):void");
    }

    @Override // X.AbstractC1451100nkv
    public final void LJ() {
        InterfaceC639450Ovs interfaceC639450Ovs = this.d;
        if (interfaceC639450Ovs != null) {
            interfaceC639450Ovs.release();
        }
        CompositeDisposable compositeDisposable = this.h;
        if (compositeDisposable != null) {
            compositeDisposable.dispose();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0058  */
    @Override // X.AbstractC1451100nkv
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIJ() {
        /*
            r11 = this;
            X.0Ovs r7 = r11.d
            if (r7 == 0) goto L57
            r3 = 9200014(0x8c618e, float:1.2891965E-38)
            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r3, r7)
            r2 = 0
            java.lang.String r1 = "game live start audio"
            if (r0 != 0) goto L58
            r0 = 2
            java.lang.Object[] r8 = new java.lang.Object[r0]
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            r8[r2] = r0
            r0 = 1
            r8[r0] = r1
            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r3, r7, r8)
            if (r0 != 0) goto L58
            com.bytedance.helios.statichook.api.HeliosApiHook r3 = new com.bytedance.helios.statichook.api.HeliosApiHook
            r3.<init>()
            com.bytedance.helios.statichook.api.ExtraInfo r10 = new com.bytedance.helios.statichook.api.ExtraInfo
            java.lang.String r0 = "(ZLjava/lang/String;)V"
            r10.<init>(r2, r0)
            r0 = -798585900(0xffffffffd0668bd4, float:-1.54716938E10)
            r10.setHashTokenValue(r0)
            r10.psm = r2
            r4 = 9200014(0x8c618e, float:1.2891965E-38)
            java.lang.String r5 = "com/bytedance/android/live/pushstream/ILiveStream"
            java.lang.String r6 = "setAudioMute"
            java.lang.String r9 = "void"
            com.bytedance.helios.statichook.api.Result r0 = r3.preInvoke(r4, r5, r6, r7, r8, r9, r10)
            boolean r0 = r0.isIntercept()
            if (r0 == 0) goto L58
        L47:
            com.bytedance.android.livesdkapi.depend.model.live.Room r0 = r11.f
            X.C1448770nhA.LIZIZ(r0, r2)
            com.bytedance.android.livesdkapi.depend.model.live.Room r0 = r11.f
            X.C1448580ngr.LIZ(r0, r2)
            X.C1451070nks.LIZIZ()
            com.bytedance.android.live.broadcast.bgbroadcast.game.volume.VolumeDetector.LIZ()
        L57:
            return
        L58:
            r7.LJZL(r2, r1)
            goto L47
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1451060nkr.LJIIJ():void");
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0064  */
    @Override // X.AbstractC1451100nkv
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIL() {
        /*
            r12 = this;
            X.0Ovs r8 = r12.d
            if (r8 == 0) goto L63
            r4 = 9200014(0x8c618e, float:1.2891965E-38)
            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r4, r8)
            r2 = 1
            java.lang.String r1 = "game live stop audio"
            if (r0 != 0) goto L64
            r0 = 2
            java.lang.Object[] r9 = new java.lang.Object[r0]
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            r3 = 0
            r9[r3] = r0
            r9[r2] = r1
            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r4, r8, r9)
            if (r0 != 0) goto L64
            com.bytedance.helios.statichook.api.HeliosApiHook r4 = new com.bytedance.helios.statichook.api.HeliosApiHook
            r4.<init>()
            com.bytedance.helios.statichook.api.ExtraInfo r11 = new com.bytedance.helios.statichook.api.ExtraInfo
            java.lang.String r0 = "(ZLjava/lang/String;)V"
            r11.<init>(r3, r0)
            r0 = -1890284492(0xffffffff8f548c34, float:-1.0479409E-29)
            r11.setHashTokenValue(r0)
            r11.psm = r3
            r5 = 9200014(0x8c618e, float:1.2891965E-38)
            java.lang.String r6 = "com/bytedance/android/live/pushstream/ILiveStream"
            java.lang.String r7 = "setAudioMute"
            java.lang.String r10 = "void"
            com.bytedance.helios.statichook.api.Result r0 = r4.preInvoke(r5, r6, r7, r8, r9, r10, r11)
            boolean r0 = r0.isIntercept()
            if (r0 == 0) goto L64
        L47:
            java.util.HashSet<java.lang.String> r0 = r12.p
            r0.clear()
            java.util.HashSet<java.lang.String> r1 = r12.p
            java.lang.String r0 = "0"
            r1.add(r0)
            com.bytedance.android.livesdkapi.depend.model.live.Room r0 = r12.f
            X.C1448770nhA.LIZIZ(r0, r2)
            com.bytedance.android.livesdkapi.depend.model.live.Room r0 = r12.f
            X.C1448580ngr.LIZ(r0, r2)
            X.C1451070nks.LIZ()
            com.bytedance.android.live.broadcast.bgbroadcast.game.volume.VolumeDetector.LIZJ()
        L63:
            return
        L64:
            r8.LJZL(r2, r1)
            goto L47
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1451060nkr.LJIIL():void");
    }

    @Override // X.InterfaceC631080OiN
    public final void onNetworkLow() throws JSONException {
        String idStr;
        String idStr2;
        Room room = this.f;
        if (room != null && (idStr2 = room.getIdStr()) != null) {
            JSONObject jSONObject = new JSONObject();
            BaseMonitor.LJIILJJIL(jSONObject, "room_id", idStr2);
            BaseMonitor.LJIILIIL(jSONObject, "continue_room", C1448770nhA.LJIILJJIL);
            BaseMonitor.LJIILIIL(jSONObject, "broadcast_times", C1448770nhA.LJIILL);
            C936910aNa.LJIIIIZZ("ttlive_anchor_screenshot_track", 307, jSONObject);
        }
        Room room2 = this.f;
        if (room2 != null && (idStr = room2.getIdStr()) != null) {
            JSONObject jSONObject2 = new JSONObject();
            BaseMonitor.LJIILJJIL(jSONObject2, "room_id", idStr);
            BaseMonitor.LJIILIIL(jSONObject2, "continue_room", C1448580ngr.LJIILL);
            BaseMonitor.LJIILIIL(jSONObject2, "broadcast_times", C1448580ngr.LJIILLIIL);
            LiveTracingMonitor.LJIIIIZZ("ttlive_anchor_gamelive_track", C1448580ngr.LIZ, 307, 0L, jSONObject2);
        }
        NewBroadcastMonitor.LJIIJJI(NewBroadcastMonitor.SERVICE.SERVICE_ON_LIVE_STREAM_NETWORK_LOW, "GameServiceStrategy");
    }

    @Override // X.InterfaceC631080OiN
    public final void onReconnected() throws JSONException {
        String idStr;
        String idStr2;
        this.b.post(new ARunnableS366S0100000_30(this, 1));
        CoreLinkTrace.LJIIIIZZ(LiveMode.SCREEN_RECORD, "game_broadcast_core_trace_on_stream_reconnected");
        Room room = this.f;
        if (room != null && (idStr2 = room.getIdStr()) != null) {
            JSONObject jSONObject = new JSONObject();
            BaseMonitor.LJIILJJIL(jSONObject, "room_id", idStr2);
            BaseMonitor.LJIILIIL(jSONObject, "continue_room", C1448770nhA.LJIILJJIL);
            BaseMonitor.LJIILIIL(jSONObject, "broadcast_times", C1448770nhA.LJIILL);
            C936910aNa.LJIIIIZZ("ttlive_anchor_screenshot_track", 304, jSONObject);
        }
        Room room2 = this.f;
        if (room2 != null && (idStr = room2.getIdStr()) != null) {
            JSONObject jSONObject2 = new JSONObject();
            BaseMonitor.LJIILJJIL(jSONObject2, "room_id", idStr);
            BaseMonitor.LJIILIIL(jSONObject2, "continue_room", C1448580ngr.LJIILL);
            BaseMonitor.LJIILIIL(jSONObject2, "broadcast_times", C1448580ngr.LJIILLIIL);
            LiveTracingMonitor.LJIIIIZZ("ttlive_anchor_gamelive_track", C1448580ngr.LIZ, 304, 0L, jSONObject2);
        }
        VolumeDetector.LIZ();
        RxBus.LIZJ().LIZ(new C776200UQd(2));
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:58:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.bytedance.android.livesdkapi.depend.model.live.LiveCoreSDKData.ResolutionParams LJIILL() {
        /*
            r3 = this;
            X.0PM4 r0 = X.C0PM4.LIZ
            java.lang.Object r0 = r0.getValue()
            com.bytedance.android.livesdk.config.LiveAnchorResolution r0 = (com.bytedance.android.livesdk.config.LiveAnchorResolution) r0
            boolean r0 = r0.getLive_anchor_guide_clarity_open()
            if (r0 != 0) goto L25
            X.0nl3 r0 = new com.bytedance.android.livesdk.config.SSettingKey<com.bytedance.android.livesdkapi.depend.model.live.LiveCoreSDKData.GameABParams>() { // from class: X.0nl3
                static {
                    /*
                        X.0nl3 r0 = new X.0nl3
                        r0.<init>()
                        
                        // error: 0x0005: SPUT (r0 I:X.0nl3) X.0nl3.LIZ X.0nl3
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C1451180nl3.<clinit>():void");
                }

                {
                    /*
                        r4 = this;
                        com.bytedance.android.livesdkapi.depend.model.live.LiveCoreSDKData$GameABParams r3 = new com.bytedance.android.livesdkapi.depend.model.live.LiveCoreSDKData$GameABParams
                        r3.<init>()
                        com.bytedance.android.livesdkapi.depend.model.live.LiveCoreSDKData$GameABParams r2 = new com.bytedance.android.livesdkapi.depend.model.live.LiveCoreSDKData$GameABParams
                        r2.<init>()
                        java.lang.String r1 = "screencast_live_sdk_params"
                        java.lang.String r0 = "录屏开播的清晰度推流参数"
                        r4.<init>(r1, r0, r3, r2)
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C1451180nl3.<init>():void");
                }
            }
            java.lang.Object r0 = r0.getValue()
            com.bytedance.android.livesdkapi.depend.model.live.LiveCoreSDKData$GameABParams r0 = (com.bytedance.android.livesdkapi.depend.model.live.LiveCoreSDKData.GameABParams) r0
            com.bytedance.android.livesdkapi.depend.model.live.LiveCoreSDKData$GameABParams$PushBase r1 = r0.defaultResolution
            if (r1 == 0) goto L25
            com.bytedance.android.livesdkapi.depend.model.live.LiveCoreSDKData$GameABParams$ResolutionParams r0 = r1.params
            if (r0 == 0) goto L25
            com.bytedance.android.livesdkapi.depend.model.live.LiveCoreSDKData$GameABParams$ResolutionParams r0 = r1.params
            com.bytedance.android.livesdkapi.depend.model.live.LiveCoreSDKData$ResolutionParams r0 = LJIILJJIL(r0)
            return r0
        L25:
            com.bytedance.android.livesdk.sharedpref.PluginProperty<java.util.Map<java.lang.String, java.lang.String>> r0 = com.bytedance.android.livesdk.sharedpref.LivePluginProperties.LIVE_ANCHOR_RESOLUTION_KEY
            java.lang.Object r1 = r0.LIZ()
            java.util.Map r1 = (java.util.Map) r1
            com.bytedance.android.livesdkapi.depend.model.live.Room r0 = r3.f
            com.bytedance.android.livesdkapi.depend.model.live.LiveMode r0 = r0.getStreamType()
            java.lang.String r0 = r0.name()
            java.lang.Object r1 = r1.get(r0)
            java.lang.String r1 = (java.lang.String) r1
            X.0nl3 r0 = X.C1451180nl3.LIZ
            java.lang.Object r2 = r0.getValue()
            com.bytedance.android.livesdkapi.depend.model.live.LiveCoreSDKData$GameABParams r2 = (com.bytedance.android.livesdkapi.depend.model.live.LiveCoreSDKData.GameABParams) r2
            if (r2 == 0) goto L56
            if (r1 == 0) goto L56
            boolean r0 = android.text.TextUtils.isEmpty(r1)
            if (r0 != 0) goto L56
            int r0 = r1.hashCode()
            switch(r0) {
                case 3324: goto L81;
                case 3448: goto L78;
                case 3665: goto L6f;
                case 115761: goto L58;
                default: goto L56;
            }
        L56:
            r0 = 0
            return r0
        L58:
            java.lang.String r0 = "uhd"
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L56
            com.bytedance.android.livesdkapi.depend.model.live.LiveCoreSDKData$GameABParams$PushBase r1 = r2.uhd
            if (r1 == 0) goto L8a
            com.bytedance.android.livesdkapi.depend.model.live.LiveCoreSDKData$GameABParams$ResolutionParams r0 = r1.params
            if (r0 == 0) goto L8a
            com.bytedance.android.livesdkapi.depend.model.live.LiveCoreSDKData$GameABParams$ResolutionParams r0 = r1.params
            com.bytedance.android.livesdkapi.depend.model.live.LiveCoreSDKData$ResolutionParams r0 = LJIILJJIL(r0)
            return r0
        L6f:
            java.lang.String r0 = "sd"
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto L99
            goto L56
        L78:
            java.lang.String r0 = "ld"
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto La8
            goto L56
        L81:
            java.lang.String r0 = "hd"
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto L8a
            goto L56
        L8a:
            com.bytedance.android.livesdkapi.depend.model.live.LiveCoreSDKData$GameABParams$PushBase r1 = r2.hd
            if (r1 == 0) goto L99
            com.bytedance.android.livesdkapi.depend.model.live.LiveCoreSDKData$GameABParams$ResolutionParams r0 = r1.params
            if (r0 == 0) goto L99
            com.bytedance.android.livesdkapi.depend.model.live.LiveCoreSDKData$GameABParams$ResolutionParams r0 = r1.params
            com.bytedance.android.livesdkapi.depend.model.live.LiveCoreSDKData$ResolutionParams r0 = LJIILJJIL(r0)
            return r0
        L99:
            com.bytedance.android.livesdkapi.depend.model.live.LiveCoreSDKData$GameABParams$PushBase r1 = r2.sd
            if (r1 == 0) goto La8
            com.bytedance.android.livesdkapi.depend.model.live.LiveCoreSDKData$GameABParams$ResolutionParams r0 = r1.params
            if (r0 == 0) goto La8
            com.bytedance.android.livesdkapi.depend.model.live.LiveCoreSDKData$GameABParams$ResolutionParams r0 = r1.params
            com.bytedance.android.livesdkapi.depend.model.live.LiveCoreSDKData$ResolutionParams r0 = LJIILJJIL(r0)
            return r0
        La8:
            com.bytedance.android.livesdkapi.depend.model.live.LiveCoreSDKData$GameABParams$PushBase r1 = r2.ld
            if (r1 == 0) goto L56
            com.bytedance.android.livesdkapi.depend.model.live.LiveCoreSDKData$GameABParams$ResolutionParams r0 = r1.params
            if (r0 == 0) goto L56
            com.bytedance.android.livesdkapi.depend.model.live.LiveCoreSDKData$GameABParams$ResolutionParams r0 = r1.params
            com.bytedance.android.livesdkapi.depend.model.live.LiveCoreSDKData$ResolutionParams r0 = LJIILJJIL(r0)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1451060nkr.LJIILL():com.bytedance.android.livesdkapi.depend.model.live.LiveCoreSDKData$ResolutionParams");
    }

    public final void LJIILLIIL() {
        Runnable runnable;
        this.d.H(this);
        if (this.d.getLiveCore() != null) {
            this.d.getLiveCore().setDataListener(new ILiveStream.ILiveStreamDataListener() { // from class: X.0nlf
                @Override // com.ss.avframework.livestreamv2.ILiveStream.ILiveStreamDataListener
                public final void onData(int i, int i2, int i3) {
                    if (i2 >= 0 && i2 <= 9) {
                        if (C2083007z7.LIZ.getValue().LIZIZ()) {
                            VolumeDetectConfig volumeDetectConfig = VolumeDetector.LIZ;
                            if (VolumeDetector.LIZIZ) {
                                VolumeDetector.LIZLLL = i2;
                                return;
                            }
                            return;
                        }
                        RxBus.LIZJ().LIZ(new C2035407rR(i2));
                    }
                }
            });
        }
        this.d.setInfoListener(new ILiveStream.ILiveStreamInfoListener() { // from class: X.0nkq
            @Override // com.ss.avframework.livestreamv2.ILiveStream.ILiveStreamInfoListener
            public final /* synthetic */ void onInfo(int i, int i2, String str) {
                ILiveStream.ILiveStreamInfoListener.CC.$default$onInfo(this, i, i2, str);
            }

            @Override // com.ss.avframework.livestreamv2.ILiveStream.ILiveStreamInfoListener
            public final void onInfo(int i, int i2, int i3) throws JSONException {
                InterfaceC1451300nlF interfaceC1451300nlF;
                InterfaceC1450130njM interfaceC1450130njM;
                if (i != 11) {
                    if (i != 30) {
                        if (i == 36) {
                            LiveBroadcastSilentHelper liveBroadcastSilentHelper = this.a.j;
                            boolean z = true;
                            if (i2 != 1) {
                                z = false;
                            }
                            liveBroadcastSilentHelper.LIZLLL(z);
                        }
                    } else {
                        LiveBroadcastBaseMonitor.LIZIZ(LiveMode.SCREEN_RECORD, "first_frame_captured", false);
                    }
                } else {
                    HashMap map = new HashMap();
                    map.put("live_type", "game");
                    map.put("rtmp_connected", String.valueOf(System.currentTimeMillis()));
                    C2359291HGy.LIZLLL().sendLog("livesdk_performance_anchor_create_room_duration", map, new Object[0]);
                }
                if (i2 == 3 && (interfaceC1451300nlF = this.a.f3353m) != null) {
                    if (i == 5) {
                        C1451240nl9 c1451240nl9 = (C1451240nl9) interfaceC1451300nlF;
                        BgBroadcastServiceImpl bgBroadcastServiceImpl = c1451240nl9.LIZ;
                        ScreenState screenState = ScreenState.START;
                        bgBroadcastServiceImpl.mScreenState = screenState;
                        if (c1451240nl9.LIZ.mAnchorAction == AnchorAction.RESUME && c1451240nl9.LIZ.mScreenState == screenState && (interfaceC1450130njM = c1451240nl9.LIZ.mPushStreamReporter) != null) {
                            interfaceC1450130njM.onResume("anchor_resume");
                            c1451240nl9.LIZ.report(0);
                        }
                        c1451240nl9.LIZ.updateInterceptorState();
                        return;
                    }
                    if (i != 6) {
                        return;
                    }
                    C1451240nl9 c1451240nl92 = (C1451240nl9) this.a.f3353m;
                    c1451240nl92.LIZ.mScreenState = ScreenState.STOP;
                    c1451240nl92.LIZ.updateInterceptorState();
                }
            }
        });
        if (C631530Oj6.LIZ.getValue().booleanValue()) {
            this.d.setCaptureListener(new ILiveStream.ILiveStreamCaptureListener() { // from class: X.0Oj2
                @Override // com.ss.avframework.livestreamv2.ILiveStream.ILiveStreamCaptureListener
                public final void onAudioCaptureChanged(ArrayList<Bundle> arrayList) {
                    if (arrayList != null && !arrayList.isEmpty()) {
                        if (this.LIZ.p.size() != arrayList.size()) {
                            ToastUtil.showDebugToast("本地和livecore音频采集源数量不一致");
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("local audio:");
                            sb.append(this.LIZ.p);
                            sb.append(", livecore audio: ");
                            sb.append(arrayList);
                            ALogger.i("game-screen-capture", StringBuilderCache.release(sb));
                            C1451060nkr.LJIIZILJ(this.LIZ.p.toString(), arrayList.toString());
                            return;
                        }
                        ArrayList arrayList2 = new ArrayList();
                        for (int i = 0; i < arrayList.size(); i++) {
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append(arrayList.get(i).getInt("source"));
                            sb2.append("");
                            arrayList2.add(StringBuilderCache.release(sb2));
                        }
                        if (!this.LIZ.p.equals(new HashSet(arrayList2))) {
                            ToastUtil.showDebugToast("本地和livecore音频采集源内容不一致！");
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append("local:");
                            sb3.append(this.LIZ.p);
                            sb3.append(", livecore: ");
                            sb3.append(arrayList);
                            ALogger.i("game-screen-capture", StringBuilderCache.release(sb3));
                            C1451060nkr.LJIIZILJ(this.LIZ.p.toString(), arrayList.toString());
                            return;
                        }
                        ToastUtil.showDebugToast("本地和livecore音频采集源一致");
                        return;
                    }
                    ToastUtil.showDebugToast("livecore音频采集源为空！");
                    C1451060nkr.LJIIZILJ(this.LIZ.p.toString(), "");
                }

                @Override // com.ss.avframework.livestreamv2.ILiveStream.ILiveStreamCaptureListener
                public final void onVideoCaptureChanged(ArrayList<Bundle> arrayList) {
                    if (arrayList != null && !arrayList.isEmpty()) {
                        if (this.LIZ.o.size() != arrayList.size()) {
                            ToastUtil.showDebugToast("本地和livecore视频采集源数量不一致");
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("local video:");
                            sb.append(this.LIZ.o);
                            sb.append(", livecore video: ");
                            sb.append(arrayList);
                            ALogger.i("game-screen-capture", StringBuilderCache.release(sb));
                            C1451060nkr.LJIJ(this.LIZ.o.toString(), arrayList.toString());
                            return;
                        }
                        ArrayList arrayList2 = new ArrayList();
                        for (int i = 0; i < arrayList.size(); i++) {
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append(arrayList.get(i).getInt("source"));
                            sb2.append("");
                            arrayList2.add(StringBuilderCache.release(sb2));
                        }
                        if (!this.LIZ.o.equals(new HashSet(arrayList2))) {
                            ToastUtil.showDebugToast("本地和livecore视频采集源内容不一致！");
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append("local video:");
                            sb3.append(this.LIZ.o);
                            sb3.append(", livecore video: ");
                            sb3.append(arrayList);
                            ALogger.i("game-screen-capture", StringBuilderCache.release(sb3));
                            C1451060nkr.LJIJ(this.LIZ.o.toString(), arrayList.toString());
                            return;
                        }
                        ToastUtil.showDebugToast("本地和livecore视频采集源一致");
                        return;
                    }
                    ToastUtil.showDebugToast("livecore视频采集源为空！");
                    C1451060nkr.LJIJ(this.LIZ.o.toString(), "");
                }
            });
        }
        this.h.add(RxBus.LIZJ().LIZIZ(C1450940nkf.class).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS117S0100000_30(this, 49)));
        this.h.add(RxBus.LIZJ().LIZIZ(LiveEvent.class).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS117S0100000_30(this, 50)));
        if (this.d != null && (runnable = this.e) != null) {
            runnable.run();
        }
        if (HEART_BEAT_ENABLE.INSTANCE.getValue().booleanValue()) {
            this.h.add(C1631590sS2.LIZLLL(HEART_BEAT_RATE.INSTANCE.getValue().longValue(), TimeUnit.MILLISECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS117S0100000_30(this, 26), new C694602gf()));
        }
    }

    @Override // X.InterfaceC631080OiN
    public final void onReconnect() throws JSONException {
        String idStr;
        String idStr2;
        this.b.post(new ARunnableS366S0100000_30(this, 0));
        AbstractC1451370nlM.LIZLLL.LJ = 1;
        CoreLinkTrace.LJIIIIZZ(LiveMode.SCREEN_RECORD, "game_broadcast_core_trace_on_stream_on_reconnect");
        Room room = this.f;
        if (room != null && (idStr2 = room.getIdStr()) != null) {
            JSONObject jSONObject = new JSONObject();
            BaseMonitor.LJIILJJIL(jSONObject, "room_id", idStr2);
            BaseMonitor.LJIILIIL(jSONObject, "continue_room", C1448770nhA.LJIILJJIL);
            BaseMonitor.LJIILIIL(jSONObject, "broadcast_times", C1448770nhA.LJIILL);
            C936910aNa.LJIIIIZZ("ttlive_anchor_screenshot_track", 303, jSONObject);
        }
        HashMap map = new HashMap();
        map.put("action_name", "stream_reconnect");
        C2359291HGy.LIZLLL().sendLog("livesdk_anchor_screenshot_events", map, new Object[0]);
        Room room2 = this.f;
        if (room2 != null && (idStr = room2.getIdStr()) != null) {
            JSONObject jSONObject2 = new JSONObject();
            BaseMonitor.LJIILJJIL(jSONObject2, "room_id", idStr);
            BaseMonitor.LJIILIIL(jSONObject2, "continue_room", C1448580ngr.LJIILL);
            BaseMonitor.LJIILIIL(jSONObject2, "broadcast_times", C1448580ngr.LJIILLIIL);
            LiveTracingMonitor.LJIIIIZZ("ttlive_anchor_gamelive_track", C1448580ngr.LIZ, 303, 0L, jSONObject2);
        }
        VolumeDetector.LIZJ();
        LiveStreamCodeMonitor.LIZIZ(3);
        this.k.LIZJ();
        RxBus.LIZJ().LIZ(new C776200UQd(1));
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0120  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0125  */
    @Override // X.AbstractC1451100nkv
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LJIILIIL() throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 298
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1451060nkr.LJIILIIL():boolean");
    }

    /* JADX WARN: Type inference failed for: r0v37, types: [X.0H1q] */
    @Override // X.InterfaceC631080OiN
    public final void onStreamStart() throws JSONException {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        AudioDeviceModule adm;
        String idStr;
        String idStr2;
        LiveMode liveMode = LiveMode.SCREEN_RECORD;
        CoreLinkTrace.LJIIIIZZ(liveMode, "game_broadcast_core_trace_on_stream_start");
        C1451380nlN c1451380nlN = AbstractC1451370nlM.LIZLLL;
        if (c1451380nlN.LJFF == 0) {
            c1451380nlN.LJFF = System.currentTimeMillis();
        }
        c1451380nlN.LJ = 0;
        NewBroadcastMonitor.LJIIIZ(NewBroadcastMonitor.SERVICE.SERVICE_PUSH_STREAM_FIRST_STREAM);
        LiveStreamCodeMonitor.LIZIZ(2);
        C1445560nbz c1445560nbz = C1445580nc1.LIZ;
        boolean z5 = true;
        if (C1445580nc1.LIZ.LIZJ()) {
            Task.callInBackground(new ACallableS223S0000000_30(2));
        } else {
            ((IPerformanceManager) ServiceManager.getService(IPerformanceManager.class)).startPushStreamMonitor("game");
        }
        Room room = this.f;
        if (room != null && (idStr2 = room.getIdStr()) != null) {
            JSONObject jSONObject = new JSONObject();
            BaseMonitor.LJIILJJIL(jSONObject, "room_id", idStr2);
            BaseMonitor.LJIILIIL(jSONObject, "continue_room", C1448770nhA.LJIILJJIL);
            BaseMonitor.LJIILIIL(jSONObject, "broadcast_times", C1448770nhA.LJIILL);
            long j = C1448770nhA.LJIILLIIL;
            C1448770nhA.LJIILLIIL = j + 1;
            if (j == 0) {
                long jUptimeMillis = SystemClock.uptimeMillis();
                C1448770nhA.LJIIL = jUptimeMillis;
                C936910aNa.LJIIJ("ttlive_anchor_screenshot_track", 301, jUptimeMillis - C1448770nhA.LJIIJJI, jSONObject);
            } else {
                C936910aNa.LJIIJ("ttlive_anchor_screenshot_track", 3010, SystemClock.uptimeMillis() - C1448770nhA.LJIIJJI, jSONObject);
            }
            C1451130nky.LIZ = false;
            C1451130nky.LIZIZ = false;
            C1451130nky.LIZJ = false;
            C1451130nky.LIZJ(false);
        }
        Room room2 = this.f;
        if (room2 != null && (idStr = room2.getIdStr()) != null) {
            JSONObject jSONObject2 = new JSONObject();
            BaseMonitor.LJIILJJIL(jSONObject2, "room_id", idStr);
            BaseMonitor.LJIILIIL(jSONObject2, "continue_room", C1448580ngr.LJIILL);
            BaseMonitor.LJIILIIL(jSONObject2, "broadcast_times", C1448580ngr.LJIILLIIL);
            long j2 = C1448580ngr.LJIIZILJ;
            C1448580ngr.LJIIZILJ = j2 + 1;
            if (j2 == 0) {
                long jUptimeMillis2 = SystemClock.uptimeMillis();
                C1448580ngr.LJIILIIL = jUptimeMillis2;
                LiveTracingMonitor.LJIIIIZZ("ttlive_anchor_gamelive_track", C1448580ngr.LIZ, 301, jUptimeMillis2 - C1448580ngr.LJIIL, jSONObject2);
            } else {
                LiveTracingMonitor.LJIIIIZZ("ttlive_anchor_gamelive_track", C1448580ngr.LIZ, 3010, SystemClock.uptimeMillis() - C1448580ngr.LJIIL, jSONObject2);
            }
            C1451120nkx.LIZIZ = false;
            C1451120nkx.LIZJ = false;
            C1451120nkx.LIZLLL = false;
            C1451120nkx.LIZJ(false);
        }
        if (C1451070nks.LJ && Build.VERSION.SDK_INT > 28 && C1451070nks.LJFF == null) {
            C1451070nks.LIZIZ = true;
            C1451070nks.LIZJ = true;
            C1451070nks.LIZLLL = true;
            C1451070nks.LJFF = C1451080nkt.LIZ;
            LiveCore liveCore = C1451070nks.LIZ;
            if (liveCore != null && (adm = liveCore.getADM()) != null) {
                ALogger.i("AudioRecordFocusManager", "liveCore?.adm  != null  registerAudioRecordingCallback ");
                adm.registerAudioRecordingCallback(C1451070nks.LJFF);
            }
        }
        AccessibilityUploadManager accessibilityUploadManager = AccessibilityUploadManager.LIZ;
        AccessibilityUploadManager.LIZIZ(this.f.getRoomId());
        VolumeDetector.LIZ();
        Context context = this.c;
        Intrinsics.checkNotNullParameter(context, "context");
        if (!C438610H1s.LIZJ) {
            C438610H1s.LIZJ = true;
            C438610H1s.LIZ = context;
            C438610H1s.LIZIZ = new BroadcastReceiver() { // from class: X.0H1q
                public AsyncContext _async_context;

                @Override // android.content.BroadcastReceiver
                public final void onReceive(Context context2, Intent intent) {
                    boolean zReplay = CallbackContextCarrier.replay(this._async_context);
                    try {
                        LIZ(context2, intent);
                    } finally {
                        CallbackContextCarrier.restore(zReplay);
                    }
                }

                public static void LIZ(Context context2, Intent intent) {
                    AudioManagerLancet.dealWithVolumeChangedActionReceive(intent);
                    LocationManagerLancet.dealWithLocationEnableChanged(intent);
                    if (!AppMonitor.INSTANCE.isAppBackground() && intent != null && !JatoBoostLancet.ignoreActionList.contains(intent.getAction()) && JatoBoostLancet.isEnable("onBroadcastReceiverReceive")) {
                        PlayerJatoHelper.onReceiverReceive();
                    }
                    Intrinsics.checkNotNullParameter(context2, "context");
                    Intrinsics.checkNotNullParameter(intent, "intent");
                    String action = intent.getAction();
                    if (action != null) {
                        int iHashCode = action.hashCode();
                        boolean z6 = true;
                        if (iHashCode != -1676458352) {
                            if (iHashCode == 545516589 && action.equals("android.bluetooth.headset.profile.action.CONNECTION_STATE_CHANGED") && C438610H1s.LJI) {
                                int intExtra = intent.getIntExtra("android.bluetooth.profile.extra.STATE", 0);
                                if (intExtra != 1 && intExtra != 2) {
                                    z6 = false;
                                }
                                C438610H1s.LJ = z6;
                            }
                        } else if (action.equals("android.intent.action.HEADSET_PLUG") && intent.hasExtra("state")) {
                            if (intent.getIntExtra("state", 0) != 1) {
                                z6 = false;
                            }
                            C438610H1s.LIZLLL = z6;
                        }
                    }
                    C438610H1s.LIZ();
                }
            };
            int i = Build.VERSION.SDK_INT;
            if (i >= 31) {
                if (context.getPackageManager().checkPermission("android.permission.BLUETOOTH_CONNECT", context.getPackageName()) == 0) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                C438610H1s.LJI = z4;
            } else {
                if (context.getPackageManager().checkPermission("android.permission.BLUETOOTH", context.getPackageName()) == 0) {
                    z = true;
                } else {
                    z = false;
                }
                C438610H1s.LJI = z;
            }
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.intent.action.HEADSET_PLUG");
            intentFilter.addAction("android.bluetooth.headset.profile.action.CONNECTION_STATE_CHANGED");
            if (i >= 34) {
                Intent intentCom_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_registerReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_registerReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver(context, C438610H1s.LIZIZ, intentFilter, 2);
                if (intentCom_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_registerReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver != null) {
                    if (intentCom_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_registerReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver.getIntExtra("state", 0) == 1) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    C438610H1s.LIZLLL = z3;
                }
            } else {
                Intent intentCom_ss_android_ugc_aweme_lancet_ReceiverTarget34Lancet_registerReceiver_com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_registerReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ReceiverTarget34Lancet_registerReceiver_com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_registerReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver(context, C438610H1s.LIZIZ, intentFilter);
                if (intentCom_ss_android_ugc_aweme_lancet_ReceiverTarget34Lancet_registerReceiver_com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_registerReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver != null) {
                    if (intentCom_ss_android_ugc_aweme_lancet_ReceiverTarget34Lancet_registerReceiver_com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_registerReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver.getIntExtra("state", 0) == 1) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    C438610H1s.LIZLLL = z2;
                }
            }
            if (C438610H1s.LJI) {
                if (2 != GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BluetoothTarget34Lancet_getProfileConnectionState(BluetoothAdapter.getDefaultAdapter(), 1) && 1 != GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BluetoothTarget34Lancet_getProfileConnectionState(BluetoothAdapter.getDefaultAdapter(), 1)) {
                    z5 = false;
                }
                C438610H1s.LJ = z5;
            }
            C438610H1s.LIZ();
        }
        LiveBroadcastSilentHelper liveBroadcastSilentHelper = this.j;
        liveBroadcastSilentHelper.getClass();
        Intrinsics.checkNotNullParameter(liveMode, "liveMode");
        liveBroadcastSilentHelper.LIZIZ = System.currentTimeMillis();
        liveBroadcastSilentHelper.LIZJ = liveMode;
        if (NewBroadcastSharedConfig.LIZ()) {
            ScopeManager scopeManager = ScopeManager.LIZ;
            BroadcastOnlyGlobalScope.Companion companion = BroadcastOnlyGlobalScope.Companion;
            scopeManager.getClass();
            InterfaceC1450970nki interfaceC1450970nki = (InterfaceC1450970nki) ScopeManager.LJFF(companion, InterfaceC1450970nki.class);
            if (interfaceC1450970nki != null) {
                interfaceC1450970nki.LIZ(liveMode, "stream_started");
            }
        } else {
            LiveBroadcastBaseMonitor.LIZIZ(liveMode, "stream_started", false);
        }
        long j3 = C1445880ncV.LIZJ;
        if (j3 == 0) {
            C1445880ncV.LIZJ = 1L;
            C1445880ncV.LJ = SystemClock.elapsedRealtime() - C1445880ncV.LJI;
            C1445880ncV.LJI = 0L;
            HashMap map = new HashMap();
            map.put("action_name", "push_stream_success");
            map.put("is_resume_live", String.valueOf(C1445880ncV.LIZIZ));
            map.put("second_part_duration", String.valueOf(C1445880ncV.LJ));
            map.put("game_live_sum_duration", String.valueOf(C1445880ncV.LIZLLL + C1445880ncV.LJ));
            map.put("time_stamp", String.valueOf(SystemClock.elapsedRealtime()));
            C2359291HGy.LIZLLL().sendLog("livesdk_anchor_screenshot_events", map, new Object[0]);
        } else {
            C1445880ncV.LIZJ = j3 + 1;
        }
        this.i = SystemClock.elapsedRealtime();
        this.k.LIZLLL(this.c, this.f);
        Interceptor interceptor = this.l;
        if (interceptor != null) {
            interceptor.onStreamStart();
        }
    }

    @Override // X.AbstractC1451100nkv
    public final void LJII(Interceptor interceptor) {
        this.l = interceptor;
    }

    @Override // X.InterfaceC631080OiN
    public final void onAudioCaptureChanged(ArrayList<Bundle> arrayList) {
        InterfaceC631080OiN interfaceC631080OiN = this.g;
        if (interfaceC631080OiN != null) {
            interfaceC631080OiN.onAudioCaptureChanged(arrayList);
        }
    }

    @Override // X.InterfaceC631080OiN
    public final void onVideoCaptureChanged(ArrayList<Bundle> arrayList) {
        InterfaceC631080OiN interfaceC631080OiN = this.g;
        if (interfaceC631080OiN != null) {
            interfaceC631080OiN.onVideoCaptureChanged(arrayList);
        }
    }

    @Override // X.AbstractC1451100nkv
    public final void LJIIIIZZ(Runnable runnable) {
        this.e = runnable;
        if (this.d != null && runnable != null) {
            runnable.run();
        }
    }

    @Override // X.InterfaceC630890Oi4
    public final void LIZ(LiveCore liveCore) {
        LiveCore liveCore2 = C1451070nks.LIZ;
        if (C1451070nks.LJ && Build.VERSION.SDK_INT > 28) {
            C1451070nks.LIZ = liveCore;
            if (liveCore != null) {
                liveCore.switchAudioMode(6);
            }
        }
    }

    @Override // X.InterfaceC630890Oi4
    public final void LIZIZ(LiveCore.Builder builder) {
        LiveCore liveCore = C1451070nks.LIZ;
        Intrinsics.checkNotNullParameter(builder, "builder");
        if (C1451070nks.LJ && Build.VERSION.SDK_INT > 28) {
            builder.setAudioCaptureDevice(5);
        }
    }

    public static LiveCoreSDKData.ResolutionParams LJIILJJIL(LiveCoreSDKData.GameABParams.ResolutionParams resolutionParams) {
        LiveCoreSDKData.ResolutionParams resolutionParams2 = new LiveCoreSDKData.ResolutionParams();
        resolutionParams2.width = resolutionParams.width;
        resolutionParams2.height = resolutionParams.height;
        resolutionParams2.defaultBitrate = resolutionParams.defaultBitrate;
        resolutionParams2.minBitrate = resolutionParams.minBitrate;
        resolutionParams2.maxBitrate = resolutionParams.maxBitrate;
        resolutionParams2.fps = resolutionParams.fps;
        resolutionParams2.gopSec = resolutionParams.gopSec;
        return resolutionParams2;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0082  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onEvent(X.C1450940nkf r12) {
        /*
            r11 = this;
            if (r12 != 0) goto L3
            return
        L3:
            int r0 = r12.LIZ
            if (r0 != 0) goto L1e
            X.0nfl r1 = r11.q
            android.content.Context r2 = r11.c
            X.0Ovs r3 = r11.d
            r4 = 1
            Y.AObjectS509S0100000_30 r5 = new Y.AObjectS509S0100000_30
            r0 = 1
            r5.<init>(r11, r0)
            Y.AObjectS38S0000000_30 r6 = new Y.AObjectS38S0000000_30
            r0 = 1
            r6.<init>(r0)
            r1.LJIILL(r2, r3, r4, r5, r6)
        L1d:
            return
        L1e:
            r1 = 1
            if (r0 != r1) goto L1d
            X.0Ovs r7 = r11.d
            if (r7 == 0) goto L1d
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            r11.f3354t = r0
            r3 = 9200006(0x8c6186, float:1.2891954E-38)
            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r3, r7)
            r2 = 3
            if (r0 != 0) goto L82
            java.lang.Object[] r8 = new java.lang.Object[r1]
            java.lang.Integer r0 = java.lang.Integer.valueOf(r2)
            r1 = 0
            r8[r1] = r0
            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r3, r7, r8)
            if (r0 != 0) goto L82
            com.bytedance.helios.statichook.api.HeliosApiHook r3 = new com.bytedance.helios.statichook.api.HeliosApiHook
            r3.<init>()
            com.bytedance.helios.statichook.api.ExtraInfo r10 = new com.bytedance.helios.statichook.api.ExtraInfo
            java.lang.String r0 = "(I)V"
            r10.<init>(r1, r0)
            r0 = -133391333(0xfffffffff80c9c1b, float:-1.1407621E34)
            r10.setHashTokenValue(r0)
            r10.psm = r1
            r4 = 9200006(0x8c6186, float:1.2891954E-38)
            java.lang.String r5 = "com/bytedance/android/live/pushstream/ILiveStream"
            java.lang.String r6 = "voluntarilyResume"
            java.lang.String r9 = "void"
            com.bytedance.helios.statichook.api.Result r0 = r3.preInvoke(r4, r5, r6, r7, r8, r9, r10)
            boolean r0 = r0.isIntercept()
            if (r0 == 0) goto L82
        L69:
            X.C1451070nks.LIZIZ()
            com.bytedance.android.live.broadcast.bgbroadcast.game.volume.VolumeDetector.LIZ()
            com.bytedance.android.live.broadcast.bgbroadcast.game.accessibility.AccessibilityUploadManager r0 = com.bytedance.android.live.broadcast.bgbroadcast.game.accessibility.AccessibilityUploadManager.LIZ
            com.bytedance.android.livesdkapi.depend.model.live.Room r0 = r11.f
            long r0 = r0.getRoomId()
            com.bytedance.android.live.broadcast.bgbroadcast.game.accessibility.AccessibilityUploadManager.LIZIZ(r0)
            X.0Ovs r1 = r11.d
            android.content.Context r0 = r11.c
            com.bytedance.android.live.broadcast.bgbroadcast.game.audioplayback.AudioPlayBackCaptureManager.LIZJ(r0, r1)
            return
        L82:
            r7.q(r2)
            goto L69
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1451060nkr.onEvent(X.0nkf):void");
    }

    @Override // X.InterfaceC631080OiN
    public final void onFpsInfo(float f) {
        InterfaceC639450Ovs interfaceC639450Ovs;
        if (!new SettingKey<Boolean>() { // from class: X.080l
            {
                Boolean bool = Boolean.FALSE;
            }
        }.getValue().booleanValue()) {
            return;
        }
        if (f == 0.0f && !this.f3354t.booleanValue()) {
            int i = this.u + 1;
            this.u = i;
            if (i >= new SettingKey<Integer>() { // from class: X.04TX
            }.getValue().intValue()) {
                CopyOnWriteArrayList<LiveProGameByteSinkManager> copyOnWriteArrayList = LiveProGameByteSinkManager.LJIIJ;
                if (C0PLU.LIZ() && (interfaceC639450Ovs = this.d) != null && interfaceC639450Ovs.getLiveCore() != null && this.d.getLiveCore().getBuilder().getVideoCaptureDevice() == 4) {
                    return;
                }
                onStreamEnd(3, new C0QJA(2, -201, new Exception("mediaProjection session is no longer valid")));
                this.u = 0;
                this.o.clear();
                this.o.add("6");
                this.o.add(GeckoXAdapter.DEFAULT_BUCKET_ID);
                this.p.clear();
                this.p.add("2");
                return;
            }
            return;
        }
        this.u = 0;
    }

    @Override // X.InterfaceC631080OiN
    public final void onInfo(float f) throws JSONException {
        String idStr;
        String idStr2;
        InterfaceC631080OiN interfaceC631080OiN = this.g;
        if (interfaceC631080OiN != null) {
            interfaceC631080OiN.onInfo(f);
        }
        Room room = this.f;
        float f2 = C1448770nhA.LIZ;
        if ((f2 <= 0.0f || f <= 0.0f) && (f2 != 0.0f || f != 0.0f)) {
            C1448770nhA.LIZ = f;
            if (room != null && (idStr = room.getIdStr()) != null) {
                JSONObject jSONObject = new JSONObject();
                BaseMonitor.LJIILJJIL(jSONObject, "room_id", idStr);
                BaseMonitor.LJIIJJI(jSONObject, "real_kbps", C1448770nhA.LIZ);
                BaseMonitor.LJIILIIL(jSONObject, "continue_room", C1448770nhA.LJIILJJIL);
                BaseMonitor.LJIILIIL(jSONObject, "broadcast_times", C1448770nhA.LJIILL);
                C936910aNa.LJIIIIZZ("ttlive_anchor_screenshot_track", 302, jSONObject);
            }
        }
        Room room2 = this.f;
        float f3 = C1448580ngr.LIZIZ;
        if (f3 > 0.0f && f > 0.0f) {
            return;
        }
        if (f3 == 0.0f && f == 0.0f) {
            return;
        }
        C1448580ngr.LIZIZ = f;
        if (room2 == null || (idStr2 = room2.getIdStr()) == null) {
            return;
        }
        JSONObject jSONObject2 = new JSONObject();
        BaseMonitor.LJIILJJIL(jSONObject2, "room_id", idStr2);
        BaseMonitor.LJIIJJI(jSONObject2, "real_kbps", C1448580ngr.LIZIZ);
        BaseMonitor.LJIILIIL(jSONObject2, "continue_room", C1448580ngr.LJIILL);
        BaseMonitor.LJIILIIL(jSONObject2, "broadcast_times", C1448580ngr.LJIILLIIL);
        LiveTracingMonitor.LJIIIIZZ("ttlive_anchor_gamelive_track", C1448580ngr.LIZ, 302, 0L, jSONObject2);
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x01d6  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x01ec  */
    @Override // X.AbstractC1451100nkv
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LJIIJJI(boolean r14) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 498
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1451060nkr.LJIIJJI(boolean):boolean");
    }

    @Override // X.AbstractC1451100nkv
    public final void LJIIIZ(SurfaceView surfaceView, Bitmap bitmap) {
        InterfaceC639450Ovs interfaceC639450Ovs = this.d;
        if (interfaceC639450Ovs == null) {
            return;
        }
        if (bitmap != null) {
            interfaceC639450Ovs.getLiveCore().setBackGroundPhotoPath(bitmap);
        } else {
            interfaceC639450Ovs.X(surfaceView);
        }
    }

    public static void LJIIZILJ(String str, String str2) {
        HashMap map = new HashMap();
        map.put("action_name", "audio_capture_change");
        map.put("live_audio_info", str);
        map.put("livecore_audio_info", str2);
        map.put("time_stamp", String.valueOf(SystemClock.elapsedRealtime()));
        C2359291HGy.LIZLLL().sendLog("livesdk_anchor_screenshot_events", map, new Object[0]);
    }

    public static void LJIJ(String str, String str2) {
        HashMap map = new HashMap();
        map.put("action_name", "video_capture_change");
        map.put("live_video_info", str);
        map.put("livecore_video_info", str2);
        map.put("time_stamp", String.valueOf(SystemClock.elapsedRealtime()));
        C2359291HGy.LIZLLL().sendLog("livesdk_anchor_screenshot_events", map, new Object[0]);
    }

    public C1451060nkr(Context context, Room room) {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "GameServiceStrategy_<init>_mUiHandler");
        this.b = transmitHandler;
        this.h = new CompositeDisposable();
        this.i = 0L;
        this.j = new LiveBroadcastSilentHelper();
        this.o = new HashSet<>();
        this.p = new HashSet<>();
        this.f3354t = Boolean.FALSE;
        this.u = 0;
        this.c = context;
        this.f = room;
        BroadcastService.Companion.getClass();
        C1454900nr3 c1454900nr3 = (C1454900nr3) BroadcastService.diComponent;
        c1454900nr3.getClass();
        C1454900nr3 c1454900nr32 = c1454900nr3.LIZ;
        this.q = c1454900nr32.LIZIZ.get();
        this.r = c1454900nr32.LJ.get();
        this.s = c1454900nr32.LJII.get();
        this.k = new ReconnectMonitor();
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x03bf  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x03c9  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0405  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x040e  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0421  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x043c  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0447  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0476  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0478  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x047a  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x047d  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x0480  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0487  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0263  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0282  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x02ed  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0303  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x032c  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x03b5  */
    @Override // X.AbstractC1451100nkv
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJFF(android.content.Intent r23, boolean r24) {
        /*
            Method dump skipped, instructions count: 1180
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1451060nkr.LJFF(android.content.Intent, boolean):void");
    }

    @Override // X.AbstractC1451100nkv
    public final void LJI(Intent intent, boolean z, Runnable runnable) {
        this.n = runnable;
        LJFF(intent, z);
    }
}
