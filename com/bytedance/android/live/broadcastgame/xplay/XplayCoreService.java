package com.bytedance.android.live.broadcastgame.xplay;

import X.AbstractC1478190oSc;
import X.C04YG;
import X.C07VH;
import X.C07Y1;
import X.C0PB3;
import X.C0PB4;
import X.C0PBD;
import X.C1408540meH;
import X.C1458540nwv;
import X.C1461840o2F;
import X.C1462030o2Y;
import X.C1464310o6E;
import X.C1464420o6P;
import X.C1464610o6i;
import X.C1465310o7q;
import X.C1465390o7y;
import X.C1465740o8X;
import X.C1466870oAM;
import X.C1467060oAf;
import X.C1467080oAh;
import X.C1467230oAw;
import X.C1467260oAz;
import X.C1477500oRV;
import X.C1477530oRY;
import X.C1477550oRa;
import X.C1477730oRs;
import X.C1477750oRu;
import X.C1477930oSC;
import X.C1478200oSd;
import X.C1478230oSg;
import X.C1478240oSh;
import X.C1621630sBy;
import X.C1951107dq;
import X.C2359291HGy;
import X.C274780Aj3;
import X.C904040ZRv;
import X.InterfaceC1162304Zu;
import X.InterfaceC1477990oSI;
import X.InterfaceC1702406ep;
import X.InterfaceC639450Ovs;
import X.InterfaceC644720PAl;
import Y.AConsumerS117S0100000_30;
import android.app.Dialog;
import android.content.Context;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.annie.api.monitor.CommonLifecycle;
import com.bytedance.android.live.broadcast.xplay.BaseMessageData;
import com.bytedance.android.live.broadcast.xplay.XplayMessage;
import com.bytedance.android.live.broadcast.xplay.XplayMessageBody;
import com.bytedance.android.live.broadcast.xplay.XplayMessageType;
import com.bytedance.android.live.broadcastgame.api.interactgame.InteractGameLocalStatusUtils;
import com.bytedance.android.live.broadcastgame.api.xplay.XplayGuestType;
import com.bytedance.android.live.broadcastgame.api.xplay.XplayScene;
import com.bytedance.android.live.broadcastgame.opengame.network.LiveOpenGameClient;
import com.bytedance.android.live.broadcastgame.xplay.ErrorCodeException;
import com.bytedance.android.live.broadcastgame.xplay.IXplayCoreService;
import com.bytedance.android.live.broadcastgame.xplay.XplayCoreService;
import com.bytedance.android.live.broadcastgame.xplay.XplayLog;
import com.bytedance.android.live.broadcastgame.xplay.perf.XplayPerfPanelView;
import com.bytedance.android.live.browser.IBrowserService;
import com.bytedance.android.live.core.monitor.LiveTracingMonitor;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.liveinteract.api.fulllink.LinkMonitorData;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.business.depend.openplatform.IHostOpenPlatformGameService;
import com.bytedance.android.livehostapi.business.depend.xplay.CloudGameState;
import com.bytedance.android.livehostapi.business.depend.xplay.IXplayApi;
import com.bytedance.android.livehostapi.business.depend.xplay.IXplayAudioCallback;
import com.bytedance.android.livehostapi.business.depend.xplay.IXplayInstanceApi;
import com.bytedance.android.livehostapi.business.depend.xplay.IXplayPlayerCallback;
import com.bytedance.android.livehostapi.business.depend.xplay.IXplayVideoCallback;
import com.bytedance.android.livehostapi.business.depend.xplay.PlayerEvent;
import com.bytedance.android.livehostapi.business.depend.xplay.XplayEnvParams;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdk.widget.LiveDialog;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.service.IPerformanceManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.reflect.TypeToken;
import com.ss.android.deviceregister.DeviceRegisterManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.avframework.engine.AudioDeviceModule;
import com.ss.avframework.livestreamv2.core.LiveCore;
import com.ss.avframework.utils.TimeUtils;
import com.xiaomi.mipush.sdk.Constants;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import io.reactivex.Single;
import io.reactivex.SingleEmitter;
import io.reactivex.SingleOnSubscribe;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.functions.Predicate;
import io.reactivex.subjects.PublishSubject;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS388S0000000_30;
import kotlin.jvm.internal.ALambdaS503S0200000_30;
import kotlin.jvm.internal.ALambdaS555S0200000_30;
import kotlin.jvm.internal.ALambdaS914S0100000_30;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes25.dex */
public final class XplayCoreService implements C07VH, IXplayCoreService, InterfaceC1477990oSI {
    public final C1464610o6i a;
    public final XplayMonitorSession b;
    public final C1464420o6P c;
    public final C1461840o2F d;
    public final C1465390o7y e;
    public final C1477550oRa f;
    public final CompositeDisposable g;
    public final boolean h;
    public IXplayApi i;
    public IXplayInstanceApi j;
    public volatile boolean k;
    public AudioDeviceModule.AudioRenderSink l;

    /* renamed from: m, reason: collision with root package name */
    public long f5731m;
    public List<Dialog> n;
    public IXplayCoreService.State o;
    public C1477500oRV p;
    public final PublishSubject<IXplayCoreService.State> q;
    public final PublishSubject<XplayException> r;
    public final PublishSubject<InterfaceC644720PAl> s;

    /* renamed from: t, reason: collision with root package name */
    public final PublishSubject<XplayException> f5732t;
    public String u;
    public final C1477530oRY v;
    public AbstractC1478190oSc w;
    public final C1478240oSh x;

    @Override // com.bytedance.android.live.broadcastgame.xplay.IXplayCoreService
    public final PublishSubject LJJLIL() {
        return this.s;
    }

    @Override // com.bytedance.android.live.broadcastgame.xplay.IXplayCoreService
    public final PublishSubject LJJLJ() {
        return this.q;
    }

    @Override // com.bytedance.android.live.broadcastgame.xplay.IXplayCoreService
    public final PublishSubject LJLIIL() {
        return this.f5732t;
    }

    @Override // com.bytedance.android.live.broadcastgame.xplay.IXplayCoreService
    public final PublishSubject getOnError() {
        return this.r;
    }

    @Override // com.bytedance.android.live.broadcastgame.xplay.IXplayCoreService
    public final String getRtcExtInfo() {
        return this.u;
    }

    @Override // com.bytedance.android.live.broadcastgame.xplay.IXplayCoreService
    public final C1477500oRV getStartParams() {
        return this.p;
    }

    @Override // com.bytedance.android.live.broadcastgame.xplay.IXplayCoreService
    public final IXplayCoreService.State getState() {
        return this.o;
    }

    @Override // com.bytedance.android.live.broadcastgame.xplay.IXplayCoreService
    public final Boolean LJJZ() {
        return this.b.c;
    }

    public final class XplayPlayerListenerImpl implements IXplayPlayerCallback, IXplayVideoCallback, IXplayAudioCallback {
        public final IXplayInstanceApi LIZ;
        public final /* synthetic */ XplayCoreService LIZIZ;

        @Override // com.bytedance.android.livehostapi.business.depend.xplay.IXplayPlayerCallback
        public final void onCloudPlayerList(List<String> players) {
            Intrinsics.checkNotNullParameter(players, "players");
        }

        @Override // com.bytedance.android.livehostapi.business.depend.xplay.IXplayPlayerCallback
        public final void onInitSuccess() {
            XplayLog.LIZ("XplayCoreService", "onInitSuccess");
            this.LIZIZ.LIZLLL(IXplayCoreService.State.Loaded);
        }

        @Override // com.bytedance.android.livehostapi.business.depend.xplay.IXplayPlayerCallback
        public final void onPlaySuccess() {
            IXplayInstanceApi iXplayInstanceApi;
            CloudGameState cloudGameState;
            CloudGameState cloudGameState2;
            String str;
            XplayLog.LIZ("XplayCoreService", "onPlaySuccess");
            C1464420o6P c1464420o6P = this.LIZIZ.c;
            Map<String, String> mapLIZ = c1464420o6P.LIZ();
            mapLIZ.put("room_live_type", String.valueOf(C1951107dq.LIZ()));
            String str2 = mapLIZ.get("source");
            if (str2 == null) {
                str2 = "";
            }
            c1464420o6P.c = str2;
            c1464420o6P.d = System.currentTimeMillis();
            C2359291HGy.LIZLLL().sendLog("livesdk_live_game_start", mapLIZ, Room.class, C274780Aj3.class);
            IXplayInstanceApi iXplayInstanceApi2 = this.LIZIZ.j;
            if (iXplayInstanceApi2 != null && (cloudGameState2 = iXplayInstanceApi2.getCloudGameState()) != null && (str = cloudGameState2.LIZLLL) != null) {
                InteractGameLocalStatusUtils.LIZJ("xplay_room_id", str);
            }
            XplayCoreService xplayCoreService = this.LIZIZ;
            C1465740o8X c1465740o8X = xplayCoreService.a.LJIIIZ;
            if (c1465740o8X != null && c1465740o8X.LJFF && (iXplayInstanceApi = xplayCoreService.j) != null && (cloudGameState = iXplayInstanceApi.getCloudGameState()) != null) {
                boolean zIsPodReconnect = cloudGameState.isPodReconnect();
                XplayMonitorSession xplayMonitorSession = this.LIZIZ.b;
                if (zIsPodReconnect) {
                    xplayMonitorSession.LJIIIIZZ(1);
                } else {
                    xplayMonitorSession.LJIIIIZZ(0);
                }
            }
            C1465740o8X c1465740o8X2 = this.LIZIZ.a.LJIIIZ;
            if (c1465740o8X2 != null && c1465740o8X2.LJIIIZ) {
                this.LIZ.LLZZZIL();
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:31:0x00df  */
        @Override // com.bytedance.android.livehostapi.business.depend.xplay.IXplayVideoCallback
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final void onVideoFrame(com.bytedance.android.livehostapi.business.depend.xplay.IByteRtcVideoFrame r18) {
            /*
                Method dump skipped, instructions count: 325
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.broadcastgame.xplay.XplayCoreService.XplayPlayerListenerImpl.onVideoFrame(com.bytedance.android.livehostapi.business.depend.xplay.IByteRtcVideoFrame):void");
        }

        @Override // com.bytedance.android.livehostapi.business.depend.xplay.IXplayPlayerCallback
        public void onPlayEvent(PlayerEvent event) throws JSONException {
            String str;
            IInteractService iInteractService;
            C0PBD linkMicGameFullLinkMonitor;
            Object objCreateFailure;
            Intrinsics.checkNotNullParameter(event, "event");
            int iOptInt = event.getData().optInt(MiPushCommandMessage.KEY_REASON, 3);
            Iterator<C0PB3> it = C1467080oAh.LIZ.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                C0PB3 next = it.next();
                if (next instanceof C0PB4) {
                    C0PB4 c0pb4 = (C0PB4) next;
                    if (c0pb4 != null) {
                        c0pb4.onPlayerEvent(event.getCode(), event.getData());
                    }
                }
            }
            int code = event.getCode();
            if (code != 8) {
                if (code != 9) {
                    if (code != 13) {
                        if (code != 17) {
                            if (code != 22) {
                                if (code != 40) {
                                    if (code != 41) {
                                        StringBuilder sb = StringBuilderCache.get();
                                        sb.append("onPlayEvent, event=");
                                        sb.append(event.getCode());
                                        sb.append(", reason=");
                                        sb.append(iOptInt);
                                        XplayLog.LIZ("XplayCoreService", StringBuilderCache.release(sb));
                                        return;
                                    }
                                    int iOptInt2 = event.getData().optInt("stream_state", 0);
                                    int iOptInt3 = event.getData().optInt("error_code", 0);
                                    if (iOptInt2 != 0) {
                                        this.LIZIZ.f5732t.onNext(new XplayException(C1467260oAz.LIZLLL(Integer.valueOf(iOptInt3), "stream state error"), true, ""));
                                        StringBuilder sb2 = StringBuilderCache.get();
                                        sb2.append("server merge stream failed, result: ");
                                        sb2.append(event.getData());
                                        sb2.append(", error_code: ");
                                        sb2.append(iOptInt3);
                                        XplayLog.LIZJ("XplayCoreService", StringBuilderCache.release(sb2));
                                        C1464610o6i c1464610o6i = this.LIZIZ.a;
                                        if (c1464610o6i.LIZLLL && c1464610o6i.LJFF == XplayScene.TalkRoom && C1467060oAf.LJFF()) {
                                            XplayCoreService xplayCoreService = this.LIZIZ;
                                            C1464610o6i c1464610o6i2 = xplayCoreService.a;
                                            String strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f11b3db);
                                            Intrinsics.checkNotNullExpressionValue(strLJJIII, "getString(...)");
                                            xplayCoreService.LJFF(c1464610o6i2, R.string.__res_0x7f11b3dc, strLJJIII, false, new ALambdaS555S0200000_30(this.LIZIZ, event, 66));
                                        }
                                    }
                                    StringBuilder sb3 = StringBuilderCache.get();
                                    sb3.append("server merge stream success, result: ");
                                    sb3.append(event.getData());
                                    sb3.append(", code: ");
                                    sb3.append(event.getCode());
                                    XplayLog.LIZJ("XplayCoreService", StringBuilderCache.release(sb3));
                                    return;
                                }
                                long jOptLong = event.getData().optLong("sei", 0L);
                                C1461840o2F c1461840o2F = this.LIZIZ.d;
                                ((InterfaceC1162304Zu) c1461840o2F.i.LIZ(c1461840o2F, C1461840o2F.j[7])).setValue(Long.valueOf(jOptLong));
                                return;
                            }
                            XplayCoreService xplayCoreService2 = this.LIZIZ;
                            C1464610o6i c1464610o6i3 = xplayCoreService2.a;
                            String strLJJIII2 = C1621630sBy.LJJIII(R.string.__res_0x7f11b3cf);
                            Intrinsics.checkNotNullExpressionValue(strLJJIII2, "getString(...)");
                            xplayCoreService2.LJFF(c1464610o6i3, R.string.__res_0x7f11b3ce, strLJJIII2, false, new ALambdaS555S0200000_30(this.LIZIZ, event, 64));
                            this.LIZIZ.b.LJIIIZ(22, iOptInt);
                            return;
                        }
                        if (iOptInt != 3) {
                            if (iOptInt != 7) {
                                XplayCoreService xplayCoreService3 = this.LIZIZ;
                                if (!xplayCoreService3.h) {
                                    C1465390o7y c1465390o7y = xplayCoreService3.e;
                                    StringBuilder sb4 = StringBuilderCache.get();
                                    sb4.append("game exit: code: ");
                                    sb4.append(event.getCode());
                                    sb4.append(", data: ");
                                    sb4.append(event.getData());
                                    c1465390o7y.LIZ(StringBuilderCache.release(sb4));
                                } else {
                                    C1464610o6i c1464610o6i4 = xplayCoreService3.a;
                                    String strLJJIII3 = C1621630sBy.LJJIII(R.string.__res_0x7f11b3d9);
                                    Intrinsics.checkNotNullExpressionValue(strLJJIII3, "getString(...)");
                                    xplayCoreService3.LJFF(c1464610o6i4, R.string.__res_0x7f11b3dc, strLJJIII3, false, new ALambdaS555S0200000_30(this.LIZIZ, event, 63));
                                }
                            } else {
                                C1465390o7y c1465390o7y2 = this.LIZIZ.e;
                                StringBuilder sb5 = StringBuilderCache.get();
                                sb5.append("game exit: code: ");
                                sb5.append(event.getCode());
                                sb5.append(", data: ");
                                sb5.append(event.getData());
                                c1465390o7y2.LIZ(StringBuilderCache.release(sb5));
                            }
                        } else {
                            XplayCoreService xplayCoreService4 = this.LIZIZ;
                            C1464610o6i c1464610o6i5 = xplayCoreService4.a;
                            String strLJJIII4 = C1621630sBy.LJJIII(R.string.__res_0x7f11b3da);
                            Intrinsics.checkNotNullExpressionValue(strLJJIII4, "getString(...)");
                            xplayCoreService4.LJFF(c1464610o6i5, R.string.__res_0x7f11b3dc, strLJJIII4, false, new ALambdaS555S0200000_30(this.LIZIZ, event, 62));
                        }
                        this.LIZIZ.b.LJIIIZ(17, iOptInt);
                        return;
                    }
                    StringBuilder sb6 = StringBuilderCache.get();
                    sb6.append("performance stats: ");
                    sb6.append(event.getData());
                    XplayLog.LIZ("XplayCoreService", StringBuilderCache.release(sb6));
                    JSONObject data = event.getData();
                    try {
                        int iOptInt4 = data.optInt("videoWidth");
                        int iOptInt5 = data.optInt("videoHeight");
                        int iOptLong = (int) data.optLong("receivedVideoBitrate");
                        int iOptInt6 = data.optInt("videoRenderFrameRate");
                        C904040ZRv c904040ZRv = XplayPerfPanelView.j;
                        c904040ZRv.LIZ = iOptInt4;
                        c904040ZRv.LIZIZ = iOptInt5;
                        c904040ZRv.LIZJ = iOptInt6;
                        c904040ZRv.LIZLLL = iOptLong;
                        objCreateFailure = Unit.INSTANCE;
                        Result.m1866constructorimpl(objCreateFailure);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.a.l.bro2.xpl.XplayCoreService$XplayPlayerListenerImpl", "parsePerformanceStats", "java/lang/Throwable", ProfileManager.VERSION);
                        objCreateFailure = ResultKt.createFailure(th);
                        Result.m1866constructorimpl(objCreateFailure);
                    }
                    Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
                    if (thM1869exceptionOrNullimpl == null) {
                        return;
                    }
                    StringBuilder sb7 = StringBuilderCache.get();
                    sb7.append("parse performance stats failed, ");
                    sb7.append(thM1869exceptionOrNullimpl);
                    XplayLog.LIZ("XplayCoreService", StringBuilderCache.release(sb7));
                    return;
                }
                XplayCoreService xplayCoreService5 = this.LIZIZ;
                C1464610o6i c1464610o6i6 = xplayCoreService5.a;
                String strLJJIIJ = C1621630sBy.LJJIIJ(R.string.__res_0x7f11b3d0, GeckoXAdapter.DEFAULT_BUCKET_ID);
                Intrinsics.checkNotNullExpressionValue(strLJJIIJ, "getString(...)");
                xplayCoreService5.LJFF(c1464610o6i6, R.string.__res_0x7f11b3c7, strLJJIIJ, true, new ALambdaS555S0200000_30(this.LIZIZ, event, 65));
                XplayMonitorSession xplayMonitorSession = this.LIZIZ.b;
                XplayErrorCode xplayErrorCode = XplayErrorCode.RECEIVE_FIRST_FRAME_TIMEOUT;
                Intrinsics.checkNotNullParameter(xplayErrorCode, "xplayErrorCode");
                xplayMonitorSession.LIZJ(new XplayException(new C1467230oAw(xplayErrorCode, null), true, ""));
                return;
            }
            XplayLog.LIZJ("XplayCoreService", "first frame arrived");
            this.LIZIZ.LIZLLL(IXplayCoreService.State.Running);
            AbstractC1478190oSc abstractC1478190oSc = this.LIZIZ.w;
            if (abstractC1478190oSc != null && abstractC1478190oSc.LIZIZ.LIZJ()) {
                abstractC1478190oSc.LJ();
            }
            final XplayMonitorSession xplayMonitorSession2 = this.LIZIZ.b;
            if (xplayMonitorSession2.c == null) {
                final long jCurrentTimeMillis = System.currentTimeMillis() - xplayMonitorSession2.b;
                xplayMonitorSession2.LJIIJJI(jCurrentTimeMillis, 1, null);
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("duration", jCurrentTimeMillis);
                jSONObject.put("retry_count", xplayMonitorSession2.d);
                for (Map.Entry entry : ((LinkedHashMap) xplayMonitorSession2.e).entrySet()) {
                    jSONObject.put((String) entry.getKey(), ((Number) entry.getValue()).longValue());
                }
                Regex regex = XplayMonitorSession.f;
                JSONObject jSONObject2 = new JSONObject();
                xplayMonitorSession2.LIZ(jSONObject2);
                JSONObject jSONObject3 = new JSONObject();
                xplayMonitorSession2.LIZ(jSONObject3);
                LiveTracingMonitor.LJ("ttlive_xplay_duration", LiveTracingMonitor.EventModule.XPLAY, jSONObject2, jSONObject, jSONObject3);
                String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
                Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
                xplayMonitorSession2.LJIILIIL(0, "xplayDuraton", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
                if (C1408540meH.LIZ.getValue().booleanValue()) {
                    try {
                        ThreadPoolHelper.getIOExecutor().execute(new Runnable() { // from class: X.0oBH
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() throws JSONException {
                                JSONObject jSONObject4 = new JSONObject();
                                long j = jCurrentTimeMillis;
                                jSONObject4.put("service", "ttlive_xplay_start");
                                JSONObject jSONObject5 = new JSONObject();
                                jSONObject5.put("duration", j);
                                jSONObject4.put("metric", jSONObject5);
                                Context context = xplayMonitorSession2.a.LIZ;
                                String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject4);
                                Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2, "toString(...)");
                                String strLIZ = C0HQN.LIZ(context, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2);
                                StringBuilder sb8 = StringBuilderCache.get();
                                sb8.append("storageXplayStartDuration, path ");
                                sb8.append(strLIZ);
                                XplayLog.LIZJ("XplayMonitorSession", StringBuilderCache.release(sb8));
                            }
                        });
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.l.bro2.xpl.XplayMonitorSession", "storageXplayStartDuration", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
                xplayMonitorSession2.c = Boolean.TRUE;
                if (xplayMonitorSession2.a.LJFF == XplayScene.TalkRoom && (iInteractService = (IInteractService) ServiceManager.getService(IInteractService.class)) != null && (linkMicGameFullLinkMonitor = iInteractService.getLinkMicGameFullLinkMonitor()) != null) {
                    linkMicGameFullLinkMonitor.LIZ(LinkMonitorData.XplayShowAndFirstFrameSuccess, null, null, 0, null, null, null, null, null);
                }
            }
            XplayMonitorSession xplayMonitorSession3 = this.LIZIZ.b;
            xplayMonitorSession3.getClass();
            IPerformanceManager iPerformanceManager = (IPerformanceManager) ServiceManager.LJIIJ(IPerformanceManager.class);
            Pair[] pairArr = new Pair[4];
            pairArr[0] = TuplesKt.to(Constants.APP_ID, xplayMonitorSession3.a.LJII.LIZIZ);
            pairArr[1] = TuplesKt.to("game_name", xplayMonitorSession3.a.LJII.LIZJ);
            pairArr[2] = TuplesKt.to("scene_type", String.valueOf(xplayMonitorSession3.a.LJFF.getSceneId()));
            if (xplayMonitorSession3.a.LIZLLL) {
                str = "anchor";
            } else {
                str = "audience";
            }
            pairArr[3] = TuplesKt.to("launch_form", str);
            iPerformanceManager.onModuleStart("open_platform_xplay", MapsKt__MapsKt.mapOf(pairArr));
        }

        public XplayPlayerListenerImpl(XplayCoreService xplayCoreService, IXplayInstanceApi instance) {
            Intrinsics.checkNotNullParameter(instance, "instance");
            this.LIZIZ = xplayCoreService;
            this.LIZ = instance;
        }

        @Override // com.bytedance.android.livehostapi.business.depend.xplay.IXplayPlayerCallback
        public final void onInitFail(int i, String error) {
            Intrinsics.checkNotNullParameter(error, "error");
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onInitFail, code=");
            sb.append(i);
            sb.append(", error=");
            sb.append(error);
            XplayLog.LIZ("XplayCoreService", StringBuilderCache.release(sb));
            this.LIZIZ.LIZJ(C1467260oAz.LIZLLL(Integer.valueOf(i), error));
            this.LIZIZ.LJII();
        }

        @Override // com.bytedance.android.livehostapi.business.depend.xplay.IXplayPlayerCallback
        public final void onPlayFail(int i, String err) {
            Intrinsics.checkNotNullParameter(err, "err");
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onPlayFail, code=");
            sb.append(i);
            sb.append(", error=");
            sb.append(err);
            XplayLog.LIZ("XplayCoreService", StringBuilderCache.release(sb));
            this.LIZIZ.LIZJ(C1467260oAz.LIZLLL(Integer.valueOf(i), err));
            this.LIZIZ.LJII();
        }

        @Override // com.bytedance.android.livehostapi.business.depend.xplay.IXplayPlayerCallback
        public final void onError(String error, String message) {
            Intrinsics.checkNotNullParameter(error, "error");
            Intrinsics.checkNotNullParameter(message, "message");
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onError, message=");
            sb.append(message);
            sb.append(", error=");
            sb.append(error);
            XplayLog.LIZ("XplayCoreService", StringBuilderCache.release(sb));
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(error);
            sb2.append(": ");
            sb2.append(message);
            this.LIZIZ.LIZJ(C1467260oAz.LIZLLL(199, StringBuilderCache.release(sb2)));
            if (!this.LIZ.isPlaying()) {
                this.LIZIZ.LJII();
            }
        }

        @Override // com.bytedance.android.livehostapi.business.depend.xplay.IXplayAudioCallback
        public final void onAudioFrame(ByteBuffer buffer, int i, int i2, int i3) {
            Intrinsics.checkNotNullParameter(buffer, "buffer");
            AudioDeviceModule.AudioRenderSink audioRenderSink = this.LIZIZ.l;
            if (audioRenderSink != null) {
                audioRenderSink.onData(buffer, i, i2, i3, TimeUtils.nanoTime() / 1000000);
            }
        }
    }

    @Override // com.bytedance.android.live.broadcastgame.xplay.IXplayCoreService
    public final void LJJLIIIJLLLLLLLZ() {
        IXplayInstanceApi iXplayInstanceApi = this.j;
        if (iXplayInstanceApi != null && iXplayInstanceApi.isInitialized()) {
            iXplayInstanceApi.showKeyboard(true);
        }
    }

    @Override // com.bytedance.android.live.broadcastgame.xplay.IXplayCoreService
    public final View LJJZZI() {
        IXplayInstanceApi iXplayInstanceApi = this.j;
        if (iXplayInstanceApi == null || !iXplayInstanceApi.isInitialized()) {
            return null;
        }
        return iXplayInstanceApi.LLZZZZ();
    }

    @Override // com.bytedance.android.live.broadcastgame.xplay.IXplayCoreService
    public final View getXplayView() {
        IXplayInstanceApi iXplayInstanceApi = this.j;
        if (iXplayInstanceApi == null || !iXplayInstanceApi.isInitialized()) {
            return null;
        }
        return iXplayInstanceApi.getGameView();
    }

    public final Single<IXplayInstanceApi> LIZIZ() {
        IXplayInstanceApi iXplayInstanceApi = this.j;
        if (iXplayInstanceApi != null) {
            Single<IXplayInstanceApi> singleJust = Single.just(iXplayInstanceApi);
            Intrinsics.checkNotNullExpressionValue(singleJust, "just(...)");
            return singleJust;
        }
        Single<IXplayInstanceApi> singleCreate = Single.create(new SingleOnSubscribe() { // from class: X.0oRW
            @Override // io.reactivex.SingleOnSubscribe
            public final void subscribe(final SingleEmitter<IXplayInstanceApi> emitter) {
                final IXplayApi xplayApiV2;
                Intrinsics.checkNotNullParameter(emitter, "emitter");
                IHostOpenPlatformGameService openPlatformGameService = C1606010rmm.LIZIZ.LJ().getOpenPlatformGameService();
                if (openPlatformGameService != null && (xplayApiV2 = openPlatformGameService.getXplayApiV2()) != null) {
                    final XplayCoreService xplayCoreService = this.LIZ;
                    IXplayApi.CC.initializeAsync$default(xplayApiV2, new IXplayApi.IXplayInitCallback() { // from class: X.0oRX
                        @Override // com.bytedance.android.livehostapi.business.depend.xplay.IXplayApi.IXplayInitCallback
                        public final void onSuccess() {
                            FragmentActivity fragmentActivity;
                            XplayLog.LIZ("XplayCoreService", "Xplay API init succeeded");
                            XplayCoreService xplayCoreService2 = xplayCoreService;
                            IXplayApi iXplayApi = xplayApiV2;
                            xplayCoreService2.i = iXplayApi;
                            IXplayInstanceApi iXplayInstanceApiCreateInstance = xplayCoreService2.j;
                            if (iXplayInstanceApiCreateInstance == null) {
                                XplayEnvParams xplayEnvParams = new XplayEnvParams();
                                Context context = xplayCoreService2.a.LIZ;
                                if (context instanceof FragmentActivity) {
                                    fragmentActivity = (FragmentActivity) context;
                                } else {
                                    fragmentActivity = null;
                                }
                                xplayEnvParams.setFragmentActivity(fragmentActivity);
                                String deviceId = DeviceRegisterManager.getDeviceId();
                                Intrinsics.checkNotNullExpressionValue(deviceId, "getDeviceId(...)");
                                xplayEnvParams.setDeviceId(deviceId);
                                xplayEnvParams.setUserId(xplayCoreService2.a.LJ);
                                iXplayInstanceApiCreateInstance = iXplayApi.createInstance(xplayEnvParams);
                            }
                            XplayCoreService xplayCoreService3 = xplayCoreService;
                            SingleEmitter<IXplayInstanceApi> singleEmitter = emitter;
                            xplayCoreService3.j = iXplayInstanceApiCreateInstance;
                            singleEmitter.onSuccess(iXplayInstanceApiCreateInstance);
                        }

                        @Override // com.bytedance.android.livehostapi.business.depend.xplay.IXplayApi.IXplayInitCallback
                        public final void onFailure(int i) {
                            SingleEmitter<IXplayInstanceApi> singleEmitter = emitter;
                            Integer numValueOf = Integer.valueOf(i);
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("Xplay API init failed, errorCode = ");
                            sb.append(i);
                            singleEmitter.onError(new ErrorCodeException(numValueOf, StringBuilderCache.release(sb), null));
                        }
                    }, false, 2, null);
                } else {
                    emitter.onError(new ErrorCodeException(-1, "Xplay API is not available", null));
                }
            }
        });
        Intrinsics.checkNotNullExpressionValue(singleCreate, "create(...)");
        return singleCreate;
    }

    public final void LJIIIIZZ() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("stop guide player, state=");
        sb.append(this.o);
        sb.append(", instance=");
        sb.append(this.j);
        XplayLog.LIZJ("XplayCoreService", StringBuilderCache.release(sb));
        IXplayInstanceApi iXplayInstanceApi = this.j;
        this.f5731m = 0L;
        if (iXplayInstanceApi != null && iXplayInstanceApi.isInitialized()) {
            iXplayInstanceApi.f();
        }
    }

    @Override // com.bytedance.android.live.broadcastgame.xplay.IXplayCoreService
    public final void LJJLIIJ() {
        if (this.o != IXplayCoreService.State.Loaded) {
            XplayErrorCode xplayErrorCode = XplayErrorCode.STATE_NOT_LOADED;
            Intrinsics.checkNotNullParameter(xplayErrorCode, "xplayErrorCode");
            LIZJ(new C1467230oAw(xplayErrorCode, null));
            return;
        }
        IXplayInstanceApi iXplayInstanceApi = this.j;
        if (iXplayInstanceApi == null) {
            XplayErrorCode xplayErrorCode2 = XplayErrorCode.XPLAY_INSTANCE_NULL;
            Intrinsics.checkNotNullParameter(xplayErrorCode2, "xplayErrorCode");
            LIZJ(new C1467230oAw(xplayErrorCode2, null));
            LIZLLL(IXplayCoreService.State.Stopped);
            return;
        }
        XplayLog.LIZJ("XplayCoreService", "running game");
        iXplayInstanceApi.playGame();
    }

    @Override // X.C07VH
    public final void onStop() {
        this.k = false;
        LJII();
        this.g.clear();
        AbstractC1478190oSc abstractC1478190oSc = this.w;
        if (abstractC1478190oSc != null) {
            abstractC1478190oSc.LJFF();
        }
        C1477550oRa c1477550oRa = this.f;
        XplayMessageType type = XplayMessageType.XPLAY_SWITCH_GUIDE_PLAYER;
        c1477550oRa.getClass();
        Intrinsics.checkNotNullParameter(type, "type");
        C1477730oRs c1477730oRs = c1477550oRa.b;
        c1477730oRs.getClass();
        c1477730oRs.b.remove(type);
        C1477550oRa c1477550oRa2 = this.f;
        XplayMessageType type2 = XplayMessageType.XPLAY_INTERACT_CUSTOM;
        c1477550oRa2.getClass();
        Intrinsics.checkNotNullParameter(type2, "type");
        C1477730oRs c1477730oRs2 = c1477550oRa2.b;
        c1477730oRs2.getClass();
        c1477730oRs2.b.remove(type2);
    }

    @Override // com.bytedance.android.live.broadcastgame.xplay.IXplayCoreService
    public final void pauseGame() {
        IXplayInstanceApi iXplayInstanceApi;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("pauseGame called, state=");
        sb.append(this.o);
        sb.append(", instance=");
        sb.append(this.j);
        XplayLog.LIZJ("XplayCoreService", StringBuilderCache.release(sb));
        IXplayInstanceApi iXplayInstanceApi2 = this.j;
        if (iXplayInstanceApi2 != null && iXplayInstanceApi2.isInitialized() && (iXplayInstanceApi = this.j) != null) {
            iXplayInstanceApi.pauseGame();
        }
    }

    @Override // com.bytedance.android.live.broadcastgame.xplay.IXplayCoreService
    public final void resumeGame() {
        IXplayInstanceApi iXplayInstanceApi;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("resumeGame called, state=");
        sb.append(this.o);
        sb.append(", instance=");
        sb.append(this.j);
        XplayLog.LIZJ("XplayCoreService", StringBuilderCache.release(sb));
        IXplayInstanceApi iXplayInstanceApi2 = this.j;
        if (iXplayInstanceApi2 != null && iXplayInstanceApi2.isInitialized() && (iXplayInstanceApi = this.j) != null) {
            iXplayInstanceApi.resumeGame();
        }
    }

    public final void LJII() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("stopGame called, state=");
        sb.append(this.o);
        sb.append(", instance=");
        sb.append(this.j);
        XplayLog.LIZJ("XplayCoreService", StringBuilderCache.release(sb));
        IXplayInstanceApi iXplayInstanceApi = this.j;
        if (iXplayInstanceApi != null && iXplayInstanceApi.isInitialized()) {
            iXplayInstanceApi.stopGame();
        }
        this.j = null;
        this.p = null;
        AudioDeviceModule.AudioRenderSink audioRenderSink = this.l;
        if (audioRenderSink != null) {
            audioRenderSink.release();
        }
        this.l = null;
        LIZLLL(IXplayCoreService.State.Stopped);
    }

    @Override // X.C07VH
    public final void onStart() {
        RxUtilKt.LIZIZ(LIZIZ().subscribe(new AConsumerS117S0100000_30((Function1) AFLambdaS388S0000000_30.get$arr$(141), 310), new AConsumerS117S0100000_30((Function1) AFLambdaS388S0000000_30.get$arr$(142), 310)), this.g);
        C1464610o6i c1464610o6i = this.a;
        long j = c1464610o6i.LIZIZ;
        String str = c1464610o6i.LIZJ;
        C1464310o6E c1464310o6E = c1464610o6i.LJII;
        this.w = C1478230oSg.LIZ(new C1478200oSd(str, c1464310o6E.LIZIZ, j, c1464310o6E.LIZLLL, true, c1464310o6E.LIZJ));
        PublishSubject<IXplayCoreService.State> publishSubject = this.q;
        final AFLambdaS388S0000000_30 aFLambdaS388S0000000_30 = AFLambdaS388S0000000_30.get$arr$(143);
        RxUtilKt.LIZIZ(publishSubject.filter(new Predicate(aFLambdaS388S0000000_30) { // from class: X.0oS2
            public final /* synthetic */ Function1 a;

            {
                Intrinsics.checkNotNullParameter(aFLambdaS388S0000000_30, "function");
                this.a = aFLambdaS388S0000000_30;
            }

            @Override // io.reactivex.functions.Predicate
            public final /* synthetic */ boolean test(Object obj) {
                return ((Boolean) this.a.invoke(obj)).booleanValue();
            }
        }).subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 703), 310)), this.g);
        RxUtilKt.LIZIZ(this.s.subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 704), 310)), this.g);
        PublishSubject<IXplayCoreService.State> publishSubject2 = this.q;
        final AFLambdaS388S0000000_30 aFLambdaS388S0000000_302 = AFLambdaS388S0000000_30.get$arr$(144);
        RxUtilKt.LIZIZ(publishSubject2.filter(new Predicate(aFLambdaS388S0000000_302) { // from class: X.0oS2
            public final /* synthetic */ Function1 a;

            {
                Intrinsics.checkNotNullParameter(aFLambdaS388S0000000_302, "function");
                this.a = aFLambdaS388S0000000_302;
            }

            @Override // io.reactivex.functions.Predicate
            public final /* synthetic */ boolean test(Object obj) {
                return ((Boolean) this.a.invoke(obj)).booleanValue();
            }
        }).subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 705), 310)), this.g);
        C1477550oRa c1477550oRa = this.f;
        XplayMessageType type = XplayMessageType.XPLAY_SWITCH_GUIDE_PLAYER;
        c1477550oRa.getClass();
        Intrinsics.checkNotNullParameter(type, "type");
        C1477730oRs c1477730oRs = c1477550oRa.b;
        c1477730oRs.getClass();
        c1477730oRs.b.put(type, this);
        C1477550oRa c1477550oRa2 = this.f;
        XplayMessageType type2 = XplayMessageType.XPLAY_INTERACT_CUSTOM;
        c1477550oRa2.getClass();
        Intrinsics.checkNotNullParameter(type2, "type");
        C1477730oRs c1477730oRs2 = c1477550oRa2.b;
        c1477730oRs2.getClass();
        c1477730oRs2.b.put(type2, this);
    }

    @Override // com.bytedance.android.live.broadcastgame.xplay.IXplayCoreService
    public final void setRtcExtInfo(String str) {
        this.u = str;
    }

    public final void LIZLLL(IXplayCoreService.State state) {
        if (this.o != state) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("state changed from ");
            sb.append(this.o);
            sb.append(" to ");
            sb.append(state);
            XplayLog.LIZ("XplayCoreService", StringBuilderCache.release(sb));
            this.o = state;
            this.q.onNext(state);
        }
    }

    @Override // com.bytedance.android.live.broadcastgame.xplay.IXplayCoreService
    public final void LJJLL(boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updateEnableVideoFrame: ");
        sb.append(z);
        XplayLog.LIZJ("XplayCoreService", StringBuilderCache.release(sb));
        IXplayInstanceApi iXplayInstanceApi = this.j;
        if (iXplayInstanceApi != null && iXplayInstanceApi.isInitialized()) {
            iXplayInstanceApi.LJJLL(z);
        }
    }

    @Override // com.bytedance.android.live.broadcastgame.xplay.IXplayCoreService
    public final void LJLI(boolean z) {
        InterfaceC1702406ep<InterfaceC639450Ovs> liveStream;
        InterfaceC639450Ovs value;
        LiveCore liveCore;
        AudioDeviceModule adm;
        AudioDeviceModule.AudioRenderSink audioRenderSinkCreateRenderSink;
        AudioDeviceModule.AudioRenderSink audioRenderSink = this.l;
        if (audioRenderSink != null) {
            audioRenderSink.release();
        }
        AudioDeviceModule.AudioRenderSink audioRenderSink2 = null;
        this.l = null;
        long j = 0;
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
        if (roomContextLIZLLL != null && (liveStream = roomContextLIZLLL.getLiveStream()) != null && (value = liveStream.getValue()) != null && (liveCore = value.getLiveCore()) != null && (adm = liveCore.getADM()) != null && (audioRenderSinkCreateRenderSink = adm.createRenderSink()) != null) {
            if (!z) {
                j = 1;
            }
            audioRenderSinkCreateRenderSink.setQuirks(j);
            audioRenderSink2 = audioRenderSinkCreateRenderSink;
        }
        this.l = audioRenderSink2;
    }

    @Override // com.bytedance.android.live.broadcastgame.xplay.IXplayCoreService
    public final void LJLIIIL(C1477500oRV params) {
        Intrinsics.checkNotNullParameter(params, "params");
        RxUtilKt.LIZIZ(LIZIZ().subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS503S0200000_30(this, params, 81), 310), new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 702), 310)), this.g);
    }

    @Override // com.bytedance.android.live.broadcastgame.xplay.IXplayCoreService
    public final void updateEnableAudioFrame(boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updateEnableAudioFrame: ");
        sb.append(z);
        XplayLog.LIZJ("XplayCoreService", StringBuilderCache.release(sb));
        IXplayInstanceApi iXplayInstanceApi = this.j;
        if (iXplayInstanceApi != null && iXplayInstanceApi.isInitialized()) {
            iXplayInstanceApi.updateEnableAudioFrame(z);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00d1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZJ(X.C1467230oAw r5) {
        /*
            r4 = this;
            int r1 = r5.LIZ()
            r0 = 2001(0x7d1, float:2.804E-42)
            r2 = 0
            if (r1 == r0) goto Le0
            r0 = 2005(0x7d5, float:2.81E-42)
            if (r1 == r0) goto Ld1
            r0 = 2007(0x7d7, float:2.812E-42)
            if (r1 == r0) goto Lc2
            r0 = 2011(0x7db, float:2.818E-42)
            if (r1 == r0) goto Ld1
            r0 = 2024(0x7e8, float:2.836E-42)
            if (r1 == r0) goto Lb3
            r0 = 2099(0x833, float:2.941E-42)
            if (r1 == r0) goto La4
            switch(r1) {
                case 2016: goto L7a;
                case 2017: goto L88;
                case 2018: goto L96;
                default: goto L20;
            }
        L20:
            java.lang.Integer r1 = java.lang.Integer.valueOf(r2)
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            kotlin.Pair r1 = kotlin.TuplesKt.to(r1, r0)
        L2a:
            java.lang.Object r0 = r1.getSecond()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r3 = r0.booleanValue()
            java.lang.Object r1 = r1.getFirst()
            r0 = r1
            java.lang.Number r0 = (java.lang.Number) r0
            int r0 = r0.intValue()
            if (r0 == 0) goto L42
            r2 = 1
        L42:
            r0 = 0
            if (r2 != 0) goto L46
            r1 = r0
        L46:
            java.lang.Integer r1 = (java.lang.Integer) r1
            if (r1 == 0) goto L58
            int r1 = r1.intValue()
            X.0o6i r0 = r4.a
            android.content.Context r0 = r0.LIZ
            java.lang.String r0 = r0.getString(r1)
            if (r0 != 0) goto L5a
        L58:
            java.lang.String r0 = ""
        L5a:
            com.bytedance.android.live.broadcastgame.xplay.XplayException r2 = new com.bytedance.android.live.broadcastgame.xplay.XplayException
            r2.<init>(r5, r3, r0)
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "error: "
            r1.append(r0)
            r1.append(r2)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r0 = "XplayCoreService"
            com.bytedance.android.live.broadcastgame.xplay.XplayLog.LIZ(r0, r1)
            io.reactivex.subjects.PublishSubject<com.bytedance.android.live.broadcastgame.xplay.XplayException> r0 = r4.r
            r0.onNext(r2)
            return
        L7a:
            r0 = 2131866570(0x7f11b3ca, float:1.9367158E38)
            java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            kotlin.Pair r1 = kotlin.TuplesKt.to(r1, r0)
            goto L2a
        L88:
            r0 = 2131866571(0x7f11b3cb, float:1.936716E38)
            java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            kotlin.Pair r1 = kotlin.TuplesKt.to(r1, r0)
            goto L2a
        L96:
            r0 = 2131866572(0x7f11b3cc, float:1.9367162E38)
            java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            kotlin.Pair r1 = kotlin.TuplesKt.to(r1, r0)
            goto L2a
        La4:
            r0 = 2131866584(0x7f11b3d8, float:1.9367186E38)
            java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            kotlin.Pair r1 = kotlin.TuplesKt.to(r1, r0)
            goto L2a
        Lb3:
            r0 = 2131866573(0x7f11b3cd, float:1.9367164E38)
            java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            kotlin.Pair r1 = kotlin.TuplesKt.to(r1, r0)
            goto L2a
        Lc2:
            r0 = 2131866579(0x7f11b3d3, float:1.9367176E38)
            java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            kotlin.Pair r1 = kotlin.TuplesKt.to(r1, r0)
            goto L2a
        Ld1:
            r0 = 2131866578(0x7f11b3d2, float:1.9367174E38)
            java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            kotlin.Pair r1 = kotlin.TuplesKt.to(r1, r0)
            goto L2a
        Le0:
            r0 = 2131866568(0x7f11b3c8, float:1.9367154E38)
            java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            kotlin.Pair r1 = kotlin.TuplesKt.to(r1, r0)
            goto L2a
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.broadcastgame.xplay.XplayCoreService.LIZJ(X.0oAw):void");
    }

    @Override // X.InterfaceC1477990oSI
    public final void LIZ(XplayMessage message) {
        String type;
        C1477750oRu c1477750oRu;
        Object objCreateFailure;
        String type2;
        C1477930oSC c1477930oSC;
        Intrinsics.checkNotNullParameter(message, "message");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("on xplay message, message: ");
        sb.append(message);
        XplayLog.LIZJ("XplayCoreService", StringBuilderCache.release(sb));
        String action = message.getAction();
        boolean z = true;
        BaseMessageData data = null;
        if (Intrinsics.areEqual(action, "anchor_guide")) {
            XplayMessageBody body = message.getBody();
            if (body != null) {
                type2 = body.getType();
            } else {
                type2 = null;
            }
            if (Intrinsics.areEqual(type2, "step")) {
                XplayMessageBody body2 = message.getBody();
                if (body2 != null) {
                    data = body2.getData();
                }
                if ((data instanceof C1477930oSC) && (c1477930oSC = (C1477930oSC) data) != null) {
                    C1466870oAM c1466870oAM = this.a.LJII.LJIIJJI;
                    if (c1466870oAM == null || !c1466870oAM.LJFF()) {
                        z = false;
                    }
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("on xplay anchor guide message, step: ");
                    sb2.append(c1477930oSC.LIZ());
                    sb2.append(", isSupportGuidePlayer=");
                    sb2.append(z);
                    XplayLog.LIZJ("XplayCoreService", StringBuilderCache.release(sb2));
                    if (z) {
                        int iLIZ = c1477930oSC.LIZ();
                        Lazy<LiveOpenGameClient> lazy = LiveOpenGameClient.LIZLLL;
                        RxUtilKt.LIZIZ(RxUtilKt.LJFF(((XplayApi) C1458540nwv.LIZ().LIZ(XplayApi.class)).switchToGuide(this.a.LJII.LIZIZ, iLIZ)).subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 701), 310), new AConsumerS117S0100000_30((Function1) AFLambdaS388S0000000_30.get$arr$(140), 310)), this.g);
                        return;
                    }
                    return;
                }
                return;
            }
            return;
        }
        if (!Intrinsics.areEqual(action, "interact_custom")) {
            return;
        }
        XplayMessageBody body3 = message.getBody();
        if (body3 != null) {
            type = body3.getType();
        } else {
            type = null;
        }
        if (!Intrinsics.areEqual(type, "open_lynx_dialog")) {
            return;
        }
        XplayMessageBody body4 = message.getBody();
        if (body4 != null) {
            data = body4.getData();
        }
        if (!(data instanceof C1477750oRu) || (c1477750oRu = (C1477750oRu) data) == null || !Intrinsics.areEqual(c1477750oRu.LIZIZ(), "true")) {
            return;
        }
        Context context = this.a.LIZ;
        String schema = c1477750oRu.LIZ();
        PublishSubject<Unit> publishSubject = C1467060oAf.LIZ;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(schema, "schema");
        if (schema.length() == 0) {
            return;
        }
        try {
            objCreateFailure = ((IBrowserService) ServiceManager.LJIIJ(IBrowserService.class)).showHybridDialog(context, new C07Y1(schema).LIZJ(), new CommonLifecycle() { // from class: X.0oCY
                @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, X.InterfaceC1538840q2R
                public final boolean onFallback(int i, String errorMessage) {
                    Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("show lynx dialog failed, errorCode: ");
                    sb3.append(i);
                    sb3.append(", errorMesage: ");
                    sb3.append(errorMessage);
                    C1465310o7q.LJ("XplayUtils", StringBuilderCache.release(sb3));
                    return super.onFallback(i, errorMessage);
                }
            });
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.l.bro2.xpl.xpl6", "slydi", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl == null) {
            return;
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("lynx dialog start failed, cause: ");
        sb3.append(thM1869exceptionOrNullimpl.getCause());
        sb3.append(", message: ");
        sb3.append(thM1869exceptionOrNullimpl.getMessage());
        C1465310o7q.LJ("XplayUtils", StringBuilderCache.release(sb3));
    }

    public final void LJFF(C1464610o6i c1464610o6i, int i, String str, boolean z, Function0<Unit> function0) {
        XplayGuestType xplayGuestType;
        if (c1464610o6i.LJFF == XplayScene.TalkRoom) {
            C1465740o8X c1465740o8X = c1464610o6i.LJIIIZ;
            if (c1465740o8X != null) {
                xplayGuestType = c1465740o8X.LJIIIIZZ;
            } else {
                xplayGuestType = null;
            }
            if (xplayGuestType == XplayGuestType.SILENCE) {
                function0.invoke();
                return;
            }
        }
        LiveDialog liveDialogLJII = C1467060oAf.LJII(c1464610o6i, i, str, z, function0);
        if (this.n == null) {
            this.n = new ArrayList();
        }
        List<Dialog> list = this.n;
        if (list != null) {
            ((ArrayList) list).add(liveDialogLJII);
        }
    }

    public XplayCoreService(C1464610o6i newEnv, XplayMonitorSession monitorSession, C1464420o6P xplayLogService, C1461840o2F xplayInternalContext, C1465390o7y xplayTerminateService, C1477550oRa xplayMessageService) {
        String str;
        Intrinsics.checkNotNullParameter(newEnv, "newEnv");
        Intrinsics.checkNotNullParameter(monitorSession, "monitorSession");
        Intrinsics.checkNotNullParameter(xplayLogService, "xplayLogService");
        Intrinsics.checkNotNullParameter(xplayInternalContext, "xplayInternalContext");
        Intrinsics.checkNotNullParameter(xplayTerminateService, "xplayTerminateService");
        Intrinsics.checkNotNullParameter(xplayMessageService, "xplayMessageService");
        this.a = newEnv;
        this.b = monitorSession;
        this.c = xplayLogService;
        this.d = xplayInternalContext;
        this.e = xplayTerminateService;
        this.f = xplayMessageService;
        CompositeDisposable compositeDisposable = new CompositeDisposable();
        this.g = compositeDisposable;
        this.h = newEnv.LIZLLL;
        this.o = IXplayCoreService.State.Stopped;
        PublishSubject<IXplayCoreService.State> publishSubjectCreate = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate, "create(...)");
        this.q = publishSubjectCreate;
        PublishSubject<XplayException> publishSubjectCreate2 = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate2, "create(...)");
        this.r = publishSubjectCreate2;
        PublishSubject<InterfaceC644720PAl> publishSubjectCreate3 = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate3, "create(...)");
        this.s = publishSubjectCreate3;
        PublishSubject<XplayException> publishSubjectCreate4 = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate4, "create(...)");
        this.f5732t = publishSubjectCreate4;
        C1477530oRY c1477530oRY = new C1477530oRY(publishSubjectCreate3);
        RxUtilKt.LIZIZ(c1477530oRY, compositeDisposable);
        this.v = c1477530oRY;
        XplayScene scene = newEnv.LJFF;
        Intrinsics.checkNotNullParameter(scene, "scene");
        Map<String, ? extends C1478240oSh> value = new SSettingKey<Map<String, ? extends C1478240oSh>>() { // from class: X.0Fmn
            {
                new TypeToken<Map<String, ? extends C1478240oSh>>() { // from class: X.0Fld
                }.getType();
                MapsKt__MapsKt.emptyMap();
            }
        }.getValue();
        value = value == null ? MapsKt__MapsKt.emptyMap() : value;
        int i = C1462030o2Y.LIZ[scene.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    str = "scene_interact";
                } else {
                    throw new NoWhenBranchMatchedException();
                }
            } else {
                str = "scene_multi";
            }
        } else {
            str = "scene_single";
        }
        this.x = value.get(str);
    }
}
