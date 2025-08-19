package com.bytedance.android.live.liveinteract.plantform.core;

import X.C02OF;
import X.C0C58;
import X.C0C5M;
import X.C0C9E;
import X.C0C9R;
import X.C0CAV;
import X.C0CB7;
import X.C0CBI;
import X.C0CCE;
import X.C0CDS;
import X.C0CF8;
import X.C0CFT;
import X.C0CKR;
import X.C0CKT;
import X.C0CKV;
import X.C0CL2;
import X.C0CL3;
import X.C0CL7;
import X.C0CL8;
import X.C0CLA;
import X.C0CLD;
import X.C0CLP;
import X.C0CLT;
import X.C0CMF;
import X.C0PP1;
import X.C0Q6W;
import X.C0Q6Z;
import X.C1606010rmm;
import X.C1621630sBy;
import X.C1637570sbg;
import X.C212616182h;
import X.C309360Bxj;
import X.C309430Bxq;
import X.C309840ByV;
import X.C314710CFe;
import X.C315300CHl;
import X.C315440CHz;
import X.C316440CLv;
import X.C639550Ow2;
import X.C640660Oxp;
import X.C641020OyP;
import X.C641940Ozt;
import X.C668970Q5s;
import X.C945080aal;
import X.InterfaceC1702406ep;
import X.InterfaceC313450CAi;
import X.InterfaceC315330CHo;
import X.InterfaceC316240CLb;
import X.InterfaceC316300CLh;
import X.InterfaceC316340CLl;
import X.InterfaceC316460CLx;
import X.InterfaceC316470CLy;
import X.InterfaceC639450Ovs;
import X.InterfaceC641520OzD;
import X.InterfaceC912590ZkM;
import Y.AConsumerS94S0100000_6;
import android.text.TextUtils;
import android.util.Log;
import android.view.SurfaceView;
import android.view.TextureView;
import android.view.View;
import androidx.core.view.ViewCompat;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.effect.utils.EffectHelperKt;
import com.bytedance.android.live.feature.api.FeatureType;
import com.bytedance.android.live.feature.api.IFeatureService;
import com.bytedance.android.live.liveinteract.api.fulllink.InteractLinkFullLinkMonitor;
import com.bytedance.android.live.liveinteract.api.fulllink.LinkMonitorData;
import com.bytedance.android.live.liveinteract.api.fulllink.TalkRoomBusinessFullLinkMonitor;
import com.bytedance.android.live.liveinteract.plantform.core.RtcManager;
import com.bytedance.android.live.liveinteract.plantform.model.IMCUContent;
import com.bytedance.android.live.liveinteract.utils.RtcAudioScene;
import com.bytedance.android.live.livelink.api.multilink.media.ILinkMediaManager;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.foundation.IMiddleWareHostContext;
import com.bytedance.android.livelinksdk.Client;
import com.bytedance.android.livelinksdk.model.Config;
import com.bytedance.android.livesdk.LiveConfigSettingKeysCollection$LIVE_ENABLE_RTC_TEST_ENV;
import com.bytedance.android.livesdk.log.LiveTraceLogger;
import com.bytedance.android.livesdk.log.alog.TTLiveALogTag;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.avframework.livestreamv2.IInputVideoStream;
import com.ss.avframework.livestreamv2.ILiveStream;
import com.ss.avframework.livestreamv2.core.ILayerControl;
import com.ss.avframework.livestreamv2.core.LiveCore;
import com.ss.avframework.utils.AVLog;
import com.ss.avframework.utils.TEBundle;
import com.ss.bytertc.engine.RTCEngine;
import com.ss.bytertc.engine.VideoCanvas;
import com.ss.bytertc.engine.data.AudioRoute;
import com.ss.bytertc.engine.data.VideoFrameInfo;
import com.vivo.push.BuildConfig;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.subjects.PublishSubject;
import java.nio.ByteBuffer;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS358S0000000_6;
import kotlin.jvm.internal.ALambdaS837S0100000_6;
import kotlin.jvm.internal.ALambdaS890S0100000_6;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes52.dex */
public final class RtcManager implements C0CBI, InterfaceC313450CAi, InterfaceC315330CHo, InterfaceC316300CLh {
    public static final /* synthetic */ int N = 0;
    public final InterfaceC316300CLh A;
    public InterfaceC316240CLb B;
    public C641020OyP C;
    public Map<String, C0CLT> D;
    public final Map<String, C0CLT> E;
    public final HashSet<String> F;
    public final HashSet<String> G;
    public final C0CFT H;
    public Integer I;

    /* renamed from: J, reason: collision with root package name */
    public final PublishSubject<Unit> f5929J;
    public final Lazy K;
    public IInputVideoStream L;
    public Boolean M;
    public final IRoom a;
    public C0C9E b;
    public final InterfaceC316460CLx c;
    public final boolean d;
    public Client e;
    public final C0CL3 f;
    public C0CL8 g;
    public InterfaceC316470CLy h;
    public final CopyOnWriteArrayList<C0CLD> i;
    public C0CMF j;
    public final CompositeDisposable k;
    public Disposable l;

    /* renamed from: m, reason: collision with root package name */
    public Disposable f5930m;
    public final TransmitHandler n;
    public boolean o;
    public boolean p;
    public boolean q;
    public Config.MixStreamType r;
    public final C316440CLv s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f5931t;
    public long u;
    public long v;
    public final Map<String, Long> w;
    public final Map<String, Long> x;
    public long y;
    public C0CLP z;

    @Override // X.C0CBI
    public final /* synthetic */ ILinkMediaManager LIZ() {
        return null;
    }

    @Override // X.C0CBI
    public final void LJII(C0CLA linkListener) {
        Intrinsics.checkNotNullParameter(linkListener, "linkListener");
    }

    @Override // X.C0CBI
    public final /* synthetic */ InterfaceC639450Ovs LJIIIZ() {
        return null;
    }

    @Override // X.C0CBI
    public final /* synthetic */ String LJIIZILJ() {
        return "";
    }

    @Override // X.C0CBI
    public final /* synthetic */ String LJIJ() {
        return "";
    }

    @Override // X.C0CBI
    public final void LJIJJ(C0CLA linkListener) {
        Intrinsics.checkNotNullParameter(linkListener, "linkListener");
    }

    @Override // X.C0CBI
    public final /* synthetic */ void LJIJJLI(boolean z) {
    }

    @Override // X.C0CBI
    public final void LJIL(C0C9R linkInterceptor) {
        Intrinsics.checkNotNullParameter(linkInterceptor, "linkInterceptor");
    }

    @Override // X.C0CBI
    public final /* synthetic */ boolean LJJ() {
        return false;
    }

    @Override // X.C0CBI
    public final /* synthetic */ C0CDS LJJIII() {
        return null;
    }

    @Override // X.C0CBI
    public final void LJJIIJ(C0C9E dataHolder) {
        Intrinsics.checkNotNullParameter(dataHolder, "dataHolder");
    }

    @Override // X.C0CBI
    public final SurfaceView LJJIIZ(String linkId) {
        Intrinsics.checkNotNullParameter(linkId, "linkId");
        return null;
    }

    @Override // X.C0CBI
    public final /* synthetic */ int LJJIIZI() {
        return 0;
    }

    @Override // X.C0CBI
    public final InterfaceC313450CAi LJJIJIIJI() {
        return this;
    }

    @Override // X.C0CBI
    public final /* synthetic */ boolean LJJIL() {
        return false;
    }

    @Override // X.C0CBI
    public final /* synthetic */ void LJJJI(String str, ByteBuffer byteBuffer, int i) {
    }

    @Override // X.C0CBI
    public final /* synthetic */ void LJJJIL(String str) {
    }

    @Override // X.C0CBI
    public final void LJJJJI() {
    }

    @Override // X.C0CBI
    public final /* synthetic */ boolean LJJJJJL() {
        return false;
    }

    @Override // X.C0CBI
    public final void LJJJJL(long j) {
    }

    @Override // X.C0CBI
    public final void LJJJJLL(String reason, boolean z) {
        Intrinsics.checkNotNullParameter(reason, "reason");
    }

    @Override // X.C0CBI
    public final /* synthetic */ int LJJJJZI() {
        return 0;
    }

    @Override // X.C0CBI
    public final void LJJJLZIJ(String reason, boolean z) {
        Intrinsics.checkNotNullParameter(reason, "reason");
    }

    @Override // X.C0CBI
    public final /* synthetic */ void LJJLI(int i) {
    }

    @Override // X.C0CBI
    public final /* synthetic */ String LJJLIIIJILLIZJL() {
        return "";
    }

    @Override // X.C0CBI
    public final /* synthetic */ void LJJLIIIJLJLI() {
    }

    @Override // X.C0CBI
    public final /* synthetic */ boolean LJJLIL() {
        return false;
    }

    @Override // X.C0CBI
    public final void LJJLJ(C0CL2 listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
    }

    @Override // X.C0CBI
    public final void LJJZZI(String interactId, boolean z) {
        Intrinsics.checkNotNullParameter(interactId, "interactId");
    }

    @Override // X.C0CBI
    public final void LJLZ(String str) {
    }

    @Override // X.C0CBI
    public final void LL(String str) {
    }

    @Override // X.C0CBI
    public final /* synthetic */ void LLD() {
    }

    @Override // X.InterfaceC313450CAi
    public final void clearListener() {
    }

    @Override // X.C0CBI
    public final /* synthetic */ boolean isResumed() {
        return true;
    }

    @Override // X.C0CBI
    public final C0CLP LJ() {
        return this.z;
    }

    @Override // X.InterfaceC313450CAi
    public final boolean LJJIJLIJ() {
        return this.q;
    }

    @Override // X.C0CBI
    public final C0CL3 LJJJJIZL() {
        return this.f;
    }

    @Override // X.C0CBI
    public final C0CFT LJJJJZ() {
        return this.H;
    }

    @Override // X.C0CBI
    public final Map<String, C0CLT> LJZI() {
        return this.D;
    }

    @Override // X.C0CBI
    public final Client getClient() {
        return this.e;
    }

    @Override // X.C0CBI
    public final boolean isEngineOn() {
        return this.p;
    }

    @Override // X.C0CBI
    public final Boolean LJIILLIIL() {
        Client client = this.e;
        if (client != null) {
            return Boolean.valueOf(client.LJZI());
        }
        return null;
    }

    @Override // X.C0CBI
    public final Boolean LJJJJLI() {
        Client client = this.e;
        if (client != null) {
            return Boolean.valueOf(client.LJJZZI());
        }
        return null;
    }

    @Override // X.C0CBI
    public final Config.MixStreamType getMixStreamType() {
        C641020OyP c641020OyP = this.C;
        if (c641020OyP != null) {
            return c641020OyP.LJJIJIIJI;
        }
        return null;
    }

    @Override // X.C0CBI
    public final void onPause() {
        if (this.p) {
            LJJLIIIJ("rtc manager pause", false);
        }
    }

    @Override // X.C0CBI
    public final void onResume() {
        if (this.p) {
            LJJLIIIJ("rtc manager resume", true);
        }
    }

    @Override // X.C0CBI
    public final int LJIIJJI() {
        RTCEngine rtcEngine;
        AudioRoute audioRoute;
        Client client = this.e;
        if (client != null && (rtcEngine = client.getRtcEngine()) != null && (audioRoute = rtcEngine.getAudioRoute()) != null) {
            return audioRoute.value();
        }
        return -1;
    }

    @Override // X.C0CBI
    public final int LJJIZ() {
        LiveCore.Builder builderLIZIZ;
        C0CL3 c0cl3 = this.f;
        if (c0cl3 != null && (builderLIZIZ = c0cl3.LIZIZ()) != null) {
            return builderLIZIZ.getVideoCaptureDevice();
        }
        return 0;
    }

    @Override // X.C0CBI
    public final void LJJJ() {
        Set<Long> set = InteractLinkFullLinkMonitor.LIZ;
        C0CKT.LJIJJ(LinkMonitorData.MuteLiveCoreAudioForLinkSecurity, new JSONObject(), 0, null, false, 28);
        C0CL3 c0cl3 = this.f;
        if (c0cl3 != null) {
            c0cl3.LJFF("link security", true);
        }
    }

    @Override // X.InterfaceC313450CAi
    public final void LJJLIIIJJIZ() throws JSONException {
        C0CKV.LIZ.LJFF(null);
        InteractLinkFullLinkMonitor.LJJJZ("");
        if (this.e == null) {
            InteractLinkFullLinkMonitor.LJJLIIIJJI("stopForwardStreamToRooms");
        }
        Client client = this.e;
        if (client != null) {
            client.LJJLIIIJJIZ();
        }
        LJJLIIIJLLLLLLLZ();
    }

    @Override // X.C0CBI
    public final void LJJLIIJ() {
        C641020OyP config;
        C640660Oxp c640660OxpLIZ;
        Client client = this.e;
        if (client != null && (config = client.getConfig()) != null && (c640660OxpLIZ = config.LIZ()) != null) {
            c640660OxpLIZ.LJIIIIZZ = ViewCompat.MEASURED_STATE_MASK;
        }
    }

    @Override // X.C0CBI
    public final void LIZLLL() {
        if (((Boolean) C0Q6W.f1998O.getValue(null, C0Q6W.LIZ[272])).booleanValue()) {
            this.f5929J.onNext(Unit.INSTANCE);
            return;
        }
        Client client = this.e;
        if (client == null) {
            return;
        }
        client.LIZLLL();
    }

    @Override // X.C0CBI
    public final void LJIIL() {
        Integer num = this.I;
        if (num != null) {
            int iIntValue = num.intValue();
            TEBundle tEBundle = new TEBundle();
            tEBundle.setInt("audioBitrate", iIntValue);
            C0CL3 c0cl3 = this.f;
            if (c0cl3 != null) {
                if (C0CL3.LIZJ()) {
                    InterfaceC639450Ovs interfaceC639450Ovs = c0cl3.LIZ;
                    if (interfaceC639450Ovs != null) {
                        interfaceC639450Ovs.updateSdkParams(tEBundle);
                    }
                } else {
                    LiveCore liveCore = c0cl3.LIZIZ;
                    if (liveCore != null) {
                        liveCore.updateSdkParams(tEBundle);
                    }
                }
            }
            tEBundle.release();
        }
    }

    @Override // X.InterfaceC313450CAi
    public final void LJJIJ() throws JSONException {
        Config.MixStreamType mixStreamType;
        C641020OyP config;
        Client client = this.e;
        if (client != null && (config = client.getConfig()) != null) {
            mixStreamType = config.LJJIJIIJI;
        } else {
            mixStreamType = null;
        }
        C0CKV c0ckv = C0CKV.LIZ;
        Config.MixStreamType mixStreamType2 = Config.MixStreamType.SERVER_MIX;
        c0ckv.LJI(mixStreamType, mixStreamType2);
        if (mixStreamType != mixStreamType2) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("now is ");
            sb.append(mixStreamType);
            sb.append(", try switch to server mix，one way switch!!");
            ALogger.d("link_room_fight", StringBuilderCache.release(sb));
            Client client2 = this.e;
            if (client2 != null) {
                client2.LLLFZ(mixStreamType2);
            }
        }
    }

    public final void LJLIIIL() {
        InterfaceC639450Ovs liveStream;
        if (this.d) {
            InterfaceC316240CLb interfaceC316240CLb = this.B;
            if (interfaceC316240CLb != null) {
                liveStream = interfaceC316240CLb.getLiveStream();
            } else {
                liveStream = null;
            }
            if (C0Q6Z.LIZLLL() && liveStream != null) {
                liveStream.LJLJL();
                return;
            }
            C0CL3 c0cl3 = this.f;
            if (c0cl3 == null) {
                return;
            }
            c0cl3.LJ();
        }
    }

    @Override // X.C0CBI
    public final boolean LJZ() {
        Boolean boolValueOf;
        C0CL3 c0cl3 = this.f;
        c0cl3.getClass();
        if (C0CL3.LIZJ()) {
            InterfaceC639450Ovs interfaceC639450Ovs = c0cl3.LIZ;
            if (interfaceC639450Ovs != null) {
                boolValueOf = Boolean.valueOf(interfaceC639450Ovs.Q());
            } else {
                return false;
            }
        } else {
            LiveCore liveCore = c0cl3.LIZIZ;
            if (liveCore != null) {
                boolValueOf = Boolean.valueOf(liveCore.audioMute());
            } else {
                return false;
            }
        }
        if (boolValueOf != null) {
            return boolValueOf.booleanValue();
        }
        return false;
    }

    @Override // X.C0CBI
    public final C0CLP LJIILL() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GuestLink notifyRtcData ");
        sb.append(this.D);
        ALogger.e("RtcManager", StringBuilderCache.release(sb));
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : ((LinkedHashMap) this.D).entrySet()) {
            Object key = entry.getKey();
            Object obj = ((C0CLT) entry.getValue()).LIZ;
            if (obj == null) {
                obj = new Object();
            }
            linkedHashMap.put(key, obj);
        }
        C0CLP c0clp = new C0CLP(this.e, this.p, linkedHashMap, this.f.LIZIZ, false, null, 48);
        this.z = c0clp;
        return c0clp;
    }

    @Override // X.C0CBI
    public final void LJIJI() throws JSONException {
        Config.MixStreamType mixStreamType;
        C641020OyP config;
        if (!C0Q6W.LJJLJLI()) {
            return;
        }
        Client client = this.e;
        if (client != null && (config = client.getConfig()) != null) {
            mixStreamType = config.LJJIJIIJI;
        } else {
            mixStreamType = null;
        }
        this.r = mixStreamType;
        Config.MixStreamType mixStreamType2 = Config.MixStreamType.SERVER_MIX;
        InteractLinkFullLinkMonitor.LJJLIIIJILLIZJL(mixStreamType, mixStreamType2);
        if (this.r != mixStreamType2) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("now is ");
            sb.append(this.r);
            sb.append(", try switch to server mix");
            ALogger.d("link_room_fight", StringBuilderCache.release(sb));
            Client client2 = this.e;
            if (client2 != null) {
                client2.LLLFZ(mixStreamType2);
            }
        }
    }

    @Override // X.C0CBI
    public final void LJJLIIIJLLLLLLLZ() throws JSONException {
        Config.MixStreamType mixStreamType;
        C641020OyP config;
        if (!C0Q6W.LJJLJLI()) {
            return;
        }
        Client client = this.e;
        if (client != null && (config = client.getConfig()) != null) {
            mixStreamType = config.LJJIJIIJI;
        } else {
            mixStreamType = null;
        }
        InteractLinkFullLinkMonitor.LJJLIIIJILLIZJL(mixStreamType, this.r);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("#PublicStreamMix# tryRecoverMixType current mix type is ");
        sb.append(mixStreamType);
        sb.append(", before link room fight is ");
        sb.append(this.r);
        ALogger.d("link_room_fight", StringBuilderCache.release(sb));
        Config.MixStreamType mixStreamType2 = this.r;
        if (mixStreamType != mixStreamType2 && mixStreamType2 != null) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("current mix type is ");
            sb2.append(mixStreamType);
            sb2.append(", before link room fight is ");
            sb2.append(this.r);
            sb2.append(", recover to it");
            ALogger.d("link_room_fight", StringBuilderCache.release(sb2));
            Client client2 = this.e;
            if (client2 != null) {
                client2.LLLFZ(this.r);
            }
            this.r = null;
        }
    }

    public final void LJL() {
        int i;
        boolean z = true;
        boolean z2 = !LJZ();
        Iterator<C0CLD> it = this.i.iterator();
        while (true) {
            int i2 = 2;
            if (!it.hasNext()) {
                break;
            }
            C0CLD next = it.next();
            if (!z2) {
                i2 = 3;
            }
            next.LJIIJJI(i2);
        }
        if (LJJIZ() != 1 && LJJIZ() != 2) {
            z = false;
        }
        Iterator<C0CLD> it2 = this.i.iterator();
        while (it2.hasNext()) {
            C0CLD next2 = it2.next();
            if (z) {
                i = 2;
            } else {
                i = 4;
            }
            next2.LIZ(i);
        }
    }

    public final void LJLI() {
        ALogger.i("ttlive_multi_advance_link", "advance link success");
        if (C668970Q5s.LJII()) {
            this.o = false;
        } else {
            this.o = false;
        }
        String str = C0C58.LJIIL().LJIIL;
        if (str != null && (!StringsKt__StringsKt.isBlank(str))) {
            LJJLIIIIJ(str);
        }
        String str2 = C0C58.LJIIL().LJIIJ;
        if (str2 != null && (!StringsKt__StringsKt.isBlank(str2))) {
            LJIIIIZZ(str2);
        }
        Client client = this.e;
        if (client != null) {
            client.LJFF();
        }
        ALogger.i("ttlive_multi_advance_link", "start push data");
        InteractLinkFullLinkMonitor.LJJIIJ(InteractLinkFullLinkMonitor.LinkSource.UNKNOWN, "link_opt_v1", 0L, false);
        ALogger.i("ttlive_multi_advance_link", "notify link success");
        this.n.post(new Runnable() { // from class: X.0CL4
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C0CL8 c0cl8;
                C0CL8 c0cl82 = this.a.g;
                if (c0cl82 != null) {
                    c0cl82.LJFF();
                }
                RtcManager rtcManager = this.a;
                Iterator<C0CLD> it = rtcManager.i.iterator();
                while (it.hasNext()) {
                    it.next().LJ(rtcManager.b.getInteractId());
                }
                for (Map.Entry entry : ((LinkedHashMap) this.a.E).entrySet()) {
                    String str3 = (String) entry.getKey();
                    C0CLT c0clt = (C0CLT) entry.getValue();
                    Object obj = c0clt.LIZ;
                    if (obj instanceof SurfaceView) {
                        C0CL8 c0cl83 = this.a.g;
                        if (c0cl83 != null) {
                            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type android.view.SurfaceView");
                            c0cl83.LJIJJ(str3, (SurfaceView) obj, c0clt.LIZIZ, c0clt.LIZJ);
                        }
                    } else if (obj instanceof TextureView) {
                        C0CL8 c0cl84 = this.a.g;
                        if (c0cl84 != null) {
                            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type android.view.TextureView");
                            c0cl84.LJIJI(str3, (TextureView) obj, c0clt.LIZIZ, c0clt.LIZJ);
                        }
                    } else if ((obj instanceof ILayerControl.ILayer) && (c0cl8 = this.a.g) != null) {
                        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.ss.avframework.livestreamv2.core.ILayerControl.ILayer");
                        c0cl8.LJZ(str3, (ILayerControl.ILayer) obj, c0clt.LIZIZ, c0clt.LIZJ);
                    }
                }
            }
        });
    }

    @Override // X.C0CBI
    public final void onDestroy() {
        HashSet<String> hashSet = this.F;
        if (hashSet != null) {
            hashSet.clear();
        }
        this.G.clear();
        this.p = false;
        this.o = false;
        this.q = false;
        Client client = this.e;
        if (client != null) {
            client.stop();
        }
        Client client2 = this.e;
        if (client2 != null) {
            client2.dispose();
        }
        LJLIIIL();
        this.k.dispose();
        Disposable disposable = this.l;
        if (disposable != null) {
            disposable.dispose();
        }
        Disposable disposable2 = this.f5930m;
        if (disposable2 != null) {
            disposable2.dispose();
        }
        ((LinkedHashMap) this.D).clear();
        ((LinkedHashMap) this.E).clear();
        InterfaceC316340CLl interfaceC316340CLl = (InterfaceC316340CLl) this.K.getValue();
        if (interfaceC316340CLl != null) {
            interfaceC316340CLl.release();
        }
        QmiHandler.removeCallbacksAndMessages2(this.n, null);
    }

    @Override // X.C0CBI
    public final C641020OyP LJJJJJ() {
        C641020OyP c641020OyP = new C641020OyP();
        c641020OyP.LIZIZ = C1606010rmm.LIZ;
        c641020OyP.LIZLLL = this.b.getRtcInfo();
        c641020OyP.LJJIIZI = 5;
        c641020OyP.LJ = C1621630sBy.LJJIII(R.string.__res_0x7f11b062);
        c641020OyP.LJI = ((IMiddleWareHostContext) ServiceManager.LJIIJ(IMiddleWareHostContext.class)).getChannel();
        c641020OyP.LJII = String.valueOf(((IMiddleWareHostContext) ServiceManager.LJIIJ(IMiddleWareHostContext.class)).appId());
        c641020OyP.LJIIIIZZ = ((IMiddleWareHostContext) ServiceManager.LJIIJ(IMiddleWareHostContext.class)).getVersionCode();
        c641020OyP.LJIIIZ = String.valueOf(((IMiddleWareHostContext) ServiceManager.LJIIJ(IMiddleWareHostContext.class)).getUpdateVersionCode());
        if (C0Q6W.LLFZ().enable) {
            c641020OyP.LJJLIIIJLJLI = true;
            c641020OyP.LJJLIIIJLLLLLLLZ = C0Q6W.LLFZ().stackTraceDepth;
        }
        if (((IMiddleWareHostContext) ServiceManager.LJIIJ(IMiddleWareHostContext.class)).isBoe()) {
            c641020OyP.LJJIL = Config.Env.ENV_BOE;
        }
        if (LiveConfigSettingKeysCollection$LIVE_ENABLE_RTC_TEST_ENV.INSTANCE.getValue().booleanValue()) {
            c641020OyP.LJJIL = Config.Env.ENV_TEST;
        }
        if (this.d) {
            Config.MixStreamType mixStreamType = Config.MixStreamType.SERVER_MIX;
            c641020OyP.LJJIJIIJI = mixStreamType;
            if (C0Q6W.LJJIJIL()) {
                boolean zLJJIFFI = C0Q6W.LJJIFFI();
                c641020OyP.LJJIJIL = false;
                if (zLJJIFFI) {
                    mixStreamType = Config.MixStreamType.CLIENT_MIX;
                }
                c641020OyP.LJJIJIIJI = mixStreamType;
            }
        }
        if (C0Q6W.LLFII()) {
            c641020OyP.LJJLIIIJJI = 1;
        }
        c641020OyP.LJJZ = ((Number) C0Q6W.N.getValue(null, C0Q6W.LIZ[271])).intValue();
        c641020OyP.LJJLIIIJ = C639550Ow2.LIZ();
        if (C309430Bxq.LJJJJIZL()) {
            c641020OyP.LJJIZ = true;
            C0CB7.LJJJJL(true);
            return c641020OyP;
        }
        C0CB7.LJJJJL(false);
        return c641020OyP;
    }

    public final void LJLILLLLZI() {
        String rivalsStreamId;
        String rivalsStreamId2;
        this.p = false;
        this.o = false;
        InteractLinkFullLinkMonitor.LJJL();
        C0C9E dataHolder = this.b;
        Intrinsics.checkNotNullParameter(dataHolder, "dataHolder");
        C0CB7.LJLJJLL("rtc_turn_off", new HashMap(), dataHolder);
        InterfaceC316460CLx interfaceC316460CLx = this.c;
        if (interfaceC316460CLx != null) {
            interfaceC316460CLx.t8();
        }
        if (this.e == null) {
            InteractLinkFullLinkMonitor.LJJLIIIJJI("stopEngine");
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("engine is stoping, fall back to stop play public stream ");
        IMCUContent iMCUContent = C0C58.LJIIL().LJIJ;
        if (iMCUContent != null) {
            rivalsStreamId = iMCUContent.getRivalsStreamId();
        } else {
            rivalsStreamId = null;
        }
        sb.append(rivalsStreamId);
        ALogger.i("link_room_fight", StringBuilderCache.release(sb));
        IMCUContent iMCUContent2 = C0C58.LJIIL().LJIJ;
        if (iMCUContent2 != null && (rivalsStreamId2 = iMCUContent2.getRivalsStreamId()) != null) {
            LJI(rivalsStreamId2);
        }
        LLFFF(false);
        Client client = this.e;
        if (client != null) {
            client.stop();
        }
        Client client2 = this.e;
        if (client2 != null) {
            client2.dispose();
        }
        LJLIIIL();
        this.f5931t = true;
        this.y = System.currentTimeMillis();
        Disposable disposable = this.f5930m;
        if (disposable != null) {
            disposable.dispose();
        }
        this.f5930m = Observable.timer(10L, TimeUnit.SECONDS).subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS890S0100000_6(this, 269), 122));
        Client client3 = this.s.LIZ;
        if (client3 != null) {
            client3.LJLIIIL();
        }
        Disposable disposable2 = this.l;
        if (disposable2 != null) {
            disposable2.dispose();
        }
        ((LinkedHashMap) this.D).clear();
        ((LinkedHashMap) this.E).clear();
        HashSet<String> hashSet = this.F;
        if (hashSet != null) {
            hashSet.clear();
        }
        this.G.clear();
    }

    @Override // X.C0CBI
    public final void LJIILJJIL(C0CL2 listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.g = listener;
    }

    @Override // X.C0CBI
    public final void LJJJJ(boolean z) {
        this.p = z;
        LJIILL();
    }

    @Override // X.C0CBI
    public final void LJJJLIIL(C315440CHz handler) {
        Intrinsics.checkNotNullParameter(handler, "handler");
        this.h = handler;
    }

    @Override // X.InterfaceC313450CAi
    public final int LIZIZ(String publicStreamId) {
        Intrinsics.checkNotNullParameter(publicStreamId, "publicStreamId");
        Client client = this.e;
        if (client != null) {
            return client.LIZIZ(publicStreamId);
        }
        return -1;
    }

    @Override // X.C0CBI
    public final void LJIIJ(Config.InteractMode interactMode) {
        Intrinsics.checkNotNullParameter(interactMode, "interactMode");
        Client client = this.e;
        if (client != null) {
            client.LJIIJ(interactMode);
        }
    }

    @Override // X.C0CBI
    public final void LJIILIIL(int i) {
        RTCEngine rtcEngine;
        Client client = this.e;
        if (client != null && (rtcEngine = client.getRtcEngine()) != null) {
            rtcEngine.setPlaybackVolume(i);
        }
    }

    @Override // X.C0CBI
    public final void LJJLIIIJL(String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        Client client = this.e;
        if (client != null) {
            client.sendSdkControlMsg(message);
        }
    }

    @Override // X.C0CBI
    public final boolean LJJLL(String interactId) {
        Intrinsics.checkNotNullParameter(interactId, "interactId");
        return this.F.contains(interactId);
    }

    @Override // X.InterfaceC313450CAi
    public final int LJI(String publicStreamId) throws JSONException {
        Intrinsics.checkNotNullParameter(publicStreamId, "publicStreamId");
        LLFFF(false);
        Client client = this.e;
        if (client != null) {
            return client.LJI(publicStreamId);
        }
        return -1;
    }

    @Override // X.C0CBI
    public final void LJJIFFI(final InterfaceC316300CLh listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        Client client = this.e;
        if (client != null) {
            client.LLJZ(new InterfaceC316300CLh() { // from class: X.0CLa
                @Override // X.InterfaceC316300CLh
                public final void LJJZ(Client client2, int i, long j, Exception exc) {
                    listener.LJJZ(client2, i, j, exc);
                    this.LJJZ(client2, i, j, exc);
                }

                @Override // X.InterfaceC316300CLh
                public final void LJJLJLI(Client client2, int i, long j, Object... params) {
                    Intrinsics.checkNotNullParameter(params, "params");
                    listener.LJJLJLI(client2, i, j, params);
                }
            });
        }
    }

    @Override // X.InterfaceC315330CHo
    public final void LJJIIJZLJL(C315300CHl callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (this.i.contains(callback)) {
            this.i.remove(callback);
        }
    }

    @Override // X.InterfaceC315330CHo
    public final void LJJJZ(C315300CHl callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (!this.i.contains(callback)) {
            this.i.add(callback);
        }
    }

    @Override // X.C0CBI
    public final void LIZJ(boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("enableSpatialAudioRender ");
        sb.append(z);
        C314710CFe.LIZ("RtcManager", StringBuilderCache.release(sb));
        Client client = this.e;
        if (client != null) {
            client.LIZJ(z);
        }
        Client client2 = this.e;
        if (client2 != null) {
            client2.disableRemoteOrientation();
        }
    }

    @Override // X.InterfaceC313450CAi
    public final void LJFF(String str) throws JSONException {
        C0CKV.LIZ.LJFF(str);
        InteractLinkFullLinkMonitor.LJJJZ(str);
        if (str == null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("stopForward error, localRtcInfo ");
            sb.append(str);
            ALogger.e("link_room_fight", StringBuilderCache.release(sb));
            return;
        }
        Client client = this.e;
        if (client != null) {
            client.LJIIIIZZ(str);
        }
        Client client2 = this.e;
        if (client2 != null) {
            client2.LJJLIIIJJIZ();
        }
        LJJLIIIJLLLLLLLZ();
    }

    @Override // X.C0CBI
    public final void LJIIIIZZ(String str) {
        InteractLinkFullLinkMonitor.LJJLJLI(str);
        if (str != null && str.length() > 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("updateRtcExtInfo ");
            sb.append(str);
            ALogger.w("RtcManager", StringBuilderCache.release(sb));
            HashMap map = new HashMap();
            map.put("ext_info", str);
            C0CB7.LJLJJL("rtc_update_ext_info", map);
            Client client = this.e;
            if (client != null) {
                client.LJIIIIZZ(str);
            }
            this.H.LIZIZ(this.e);
        }
    }

    @Override // X.C0CBI
    public final void LJJIJIIJIL(int i) throws JSONException {
        Client client = this.e;
        if (client != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("updateAudioPlaybackVolumeOnly, volume: ");
            sb.append(i);
            ALogger.i("RtcManager", StringBuilderCache.release(sb));
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("rtc.audio_playback_volume_only", 0);
            client.getRtcEngine().setRuntimeParameters(jSONObject);
        }
    }

    public final Client LJJZZIII(InterfaceC316240CLb interfaceC316240CLb) {
        ALogger.d("RtcManager", "post PreMultiLinkInitRtcEngineEvent");
        RxBus.LIZJ().LIZ(new Object() { // from class: X.0CMG
        });
        this.B = interfaceC316240CLb;
        C641020OyP c641020OyPLJJJJJ = LJJJJJ();
        C0CL8 c0cl8 = this.g;
        if (c0cl8 != null) {
            c0cl8.LJL(c641020OyPLJJJJJ);
        }
        this.C = c641020OyPLJJJJJ;
        String rtcInfo = this.b.getRtcInfo();
        if (rtcInfo == null || rtcInfo.length() == 0) {
            ALogger.e("RtcManager", "dataHolder.rtcInfo is empty");
        }
        if (interfaceC316240CLb != null) {
            return interfaceC316240CLb.LJLJJL(c641020OyPLJJJJJ);
        }
        return null;
    }

    @Override // X.C0CBI
    public final void LJJL(boolean z) {
        Client client = this.e;
        if (client != null) {
            client.LJII(z);
        }
        if (z) {
            Iterator<C0CLD> it = this.i.iterator();
            while (it.hasNext()) {
                it.next().LJIIIZ(2);
            }
            C0CB7.LJJLJLI(this.b);
            return;
        }
        Iterator<C0CLD> it2 = this.i.iterator();
        while (it2.hasNext()) {
            it2.next().LJIIIZ(1);
        }
        C0CB7.LJLIIL(this.b);
    }

    public final void LJLIIL(InterfaceC316240CLb interfaceC316240CLb) {
        ILiveStream.ILiveStreamInfoListener iLiveStreamInfoListener = new ILiveStream.ILiveStreamInfoListener() { // from class: X.0CLY
            @Override // com.ss.avframework.livestreamv2.ILiveStream.ILiveStreamInfoListener
            public final /* synthetic */ void onInfo(int i, int i2, String str) {
                ILiveStream.ILiveStreamInfoListener.CC.$default$onInfo(this, i, i2, str);
            }

            @Override // com.ss.avframework.livestreamv2.ILiveStream.ILiveStreamInfoListener
            public final void onInfo(final int i, int i2, int i3) {
                final RtcManager rtcManager = this.a;
                rtcManager.n.post(new Runnable() { // from class: X.0CKY
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() throws JSONException {
                        int i4 = i;
                        if (i4 != 30) {
                            switch (i4) {
                                case 4:
                                    TalkRoomBusinessFullLinkMonitor.LIZ.getClass();
                                    TalkRoomBusinessFullLinkMonitor.LJII(1);
                                    Iterator<C0CLD> it = rtcManager.i.iterator();
                                    while (it.hasNext()) {
                                        it.next().LIZ(1);
                                    }
                                    break;
                                case 5:
                                    InteractLinkFullLinkMonitor.LJJIIZ();
                                    TalkRoomBusinessFullLinkMonitor.LIZ.getClass();
                                    TalkRoomBusinessFullLinkMonitor.LJII(2);
                                    Iterator<C0CLD> it2 = rtcManager.i.iterator();
                                    while (it2.hasNext()) {
                                        it2.next().LIZ(2);
                                    }
                                    break;
                                case 6:
                                    TalkRoomBusinessFullLinkMonitor.LIZ.getClass();
                                    TalkRoomBusinessFullLinkMonitor.LJII(4);
                                    Iterator<C0CLD> it3 = rtcManager.i.iterator();
                                    while (it3.hasNext()) {
                                        it3.next().LIZ(4);
                                    }
                                    break;
                                case 7:
                                    TalkRoomBusinessFullLinkMonitor.LIZ.getClass();
                                    TalkRoomBusinessFullLinkMonitor.LJII(1);
                                    Iterator<C0CLD> it4 = rtcManager.i.iterator();
                                    while (it4.hasNext()) {
                                        it4.next().LJIIJJI(1);
                                    }
                                    break;
                                case 8:
                                    InteractLinkFullLinkMonitor.LJJII();
                                    TalkRoomBusinessFullLinkMonitor.LIZ.getClass();
                                    TalkRoomBusinessFullLinkMonitor.LJII(2);
                                    Iterator<C0CLD> it5 = rtcManager.i.iterator();
                                    while (it5.hasNext()) {
                                        it5.next().LJIIJJI(2);
                                    }
                                    break;
                                case 9:
                                    TalkRoomBusinessFullLinkMonitor.LIZ.getClass();
                                    TalkRoomBusinessFullLinkMonitor.LJII(3);
                                    Iterator<C0CLD> it6 = rtcManager.i.iterator();
                                    while (it6.hasNext()) {
                                        it6.next().LJIIJJI(3);
                                    }
                                    break;
                            }
                            return;
                        }
                        InteractLinkFullLinkMonitor.LJJIII();
                        TalkRoomBusinessFullLinkMonitor.LIZ.getClass();
                        TalkRoomBusinessFullLinkMonitor.LJII(3);
                        Iterator<C0CLD> it7 = rtcManager.i.iterator();
                        while (it7.hasNext()) {
                            it7.next().LIZ(3);
                        }
                    }
                });
            }
        };
        ILiveStream.ILiveStreamErrorListener iLiveStreamErrorListener = new ILiveStream.ILiveStreamErrorListener() { // from class: X.0CKc
            @Override // com.ss.avframework.livestreamv2.ILiveStream.ILiveStreamErrorListener
            public final void onError(final int i, final int i2, final Exception exc) {
                final RtcManager rtcManager = this.a;
                rtcManager.n.post(new Runnable() { // from class: X.0CKZ
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        int i3 = i;
                        String message = null;
                        if (i3 != 2) {
                            if (i3 == 3) {
                                Set<Long> set = InteractLinkFullLinkMonitor.LIZ;
                                int i4 = i2;
                                Exception exc2 = exc;
                                if (exc2 != null) {
                                    message = exc2.getMessage();
                                }
                                InteractLinkFullLinkMonitor.LJJJJL(i4, message);
                                Iterator<C0CLD> it = rtcManager.i.iterator();
                                while (it.hasNext()) {
                                    it.next().LJIIJJI(4);
                                }
                                return;
                            }
                            return;
                        }
                        int i5 = i2;
                        Exception exc3 = exc;
                        if (exc3 != null) {
                            message = exc3.getMessage();
                        }
                        InteractLinkFullLinkMonitor.LJJJLZIJ(i5, message);
                        Iterator<C0CLD> it2 = rtcManager.i.iterator();
                        while (it2.hasNext()) {
                            it2.next().LIZ(5);
                        }
                    }
                });
            }
        };
        if (((Boolean) C0Q6W.Z1.getValue(null, C0Q6W.LIZ[387])).booleanValue()) {
            if (interfaceC316240CLb != null) {
                InterfaceC639450Ovs liveStream = interfaceC316240CLb.getLiveStream();
                if (liveStream != null) {
                    liveStream.J(iLiveStreamInfoListener);
                }
                InterfaceC639450Ovs liveStream2 = interfaceC316240CLb.getLiveStream();
                if (liveStream2 != null) {
                    liveStream2.u(iLiveStreamErrorListener);
                    return;
                }
                return;
            }
            return;
        }
        if (interfaceC316240CLb == null) {
            return;
        }
        InterfaceC639450Ovs liveStream3 = interfaceC316240CLb.getLiveStream();
        if (liveStream3 != null) {
            liveStream3.setInfoListener(iLiveStreamInfoListener);
        }
        InterfaceC639450Ovs liveStream4 = interfaceC316240CLb.getLiveStream();
        if (liveStream4 == null) {
            return;
        }
        liveStream4.setErrorListener(iLiveStreamErrorListener);
    }

    @Override // X.InterfaceC313450CAi
    public final void LLFFF(boolean z) throws JSONException {
        if (this.L != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("#PublicStreamMix# recoverMixer lastLiveCoreMixStatus = ");
            sb.append(this.M);
            sb.append(", invalidSei = ");
            sb.append(z);
            sb.append(", stackTrace = ");
            sb.append(Log.getStackTraceString(new Throwable()));
            ALogger.w("link_room_fight", StringBuilderCache.release(sb));
            IInputVideoStream iInputVideoStream = this.L;
            if (iInputVideoStream != null) {
                iInputVideoStream.release();
            }
            this.L = null;
            if (Intrinsics.areEqual(this.M, Boolean.FALSE)) {
                this.f.LIZ(false);
            }
            if (z) {
                LJJIJ();
                LIZLLL();
            }
        }
    }

    @Override // X.C0CBI
    public final void LJJLIIIIJ(String str) {
        C0CL3 c0cl3;
        LiveCore.Builder builderLIZIZ;
        InterfaceC912590ZkM featureManager;
        LiveCore.Builder builderLIZIZ2;
        Set<Long> set = InteractLinkFullLinkMonitor.LIZ;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("live_core_ext_info", str);
        C0CKT.LJIJJ(LinkMonitorData.UpdateLiveCoreExtInfo, jSONObject, 0, null, false, 28);
        if (str != null && str.length() > 0) {
            Integer numValueOf = null;
            if (1 != 0) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("updateLiveCoreExtInfo ");
                sb.append(str);
                ALogger.w("RtcManager", StringBuilderCache.release(sb));
                HashMap map = new HashMap();
                map.put("ext_info", str);
                C0CB7.LJLJJL("livecore_update_ext_info", map);
                if (EffectHelperKt.perfToolHelper().checkDebug()) {
                    EffectHelperKt.perfToolHelper().setPerfToolsNormalData("data_chatroom_livecore_extra", str);
                }
                C0CL3 c0cl32 = this.f;
                if (c0cl32 != null && (builderLIZIZ2 = c0cl32.LIZIZ()) != null) {
                    numValueOf = Integer.valueOf(builderLIZIZ2.getAudioBitrate());
                }
                Client client = this.e;
                if (client != null) {
                    client.updateSdkParams(str);
                }
                C0CL3 c0cl33 = this.f;
                if (c0cl33 != null) {
                    if (C0CL3.LIZJ()) {
                        InterfaceC639450Ovs interfaceC639450Ovs = c0cl33.LIZ;
                        if (interfaceC639450Ovs != null) {
                            interfaceC639450Ovs.A(str);
                        }
                    } else {
                        LiveCore liveCore = c0cl33.LIZIZ;
                        if (liveCore != null) {
                            liveCore.updateSdkParams(str);
                        }
                    }
                }
                IFeatureService iFeatureService = (IFeatureService) ServiceManager.getService(IFeatureService.class);
                if (iFeatureService != null && (featureManager = iFeatureService.getFeatureManager()) != null) {
                    featureManager.LJIILL("is_strategy_support_scene", Boolean.FALSE, FeatureType.MONITOR);
                }
                this.H.LIZ(this.e, this.f);
                if (numValueOf != null && (c0cl3 = this.f) != null && (builderLIZIZ = c0cl3.LIZIZ()) != null) {
                    if (numValueOf.intValue() != builderLIZIZ.getAudioBitrate()) {
                        this.I = numValueOf;
                    }
                }
            }
        }
    }

    @Override // X.InterfaceC313450CAi
    public final int LJJJLL(View view, String publicStreamId) {
        Intrinsics.checkNotNullParameter(publicStreamId, "publicStreamId");
        Intrinsics.checkNotNullParameter(view, "view");
        VideoCanvas videoCanvas = new VideoCanvas();
        videoCanvas.renderView = view;
        videoCanvas.renderMode = 2;
        Client client = this.e;
        if (client != null) {
            return client.LLILII(publicStreamId, videoCanvas);
        }
        return -1;
    }

    @Override // X.C0CBI
    public final void LJJLIIIJJI(String interactId, boolean z) {
        Intrinsics.checkNotNullParameter(interactId, "interactId");
        Client client = this.e;
        if (client != null) {
            client.LJJLIIIJJI(interactId, z);
        }
        if (z) {
            this.G.add(interactId);
        } else {
            this.G.remove(interactId);
        }
    }

    @Override // X.C0CBI
    public final void LJZL(boolean z, String reason) {
        C0CL3 c0cl3;
        Intrinsics.checkNotNullParameter(reason, "reason");
        if (!this.d && (c0cl3 = this.f) != null) {
            c0cl3.LJFF(reason, !z);
        }
    }

    @Override // X.C0CBI
    public final void LLILLJJLI(boolean z, String reason) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        Client client = this.e;
        if (client != null) {
            client.LLILLJJLI(z, reason);
        }
        C0CB7.LJJLJ(this.b, z, reason);
    }

    @Override // X.C0CBI
    public final void LJJII(int i, String source) {
        Intrinsics.checkNotNullParameter(source, "source");
        RtcAudioScene rtcAudioSceneLIZ = C0CL7.LIZ(i);
        Client client = this.e;
        if (client != null) {
            client.LJIIJJI(rtcAudioSceneLIZ.getValue());
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updateAudioScene, scene = ");
        sb.append(i);
        sb.append(", audioScene = ");
        sb.append(rtcAudioSceneLIZ.getValue());
        sb.append(", sourceFrom = ");
        sb.append(source);
        ALogger.i("RtcManager", StringBuilderCache.release(sb));
    }

    @Override // X.C0CBI
    public final void LJJIJL(int i, String source) {
        Intrinsics.checkNotNullParameter(source, "source");
        Client client = this.e;
        if (client != null) {
            client.setAudioScenario(i);
        }
        if (Intrinsics.areEqual(source, "currentUserSingerChanged")) {
            if (i == 4) {
                Client client2 = this.e;
                if (client2 != null) {
                    client2.LJIIJJI(RtcAudioScene.REAL_TIME_CHORUS.getValue());
                    return;
                }
                return;
            }
            Client client3 = this.e;
            if (client3 == null) {
                return;
            }
            client3.LJIIJJI(RtcAudioScene.NORMAL.getValue());
        }
    }

    @Override // X.C0CBI
    public final void LJJLIIIJ(String reason, boolean z) {
        int i;
        C0CL3 c0cl3;
        Intrinsics.checkNotNullParameter(reason, "reason");
        Client client = this.e;
        if (client != null) {
            client.LLIIJI(z, reason);
        }
        boolean z2 = true;
        if (z) {
            i = 1;
        } else {
            i = 2;
        }
        Iterator<C0CLD> it = this.i.iterator();
        while (it.hasNext()) {
            it.next().LJI(i);
        }
        if ((!this.d || (C309430Bxq.LJJIJL() && C0Q6W.LJJIIZI())) && (c0cl3 = this.f) != null) {
            if (z) {
                z2 = false;
            }
            c0cl3.LJFF(reason, z2);
        }
        InteractLinkFullLinkMonitor.LJJLIIIJ(z, reason);
        C0CB7.LJLIIIL(this.b, z, reason);
    }

    @Override // X.C0CBI
    public final void LJJI(C0CLP rtcManagerData, InterfaceC641520OzD interfaceC641520OzD) {
        InterfaceC639450Ovs liveStream;
        InterfaceC639450Ovs liveStream2;
        InterfaceC316240CLb interfaceC316240CLb;
        Intrinsics.checkNotNullParameter(rtcManagerData, "rtcManagerData");
        this.e = rtcManagerData.LIZ;
        C0CL3 c0cl3 = this.f;
        c0cl3.LIZIZ = rtcManagerData.LIZLLL;
        Object obj = rtcManagerData.LJFF;
        boolean z = obj instanceof InterfaceC316240CLb;
        C641020OyP config = null;
        if (z && obj != null) {
            if (z && (interfaceC316240CLb = (InterfaceC316240CLb) obj) != null) {
                liveStream2 = interfaceC316240CLb.getLiveStream();
            } else {
                liveStream2 = null;
            }
            c0cl3.LIZ = liveStream2;
        } else {
            InterfaceC316240CLb interfaceC316240CLb2 = this.B;
            if (interfaceC316240CLb2 != null) {
                liveStream = interfaceC316240CLb2.getLiveStream();
            } else {
                liveStream = null;
            }
            c0cl3.LIZ = liveStream;
        }
        this.D = new LinkedHashMap();
        for (Map.Entry<String, Object> entry : rtcManagerData.LIZJ.entrySet()) {
            this.D.put(entry.getKey(), new C0CLT(0, 0, entry.getValue()));
        }
        this.p = rtcManagerData.LIZIZ;
        Client client = this.e;
        if (client != null) {
            client.LLJZ(this.A);
        }
        if (this.d) {
            Client client2 = this.e;
            if (client2 != null) {
                config = client2.getConfig();
            }
            if ((config instanceof C641020OyP) && config != null) {
                config.LJJJLL = interfaceC641520OzD;
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GuestLink setClient ");
        sb.append(this.D);
        ALogger.e("RtcManager", StringBuilderCache.release(sb));
        LJIILL();
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x00c5  */
    @Override // X.InterfaceC313450CAi
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.ss.avframework.opengl.RenderVideoSink l(java.lang.String r6, final boolean r7) {
        /*
            r5 = this;
            java.lang.String r0 = "publicStreamId"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            X.0CL3 r1 = r5.f
            r1.getClass()
            boolean r0 = X.C0CL3.LIZJ()
            r2 = 0
            r4 = 0
            if (r0 == 0) goto Lbb
            X.0Ovs r0 = r1.LIZ
            if (r0 == 0) goto Lc5
            com.ss.avframework.opengl.RenderVideoSink r3 = r0.LLD(r6)
        L1a:
            if (r7 == 0) goto L94
            X.0CL3 r1 = r5.f
            r1.getClass()
            boolean r0 = X.C0CL3.LIZJ()
            if (r0 == 0) goto Lb1
            X.0Ovs r0 = r1.LIZ
            if (r0 == 0) goto L2f
            com.ss.avframework.livestreamv2.IInputVideoStream r2 = r0.createInputVideoStream()
        L2f:
            r5.L = r2
            com.ss.avframework.mixer.VideoMixer$VideoMixerDescription r1 = com.ss.avframework.mixer.VideoMixer.VideoMixerDescription.RIGHT_HALF()
            r0 = -1110651699(0xffffffffbdcccccd, float:-0.1)
            r1.setTop(r0)
            r0 = 10
            r1.setzOrder(r0)
            r2 = 1
            r1.setVisibility(r2)
            r1.setEnableAlphaMode(r4)
            r1.setMode(r2)
            com.ss.avframework.livestreamv2.IInputVideoStream r0 = r5.L
            if (r0 == 0) goto L51
            r0.setMixerDescription(r1)
        L51:
            com.ss.avframework.livestreamv2.IInputVideoStream r0 = r5.L
            if (r0 == 0) goto L58
            r0.start()
        L58:
            X.0CL3 r0 = r5.f
            boolean r0 = r0.LIZLLL()
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            r5.M = r0
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "#PublicStreamMix# try enableMixer lastLiveCoreMixStatus = "
            r1.append(r0)
            java.lang.Boolean r0 = r5.M
            r1.append(r0)
            java.lang.String r0 = ", liveStream = "
            r1.append(r0)
            X.0CL3 r0 = r5.f
            r1.append(r0)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r0 = "link_room_fight"
            com.bytedance.android.live.core.log.ALogger.w(r0, r1)
            java.lang.Boolean r1 = r5.M
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L94
            X.0CL3 r0 = r5.f
            r0.LIZ(r2)
        L94:
            X.0OxB r2 = new X.0OxB
            r2.<init>()
            com.bytedance.android.livelinksdk.Client r1 = r5.e
            if (r1 == 0) goto La2
            com.ss.bytertc.engine.data.VideoPixelFormat r0 = com.ss.bytertc.engine.data.VideoPixelFormat.I420
            r1.LLJILLL(r6, r2, r0)
        La2:
            if (r3 == 0) goto Lb0
            com.ss.avframework.mixer.VideoMixer$VideoMixerDescription r1 = com.ss.avframework.mixer.VideoMixer.VideoMixerDescription.RIGHT_HALF()
            r0 = 100
            r1.setzOrder(r0)
            r3.updateDescription(r1)
        Lb0:
            return r3
        Lb1:
            com.ss.avframework.livestreamv2.core.LiveCore r0 = r1.LIZIZ
            if (r0 == 0) goto L2f
            com.ss.avframework.livestreamv2.IInputVideoStream r2 = r0.createInputVideoStream()
            goto L2f
        Lbb:
            com.ss.avframework.livestreamv2.core.LiveCore r0 = r1.LIZIZ
            if (r0 == 0) goto Lc5
            com.ss.avframework.opengl.RenderVideoSink r3 = r0.createRenderVideoSink(r6, r4, r4)
            goto L1a
        Lc5:
            r3 = r2
            goto L1a
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.liveinteract.plantform.core.RtcManager.l(java.lang.String, boolean):com.ss.avframework.opengl.RenderVideoSink");
    }

    @Override // X.InterfaceC316300CLh
    public final void LJJZ(Client client, final int i, final long j, final Exception exc) {
        this.n.post(new Runnable() { // from class: X.0CJM
            public CallbackRunnable _d_p;

            /* JADX WARN: Removed duplicated region for block: B:60:0x0133  */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void run() throws org.json.JSONException {
                /*
                    Method dump skipped, instructions count: 376
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C0CJM.run():void");
            }
        });
    }

    @Override // X.InterfaceC316300CLh
    public final void LJJLJLI(Client client, final int i, final long j, final Object... params) {
        Intrinsics.checkNotNullParameter(params, "params");
        this.n.post(new Runnable() { // from class: X.0CKz
            public CallbackRunnable _d_p;

            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.lang.Runnable
            public final void run() throws JSONException {
                String str;
                String str2;
                String str3;
                String string;
                int iIntValue;
                int iIntValue2;
                String str4;
                String str5;
                int iIntValue3;
                int iIntValue4;
                C0CL8 c0cl8;
                String str6;
                String str7;
                int i2 = i;
                if (i2 == 1) {
                    C0CL8 c0cl82 = this.g;
                    if (c0cl82 != null) {
                        c0cl82.LJIILLIIL(j);
                        return;
                    }
                    return;
                }
                if (i2 == 2) {
                    C0CL8 c0cl83 = this.g;
                    if (c0cl83 != null) {
                        long j2 = j;
                        Intrinsics.checkNotNull(params[0], "null cannot be cast to non-null type kotlin.Int");
                        c0cl83.onPushStreamQuality(j2, ((Integer) r0).intValue());
                        return;
                    }
                    return;
                }
                if (i2 == 19) {
                    Object[] objArr = params;
                    Object obj = objArr[0];
                    if (!(obj instanceof String) || (str = (String) obj) == null) {
                        return;
                    }
                    RtcManager rtcManager = this;
                    Object obj2 = objArr[1];
                    Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type kotlin.Int");
                    int iIntValue5 = ((Integer) obj2).intValue();
                    Object obj3 = objArr[2];
                    Intrinsics.checkNotNull(obj3, "null cannot be cast to non-null type kotlin.Int");
                    int iIntValue6 = ((Integer) obj3).intValue();
                    C0CL8 c0cl84 = rtcManager.g;
                    if (c0cl84 != null) {
                        c0cl84.LJJIZ(str, iIntValue5, iIntValue6);
                        return;
                    }
                    return;
                }
                if (i2 == 105) {
                    Iterator<C0CLD> it = this.i.iterator();
                    while (it.hasNext()) {
                        it.next().LJIIIZ(1);
                    }
                    return;
                }
                if (i2 == 202) {
                    InterfaceC316470CLy interfaceC316470CLy = this.h;
                    if (interfaceC316470CLy != null) {
                        Object obj4 = params[0];
                        Intrinsics.checkNotNull(obj4, "null cannot be cast to non-null type kotlin.String");
                        Object obj5 = params[1];
                        Intrinsics.checkNotNull(obj5, "null cannot be cast to non-null type kotlin.String");
                        interfaceC316470CLy.LIZ((String) obj4, (String) obj5);
                        return;
                    }
                    return;
                }
                if (i2 == 204) {
                    InterfaceC316470CLy interfaceC316470CLy2 = this.h;
                    if (interfaceC316470CLy2 != null) {
                        Object obj6 = params[0];
                        Intrinsics.checkNotNull(obj6, "null cannot be cast to non-null type kotlin.String");
                        Object obj7 = params[1];
                        Intrinsics.checkNotNull(obj7, "null cannot be cast to non-null type kotlin.String");
                        interfaceC316470CLy2.LLLI((String) obj6, (String) obj7);
                        return;
                    }
                    return;
                }
                switch (i2) {
                    case 4:
                        InteractLinkFullLinkMonitor.LJJJLL(System.currentTimeMillis() - this.u);
                        RtcManager rtcManager2 = this;
                        C0CB7.LJLI(rtcManager2.b, rtcManager2.u);
                        Disposable disposable = this.l;
                        if (disposable != null) {
                            disposable.dispose();
                        }
                        RtcManager rtcManager3 = this;
                        if (rtcManager3.f5931t || rtcManager3.e == null) {
                            ALogger.w("ttlive_multi_advance_link", "rtc start succeed when engine is stopping or stopped,ignore");
                            break;
                        } else {
                            rtcManager3.LJJJJ(true);
                            if (!C668970Q5s.LJII()) {
                                InteractLinkFullLinkMonitor.LJJIIJ(InteractLinkFullLinkMonitor.LinkSource.UNKNOWN, "null", 0L, false);
                                C0CL8 c0cl85 = this.g;
                                if (c0cl85 != null) {
                                    c0cl85.LJFF();
                                }
                                RtcManager rtcManager4 = this;
                                Iterator<C0CLD> it2 = rtcManager4.i.iterator();
                                while (it2.hasNext()) {
                                    it2.next().LJ(rtcManager4.b.getInteractId());
                                }
                            } else {
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("rtc join channel success isAdvanceStart ");
                                sb.append(this.o);
                                ALogger.i("ttlive_multi_advance_link", StringBuilderCache.release(sb));
                                if (!this.o) {
                                    InteractLinkFullLinkMonitor.LJJIIJ(InteractLinkFullLinkMonitor.LinkSource.UNKNOWN, "null", 0L, false);
                                    C0CL8 c0cl86 = this.g;
                                    if (c0cl86 != null) {
                                        c0cl86.LJFF();
                                    }
                                    RtcManager rtcManager5 = this;
                                    Iterator<C0CLD> it3 = rtcManager5.i.iterator();
                                    while (it3.hasNext()) {
                                        it3.next().LJ(rtcManager5.b.getInteractId());
                                    }
                                } else {
                                    InteractLinkFullLinkMonitor.LJJI();
                                    if (C0C7H.LJIIJ().LJIIL()) {
                                        this.LJLI();
                                    } else {
                                        ALogger.w("ttlive_multi_advance_link", "wait server finish join");
                                    }
                                }
                            }
                            this.LJL();
                            break;
                        }
                    case 5:
                        Client client2 = this.e;
                        if (client2 != null) {
                            client2.LLJZ(null);
                        }
                        RtcManager rtcManager6 = this;
                        rtcManager6.e = null;
                        rtcManager6.p = false;
                        rtcManager6.f5931t = false;
                        InteractLinkFullLinkMonitor.LJJLIIIIJ(System.currentTimeMillis() - rtcManager6.y);
                        RtcManager rtcManager7 = this;
                        C0CB7.LJJLIIIJLJLI(rtcManager7.b, rtcManager7.y);
                        RtcManager rtcManager8 = this;
                        rtcManager8.y = 0L;
                        rtcManager8.o = false;
                        rtcManager8.q = false;
                        Disposable disposable2 = rtcManager8.f5930m;
                        if (disposable2 != null) {
                            disposable2.dispose();
                        }
                        Iterator<C0CLD> it4 = this.i.iterator();
                        while (it4.hasNext()) {
                            it4.next().LJIIL();
                        }
                        C0CL8 c0cl87 = this.g;
                        if (c0cl87 != null) {
                            c0cl87.LJJJJ();
                            break;
                        }
                        break;
                    case 6:
                        C0CL8 c0cl88 = this.g;
                        if (c0cl88 != null) {
                            Object obj8 = params[0];
                            Intrinsics.checkNotNull(obj8, "null cannot be cast to non-null type kotlin.String");
                            c0cl88.LLLILZJ((String) obj8);
                            break;
                        }
                        break;
                    case 7:
                        Object obj9 = params[0];
                        if (obj9 != null) {
                            RtcManager rtcManager9 = this;
                            rtcManager9.x.put(obj9.toString(), Long.valueOf(System.currentTimeMillis()));
                            C0CB7.LJLIL(rtcManager9.b, obj9.toString());
                            InteractLinkFullLinkMonitor.LJJJ(obj9.toString());
                        }
                        C0CL8 c0cl89 = this.g;
                        if (c0cl89 != null) {
                            Object obj10 = params[0];
                            Intrinsics.checkNotNull(obj10, "null cannot be cast to non-null type kotlin.String");
                            c0cl89.onUserJoined((String) obj10);
                        }
                        Object obj11 = params[0];
                        if ((obj11 instanceof String) && (str2 = (String) obj11) != null) {
                            RtcManager rtcManager10 = this;
                            if (C0Q6W.LJJJJIZL() && !Intrinsics.areEqual(str2, C0C58.LJIIL().LJFF)) {
                                rtcManager10.LLLLLLZZ(str2, false, "rts unmute when user join", false);
                                rtcManager10.LJJLIIIJJI(str2, false);
                            }
                            Iterator<C0CLD> it5 = rtcManager10.i.iterator();
                            while (it5.hasNext()) {
                                it5.next().LJII(str2);
                            }
                            break;
                        }
                        break;
                    case 8:
                        Object obj12 = params[0];
                        if (obj12 != null) {
                            RtcManager rtcManager11 = this;
                            C0CB7.LJLILLLLZI(rtcManager11.b, obj12.toString());
                            String string2 = obj12.toString();
                            Long l = (Long) ((LinkedHashMap) rtcManager11.x).get(obj12.toString());
                            InteractLinkFullLinkMonitor.LJJJI(System.currentTimeMillis() - (l != null ? l.longValue() : Long.MAX_VALUE), string2);
                        }
                        Map<String, C0CLT> map = this.D;
                        Object obj13 = params[0];
                        Intrinsics.checkNotNull(obj13, "null cannot be cast to non-null type kotlin.String");
                        map.remove(obj13);
                        Map<String, C0CLT> map2 = this.E;
                        Object obj14 = params[0];
                        Intrinsics.checkNotNull(obj14, "null cannot be cast to non-null type kotlin.String");
                        map2.remove(obj14);
                        C0CL8 c0cl810 = this.g;
                        if (c0cl810 != null) {
                            Object obj15 = params[0];
                            Intrinsics.checkNotNull(obj15, "null cannot be cast to non-null type kotlin.String");
                            c0cl810.LJJIL((String) obj15, j);
                        }
                        HashSet<String> hashSet = this.F;
                        Object obj16 = params[0];
                        Intrinsics.checkNotNull(obj16, "null cannot be cast to non-null type kotlin.String");
                        hashSet.remove(obj16);
                        HashSet<String> hashSet2 = this.G;
                        Object obj17 = params[0];
                        Intrinsics.checkNotNull(obj17, "null cannot be cast to non-null type kotlin.String");
                        hashSet2.remove(obj17);
                        Object obj18 = params[0];
                        if ((obj18 instanceof String) && (str3 = (String) obj18) != null) {
                            Iterator<C0CLD> it6 = this.i.iterator();
                            while (it6.hasNext()) {
                                it6.next().LJIIJ(str3);
                            }
                            break;
                        }
                        break;
                    case 9:
                        C0CL8 c0cl811 = this.g;
                        if (c0cl811 != null) {
                            Object[] objArr2 = params;
                            Object obj19 = objArr2[0];
                            String[] strArr = obj19 instanceof String[] ? (String[]) obj19 : null;
                            Object obj20 = objArr2[1];
                            boolean[] zArr = obj20 instanceof boolean[] ? (boolean[]) obj20 : null;
                            Object obj21 = objArr2[2];
                            c0cl811.LJIIJJI(strArr, zArr, obj21 instanceof int[] ? (int[]) obj21 : null);
                        }
                        Object[] objArr3 = params;
                        Object obj22 = objArr3[0];
                        String[] strArr2 = obj22 instanceof String[] ? (String[]) obj22 : null;
                        Object obj23 = objArr3[1];
                        boolean[] zArr2 = obj23 instanceof boolean[] ? (boolean[]) obj23 : null;
                        RtcManager rtcManager12 = this;
                        if (strArr2 != null && zArr2 != null) {
                            Iterator<C0CLD> it7 = rtcManager12.i.iterator();
                            while (it7.hasNext()) {
                                it7.next().onTalkStateUpdated(strArr2, zArr2);
                            }
                            break;
                        }
                        break;
                    case 10:
                        Object obj24 = params[0];
                        if (obj24 != null && (string = obj24.toString()) != null) {
                            RtcManager rtcManager13 = this;
                            InteractLinkFullLinkMonitor.LJJIJL(string);
                            C0CB7.LJJLIIJ(rtcManager13.u, rtcManager13.b, string);
                            C0CKR.LJJIZ(rtcManager13.u, rtcManager13.b, string);
                            rtcManager13.u = 0L;
                            C0CL8 c0cl812 = rtcManager13.g;
                            if (c0cl812 != null) {
                                c0cl812.onFirstRemoteAudioFrame(string);
                                break;
                            }
                        }
                        break;
                    case 11:
                        Object[] objArr4 = params;
                        Object obj25 = objArr4[0];
                        if (obj25 != null) {
                            RtcManager rtcManager14 = this;
                            Object obj26 = objArr4[1];
                            if (obj26 instanceof SurfaceView) {
                                str5 = "SurfaceView";
                            } else if (obj26 instanceof TextureView) {
                                str5 = "TextureView";
                            } else {
                                str5 = obj26 instanceof ILayerControl.ILayer ? "layer" : "null";
                            }
                            rtcManager14.w.put(obj25.toString(), Long.valueOf(System.currentTimeMillis()));
                            InteractLinkFullLinkMonitor.LJJIJLIJ(obj25.toString());
                            C0CB7.LJJLIL(obj25.toString(), rtcManager14.b, rtcManager14.u, str5);
                            rtcManager14.u = 0L;
                        }
                        Object[] objArr5 = params;
                        if (objArr5.length > 4) {
                            Object obj27 = objArr5[3];
                            Intrinsics.checkNotNull(obj27, "null cannot be cast to non-null type kotlin.Int");
                            iIntValue = ((Integer) obj27).intValue();
                            Object obj28 = params[4];
                            Intrinsics.checkNotNull(obj28, "null cannot be cast to non-null type kotlin.Int");
                            iIntValue2 = ((Integer) obj28).intValue();
                        } else {
                            iIntValue = 0;
                            iIntValue2 = 0;
                        }
                        Object[] objArr6 = params;
                        Object obj29 = objArr6[1];
                        if (obj29 instanceof SurfaceView) {
                            Map<String, C0CLT> map3 = this.D;
                            Object obj30 = objArr6[0];
                            Intrinsics.checkNotNull(obj30, "null cannot be cast to non-null type kotlin.String");
                            Object obj31 = params[1];
                            Intrinsics.checkNotNull(obj31, "null cannot be cast to non-null type android.view.SurfaceView");
                            map3.put(obj30, new C0CLT(iIntValue, iIntValue2, obj31));
                            Map<String, C0CLT> map4 = this.E;
                            Object obj32 = params[0];
                            Intrinsics.checkNotNull(obj32, "null cannot be cast to non-null type kotlin.String");
                            Object obj33 = params[1];
                            Intrinsics.checkNotNull(obj33, "null cannot be cast to non-null type android.view.SurfaceView");
                            map4.put(obj32, new C0CLT(iIntValue, iIntValue2, obj33));
                            if (C668970Q5s.LJII()) {
                                RtcManager rtcManager15 = this;
                                if (!rtcManager15.o) {
                                    C0CL8 c0cl813 = rtcManager15.g;
                                    if (c0cl813 != null) {
                                        Object[] objArr7 = params;
                                        Object obj34 = objArr7[0];
                                        String str8 = obj34 instanceof String ? (String) obj34 : null;
                                        Object obj35 = objArr7[1];
                                        c0cl813.LJIJJ(str8, obj35 instanceof SurfaceView ? (SurfaceView) obj35 : null, iIntValue, iIntValue2);
                                    }
                                    C0CMF c0cmf = this.j;
                                    if (c0cmf != null) {
                                        c0cmf.onFirstRemoteVideoSend();
                                    }
                                }
                            } else {
                                C0CL8 c0cl814 = this.g;
                                if (c0cl814 != null) {
                                    Object[] objArr8 = params;
                                    Object obj36 = objArr8[0];
                                    String str9 = obj36 instanceof String ? (String) obj36 : null;
                                    Object obj37 = objArr8[1];
                                    c0cl814.LJIJJ(str9, obj37 instanceof SurfaceView ? (SurfaceView) obj37 : null, iIntValue, iIntValue2);
                                }
                                C0CMF c0cmf2 = this.j;
                                if (c0cmf2 != null) {
                                    c0cmf2.onFirstRemoteVideoSend();
                                }
                            }
                            Object[] objArr9 = params;
                            Object obj38 = objArr9[0];
                            String str10 = obj38 instanceof String ? (String) obj38 : null;
                            Object obj39 = objArr9[1];
                            View view = obj39 instanceof SurfaceView ? (View) obj39 : null;
                            RtcManager rtcManager16 = this;
                            if (str10 != null && view != null) {
                                Iterator<C0CLD> it8 = rtcManager16.i.iterator();
                                while (it8.hasNext()) {
                                    it8.next().LIZIZ(view, str10);
                                }
                                break;
                            }
                        } else if (obj29 instanceof TextureView) {
                            Map<String, C0CLT> map5 = this.D;
                            Object obj40 = objArr6[0];
                            Intrinsics.checkNotNull(obj40, "null cannot be cast to non-null type kotlin.String");
                            Object obj41 = params[1];
                            Intrinsics.checkNotNull(obj41, "null cannot be cast to non-null type android.view.TextureView");
                            map5.put(obj40, new C0CLT(iIntValue, iIntValue2, obj41));
                            Map<String, C0CLT> map6 = this.E;
                            Object obj42 = params[0];
                            Intrinsics.checkNotNull(obj42, "null cannot be cast to non-null type kotlin.String");
                            Object obj43 = params[1];
                            Intrinsics.checkNotNull(obj43, "null cannot be cast to non-null type android.view.TextureView");
                            map6.put(obj42, new C0CLT(iIntValue, iIntValue2, obj43));
                            if (C668970Q5s.LJII()) {
                                RtcManager rtcManager17 = this;
                                if (!rtcManager17.o) {
                                    C0CL8 c0cl815 = rtcManager17.g;
                                    if (c0cl815 != null) {
                                        Object[] objArr10 = params;
                                        Object obj44 = objArr10[0];
                                        String str11 = obj44 instanceof String ? (String) obj44 : null;
                                        Object obj45 = objArr10[1];
                                        c0cl815.LJIJI(str11, obj45 instanceof TextureView ? (TextureView) obj45 : null, iIntValue, iIntValue2);
                                    }
                                    C0CMF c0cmf3 = this.j;
                                    if (c0cmf3 != null) {
                                        c0cmf3.onFirstRemoteVideoSend();
                                        break;
                                    }
                                }
                            } else {
                                C0CL8 c0cl816 = this.g;
                                if (c0cl816 != null) {
                                    Object[] objArr11 = params;
                                    Object obj46 = objArr11[0];
                                    String str12 = obj46 instanceof String ? (String) obj46 : null;
                                    Object obj47 = objArr11[1];
                                    c0cl816.LJIJI(str12, obj47 instanceof TextureView ? (TextureView) obj47 : null, iIntValue, iIntValue2);
                                }
                                C0CMF c0cmf4 = this.j;
                                if (c0cmf4 != null) {
                                    c0cmf4.onFirstRemoteVideoSend();
                                    break;
                                }
                            }
                        } else if (obj29 instanceof ILayerControl.ILayer) {
                            Map<String, C0CLT> map7 = this.D;
                            Object obj48 = objArr6[0];
                            Intrinsics.checkNotNull(obj48, "null cannot be cast to non-null type kotlin.String");
                            Object obj49 = params[1];
                            Intrinsics.checkNotNull(obj49, "null cannot be cast to non-null type com.ss.avframework.livestreamv2.core.ILayerControl.ILayer");
                            map7.put(obj48, new C0CLT(iIntValue, iIntValue2, obj49));
                            Map<String, C0CLT> map8 = this.E;
                            Object obj50 = params[0];
                            Intrinsics.checkNotNull(obj50, "null cannot be cast to non-null type kotlin.String");
                            Object obj51 = params[1];
                            Intrinsics.checkNotNull(obj51, "null cannot be cast to non-null type com.ss.avframework.livestreamv2.core.ILayerControl.ILayer");
                            map8.put(obj50, new C0CLT(iIntValue, iIntValue2, obj51));
                            if (C668970Q5s.LJII()) {
                                RtcManager rtcManager18 = this;
                                if (!rtcManager18.o) {
                                    C0CL8 c0cl817 = rtcManager18.g;
                                    if (c0cl817 != null) {
                                        Object[] objArr12 = params;
                                        Object obj52 = objArr12[0];
                                        String str13 = obj52 instanceof String ? (String) obj52 : null;
                                        Object obj53 = objArr12[1];
                                        c0cl817.LJZ(str13, obj53 instanceof ILayerControl.ILayer ? (ILayerControl.ILayer) obj53 : null, iIntValue, iIntValue2);
                                    }
                                    C0CMF c0cmf5 = this.j;
                                    if (c0cmf5 != null) {
                                        c0cmf5.onFirstRemoteVideoSend();
                                    }
                                }
                            } else {
                                C0CL8 c0cl818 = this.g;
                                if (c0cl818 != null) {
                                    Object[] objArr13 = params;
                                    Object obj54 = objArr13[0];
                                    String str14 = obj54 instanceof String ? (String) obj54 : null;
                                    Object obj55 = objArr13[1];
                                    c0cl818.LJZ(str14, obj55 instanceof ILayerControl.ILayer ? (ILayerControl.ILayer) obj55 : null, iIntValue, iIntValue2);
                                }
                                C0CMF c0cmf6 = this.j;
                                if (c0cmf6 != null) {
                                    c0cmf6.onFirstRemoteVideoSend();
                                }
                            }
                            CopyOnWriteArrayList<C0CLD> copyOnWriteArrayList = this.i;
                            Object[] objArr14 = params;
                            Iterator<C0CLD> it9 = copyOnWriteArrayList.iterator();
                            while (it9.hasNext()) {
                                C0CLD next = it9.next();
                                Object obj56 = objArr14[0];
                                if ((obj56 instanceof String) && (str4 = (String) obj56) != null) {
                                    next.onFirstRemoteVideoFrame(str4);
                                }
                            }
                            break;
                        }
                        break;
                    default:
                        switch (i2) {
                            case 14:
                                Object obj57 = params[0];
                                if (obj57 != null) {
                                    RtcManager rtcManager19 = this;
                                    rtcManager19.u = 0L;
                                    String string3 = obj57.toString();
                                    Long l2 = (Long) ((LinkedHashMap) rtcManager19.w).get(obj57.toString());
                                    InteractLinkFullLinkMonitor.LJJIL(System.currentTimeMillis() - (l2 != null ? l2.longValue() : Long.MAX_VALUE), string3);
                                }
                                Object[] objArr15 = params;
                                if (objArr15.length > 5) {
                                    Object obj58 = objArr15[4];
                                    Intrinsics.checkNotNull(obj58, "null cannot be cast to non-null type kotlin.Int");
                                    iIntValue3 = ((Integer) obj58).intValue();
                                    Object obj59 = params[5];
                                    Intrinsics.checkNotNull(obj59, "null cannot be cast to non-null type kotlin.Int");
                                    iIntValue4 = ((Integer) obj59).intValue();
                                } else {
                                    iIntValue3 = 0;
                                    iIntValue4 = 0;
                                }
                                Object[] objArr16 = params;
                                Object obj60 = objArr16[1];
                                if (obj60 instanceof SurfaceView) {
                                    C0CL8 c0cl819 = this.g;
                                    if (c0cl819 != null) {
                                        Object obj61 = objArr16[0];
                                        c0cl819.LJJIIZ(obj61 instanceof String ? (String) obj61 : null, (SurfaceView) obj60, iIntValue3, iIntValue4);
                                        break;
                                    }
                                } else if (obj60 instanceof TextureView) {
                                    C0CL8 c0cl820 = this.g;
                                    if (c0cl820 != null) {
                                        Object obj62 = objArr16[0];
                                        c0cl820.LJJIFFI(obj62 instanceof String ? (String) obj62 : null, (TextureView) obj60, iIntValue3, iIntValue4);
                                        break;
                                    }
                                } else if ((obj60 instanceof ILayerControl.ILayer) && (c0cl8 = this.g) != null) {
                                    Object obj63 = objArr16[0];
                                    c0cl8.LJJJ(obj63 instanceof String ? (String) obj63 : null, (ILayerControl.ILayer) obj60, iIntValue3, iIntValue4);
                                    break;
                                }
                                break;
                            case 15:
                                Object[] objArr17 = params;
                                Object obj64 = objArr17[0];
                                if ((obj64 instanceof String) && (str6 = (String) obj64) != null) {
                                    RtcManager rtcManager20 = this;
                                    C0C9E c0c9e = rtcManager20.b;
                                    Object obj65 = objArr17[1];
                                    C0CB7.LJJZZI(str6, c0c9e, obj65 instanceof Boolean ? (Boolean) obj65 : null);
                                    C0CL8 c0cl821 = rtcManager20.g;
                                    if (c0cl821 != null) {
                                        Object obj66 = objArr17[1];
                                        c0cl821.LJIIIIZZ(str6, obj66 instanceof Boolean ? (Boolean) obj66 : null);
                                    }
                                }
                                Object[] objArr18 = params;
                                Object obj67 = objArr18[0];
                                String str15 = obj67 instanceof String ? (String) obj67 : null;
                                Object obj68 = objArr18[1];
                                Boolean bool = obj68 instanceof Boolean ? (Boolean) obj68 : null;
                                RtcManager rtcManager21 = this;
                                if (str15 != null && bool != null) {
                                    boolean zBooleanValue = bool.booleanValue();
                                    Iterator<C0CLD> it10 = rtcManager21.i.iterator();
                                    while (it10.hasNext()) {
                                        it10.next().LJLLJ(str15, zBooleanValue);
                                    }
                                    break;
                                }
                                break;
                            case 16:
                                Object[] objArr19 = params;
                                Object obj69 = objArr19[0];
                                if ((obj69 instanceof String) && (str7 = (String) obj69) != null) {
                                    RtcManager rtcManager22 = this;
                                    C0C9E c0c9e2 = rtcManager22.b;
                                    Object obj70 = objArr19[1];
                                    C0CB7.LJJZ(str7, c0c9e2, obj70 instanceof Boolean ? (Boolean) obj70 : null);
                                    C0CL8 c0cl822 = rtcManager22.g;
                                    if (c0cl822 != null) {
                                        Object obj71 = objArr19[1];
                                        c0cl822.LJJ(str7, obj71 instanceof Boolean ? (Boolean) obj71 : null);
                                    }
                                }
                                Object[] objArr20 = params;
                                Object obj72 = objArr20[0];
                                String str16 = obj72 instanceof String ? (String) obj72 : null;
                                Object obj73 = objArr20[1];
                                Boolean bool2 = obj73 instanceof Boolean ? (Boolean) obj73 : null;
                                RtcManager rtcManager23 = this;
                                if (str16 != null && bool2 != null) {
                                    boolean zBooleanValue2 = bool2.booleanValue();
                                    Iterator<C0CLD> it11 = rtcManager23.i.iterator();
                                    while (it11.hasNext()) {
                                        it11.next().LJFF(str16, zBooleanValue2);
                                    }
                                    break;
                                }
                                break;
                            default:
                                switch (i2) {
                                    case 301:
                                        this.q = false;
                                        Object[] objArr21 = params;
                                        C0CKV.LIZLLL(objArr21[0], objArr21[1]);
                                        StringBuilder sb2 = StringBuilderCache.get();
                                        sb2.append("on cross room rtc info ");
                                        sb2.append(params[0]);
                                        sb2.append(' ');
                                        sb2.append(params[1]);
                                        ALogger.d("link_room_fight", StringBuilderCache.release(sb2));
                                        StringBuilder sb3 = StringBuilderCache.get();
                                        sb3.append("RtcManager rtc idle");
                                        sb3.append(params[0]);
                                        sb3.append(' ');
                                        sb3.append(params[1]);
                                        StringBuilderCache.release(sb3);
                                        break;
                                    case 302:
                                        RtcManager rtcManager24 = this;
                                        rtcManager24.q = true;
                                        Object[] objArr22 = params;
                                        InteractLinkFullLinkMonitor.LJJJJZ(System.currentTimeMillis() - rtcManager24.v, objArr22[0], objArr22[1]);
                                        Object[] objArr23 = params;
                                        C0CKV.LIZLLL(objArr23[0], objArr23[1]);
                                        StringBuilder sb4 = StringBuilderCache.get();
                                        sb4.append("on cross room rtc info ");
                                        sb4.append(params[0]);
                                        sb4.append(' ');
                                        sb4.append(params[1]);
                                        ALogger.d("link_room_fight", StringBuilderCache.release(sb4));
                                        StringBuilder sb5 = StringBuilderCache.get();
                                        sb5.append("RtcManager rtc success");
                                        sb5.append(params[0]);
                                        sb5.append(' ');
                                        sb5.append(params[1]);
                                        StringBuilderCache.release(sb5);
                                        break;
                                    case 303:
                                        RtcManager rtcManager25 = this;
                                        rtcManager25.q = false;
                                        rtcManager25.v = 0L;
                                        InteractLinkFullLinkMonitor.LJJJJLL(String.valueOf(params[0]), String.valueOf(params[1]));
                                        Object[] objArr24 = params;
                                        C0CKV.LIZLLL(objArr24[0], objArr24[1]);
                                        StringBuilder sb6 = StringBuilderCache.get();
                                        sb6.append("on cross room rtc info ");
                                        sb6.append(params[0]);
                                        sb6.append(' ');
                                        sb6.append(params[1]);
                                        ALogger.d("link_room_fight", StringBuilderCache.release(sb6));
                                        StringBuilder sb7 = StringBuilderCache.get();
                                        sb7.append("RtcManager rtc failed");
                                        sb7.append(params[0]);
                                        sb7.append(' ');
                                        sb7.append(params[1]);
                                        StringBuilderCache.release(sb7);
                                        break;
                                    default:
                                        switch (i2) {
                                            case 501:
                                                StringBuilder sb8 = StringBuilderCache.get();
                                                sb8.append("on push public stream result ");
                                                sb8.append(params[0]);
                                                sb8.append(' ');
                                                sb8.append(params[1]);
                                                ALogger.d("link_room_fight", StringBuilderCache.release(sb8));
                                                break;
                                            case 502:
                                                StringBuilder sb9 = StringBuilderCache.get();
                                                sb9.append("on play public stream result ");
                                                sb9.append(params[0]);
                                                sb9.append(' ');
                                                sb9.append(params[1]);
                                                ALogger.d("link_room_fight", StringBuilderCache.release(sb9));
                                                C0CL8 c0cl823 = this.g;
                                                if (c0cl823 != null) {
                                                    Object[] objArr25 = params;
                                                    Object obj74 = objArr25[0];
                                                    String str17 = obj74 instanceof String ? (String) obj74 : null;
                                                    Object obj75 = objArr25[1];
                                                    Intrinsics.checkNotNull(obj75, "null cannot be cast to non-null type kotlin.Int");
                                                    c0cl823.LLLJL(str17, ((Integer) obj75).intValue());
                                                    break;
                                                }
                                                break;
                                            case 503:
                                                C0CL8 c0cl824 = this.g;
                                                if (c0cl824 != null) {
                                                    Object[] objArr26 = params;
                                                    Object obj76 = objArr26[0];
                                                    String str18 = obj76 instanceof String ? (String) obj76 : null;
                                                    Object obj77 = objArr26[1];
                                                    ByteBuffer byteBuffer = obj77 instanceof ByteBuffer ? (ByteBuffer) obj77 : null;
                                                    Object obj78 = objArr26[2];
                                                    Intrinsics.checkNotNull(obj78, "null cannot be cast to non-null type kotlin.Int");
                                                    c0cl824.LJJJI(str18, byteBuffer, ((Integer) obj78).intValue());
                                                }
                                                CopyOnWriteArrayList<C0CLD> copyOnWriteArrayList2 = this.i;
                                                Object[] objArr27 = params;
                                                Iterator<C0CLD> it12 = copyOnWriteArrayList2.iterator();
                                                while (it12.hasNext()) {
                                                    C0CLD next2 = it12.next();
                                                    boolean z = objArr27[0] instanceof String;
                                                    Object obj79 = objArr27[1];
                                                    ByteBuffer byteBuffer2 = obj79 instanceof ByteBuffer ? (ByteBuffer) obj79 : null;
                                                    Object obj80 = objArr27[2];
                                                    Intrinsics.checkNotNull(obj80, "null cannot be cast to non-null type kotlin.Int");
                                                    next2.LIZJ(byteBuffer2, ((Integer) obj80).intValue());
                                                }
                                                break;
                                            case BuildConfig.VERSION_CODE /* 504 */:
                                                StringBuilder sb10 = StringBuilderCache.get();
                                                sb10.append("on push public stream first video frame decode ");
                                                sb10.append(params[0]);
                                                sb10.append(' ');
                                                sb10.append(params[1]);
                                                ALogger.d("link_room_fight", StringBuilderCache.release(sb10));
                                                C0CL8 c0cl825 = this.g;
                                                if (c0cl825 != null) {
                                                    Object[] objArr28 = params;
                                                    Object obj81 = objArr28[0];
                                                    String str19 = obj81 instanceof String ? (String) obj81 : null;
                                                    Object obj82 = objArr28[1];
                                                    c0cl825.LLLLLLZ(str19, obj82 instanceof VideoFrameInfo ? (VideoFrameInfo) obj82 : null);
                                                    break;
                                                }
                                                break;
                                            case 505:
                                                StringBuilder sb11 = StringBuilderCache.get();
                                                sb11.append("on push public stream first audio frame ");
                                                sb11.append(params[0]);
                                                ALogger.d("link_room_fight", StringBuilderCache.release(sb11));
                                                C0CL8 c0cl826 = this.g;
                                                if (c0cl826 != null) {
                                                    Object obj83 = params[0];
                                                    c0cl826.LLJLL(obj83 instanceof String ? (String) obj83 : null);
                                                    break;
                                                }
                                                break;
                                        }
                                }
                        }
                }
            }
        });
    }

    @Override // X.C0CBI
    public final void LLLLLLZZ(String interactId, boolean z, String reason, boolean z2) {
        Intrinsics.checkNotNullParameter(interactId, "interactId");
        Intrinsics.checkNotNullParameter(reason, "reason");
        Client client = this.e;
        if (client != null) {
            client.LJIIIZ(interactId, z, reason);
        }
        if (z2) {
            LIZLLL();
        }
        if (z) {
            this.F.add(interactId);
        } else {
            this.F.remove(interactId);
        }
    }

    public RtcManager(IRoom room, C0C9E dataHolder, InterfaceC316460CLx interfaceC316460CLx, boolean z) {
        Intrinsics.checkNotNullParameter(room, "room");
        Intrinsics.checkNotNullParameter(dataHolder, "dataHolder");
        this.a = room;
        this.b = dataHolder;
        this.c = interfaceC316460CLx;
        this.d = z;
        this.f = new C0CL3();
        this.i = new CopyOnWriteArrayList<>();
        CompositeDisposable compositeDisposable = new CompositeDisposable();
        this.k = compositeDisposable;
        TransmitHandler transmitHandler = new TransmitHandler();
        QmiHandler.setName2(transmitHandler, "RtcManager_<init>_rtcHandler");
        this.n = transmitHandler;
        this.s = new C316440CLv();
        this.w = new LinkedHashMap();
        this.x = new LinkedHashMap();
        Intrinsics.checkNotNull(this, "null cannot be cast to non-null type com.bytedance.android.livelinksdk.Client.Listener");
        this.A = (InterfaceC316300CLh) C02OF.LIZ(this);
        this.D = new LinkedHashMap();
        this.E = new LinkedHashMap();
        this.F = new HashSet<>();
        this.G = new HashSet<>();
        this.H = new C0CFT();
        PublishSubject<Unit> publishSubjectCreate = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate, "create(...)");
        this.f5929J = publishSubjectCreate;
        this.K = LazyKt__LazyJVMKt.lazy(new ALambdaS837S0100000_6(this, 109));
        Observable<Unit> observableDebounce = publishSubjectCreate.debounce(((Number) C0Q6W.LJZ.getValue(null, C0Q6W.LIZ[94])).longValue(), TimeUnit.MILLISECONDS);
        Intrinsics.checkNotNullExpressionValue(observableDebounce, "debounce(...)");
        RxUtilKt.LIZIZ(RxUtilKt.LJ(observableDebounce).subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS890S0100000_6(this, 267), 122), new AConsumerS94S0100000_6((Function1) AFLambdaS358S0000000_6.get$arr$(83), 122)), compositeDisposable);
    }

    @Override // X.InterfaceC313450CAi
    public final int LJJIJIL(String str, String str2, String str3, boolean z) throws JSONException {
        Config.MixStreamType mixStreamType;
        C641020OyP config;
        C641020OyP config2;
        C0CKV.LIZ.LJ(str, str2, str3);
        InteractLinkFullLinkMonitor.LJJJJLI(str, str2, str3);
        this.v = System.currentTimeMillis();
        if (str != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("#PublicStreamMix# trySwitchMixType, now mixType is ");
            Client client = this.e;
            Config.MixStreamType mixStreamType2 = null;
            if (client != null && (config2 = client.getConfig()) != null) {
                mixStreamType = config2.LJJIJIIJI;
            } else {
                mixStreamType = null;
            }
            sb.append(mixStreamType);
            sb.append(", purposeMcuClientMix = ");
            sb.append(z);
            ALogger.w("link_room_fight", StringBuilderCache.release(sb));
            if (z) {
                Client client2 = this.e;
                if (client2 != null && (config = client2.getConfig()) != null) {
                    mixStreamType2 = config.LJJIJIIJI;
                }
                this.r = mixStreamType2;
                ALogger.w("link_room_fight", "#PublicStreamMix# purpose to use mcu client mix, no need to switch to server mix.");
            } else {
                LJIJI();
            }
            List<C641940Ozt> listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf(new C641940Ozt(str, str3));
            Client client3 = this.e;
            if (client3 != null) {
                client3.LJIIIIZZ(str2);
            }
            Client client4 = this.e;
            if (client4 == null) {
                return -1;
            }
            return client4.LLJJJJ(listMutableListOf);
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("startForward error, roomId ");
        sb2.append(str);
        sb2.append(" localRtcInfo ");
        sb2.append(str2);
        sb2.append(" remoteRtcInfo ");
        sb2.append(str3);
        ALogger.e("link_room_fight", StringBuilderCache.release(sb2));
        return -1;
    }

    public static void LJLIL(RtcManager rtcManager, InterfaceC316240CLb interfaceC316240CLb, C0CL8 rtcListener, int i) {
        boolean z;
        LiveCore liveCore;
        InterfaceC639450Ovs liveStream;
        Client client;
        C0CCE value;
        C0C5M c0c5mLJJIII;
        Integer numValueOf;
        boolean z2 = false;
        if ((i & 4) != 0) {
            z = true;
        } else {
            z = false;
        }
        if ((i & 8) != 0) {
            z2 = true;
        }
        rtcManager.getClass();
        Intrinsics.checkNotNullParameter(rtcListener, "rtcListener");
        if (rtcManager.p) {
            ALogger.e("ttlive_interact", "rtc already start.");
            return;
        }
        rtcManager.LJLIIL(interfaceC316240CLb);
        InteractLinkFullLinkMonitor.LJJJJZI();
        if (TextUtils.isEmpty(rtcManager.b.getRtcInfo())) {
            C0CB7.LJL(-20L, rtcManager.b, "rtc_ext_info is empty");
            C0CKR.LJJJI(-20L, rtcManager.b, "rtc_ext_info is empty");
            InteractLinkFullLinkMonitor.LJJJLIIL(-12303, "rtc_ext_info is empty");
            C0CL8 c0cl8 = rtcManager.g;
            if (c0cl8 == null) {
                return;
            }
            c0cl8.LJII(-12303L, new IllegalStateException("rtc_ext_info is empty"));
            return;
        }
        ((LinkedHashMap) rtcManager.D).clear();
        ((LinkedHashMap) rtcManager.E).clear();
        C0CB7.LJJZZIII(rtcManager.b);
        C0CKR.LJJJ(rtcManager.b);
        Disposable disposable = rtcManager.l;
        if (disposable != null) {
            disposable.dispose();
        }
        if (C0Q6W.LJLLJ()) {
            Observable<Long> observableTimer = Observable.timer(C668970Q5s.LJJLIIIIJ(), TimeUnit.SECONDS);
            C1637570sbg c1637570sbg = RxUtil.LIZ;
            rtcManager.l = observableTimer.compose(new C945080aal()).subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS890S0100000_6(rtcManager, 268), 122));
        }
        rtcManager.u = System.currentTimeMillis();
        try {
            if (!rtcManager.d && AVLog.getLogIODevice() == null) {
                AVLog.setupLogIODevice(new C212616182h(LiveTraceLogger.inst(), TTLiveALogTag.PushStream.info));
            }
            rtcManager.g = rtcListener;
            rtcManager.e = rtcManager.LJJZZIII(interfaceC316240CLb);
            C0CAV c0cavLJ = C309840ByV.LJ();
            LiveCore liveCore2 = null;
            if (c0cavLJ != null && Integer.valueOf(c0cavLJ.LJLLILLLL()) != null) {
                C0CAV c0cavLJ2 = C309840ByV.LJ();
                if (c0cavLJ2 != null) {
                    numValueOf = Integer.valueOf(c0cavLJ2.LJLLILLLL());
                } else {
                    numValueOf = null;
                }
                Intrinsics.checkNotNull(numValueOf);
                if (C0PP1.LJ(numValueOf.intValue())) {
                    C314710CFe.LIZ("RtcManager", "init enableSpatialAudioRender true");
                    Client client2 = rtcManager.e;
                    if (client2 != null) {
                        client2.LIZJ(true);
                    }
                    Client client3 = rtcManager.e;
                    if (client3 != null) {
                        client3.disableRemoteOrientation();
                    }
                }
            }
            C0CL3 c0cl3 = rtcManager.f;
            if (interfaceC316240CLb != null) {
                liveCore = interfaceC316240CLb.getLiveCore();
            } else {
                liveCore = null;
            }
            c0cl3.LIZIZ = liveCore;
            C0CL3 c0cl32 = rtcManager.f;
            if (interfaceC316240CLb != null) {
                liveStream = interfaceC316240CLb.getLiveStream();
            } else {
                liveStream = null;
            }
            c0cl32.LIZ = liveStream;
            if (rtcManager.d && C309430Bxq.LJJJJJ()) {
                C0CL3 c0cl33 = rtcManager.f;
                c0cl33.getClass();
                if (C0CL3.LIZJ()) {
                    InterfaceC639450Ovs interfaceC639450Ovs = c0cl33.LIZ;
                    if (interfaceC639450Ovs != null) {
                        interfaceC639450Ovs.setPublishPlanarRender(true);
                    }
                } else {
                    LiveCore liveCore3 = c0cl33.LIZIZ;
                    if (liveCore3 != null) {
                        liveCore3.setPublishPlanarRender(true);
                    }
                }
            }
            if (C309430Bxq.LJJJJIZL()) {
                rtcManager.f.LJI(true);
            }
            Client client4 = rtcManager.e;
            if (client4 != null) {
                client4.LLJZ(rtcManager.A);
            }
            InterfaceC316340CLl interfaceC316340CLl = (InterfaceC316340CLl) rtcManager.K.getValue();
            if (interfaceC316340CLl != null) {
                if (interfaceC316240CLb != null) {
                    liveCore2 = interfaceC316240CLb.getLiveCore();
                }
                interfaceC316340CLl.LIZIZ(liveCore2);
            }
            InterfaceC316460CLx interfaceC316460CLx = rtcManager.c;
            if (interfaceC316460CLx != null) {
                interfaceC316460CLx.Ea();
            }
            InterfaceC1702406ep<C0CCE> interfaceC1702406epLLIIZ = C309360Bxj.LJFF().LLIIZ();
            if (interfaceC1702406epLLIIZ != null && (value = interfaceC1702406epLLIIZ.getValue()) != null && (c0c5mLJJIII = value.LJJIII()) != null) {
                rtcManager.LJJII(c0c5mLJJIII.LIZ, "startRtcEngine");
            }
            if (!z2 && (client = rtcManager.e) != null) {
                client.LJLI(z2);
            }
            if (!z) {
                Client client5 = rtcManager.e;
                if (client5 != null) {
                    client5.LJJLIIIJILLIZJL();
                }
            } else {
                Client client6 = rtcManager.e;
                if (client6 != null) {
                    client6.start();
                }
            }
            C316440CLv c316440CLv = rtcManager.s;
            Client client7 = rtcManager.e;
            c316440CLv.LIZ = client7;
            if (client7 == null) {
                return;
            }
            try {
                client7.LJJLIIJ();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.l.liv1.api.ut.lin32", "otuoeng", "java/lang/Exception", ProfileManager.VERSION);
            }
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.l.liv1.pla4.co.rtc15", "steng", "java/lang/Exception", ProfileManager.VERSION);
            Disposable disposable2 = rtcManager.l;
            if (disposable2 != null) {
                disposable2.dispose();
            }
            C0CF8.LJJI("start_crash", e2);
            C0CL8 c0cl82 = rtcManager.g;
            if (c0cl82 != null) {
                c0cl82.LJII(-12304L, e2);
            }
            InteractLinkFullLinkMonitor.LJJJLIIL(-12304, Log.getStackTraceString(e2));
        }
    }
}
