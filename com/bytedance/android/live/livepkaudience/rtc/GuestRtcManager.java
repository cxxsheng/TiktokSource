package com.bytedance.android.live.livepkaudience.rtc;

import X.C02OF;
import X.C0CB7;
import X.C0CL8;
import X.C0CN3;
import X.C0CO5;
import X.C1606010rmm;
import X.C1621630sBy;
import X.C1637570sbg;
import X.C21058017Lz;
import X.C267220ASn;
import X.C316680CMt;
import X.C639550Ow2;
import X.C641020OyP;
import X.C641940Ozt;
import X.C945080aal;
import X.InterfaceC316240CLb;
import X.InterfaceC316300CLh;
import X.InterfaceC316460CLx;
import Y.AConsumerS94S0100000_6;
import android.text.TextUtils;
import android.view.SurfaceView;
import android.view.TextureView;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.monitor.LiveTracingMonitor;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.link.ILinkServiceExternal;
import com.bytedance.android.live.livepkaudience.linksecurity.LinkSecurityManager;
import com.bytedance.android.live.livepkaudience.rtc.GuestRtcManager;
import com.bytedance.android.live.pushstream.IEffectPerfToolsHelper;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.foundation.IHostContext;
import com.bytedance.android.livehostapi.foundation.IMiddleWareHostContext;
import com.bytedance.android.livelinksdk.Client;
import com.bytedance.android.livelinksdk.model.Config;
import com.bytedance.android.livesdk.config.LIVE_TURN_ON_OPT_ENABLE;
import com.bytedance.android.livesdk.config.MULTI_LINK_AUDIENCE_RTC_RENDER_YUV_OPT;
import com.bytedance.android.livesdk.config.MULTI_LINK_AV_MONITOR_LOG_CONFIG;
import com.bytedance.android.livesdk.log.LiveTraceLogger;
import com.bytedance.android.livesdk.log.alog.TTLiveALogTag;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.linker.MultiChannelInfo;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.avframework.livestreamv2.core.ILayerControl;
import com.ss.avframework.livestreamv2.core.LiveCore;
import com.ss.avframework.utils.AVLog;
import com.ss.bytertc.engine.data.ForwardStreamStateInfo;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS358S0000000_6;
import kotlin.jvm.internal.ALambdaS890S0100000_6;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes52.dex */
public final class GuestRtcManager implements InterfaceC316300CLh {
    public static final /* synthetic */ int x = 0;
    public Room a;
    public Client b;
    public LiveCore c;
    public InterfaceC316240CLb d;
    public C0CL8 e;
    public final CompositeDisposable f;
    public Disposable g;
    public Disposable h;
    public final TransmitHandler i;
    public InterfaceC316460CLx j;
    public boolean k;
    public final ArrayList<C641940Ozt> l;

    /* renamed from: m, reason: collision with root package name */
    public long f5991m;
    public final Set<String> n;
    public final Map<String, Long> o;
    public final Map<String, Long> p;
    public final InterfaceC316300CLh q;
    public InterfaceC316240CLb r;
    public final C0CN3 s;

    /* renamed from: t, reason: collision with root package name */
    public Map<String, Object> f5992t;
    public final HashSet<String> u;
    public Integer v;
    public String w;

    public final void LIZJ(boolean z) {
        HashSet<String> hashSet = this.u;
        if (hashSet != null) {
            hashSet.clear();
        }
        this.k = false;
        this.n.clear();
        if (!z) {
            Client client = this.b;
            if (client != null) {
                client.stop();
            }
            Client client2 = this.b;
            if (client2 != null) {
                client2.dispose();
            }
            this.f5992t.clear();
        }
        this.f.dispose();
        Disposable disposable = this.g;
        if (disposable != null) {
            disposable.dispose();
        }
        Disposable disposable2 = this.h;
        if (disposable2 != null) {
            disposable2.dispose();
        }
        QmiHandler.removeCallbacksAndMessages2(this.i, null);
    }

    public final void LJI(String req) {
        C0CN3 c0cn3;
        Intrinsics.checkNotNullParameter(req, "req");
        this.l.clear();
        if (this.k) {
            C0CN3 c0cn32 = this.s;
            if (c0cn32 != null) {
                HashMap<String, Object> mapLIZ = c0cn32.LIZ();
                mapLIZ.put("stop_forward_req", req);
                c0cn32.LJI.LJIJ(C0CN3.LIZIZ(), "stop_forward_stream", mapLIZ, false);
            }
            if (this.b == null && (c0cn3 = this.s) != null) {
                c0cn3.LIZLLL("guestStopForwardStreamToRooms");
            }
        }
        Client client = this.b;
        if (client != null) {
            client.LJJLIIIJJIZ();
        }
    }

    public GuestRtcManager(Room room) {
        Intrinsics.checkNotNullParameter(room, "room");
        this.a = room;
        this.f = new CompositeDisposable();
        TransmitHandler transmitHandler = new TransmitHandler();
        QmiHandler.setName2(transmitHandler, "GuestRtcManager_<init>_rtcHandler");
        this.i = transmitHandler;
        this.l = new ArrayList<>();
        this.n = new LinkedHashSet();
        this.o = new LinkedHashMap();
        this.p = new LinkedHashMap();
        Intrinsics.checkNotNull(this, "null cannot be cast to non-null type com.bytedance.android.livelinksdk.Client.Listener");
        this.q = (InterfaceC316300CLh) C02OF.LIZ(this);
        this.s = new C0CN3(this.a);
        this.f5992t = new LinkedHashMap();
        this.u = new HashSet<>();
        this.w = "";
    }

    public final void LJFF(String reqFrom) {
        C0CN3 c0cn3;
        Intrinsics.checkNotNullParameter(reqFrom, "reqFrom");
        this.k = false;
        this.n.clear();
        C0CN3 c0cn32 = this.s;
        if (c0cn32 != null) {
            HashMap<String, Object> mapLIZ = c0cn32.LIZ();
            mapLIZ.put("req_src", reqFrom);
            c0cn32.LJI.LJIJ(C0CN3.LIZIZ(), "stop_interact_streaming", mapLIZ, false);
        }
        InterfaceC316460CLx interfaceC316460CLx = this.j;
        if (interfaceC316460CLx != null) {
            interfaceC316460CLx.t8();
        }
        if (this.b == null && (c0cn3 = this.s) != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("guestStopEngine ");
            sb.append(reqFrom);
            c0cn3.LIZLLL(StringBuilderCache.release(sb));
        }
        Client client = this.b;
        if (client != null) {
            client.LJJLIIIJJIZ();
        }
        Client client2 = this.b;
        if (client2 != null) {
            client2.stop();
        }
        Client client3 = this.b;
        if (client3 != null) {
            client3.dispose();
        }
        System.currentTimeMillis();
        Disposable disposable = this.h;
        if (disposable != null) {
            disposable.dispose();
        }
        this.h = Observable.timer(10L, TimeUnit.SECONDS).subscribe(new AConsumerS94S0100000_6((Function1) AFLambdaS358S0000000_6.get$arr$(170), ReportExperiment.MASK_REPORT));
        Client client4 = this.b;
        if (client4 != null) {
            client4.LJLIIIL();
        }
        Disposable disposable2 = this.g;
        if (disposable2 != null) {
            disposable2.dispose();
        }
        this.f5992t.clear();
        HashSet<String> hashSet = this.u;
        if (hashSet != null) {
            hashSet.clear();
        }
    }

    public final void LIZIZ(String interactId, boolean z) {
        Intrinsics.checkNotNullParameter(interactId, "interactId");
        Client client = this.b;
        if (client != null) {
            client.LJIIIZ(interactId, z, "revenue switch audio");
        }
        if (z) {
            this.u.add(interactId);
        } else {
            this.u.remove(interactId);
        }
    }

    public static void LJIIIZ(GuestRtcManager guestRtcManager, String str) {
        if (str != null && str.length() > 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("GuestRtcManager updateRtcExtInfo ");
            sb.append(str);
            ALogger.w("GuestRtcManager", StringBuilderCache.release(sb));
            guestRtcManager.w = str;
            LinkSecurityManager.LJFF("switch_resolution");
            C0CN3 c0cn3 = guestRtcManager.s;
            HashMap<String, Object> mapLIZ = c0cn3.LIZ();
            mapLIZ.put("rtc_params", str);
            c0cn3.LJI.LJIJ(C0CN3.LIZIZ(), "update_rtc_params", mapLIZ, false);
            Client client = guestRtcManager.b;
            if (client != null) {
                client.LJIIIIZZ(str);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0073  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJII(boolean r13, java.lang.String r14) {
        /*
            r12 = this;
            java.lang.String r3 = "reason"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r14, r3)
            com.bytedance.android.livelinksdk.Client r0 = r12.b
            if (r0 == 0) goto Lc
            r0.LLIIJI(r13, r14)
        Lc:
            com.ss.avframework.livestreamv2.core.LiveCore r8 = r12.c
            r2 = 0
            if (r8 == 0) goto L52
            r1 = r13 ^ 1
            r4 = 9200025(0x8c6199, float:1.2891981E-38)
            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r4, r8)
            if (r0 != 0) goto L73
            r0 = 1
            java.lang.Object[] r9 = new java.lang.Object[r0]
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r1)
            r9[r2] = r0
            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r4, r8, r9)
            if (r0 != 0) goto L73
            com.bytedance.helios.statichook.api.HeliosApiHook r4 = new com.bytedance.helios.statichook.api.HeliosApiHook
            r4.<init>()
            com.bytedance.helios.statichook.api.ExtraInfo r11 = new com.bytedance.helios.statichook.api.ExtraInfo
            java.lang.String r0 = "(Z)V"
            r11.<init>(r2, r0)
            r0 = -516063474(0xffffffffe13d7f0e, float:-2.1847437E20)
            r11.setHashTokenValue(r0)
            r11.psm = r2
            r5 = 9200025(0x8c6199, float:1.2891981E-38)
            java.lang.String r6 = "com/ss/avframework/livestreamv2/core/LiveCore"
            java.lang.String r7 = "setAudioMute"
            java.lang.String r10 = "void"
            com.bytedance.helios.statichook.api.Result r0 = r4.preInvoke(r5, r6, r7, r8, r9, r10, r11)
            boolean r0 = r0.isIntercept()
            if (r0 == 0) goto L73
        L52:
            X.0CN3 r5 = r12.s
            r5.getClass()
            java.util.HashMap r4 = r5.LIZ()
            java.lang.String r1 = "enable"
            java.lang.String r0 = java.lang.String.valueOf(r13)
            r4.put(r1, r0)
            r4.put(r3, r14)
            X.0CMq r3 = r5.LJI
            com.bytedance.android.live.core.monitor.LiveTracingMonitor$EventModule r1 = X.C0CN3.LIZIZ()
            java.lang.String r0 = "switch_audio"
            r3.LJIJ(r1, r0, r4, r2)
            return
        L73:
            r8.setAudioMute(r1)
            goto L52
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.livepkaudience.rtc.GuestRtcManager.LJII(boolean, java.lang.String):void");
    }

    public static void LJIIIIZZ(GuestRtcManager guestRtcManager, String str) {
        LiveCore liveCore;
        LiveCore.Builder builder;
        LiveCore.Builder builder2;
        if (str != null && str.length() > 0) {
            Integer numValueOf = null;
            if (1 != 0) {
                LiveCore liveCore2 = guestRtcManager.c;
                if (liveCore2 != null && (builder2 = liveCore2.getBuilder()) != null) {
                    numValueOf = Integer.valueOf(builder2.getAudioBitrate());
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("GuestRtcManager updateLiveCoreExtInfo ");
                sb.append(str);
                ALogger.w("GuestRtcManager", StringBuilderCache.release(sb));
                C0CN3 c0cn3 = guestRtcManager.s;
                HashMap<String, Object> mapLIZ = c0cn3.LIZ();
                mapLIZ.put("liveCore", str);
                c0cn3.LJI.LJIJ(C0CN3.LIZIZ(), "update_live_core", mapLIZ, false);
                if (((IEffectPerfToolsHelper) ServiceManager.LJIIJ(IEffectPerfToolsHelper.class)).checkDebug()) {
                    ((IEffectPerfToolsHelper) ServiceManager.LJIIJ(IEffectPerfToolsHelper.class)).setPerfToolsNormalData("data_chatroom_livecore_extra", str);
                }
                Client client = guestRtcManager.b;
                if (client != null) {
                    client.updateSdkParams(str);
                }
                LiveCore liveCore3 = guestRtcManager.c;
                if (liveCore3 != null) {
                    liveCore3.updateSdkParams(str);
                }
                if (numValueOf != null && (liveCore = guestRtcManager.c) != null && (builder = liveCore.getBuilder()) != null) {
                    if (numValueOf.intValue() != builder.getAudioBitrate()) {
                        guestRtcManager.v = numValueOf;
                    }
                }
            }
        }
    }

    public final Client LIZ(InterfaceC316240CLb interfaceC316240CLb, String rtcExtInfo) {
        this.r = interfaceC316240CLb;
        Intrinsics.checkNotNullParameter(rtcExtInfo, "rtcExtInfo");
        C641020OyP c641020OyP = new C641020OyP();
        c641020OyP.LIZIZ = C1606010rmm.LIZ;
        c641020OyP.LIZLLL = rtcExtInfo;
        c641020OyP.LJJIIZI = 5;
        c641020OyP.LJ = C1621630sBy.LJJIII(R.string.__res_0x7f11b062);
        c641020OyP.LJI = ((IHostContext) ServiceManager.LJIIJ(IHostContext.class)).getChannel();
        c641020OyP.LJII = String.valueOf(((IHostContext) ServiceManager.LJIIJ(IHostContext.class)).appId());
        c641020OyP.LJIIIIZZ = ((IHostContext) ServiceManager.LJIIJ(IHostContext.class)).getVersionCode();
        c641020OyP.LJIIIZ = String.valueOf(((IHostContext) ServiceManager.LJIIJ(IHostContext.class)).getUpdateVersionCode());
        MULTI_LINK_AV_MONITOR_LOG_CONFIG multi_link_av_monitor_log_config = MULTI_LINK_AV_MONITOR_LOG_CONFIG.INSTANCE;
        if (multi_link_av_monitor_log_config.getValue().enable) {
            c641020OyP.LJJLIIIJLJLI = true;
            c641020OyP.LJJLIIIJLLLLLLLZ = multi_link_av_monitor_log_config.getValue().stackTraceDepth;
        }
        if (((IMiddleWareHostContext) ServiceManager.LJIIJ(IHostContext.class)).isBoe()) {
            c641020OyP.LJJIL = Config.Env.ENV_BOE;
        }
        C0CO5.LIZ.getValue().booleanValue();
        if (MULTI_LINK_AUDIENCE_RTC_RENDER_YUV_OPT.INSTANCE.getValue().booleanValue()) {
            c641020OyP.LJJLIIIJJI = 1;
        }
        c641020OyP.LJJLIIIJ = C639550Ow2.LIZ();
        if (C267220ASn.LIZIZ()) {
            c641020OyP.LJJIZ = true;
            C0CB7.LJJJJL(true);
        } else {
            C0CB7.LJJJJL(false);
        }
        C0CL8 c0cl8 = this.e;
        if (c0cl8 != null) {
            c0cl8.LJL(c641020OyP);
        }
        if (rtcExtInfo.length() == 0) {
            ALogger.e("GuestRtcManager", "GuestRtcManager initEngine rtcInfo is empty");
        }
        if (interfaceC316240CLb != null) {
            return interfaceC316240CLb.LJLJJL(c641020OyP);
        }
        return null;
    }

    public final Integer LJ(Map<Long, String> rtcInfoMap, String source, String channelId) {
        Intrinsics.checkNotNullParameter(rtcInfoMap, "rtcInfoMap");
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(channelId, "channelId");
        ArrayList arrayList = new ArrayList();
        for (Map.Entry<Long, String> entry : rtcInfoMap.entrySet()) {
            if (entry.getKey().longValue() != this.a.getId()) {
                arrayList.add(new C641940Ozt(String.valueOf(entry.getKey().longValue()), entry.getValue()));
            }
        }
        this.l.clear();
        this.l.addAll(arrayList);
        C0CN3 c0cn3 = this.s;
        c0cn3.getClass();
        String string = Arrays.toString(CollectionsKt___CollectionsKt.toLongArray(rtcInfoMap.keySet()));
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(((C641940Ozt) it.next()).LIZ);
        }
        String string2 = arrayList2.toString();
        HashMap<String, Object> mapLIZ = c0cn3.LIZ();
        mapLIZ.put("rtc_map_keys", string);
        mapLIZ.put("forward_rooms", string2);
        mapLIZ.put("req_from", source);
        c0cn3.LJI.LJIJ(C0CN3.LIZIZ(), "start_forward_stream", mapLIZ, false);
        Client client = this.b;
        if (client != null) {
            return Integer.valueOf(client.LJLLL(arrayList, channelId));
        }
        return null;
    }

    @Override // X.InterfaceC316300CLh
    public final void LJJZ(Client client, final int i, final long j, final Exception exc) {
        this.i.post(new Runnable() { // from class: X.0CMr
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                int i2 = i;
                String str = "";
                String message = null;
                if (i2 != -3) {
                    if (i2 != -2) {
                        if (i2 == -1) {
                            Disposable disposable = this.g;
                            if (disposable != null) {
                                disposable.dispose();
                            }
                            C0CN3 c0cn3 = this.s;
                            if (c0cn3 != null) {
                                long j2 = j;
                                Exception exc2 = exc;
                                if (exc2 != null) {
                                    message = exc2.getMessage();
                                }
                                C316650CMq c316650CMq = c0cn3.LJI;
                                LiveTracingMonitor.EventModule eventModuleLIZIZ = C0CN3.LIZIZ();
                                int i3 = (int) j2;
                                if (message != null) {
                                    str = message;
                                }
                                c316650CMq.LJIJI(eventModuleLIZIZ, "start_error", "", c0cn3.LIZ(), i3, str);
                            }
                            C0CL8 c0cl8 = this.e;
                            if (c0cl8 != null) {
                                c0cl8.LJII(j, exc);
                            }
                            this.LJFF("onStartFailed");
                            return;
                        }
                        return;
                    }
                    Disposable disposable2 = this.h;
                    if (disposable2 != null) {
                        disposable2.dispose();
                    }
                    C0CL8 c0cl82 = this.e;
                    if (c0cl82 != null) {
                        c0cl82.LLILIL(j, exc);
                    }
                    this.getClass();
                    return;
                }
                C0CN3 c0cn32 = this.s;
                if (c0cn32 != null) {
                    long j3 = j;
                    Exception exc3 = exc;
                    if (exc3 != null) {
                        message = exc3.getMessage();
                    }
                    C316650CMq c316650CMq2 = c0cn32.LJI;
                    LiveTracingMonitor.EventModule eventModuleLIZIZ2 = C0CN3.LIZIZ();
                    int i4 = (int) j3;
                    if (message != null) {
                        str = message;
                    }
                    c316650CMq2.LJIJI(eventModuleLIZIZ2, "did_occur_error", "", c0cn32.LIZ(), i4, str);
                }
                C0CL8 c0cl83 = this.e;
                if (c0cl83 == null) {
                    return;
                }
                c0cl83.LJJI(j, exc);
            }
        });
    }

    @Override // X.InterfaceC316300CLh
    public final void LJJLJLI(Client client, final int i, final long j, final Object... params) {
        Intrinsics.checkNotNullParameter(params, "params");
        this.i.post(new Runnable() { // from class: X.0CMo
            public CallbackRunnable _d_p;

            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.lang.Runnable
            public final void run() {
                String str;
                String[] strArr;
                boolean[] zArr;
                String string;
                int iIntValue;
                int iIntValue2;
                String str2;
                String str3;
                String str4;
                int iIntValue3;
                int iIntValue4;
                C0CL8 c0cl8;
                String str5;
                String str6;
                String str7;
                String str8;
                C0CL8 c0cl82;
                String str9;
                C0CL8 c0cl83;
                int i2 = i;
                if (i2 != 1) {
                    if (i2 != 2) {
                        int[] iArr = null;
                        Boolean bool = null;
                        Boolean bool2 = null;
                        SurfaceView surfaceView = null;
                        TextureView textureView = null;
                        ILayerControl.ILayer iLayer = null;
                        if (i2 != 19) {
                            switch (i2) {
                                case 4:
                                    GuestRtcManager guestRtcManager = this;
                                    C0CN3 c0cn3 = guestRtcManager.s;
                                    long j2 = guestRtcManager.f5991m;
                                    c0cn3.getClass();
                                    c0cn3.LIZJ = System.currentTimeMillis();
                                    c0cn3.LJI.LJIJI(C0CN3.LIZIZ(), "did_join_channel", "", c0cn3.LIZ(), 0, "");
                                    String str10 = c0cn3.LIZIZ;
                                    StringBuilder sb = StringBuilderCache.get();
                                    sb.append("onRtcStartSuccess cost ");
                                    sb.append(System.currentTimeMillis() - j2);
                                    sb.append("ms");
                                    ALogger.w(str10, StringBuilderCache.release(sb));
                                    Disposable disposable = this.g;
                                    if (disposable != null) {
                                        disposable.dispose();
                                    }
                                    C0CL8 c0cl84 = this.e;
                                    if (c0cl84 != null) {
                                        c0cl84.LJFF();
                                        break;
                                    }
                                    break;
                                case 5:
                                    Client client2 = this.b;
                                    if (client2 != null) {
                                        client2.LLJZ(null);
                                    }
                                    GuestRtcManager guestRtcManager2 = this;
                                    guestRtcManager2.b = null;
                                    guestRtcManager2.getClass();
                                    this.getClass();
                                    Disposable disposable2 = this.h;
                                    if (disposable2 != null) {
                                        disposable2.dispose();
                                    }
                                    C0CL8 c0cl85 = this.e;
                                    if (c0cl85 != null) {
                                        c0cl85.LJJJJ();
                                        break;
                                    }
                                    break;
                                case 6:
                                    C0CL8 c0cl86 = this.e;
                                    if (c0cl86 != null) {
                                        Object obj = params[0];
                                        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.String");
                                        c0cl86.LLLILZJ((String) obj);
                                        break;
                                    }
                                    break;
                                case 7:
                                    Object obj2 = params[0];
                                    if (obj2 != null) {
                                        GuestRtcManager guestRtcManager3 = this;
                                        guestRtcManager3.n.add(obj2.toString());
                                        guestRtcManager3.p.put(obj2.toString(), Long.valueOf(System.currentTimeMillis()));
                                        C0CN3 c0cn32 = guestRtcManager3.s;
                                        if (c0cn32 != null) {
                                            String linkId = obj2.toString();
                                            Intrinsics.checkNotNullParameter(linkId, "linkId");
                                            c0cn32.LJI.LJIJI(C0CN3.LIZIZ(), "did_user_join", linkId, c0cn32.LIZ(), 0, "");
                                            String str11 = c0cn32.LIZIZ;
                                            StringBuilder sb2 = StringBuilderCache.get();
                                            sb2.append("onUserJoin ");
                                            sb2.append(linkId);
                                            ALogger.w(str11, StringBuilderCache.release(sb2));
                                        }
                                    }
                                    C0CL8 c0cl87 = this.e;
                                    if (c0cl87 != null) {
                                        Object obj3 = params[0];
                                        Intrinsics.checkNotNull(obj3, "null cannot be cast to non-null type kotlin.String");
                                        c0cl87.onUserJoined((String) obj3);
                                        break;
                                    }
                                    break;
                                case 8:
                                    Object obj4 = params[0];
                                    if (obj4 != null) {
                                        GuestRtcManager guestRtcManager4 = this;
                                        guestRtcManager4.n.remove(obj4.toString());
                                        C0CN3 c0cn33 = guestRtcManager4.s;
                                        if (c0cn33 != null) {
                                            String linkId2 = obj4.toString();
                                            Intrinsics.checkNotNullParameter(linkId2, "linkId");
                                            c0cn33.LJI.LJIJI(C0CN3.LIZIZ(), "did_offline_of_uid", linkId2, c0cn33.LIZ(), 0, "");
                                            String str12 = c0cn33.LIZIZ;
                                            StringBuilder sb3 = StringBuilderCache.get();
                                            sb3.append("onUserLeave ");
                                            sb3.append(linkId2);
                                            ALogger.w(str12, StringBuilderCache.release(sb3));
                                        }
                                    }
                                    Map<String, Object> map = this.f5992t;
                                    Object obj5 = params[0];
                                    Intrinsics.checkNotNull(obj5, "null cannot be cast to non-null type kotlin.String");
                                    map.remove(obj5);
                                    C0CL8 c0cl88 = this.e;
                                    if (c0cl88 != null) {
                                        Object obj6 = params[0];
                                        Intrinsics.checkNotNull(obj6, "null cannot be cast to non-null type kotlin.String");
                                        c0cl88.LJJIL((String) obj6, j);
                                    }
                                    HashSet<String> hashSet = this.u;
                                    Object obj7 = params[0];
                                    Intrinsics.checkNotNull(obj7, "null cannot be cast to non-null type kotlin.String");
                                    hashSet.remove(obj7);
                                    break;
                                case 9:
                                    C0CL8 c0cl89 = this.e;
                                    if (c0cl89 != null) {
                                        Object[] objArr = params;
                                        Object obj8 = objArr[0];
                                        if (obj8 instanceof String[]) {
                                            strArr = (String[]) obj8;
                                        } else {
                                            strArr = null;
                                        }
                                        Object obj9 = objArr[1];
                                        if (obj9 instanceof boolean[]) {
                                            zArr = (boolean[]) obj9;
                                        } else {
                                            zArr = null;
                                        }
                                        Object obj10 = objArr[2];
                                        if (obj10 instanceof int[]) {
                                            iArr = (int[]) obj10;
                                        }
                                        c0cl89.LJIIJJI(strArr, zArr, iArr);
                                        break;
                                    }
                                    break;
                                case 10:
                                    Object obj11 = params[0];
                                    if (obj11 != null && (string = obj11.toString()) != null) {
                                        GuestRtcManager guestRtcManager5 = this;
                                        C0CN3 c0cn34 = guestRtcManager5.s;
                                        if (c0cn34 != null) {
                                            c0cn34.LJI.LJIJI(C0CN3.LIZIZ(), "first_remote_audio_of_uid", string, c0cn34.LIZ(), 0, "");
                                        }
                                        guestRtcManager5.f5991m = 0L;
                                        C0CL8 c0cl810 = guestRtcManager5.e;
                                        if (c0cl810 != null) {
                                            c0cl810.onFirstRemoteAudioFrame(string);
                                            break;
                                        }
                                    }
                                    break;
                                case 11:
                                    StringBuilder sb4 = StringBuilderCache.get();
                                    sb4.append("MSG_INFO_FIRST_REMOTE_VIDEO, linkId: ");
                                    sb4.append(params[0]);
                                    ALogger.i("GuestRtcManager", StringBuilderCache.release(sb4));
                                    Object obj12 = params[0];
                                    if (obj12 != null) {
                                        GuestRtcManager guestRtcManager6 = this;
                                        guestRtcManager6.o.put(obj12.toString(), Long.valueOf(System.currentTimeMillis()));
                                        C0CN3 c0cn35 = guestRtcManager6.s;
                                        if (c0cn35 != null) {
                                            String linkId3 = obj12.toString();
                                            Intrinsics.checkNotNullParameter(linkId3, "linkId");
                                            c0cn35.LJ = System.currentTimeMillis();
                                            c0cn35.LJI.LJIJI(C0CN3.LIZIZ(), "first_remote_video_decoded_of_uid", linkId3, c0cn35.LIZ(), 0, "");
                                            String str13 = c0cn35.LIZIZ;
                                            StringBuilder sb5 = StringBuilderCache.get();
                                            sb5.append("onFirstVideoFrame ");
                                            sb5.append(linkId3);
                                            ALogger.w(str13, StringBuilderCache.release(sb5));
                                        }
                                        guestRtcManager6.f5991m = 0L;
                                    }
                                    Object[] objArr2 = params;
                                    if (objArr2.length > 4) {
                                        Object obj13 = objArr2[3];
                                        Intrinsics.checkNotNull(obj13, "null cannot be cast to non-null type kotlin.Int");
                                        iIntValue = ((Integer) obj13).intValue();
                                        Object obj14 = params[4];
                                        Intrinsics.checkNotNull(obj14, "null cannot be cast to non-null type kotlin.Int");
                                        iIntValue2 = ((Integer) obj14).intValue();
                                    } else {
                                        iIntValue = 0;
                                        iIntValue2 = 0;
                                    }
                                    Object[] objArr3 = params;
                                    Object obj15 = objArr3[1];
                                    if (obj15 instanceof SurfaceView) {
                                        Map<String, Object> map2 = this.f5992t;
                                        Object obj16 = objArr3[0];
                                        Intrinsics.checkNotNull(obj16, "null cannot be cast to non-null type kotlin.String");
                                        Object obj17 = params[1];
                                        Intrinsics.checkNotNull(obj17, "null cannot be cast to non-null type android.view.SurfaceView");
                                        map2.put(obj16, obj17);
                                        C0CL8 c0cl811 = this.e;
                                        if (c0cl811 != null) {
                                            Object[] objArr4 = params;
                                            Object obj18 = objArr4[0];
                                            if (obj18 instanceof String) {
                                                str4 = (String) obj18;
                                            } else {
                                                str4 = null;
                                            }
                                            Object obj19 = objArr4[1];
                                            if (obj19 instanceof SurfaceView) {
                                                surfaceView = (SurfaceView) obj19;
                                            }
                                            c0cl811.LJIJJ(str4, surfaceView, iIntValue, iIntValue2);
                                            break;
                                        }
                                    } else if (obj15 instanceof TextureView) {
                                        Map<String, Object> map3 = this.f5992t;
                                        Object obj20 = objArr3[0];
                                        Intrinsics.checkNotNull(obj20, "null cannot be cast to non-null type kotlin.String");
                                        Object obj21 = params[1];
                                        Intrinsics.checkNotNull(obj21, "null cannot be cast to non-null type android.view.TextureView");
                                        map3.put(obj20, obj21);
                                        C0CL8 c0cl812 = this.e;
                                        if (c0cl812 != null) {
                                            Object[] objArr5 = params;
                                            Object obj22 = objArr5[0];
                                            if (obj22 instanceof String) {
                                                str3 = (String) obj22;
                                            } else {
                                                str3 = null;
                                            }
                                            Object obj23 = objArr5[1];
                                            if (obj23 instanceof TextureView) {
                                                textureView = (TextureView) obj23;
                                            }
                                            c0cl812.LJIJI(str3, textureView, iIntValue, iIntValue2);
                                            break;
                                        }
                                    } else if (obj15 instanceof ILayerControl.ILayer) {
                                        Map<String, Object> map4 = this.f5992t;
                                        Object obj24 = objArr3[0];
                                        Intrinsics.checkNotNull(obj24, "null cannot be cast to non-null type kotlin.String");
                                        Object obj25 = params[1];
                                        Intrinsics.checkNotNull(obj25, "null cannot be cast to non-null type com.ss.avframework.livestreamv2.core.ILayerControl.ILayer");
                                        map4.put(obj24, obj25);
                                        C0CL8 c0cl813 = this.e;
                                        if (c0cl813 != null) {
                                            Object[] objArr6 = params;
                                            Object obj26 = objArr6[0];
                                            if (obj26 instanceof String) {
                                                str2 = (String) obj26;
                                            } else {
                                                str2 = null;
                                            }
                                            Object obj27 = objArr6[1];
                                            if (obj27 instanceof ILayerControl.ILayer) {
                                                iLayer = (ILayerControl.ILayer) obj27;
                                            }
                                            c0cl813.LJZ(str2, iLayer, iIntValue, iIntValue2);
                                            break;
                                        }
                                    }
                                    break;
                                default:
                                    switch (i2) {
                                        case 14:
                                            Object obj28 = params[0];
                                            if (obj28 != null) {
                                                GuestRtcManager guestRtcManager7 = this;
                                                C0CN3 c0cn36 = guestRtcManager7.s;
                                                if (c0cn36 != null) {
                                                    String linkId4 = obj28.toString();
                                                    Intrinsics.checkNotNullParameter(linkId4, "linkId");
                                                    c0cn36.LJFF = System.currentTimeMillis();
                                                    c0cn36.LJI.LJIJI(C0CN3.LIZIZ(), "first_remote_video_frame_render", linkId4, c0cn36.LIZ(), 0, "");
                                                    String str14 = c0cn36.LIZIZ;
                                                    StringBuilder sb6 = StringBuilderCache.get();
                                                    sb6.append("onFirstVideoFrameRender ");
                                                    sb6.append(linkId4);
                                                    ALogger.i(str14, StringBuilderCache.release(sb6));
                                                }
                                                guestRtcManager7.f5991m = 0L;
                                            }
                                            Object[] objArr7 = params;
                                            if (objArr7.length > 5) {
                                                Object obj29 = objArr7[4];
                                                Intrinsics.checkNotNull(obj29, "null cannot be cast to non-null type kotlin.Int");
                                                iIntValue3 = ((Integer) obj29).intValue();
                                                Object obj30 = params[5];
                                                Intrinsics.checkNotNull(obj30, "null cannot be cast to non-null type kotlin.Int");
                                                iIntValue4 = ((Integer) obj30).intValue();
                                            } else {
                                                iIntValue3 = 0;
                                                iIntValue4 = 0;
                                            }
                                            Object[] objArr8 = params;
                                            Object obj31 = objArr8[1];
                                            if (obj31 instanceof SurfaceView) {
                                                C0CL8 c0cl814 = this.e;
                                                if (c0cl814 != null) {
                                                    Object obj32 = objArr8[0];
                                                    if (obj32 instanceof String) {
                                                        str7 = (String) obj32;
                                                    } else {
                                                        str7 = null;
                                                    }
                                                    c0cl814.LJJIIZ(str7, (SurfaceView) obj31, iIntValue3, iIntValue4);
                                                    break;
                                                }
                                            } else if (obj31 instanceof TextureView) {
                                                C0CL8 c0cl815 = this.e;
                                                if (c0cl815 != null) {
                                                    Object obj33 = objArr8[0];
                                                    if (obj33 instanceof String) {
                                                        str6 = (String) obj33;
                                                    } else {
                                                        str6 = null;
                                                    }
                                                    c0cl815.LJJIFFI(str6, (TextureView) obj31, iIntValue3, iIntValue4);
                                                    break;
                                                }
                                            } else if ((obj31 instanceof ILayerControl.ILayer) && (c0cl8 = this.e) != null) {
                                                Object obj34 = objArr8[0];
                                                if (obj34 instanceof String) {
                                                    str5 = (String) obj34;
                                                } else {
                                                    str5 = null;
                                                }
                                                c0cl8.LJJJ(str5, (ILayerControl.ILayer) obj31, iIntValue3, iIntValue4);
                                                break;
                                            }
                                            break;
                                        case 15:
                                            Object[] objArr9 = params;
                                            Object obj35 = objArr9[0];
                                            if ((obj35 instanceof String) && (str8 = (String) obj35) != null && (c0cl82 = this.e) != null) {
                                                Object obj36 = objArr9[1];
                                                if (obj36 instanceof Boolean) {
                                                    bool2 = (Boolean) obj36;
                                                }
                                                c0cl82.LJIIIIZZ(str8, bool2);
                                                break;
                                            }
                                            break;
                                        case 16:
                                            Object[] objArr10 = params;
                                            Object obj37 = objArr10[0];
                                            if ((obj37 instanceof String) && (str9 = (String) obj37) != null && (c0cl83 = this.e) != null) {
                                                Object obj38 = objArr10[1];
                                                if (obj38 instanceof Boolean) {
                                                    bool = (Boolean) obj38;
                                                }
                                                c0cl83.LJJ(str9, bool);
                                                break;
                                            }
                                            break;
                                        default:
                                            switch (i2) {
                                                case 301:
                                                    this.getClass();
                                                    C0CN3 c0cn37 = this.s;
                                                    if (c0cn37 != null) {
                                                        Object obj39 = params[0];
                                                        Intrinsics.checkNotNull(obj39, "null cannot be cast to non-null type com.ss.bytertc.engine.data.ForwardStreamStateInfo.ForwardStreamError");
                                                        int iValue = ((ForwardStreamStateInfo.ForwardStreamError) obj39).value();
                                                        String roomId = String.valueOf(params[1]);
                                                        Intrinsics.checkNotNullParameter(roomId, "roomId");
                                                        HashMap<String, Object> mapLIZ = c0cn37.LIZ();
                                                        mapLIZ.put("target_room_id", roomId);
                                                        String str15 = c0cn37.LIZIZ;
                                                        StringBuilder sb7 = StringBuilderCache.get();
                                                        sb7.append("onForwardStreamStop ");
                                                        sb7.append(iValue);
                                                        sb7.append(' ');
                                                        sb7.append(roomId);
                                                        ALogger.e(str15, StringBuilderCache.release(sb7));
                                                        c0cn37.LJI.LJIJI(C0CN3.LIZIZ(), "stop_forward_stream", "", mapLIZ, iValue, "");
                                                    }
                                                    StringBuilder sb8 = StringBuilderCache.get();
                                                    sb8.append("GuestRtcManager on cross room rtc info idle ");
                                                    sb8.append(params[0]);
                                                    sb8.append(' ');
                                                    sb8.append(params[1]);
                                                    ALogger.i("GuestRtcManager", StringBuilderCache.release(sb8));
                                                    break;
                                                case 302:
                                                    this.getClass();
                                                    C0CN3 c0cn38 = this.s;
                                                    if (c0cn38 != null) {
                                                        Object obj40 = params[0];
                                                        Intrinsics.checkNotNull(obj40, "null cannot be cast to non-null type com.ss.bytertc.engine.data.ForwardStreamStateInfo.ForwardStreamError");
                                                        int iValue2 = ((ForwardStreamStateInfo.ForwardStreamError) obj40).value();
                                                        String roomId2 = String.valueOf(params[1]);
                                                        Intrinsics.checkNotNullParameter(roomId2, "roomId");
                                                        HashMap<String, Object> mapLIZ2 = c0cn38.LIZ();
                                                        mapLIZ2.put("target_room_id", roomId2);
                                                        String str16 = c0cn38.LIZIZ;
                                                        StringBuilder sb9 = StringBuilderCache.get();
                                                        sb9.append("onForwardStreamSuccess ");
                                                        sb9.append(iValue2);
                                                        sb9.append(' ');
                                                        sb9.append(roomId2);
                                                        ALogger.e(str16, StringBuilderCache.release(sb9));
                                                        c0cn38.LJI.LJIJI(C0CN3.LIZIZ(), "start_forward_stream_success", "", mapLIZ2, iValue2, "");
                                                    }
                                                    StringBuilder sb10 = StringBuilderCache.get();
                                                    sb10.append("GuestRtcManager on cross room rtc info success ");
                                                    sb10.append(params[0]);
                                                    sb10.append(' ');
                                                    sb10.append(params[1]);
                                                    ALogger.i("GuestRtcManager", StringBuilderCache.release(sb10));
                                                    break;
                                                case 303:
                                                    this.getClass();
                                                    this.getClass();
                                                    C0CN3 c0cn39 = this.s;
                                                    if (c0cn39 != null) {
                                                        Object obj41 = params[0];
                                                        Intrinsics.checkNotNull(obj41, "null cannot be cast to non-null type com.ss.bytertc.engine.data.ForwardStreamStateInfo.ForwardStreamError");
                                                        int iValue3 = ((ForwardStreamStateInfo.ForwardStreamError) obj41).value();
                                                        String roomId3 = String.valueOf(params[1]);
                                                        Intrinsics.checkNotNullParameter(roomId3, "roomId");
                                                        HashMap<String, Object> mapLIZ3 = c0cn39.LIZ();
                                                        mapLIZ3.put("target_room_id", roomId3);
                                                        String str17 = c0cn39.LIZIZ;
                                                        StringBuilder sb11 = StringBuilderCache.get();
                                                        sb11.append("onForwardStreamFailed ");
                                                        sb11.append(iValue3);
                                                        sb11.append(' ');
                                                        sb11.append(roomId3);
                                                        ALogger.e(str17, StringBuilderCache.release(sb11));
                                                        c0cn39.LJI.LJIJI(C0CN3.LIZIZ(), "start_forward_stream_failed", "", mapLIZ3, iValue3, "");
                                                    }
                                                    StringBuilder sb12 = StringBuilderCache.get();
                                                    sb12.append("GuestRtcManager on cross room rtc info failed ");
                                                    sb12.append(params[0]);
                                                    sb12.append(' ');
                                                    sb12.append(params[1]);
                                                    ALogger.i("GuestRtcManager", StringBuilderCache.release(sb12));
                                                    break;
                                            }
                                    }
                            }
                            return;
                        }
                        Object[] objArr11 = params;
                        Object obj42 = objArr11[0];
                        if (!(obj42 instanceof String) || (str = (String) obj42) == null) {
                            return;
                        }
                        GuestRtcManager guestRtcManager8 = this;
                        Object obj43 = objArr11[1];
                        Intrinsics.checkNotNull(obj43, "null cannot be cast to non-null type kotlin.Int");
                        int iIntValue5 = ((Integer) obj43).intValue();
                        Object obj44 = objArr11[2];
                        Intrinsics.checkNotNull(obj44, "null cannot be cast to non-null type kotlin.Int");
                        int iIntValue6 = ((Integer) obj44).intValue();
                        C0CL8 c0cl816 = guestRtcManager8.e;
                        if (c0cl816 == null) {
                            return;
                        }
                        c0cl816.LJJIZ(str, iIntValue5, iIntValue6);
                        return;
                    }
                    C0CL8 c0cl817 = this.e;
                    if (c0cl817 == null) {
                        return;
                    }
                    long j3 = j;
                    Intrinsics.checkNotNull(params[0], "null cannot be cast to non-null type kotlin.Int");
                    c0cl817.onPushStreamQuality(j3, ((Integer) r0).intValue());
                    return;
                }
                C0CL8 c0cl818 = this.e;
                if (c0cl818 == null) {
                    return;
                }
                c0cl818.LJIILLIIL(j);
            }
        });
    }

    public final void LIZLLL(InterfaceC316240CLb interfaceC316240CLb, C0CL8 rtcListener, InterfaceC316460CLx interfaceC316460CLx, String rtcExtInfo, C316680CMt params) throws JSONException {
        LiveCore liveCore;
        Map<Long, String> channelMap;
        Client client;
        LiveCore liveCore2;
        Intrinsics.checkNotNullParameter(rtcListener, "rtcListener");
        Intrinsics.checkNotNullParameter(rtcExtInfo, "rtcExtInfo");
        Intrinsics.checkNotNullParameter(params, "params");
        if (this.k) {
            ALogger.e("ttlive_pk", "GuestRtcManager rtc already start.");
            return;
        }
        if (TextUtils.isEmpty(rtcExtInfo)) {
            C0CN3 c0cn3 = this.s;
            if (c0cn3 != null) {
                c0cn3.LJI.LJIJI(C0CN3.LIZIZ(), "start_error", "", c0cn3.LIZ(), (int) (-20), "rtc_ext_info is empty");
            }
            C0CL8 c0cl8 = this.e;
            if (c0cl8 != null) {
                c0cl8.LJII(-1L, new IllegalStateException("rtc_ext_info is empty"));
                return;
            }
            return;
        }
        this.j = interfaceC316460CLx;
        this.n.clear();
        this.f5992t.clear();
        C0CN3 c0cn32 = this.s;
        boolean z = params.LIZ;
        c0cn32.getClass();
        c0cn32.LIZLLL = System.currentTimeMillis();
        c0cn32.LJFF = 0L;
        c0cn32.LIZJ = 0L;
        c0cn32.LJ = 0L;
        HashMap<String, Object> mapLIZ = c0cn32.LIZ();
        mapLIZ.put("rtc_ext_info", rtcExtInfo);
        if (z) {
            c0cn32.LJI.LJIJ(C0CN3.LIZIZ(), "start_interact_streaming", mapLIZ, false);
        } else {
            c0cn32.LJI.LJIJ(C0CN3.LIZIZ(), "join_channel_in_advance", mapLIZ, false);
        }
        this.w = rtcExtInfo;
        Disposable disposable = this.g;
        if (disposable != null) {
            disposable.dispose();
        }
        if (LIVE_TURN_ON_OPT_ENABLE.INSTANCE.getValue().booleanValue()) {
            Observable<Long> observableTimer = Observable.timer(15L, TimeUnit.SECONDS);
            C1637570sbg c1637570sbg = RxUtil.LIZ;
            this.g = observableTimer.compose(new C945080aal()).subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS890S0100000_6(this, 501), ReportExperiment.MASK_REPORT));
        }
        this.f5991m = System.currentTimeMillis();
        try {
            if (AVLog.getLogIODevice() == null) {
                final LiveTraceLogger liveTraceLoggerInst = LiveTraceLogger.inst();
                final String str = TTLiveALogTag.PushStream.info;
                AVLog.setupLogIODevice(new AVLog.ILogFilter() { // from class: X.182i
                    @Override // com.ss.avframework.utils.AVLog.ILogFilter
                    public final /* synthetic */ void printJson(int i, String str2, String str3, String str4, Throwable th) {
                        AVLog.ILogFilter.CC.$default$printJson(this, i, str2, str3, str4, th);
                    }

                    @Override // com.ss.avframework.utils.AVLog.ILogFilter
                    public final void print(int i, String str2, String str3, Throwable th) throws JSONException {
                        JSONObject jSONObject = new JSONObject();
                        try {
                            jSONObject.put("sdktag", str2);
                            jSONObject.put("sdkmsg", str3);
                            if (th != null) {
                                jSONObject.put("throwable", th);
                            }
                            switch (i) {
                                case 2:
                                case 3:
                                    liveTraceLoggerInst.LIZJ(str, jSONObject);
                                    break;
                                case 4:
                                    liveTraceLoggerInst.LJIIL(str, jSONObject);
                                    break;
                                case 5:
                                    liveTraceLoggerInst.LJIILLIIL(str, jSONObject);
                                    break;
                                case 6:
                                case 7:
                                    liveTraceLoggerInst.LJII(str, jSONObject);
                                    break;
                            }
                        } catch (JSONException e) {
                            CatcherTrace.reportThrowable(e, "c.b.a.l.liv93.rt.GuestRtcManager$Companion$logGuest$1", "pri3", "org/json/JSONException", ProfileManager.VERSION);
                            HashMap map = new HashMap();
                            map.put("errtag", e.getClass());
                            map.put("AVLog.ILogFilter", e.getMessage());
                            liveTraceLoggerInst.LJI("GuestRtcManager", map);
                        }
                    }

                    @Override // com.ss.avframework.utils.AVLog.ILogFilter
                    public final void print(int i, String str2, String str3, String str4, Throwable th) throws JSONException {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(str3);
                        sb.append(' ');
                        sb.append(str4);
                        print(i, str2, StringBuilderCache.release(sb), th);
                    }
                });
            }
            this.e = rtcListener;
            this.b = LIZ(interfaceC316240CLb, rtcExtInfo);
            ILinkServiceExternal iLinkServiceExternal = (ILinkServiceExternal) ServiceManager.getService(ILinkServiceExternal.class);
            if (iLinkServiceExternal != null && iLinkServiceExternal.isSpatialAudioEnable(4)) {
                Client client2 = this.b;
                if (client2 != null) {
                    client2.LIZJ(true);
                }
                Client client3 = this.b;
                if (client3 != null) {
                    client3.disableRemoteOrientation();
                }
            }
            this.d = interfaceC316240CLb;
            if (interfaceC316240CLb == null) {
                liveCore = null;
            } else {
                liveCore = interfaceC316240CLb.getLiveCore();
            }
            this.c = liveCore;
            if (C267220ASn.LIZIZ() && (liveCore2 = this.c) != null) {
                liveCore2.setDisplayPlanarRender(true);
            }
            Client client4 = this.b;
            if (client4 != null) {
                client4.LLJZ(this.q);
            }
            if (interfaceC316460CLx != null) {
                interfaceC316460CLx.Ea();
            }
            boolean z2 = params.LIZIZ;
            if (!z2 && (client = this.b) != null) {
                client.LJLI(z2);
            }
            if (params.LIZ) {
                Client client5 = this.b;
                if (client5 != null) {
                    client5.start();
                }
            } else {
                Client client6 = this.b;
                if (client6 != null) {
                    client6.LJJLIIIJILLIZJL();
                }
            }
            MultiChannelInfo multiChannelInfo = params.LIZJ;
            if (multiChannelInfo != null && multiChannelInfo.getUseMultiChannel() && (channelMap = multiChannelInfo.getChannelMap()) != null) {
                LJ(channelMap, "startEngine", params.LIZLLL);
            }
            try {
                Client client7 = this.b;
                if (client7 != null) {
                    client7.LJJLIIJ();
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.l.liv93.rt.gue8", "otuoeng", "java/lang/Exception", ProfileManager.VERSION);
            }
            this.k = true;
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.l.liv93.rt.gue8", "steng", "java/lang/Exception", ProfileManager.VERSION);
            if (this.s != null) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("message", e2.getMessage());
                e2.printStackTrace(new PrintWriter(new StringWriter()));
                jSONObject.put("trace", e2.toString());
                C21058017Lz.LIZ.LJFF(C0CN3.LIZIZ(), "start_error", jSONObject);
            }
            Disposable disposable2 = this.g;
            if (disposable2 != null) {
                disposable2.dispose();
            }
            C0CL8 c0cl82 = this.e;
            if (c0cl82 != null) {
                c0cl82.LJII(10002L, e2);
            }
        }
    }
}
