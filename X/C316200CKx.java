package X;

import Y.AConsumerS94S0100000_6;
import android.view.SurfaceView;
import androidx.core.view.ViewCompat;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.effect.utils.EffectHelperKt;
import com.bytedance.android.live.feature.api.FeatureType;
import com.bytedance.android.live.feature.api.IFeatureService;
import com.bytedance.android.live.liveinteract.api.fulllink.InteractLinkFullLinkMonitor;
import com.bytedance.android.live.liveinteract.api.fulllink.LinkMonitorData;
import com.bytedance.android.live.liveinteract.linkpanel.util.LinkPanelUtilKt;
import com.bytedance.android.live.liveinteract.multianchor.model.ILinkMicMessage;
import com.bytedance.android.live.liveinteract.plantform.model.IMCUContent;
import com.bytedance.android.live.liveinteract.utils.RtcAudioScene;
import com.bytedance.android.live.livelink.api.multilink.media.ILinkMediaManager;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livelinksdk.Client;
import com.bytedance.android.livelinksdk.model.Config;
import com.bytedance.android.livesdk.ktvapi.IKtvService;
import com.bytedance.android.livesdk.link.model.bridge.ILinkMicMessageBridge;
import com.bytedance.android.livesdk.link.model.bridge.ILinkerMessageBridge;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxW;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.avframework.engine.AudioDeviceModule;
import com.ss.avframework.livestreamv2.core.ILayerControl;
import com.ss.avframework.livestreamv2.core.LiveCore;
import com.ss.avframework.utils.TEBundle;
import com.ss.bytertc.engine.RTCEngine;
import com.ss.bytertc.engine.data.AudioRoute;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.subjects.PublishSubject;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.TimeUnit;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS358S0000000_6;
import kotlin.jvm.internal.ALambdaS890S0100000_6;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0CKx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C316200CKx implements C0CBI {
    public static final /* synthetic */ int G = 0;
    public String A;
    public String B;
    public final PublishSubject<Unit> C;
    public Config.MixStreamType D;
    public final C0CBV E;
    public final C0CJO F;
    public final InterfaceC313400CAd a;
    public final IRoom b;
    public final boolean c;
    public C0C9E d;
    public final C0CL3 e;
    public InterfaceC313450CAi f;
    public final C314720CFf g;
    public final TransmitHandler h;
    public final CopyOnWriteArraySet<C0CL2> i;
    public final CopyOnWriteArrayList<C0CLD> j;
    public InterfaceC316470CLy k;
    public final CompositeDisposable l;

    /* renamed from: m, reason: collision with root package name */
    public long f1442m;
    public final Map<String, Long> n;
    public final Map<String, Long> o;
    public long p;
    public boolean q;
    public C0CLP r;
    public final HashSet<String> s;

    /* renamed from: t, reason: collision with root package name */
    public final HashSet<String> f1443t;
    public final HashSet<String> u;
    public final C0CFT v;
    public boolean w;
    public Integer x;
    public boolean y;
    public String z;

    @Override // X.C0CBI
    public final void onPause() {
        this.w = false;
    }

    @Override // X.C0CBI
    public final void onResume() {
        this.w = true;
    }

    @Override // X.C0CBI
    public final C0CLP LJ() {
        return this.r;
    }

    @Override // X.C0CBI
    public final String LJIIZILJ() {
        return this.z;
    }

    @Override // X.C0CBI
    public final String LJIJ() {
        return this.A;
    }

    @Override // X.C0CBI
    public final C0CDS LJJIII() {
        return this.g;
    }

    @Override // X.C0CBI
    public final InterfaceC313450CAi LJJIJIIJI() {
        return this.f;
    }

    @Override // X.C0CBI
    public final boolean LJJIL() {
        return this.y;
    }

    @Override // X.C0CBI
    public final C0CL3 LJJJJIZL() {
        return this.e;
    }

    @Override // X.C0CBI
    public final C0CFT LJJJJZ() {
        return this.v;
    }

    @Override // X.C0CBI
    public final String LJJLIIIJILLIZJL() {
        return this.B;
    }

    @Override // X.C0CBI
    public final boolean LJJLIL() {
        return this.q;
    }

    @Override // X.C0CBI
    public final boolean isResumed() {
        return this.w;
    }

    @Override // X.C0CBI
    public final ILinkMediaManager LIZ() {
        return LJI();
    }

    @Override // X.C0CBI
    public final void LIZLLL() {
        this.C.onNext(Unit.INSTANCE);
    }

    public final ILinkMediaManager LJI() {
        return this.a.LIZ();
    }

    @Override // X.C0CBI
    public final InterfaceC639450Ovs LJIIIZ() {
        return LIZIZ();
    }

    @Override // X.C0CBI
    public final C641020OyP LJJJJJ() {
        return new C641020OyP();
    }

    @Override // X.C0CBI
    public final Client getClient() {
        return LJFF();
    }

    public final Client LJFF() {
        return LJI().LJLLLLLL();
    }

    @Override // X.C0CBI
    public final int LJJIIZI() {
        LiveCore.Builder builderLIZIZ = this.e.LIZIZ();
        if (builderLIZIZ != null) {
            return builderLIZIZ.getVideoHeight();
        }
        return 0;
    }

    @Override // X.C0CBI
    public final int LJJIZ() {
        return LJI().LLIIII();
    }

    @Override // X.C0CBI
    public final boolean LJJJJJL() {
        return this.a.LIZ().LLIIIILZ().LIZJ;
    }

    @Override // X.C0CBI
    public final int LJJJJZI() {
        LiveCore.Builder builderLIZIZ = this.e.LIZIZ();
        if (builderLIZIZ != null) {
            return builderLIZIZ.getVideoWidth();
        }
        return 0;
    }

    @Override // X.C0CBI
    public final boolean LJZ() {
        return LJI().LJZ();
    }

    @Override // X.C0CBI
    public final Map<String, C0CLT> LJZI() {
        return LJI().LJZI();
    }

    @Override // X.C0CBI
    public final void LLD() {
        LJJLIIIJJIZ();
        LJI().LLD();
    }

    @Override // X.C0CBI
    public final boolean isEngineOn() {
        return LJI().LLIIIILZ().LJ;
    }

    public static boolean LJJIJ() {
        InterfaceC1162204Zt<Boolean> hasBgm = ((IKtvService) ServiceManager.LJIIJ(IKtvService.class)).getHasBgm();
        if (hasBgm != null) {
            return hasBgm.getValue().booleanValue();
        }
        return false;
    }

    public final InterfaceC639450Ovs LIZIZ() {
        InterfaceC316240CLb interfaceC316240CLbLLILIL = LJI().LLILIL();
        if (interfaceC316240CLbLLILIL != null) {
            return interfaceC316240CLbLLILIL.getLiveStream();
        }
        return null;
    }

    @Override // X.C0CBI
    public final int LJIIJJI() {
        RTCEngine rtcEngine;
        AudioRoute audioRoute;
        Client clientLJFF = LJFF();
        if (clientLJFF != null && (rtcEngine = clientLJFF.getRtcEngine()) != null && (audioRoute = rtcEngine.getAudioRoute()) != null) {
            return audioRoute.value();
        }
        return -1;
    }

    @Override // X.C0CBI
    public final void LJIIL() {
        Integer num = this.x;
        if (num != null) {
            int iIntValue = num.intValue();
            TEBundle tEBundle = new TEBundle();
            tEBundle.setInt("audioBitrate", iIntValue);
            LJI().LLILLJJLI(tEBundle);
            tEBundle.release();
        }
    }

    @Override // X.C0CBI
    public final Boolean LJIILLIIL() {
        Client clientLJFF = LJFF();
        if (clientLJFF != null) {
            return Boolean.valueOf(clientLJFF.LJZI());
        }
        return null;
    }

    @Override // X.C0CBI
    public final void LJJJ() {
        Set<Long> set = InteractLinkFullLinkMonitor.LIZ;
        C0CKT.LJIJJ(LinkMonitorData.MuteLiveCoreAudioForLinkSecurity, new JSONObject(), 0, null, false, 28);
        LJI().LJLZ("link security");
    }

    @Override // X.C0CBI
    public final Boolean LJJJJLI() {
        Client clientLJFF = LJFF();
        if (clientLJFF != null) {
            return Boolean.valueOf(clientLJFF.LJJZZI());
        }
        return null;
    }

    @Override // X.C0CBI
    public final void LJJLIIJ() {
        C641020OyP config;
        C640660Oxp c640660OxpLIZ;
        Client clientLJFF = LJFF();
        if (clientLJFF != null && (config = clientLJFF.getConfig()) != null && (c640660OxpLIZ = config.LIZ()) != null) {
            c640660OxpLIZ.LJIIIIZZ = ViewCompat.MEASURED_STATE_MASK;
        }
    }

    @Override // X.C0CBI
    public final Config.MixStreamType getMixStreamType() {
        C641020OyP config;
        Client clientLJFF = LJFF();
        if (clientLJFF != null && (config = clientLJFF.getConfig()) != null) {
            return config.LJJIJIIJI;
        }
        return null;
    }

    public static boolean LJJIJLIJ() {
        IRoom value;
        C0C9Z c0c9zLIZ = C0C92.LIZ();
        if (c0c9zLIZ != null && c0c9zLIZ.Zk1() == 5) {
            return true;
        }
        C0C9Z c0c9zLIZ2 = C0C92.LIZ();
        if (c0c9zLIZ2 != null && c0c9zLIZ2.Zk1() == 9) {
            return true;
        }
        InterfaceC1162204Zt<IRoom> room = C309360Bxj.LJIIJ().getRoom();
        if (room != null && (value = room.getValue()) != null && value.isLiveTypeAudio()) {
            return true;
        }
        return false;
    }

    @Override // X.C0CBI
    public final boolean LJJ() {
        if (((Boolean) C668970Q5s.X1.getValue(null, C668970Q5s.LIZ[386])).booleanValue()) {
            if (isEngineOn() && C0C7H.LJIIJ().LJIIL()) {
                return true;
            }
            return false;
        }
        return isEngineOn();
    }

    @Override // X.C0CBI
    public final void LJJJJI() {
        Iterator<String> it = this.f1443t.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            String next = it.next();
            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
            LJI().LLJ(ILinkMediaManager.StreamType.AUDIO, next, "RT chorus Anchor resume");
        }
        this.f1443t.clear();
    }

    @Override // X.C0CBI
    public final void LJJLIIIJLJLI() throws JSONException {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("{\"PushBase\":{\"height\":");
        sb.append(540);
        sb.append(",\"width\":");
        sb.append(OpenOptimizeTakePhotoMaxW.OPTION_W);
        sb.append("}}");
        String strRelease = StringBuilderCache.release(sb);
        LJJLIIIIJ(strRelease);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("changeStreamResolution params=");
        sb2.append(strRelease);
        ALogger.w("RtcManager", StringBuilderCache.release(sb2));
    }

    @Override // X.C0CBI
    public final void onDestroy() {
        InterfaceC639450Ovs interfaceC639450OvsLIZIZ;
        LJJLJLI("onDestroy");
        HashSet<String> hashSet = this.f1443t;
        if (hashSet != null) {
            hashSet.clear();
        }
        this.s.clear();
        HashSet<String> hashSet2 = this.u;
        if (hashSet2 != null) {
            hashSet2.clear();
        }
        this.a.LIZ().LJ(null);
        if (this.c && (interfaceC639450OvsLIZIZ = LIZIZ()) != null) {
            interfaceC639450OvsLIZIZ.LJLJL();
        }
        this.i.clear();
        this.l.dispose();
        QmiHandler.removeCallbacksAndMessages2(this.h, null);
    }

    public static boolean LJJJLL() {
        InterfaceC1162204Zt<IRoom> room;
        IRoom value;
        C0C9Z c0c9zLIZ = C0C92.LIZ();
        if (c0c9zLIZ != null && c0c9zLIZ.Zk1() == 8) {
            return true;
        }
        C0C9Z c0c9zLIZ2 = C0C92.LIZ();
        if (c0c9zLIZ2 != null && c0c9zLIZ2.Zk1() == 12) {
            return true;
        }
        C0C9Z c0c9zLIZ3 = C0C92.LIZ();
        if (c0c9zLIZ3 != null && c0c9zLIZ3.Zk1() == 16 && (room = C309360Bxj.LJIIJ().getRoom()) != null && (value = room.getValue()) != null && !value.isLiveTypeAudio()) {
            return true;
        }
        return false;
    }

    @Override // X.C0CBI
    public final C0CLP LJIILL() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GuestLink notifyRtcData ");
        sb.append(LJI().LJZI());
        ALogger.e("RtcManager", StringBuilderCache.release(sb));
        Map<String, C0CLT> mapLJZI = LJI().LJZI();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<String, C0CLT> entry : mapLJZI.entrySet()) {
            String key = entry.getKey();
            Object obj = entry.getValue().LIZ;
            if (obj != null) {
                Intrinsics.checkNotNull(obj);
                linkedHashMap.put(key, obj);
            }
        }
        C0CLP c0clp = new C0CLP(LJFF(), isEngineOn(), linkedHashMap, this.e.LIZIZ, false, null, 48);
        this.r = c0clp;
        return c0clp;
    }

    @Override // X.C0CBI
    public final void LJIJI() throws JSONException {
        Config.MixStreamType mixStreamType;
        C641020OyP config;
        if (!C0Q6W.LJJLJLI()) {
            return;
        }
        Client clientLJFF = LJFF();
        if (clientLJFF != null && (config = clientLJFF.getConfig()) != null) {
            mixStreamType = config.LJJIJIIJI;
        } else {
            mixStreamType = null;
        }
        this.D = mixStreamType;
        Config.MixStreamType mixStreamType2 = Config.MixStreamType.SERVER_MIX;
        InteractLinkFullLinkMonitor.LJJLIIIJILLIZJL(mixStreamType, mixStreamType2);
        if (this.D != mixStreamType2) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("now is ");
            sb.append(this.D);
            sb.append(", try switch to server mix");
            ALogger.d("RtcManager", StringBuilderCache.release(sb));
            Client clientLJFF2 = LJFF();
            if (clientLJFF2 != null) {
                clientLJFF2.LLLFZ(mixStreamType2);
            }
        }
    }

    public final void LJJIJIL() {
        int i;
        boolean z = true;
        boolean z2 = !LJZ();
        Iterator<C0CLD> it = this.j.iterator();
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
        if (LJJIZ() != 1 && LJJIZ() != 2 && (LJJIZ() != 5 || !this.c || !LJJJLL() || !C1465660o8P.LIZIZ.LJI())) {
            z = false;
        }
        Iterator<C0CLD> it2 = this.j.iterator();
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

    public final void LJJLIIIJJIZ() {
        InterfaceC639450Ovs interfaceC639450OvsLIZIZ;
        String rivalsStreamId;
        InterfaceC313450CAi interfaceC313450CAi;
        if (LJFF() == null) {
            InteractLinkFullLinkMonitor.LJJLIIIJJI("stopEngine");
        }
        IMCUContent iMCUContent = C0C58.LJIIL().LJIJ;
        if (iMCUContent != null && (rivalsStreamId = iMCUContent.getRivalsStreamId()) != null && (interfaceC313450CAi = this.f) != null) {
            interfaceC313450CAi.LJI(rivalsStreamId);
        }
        this.p = System.currentTimeMillis();
        if (this.c && (interfaceC639450OvsLIZIZ = LIZIZ()) != null) {
            interfaceC639450OvsLIZIZ.LJLJL();
        }
        C0C9E dataHolder = this.d;
        Intrinsics.checkNotNullParameter(dataHolder, "dataHolder");
        C0CB7.LJLJJLL("rtc_turn_off", new HashMap(), dataHolder);
        Iterator<C0CL2> it = this.i.iterator();
        while (it.hasNext()) {
            it.next().i8();
        }
        this.f1443t.clear();
        this.s.clear();
        this.u.clear();
        LJJLJLI("stop rtc engine");
    }

    @Override // X.C0CBI
    public final void LJJLIIIJLLLLLLLZ() throws JSONException {
        Config.MixStreamType mixStreamType;
        C641020OyP config;
        if (!C0Q6W.LJJLJLI()) {
            return;
        }
        Client clientLJFF = LJFF();
        if (clientLJFF != null && (config = clientLJFF.getConfig()) != null) {
            mixStreamType = config.LJJIJIIJI;
        } else {
            mixStreamType = null;
        }
        InteractLinkFullLinkMonitor.LJJLIIIJILLIZJL(mixStreamType, this.D);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("#PublicStreamMix# tryRecoverMixType current mix type is ");
        sb.append(mixStreamType);
        sb.append(", before link room fight is ");
        sb.append(this.D);
        ALogger.d("RtcManager", StringBuilderCache.release(sb));
        Config.MixStreamType mixStreamType2 = this.D;
        if (mixStreamType != mixStreamType2 && mixStreamType2 != null) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("current mix type is ");
            sb2.append(mixStreamType);
            sb2.append(", before link room fight is ");
            sb2.append(this.D);
            sb2.append(", recover to it");
            ALogger.d("RtcManager", StringBuilderCache.release(sb2));
            Client clientLJFF2 = LJFF();
            if (clientLJFF2 != null) {
                clientLJFF2.LLLFZ(this.D);
            }
            this.D = null;
        }
    }

    @Override // X.C0CBI
    public final void LJJJJ(boolean z) {
        LJIILL();
    }

    @Override // X.C0CBI
    public final void LJJIIJ(C0C9E dataHolder) {
        Intrinsics.checkNotNullParameter(dataHolder, "dataHolder");
        this.d = dataHolder;
    }

    @Override // X.C0CBI
    public final void LJJJLIIL(C315440CHz handler) {
        Intrinsics.checkNotNullParameter(handler, "handler");
        this.k = handler;
    }

    @Override // X.C0CBI
    public final void LJJLI(int i) {
        this.x = Integer.valueOf(i);
    }

    @Override // X.C0CBI
    public final void LJII(C0CLA linkListener) {
        Intrinsics.checkNotNullParameter(linkListener, "linkListener");
        this.a.LJII(linkListener);
    }

    @Override // X.C0CBI
    public final void LJIIJ(Config.InteractMode interactMode) {
        Intrinsics.checkNotNullParameter(interactMode, "interactMode");
        LJI().LJIIJ(interactMode);
    }

    @Override // X.C0CBI
    public final void LJIILIIL(int i) {
        RTCEngine rtcEngine;
        Client clientLJFF = LJFF();
        if (clientLJFF != null && (rtcEngine = clientLJFF.getRtcEngine()) != null) {
            rtcEngine.setPlaybackVolume(i);
        }
    }

    @Override // X.C0CBI
    public final void LJIILJJIL(C0CL2 listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.i.add(listener);
    }

    @Override // X.C0CBI
    public final void LJIJJ(C0CLA linkListener) {
        Intrinsics.checkNotNullParameter(linkListener, "linkListener");
        this.a.LJIJJ(linkListener, true);
    }

    @Override // X.C0CBI
    public final void LJIL(C0C9R linkInterceptor) {
        Intrinsics.checkNotNullParameter(linkInterceptor, "linkInterceptor");
        this.a.LJIILLIIL(linkInterceptor, true);
    }

    @Override // X.C0CBI
    public final void LJJLIIIJL(String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        LJI().LLILZ(message);
    }

    @Override // X.C0CBI
    public final void LJJLJ(C0CL2 listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.i.remove(listener);
    }

    public final void LJJLJLI(String str) {
        LJI().LLIILII(false, 0, new ArrayList<>(), str);
    }

    @Override // X.C0CBI
    public final boolean LJJLL(String interactId) {
        Intrinsics.checkNotNullParameter(interactId, "interactId");
        return this.f1443t.contains(interactId);
    }

    @Override // X.C0CBI
    public final void LJJIFFI(final InterfaceC316300CLh listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        Client clientLJFF = LJFF();
        if (clientLJFF != null) {
            clientLJFF.LLJZ(new InterfaceC316300CLh() { // from class: X.0CLZ
                @Override // X.InterfaceC316300CLh
                public final void LJJLJLI(Client client, int i, long j, Object... params) {
                    Intrinsics.checkNotNullParameter(params, "params");
                    listener.LJJLJLI(client, i, j, params);
                }

                @Override // X.InterfaceC316300CLh
                public final void LJJZ(Client client, int i, long j, Exception exc) {
                    listener.LJJZ(client, i, j, exc);
                    this.F.ue(client, i, j, exc);
                }
            });
        }
    }

    @Override // X.InterfaceC315330CHo
    public final void LJJIIJZLJL(C315300CHl callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (this.j.contains(callback)) {
            this.j.remove(callback);
        }
    }

    @Override // X.C0CBI
    public final void LJJJIL(String str) {
        String str2;
        if (str == null || str.length() == 0) {
            ALogger.e("RtcManager", "guestRtcExtInfo is empty");
        }
        if (str == null) {
            str2 = "";
        } else {
            str2 = str;
        }
        this.B = str2;
        if (str == null) {
            str = "";
        }
        this.z = str;
    }

    @Override // X.InterfaceC315330CHo
    public final void LJJJZ(C315300CHl callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (!this.j.contains(callback)) {
            this.j.add(callback);
        }
    }

    @Override // X.C0CBI
    public final void LIZJ(boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("enableSpatialAudioRender ");
        sb.append(z);
        String content = StringBuilderCache.release(sb);
        Intrinsics.checkNotNullParameter(content, "content");
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("SpatialAudio_");
        sb2.append("RtcManager");
        ALogger.i(StringBuilderCache.release(sb2), content);
        LJI().disableRemoteOrientation();
        LJI().LIZJ(z);
    }

    @Override // X.C0CBI
    public final SurfaceView LJJIIZ(String linkId) {
        boolean z;
        Object obj;
        Intrinsics.checkNotNullParameter(linkId, "linkId");
        if (linkId.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            return null;
        }
        C0CLT c0cltLLIIJLIL = LJI().LLIIJLIL(linkId);
        if (c0cltLLIIJLIL != null) {
            obj = c0cltLLIIJLIL.LIZ;
        } else {
            obj = null;
        }
        if (!(obj instanceof SurfaceView)) {
            return null;
        }
        return (SurfaceView) obj;
    }

    @Override // X.C0CBI
    public final void LJJIJIIJIL(int i) throws JSONException {
        Client clientLJFF = LJFF();
        if (clientLJFF != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("updateAudioPlaybackVolumeOnly, volume: ");
            sb.append(i);
            ALogger.i("RtcManager", StringBuilderCache.release(sb));
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("rtc.audio_playback_volume_only", i);
            clientLJFF.getRtcEngine().setRuntimeParameters(jSONObject);
        }
    }

    @Override // X.C0CBI
    public final void LJIIIIZZ(String str) throws JSONException {
        InteractLinkFullLinkMonitor.LJJLJLI(str);
        if (str != null && str.length() > 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("updateRtcExtInfo ");
            sb.append(str);
            ALogger.w("RtcManager", StringBuilderCache.release(sb));
            HashMap map = new HashMap();
            map.put("ext_info", str);
            C0CB7.LJLJJL("rtc_update_ext_info", map);
            LJI().LJIIIIZZ(str);
            this.v.LIZIZ(LJFF());
            this.z = str;
        }
    }

    @Override // X.C0CBI
    public final void LJIJJLI(boolean z) {
        InterfaceC639450Ovs interfaceC639450OvsLIZIZ;
        C0C9Z c0c9zLIZ = C0C92.LIZ();
        if (c0c9zLIZ != null && c0c9zLIZ.Zk1() == 10) {
            return;
        }
        if (z) {
            if (this.y) {
                this.y = false;
                LJI().LLIIIL(ILinkMediaManager.StreamType.AUDIO, "audio silence opt");
                C0C9E dataHolder = this.d;
                Intrinsics.checkNotNullParameter(dataHolder, "dataHolder");
                HashMap map = new HashMap();
                map.put(MiPushCommandMessage.KEY_REASON, "有bgm，或者静音过程中打开了bgm，则不能muteLocal");
                C0CB7.LJLJJLL("rtc_unmute_local_audio", map, dataHolder);
                return;
            }
            return;
        }
        if (this.y || C0C92.LIZ() == null || C0C9Z.al1() || (interfaceC639450OvsLIZIZ = LIZIZ()) == null || !interfaceC639450OvsLIZIZ.audioMute()) {
            return;
        }
        this.y = true;
        LJI().LLIIIJ(ILinkMediaManager.StreamType.AUDIO, "audio silence opt");
        C0C9E dataHolder2 = this.d;
        Intrinsics.checkNotNullParameter(dataHolder2, "dataHolder");
        HashMap map2 = new HashMap();
        map2.put(MiPushCommandMessage.KEY_REASON, "关闭bgm,且关闭了麦克风,可以muteLocal");
        C0CB7.LJLJJLL("rtc_mute_local_audio", map2, dataHolder2);
    }

    @Override // X.C0CBI
    public final void LJJJJL(long j) throws JSONException {
        int i;
        InterfaceC639450Ovs interfaceC639450OvsLIZIZ;
        LiveCore liveCore;
        AudioDeviceModule adm;
        try {
            JSONObject jSONObject = new JSONObject();
            JSONObject jSONObject2 = new JSONObject();
            if (j > 0) {
                i = 1;
            } else {
                i = 0;
            }
            jSONObject2.put("avsync_type", i);
            if (i > 0) {
                jSONObject2.put("avsync_send_delay_ms", j);
                jSONObject2.put("avsync_client_mix_delay_ms", j);
            }
            jSONObject.put("rtc.avsync_send", jSONObject2);
            if (this.c && (interfaceC639450OvsLIZIZ = LIZIZ()) != null && (liveCore = interfaceC639450OvsLIZIZ.getLiveCore()) != null && (adm = liveCore.getADM()) != null) {
                adm.setInputStreamRuntimeParams(jSONObject);
            }
            Client clientLJFF = LJFF();
            if (clientLJFF != null) {
                clientLJFF.LLLILZ(jSONObject);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.liv1.rt.mul43", "seaudel1du", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @Override // X.C0CBI
    public final void LJJL(boolean z) {
        Client clientLJFF = LJFF();
        if (clientLJFF != null) {
            clientLJFF.LJII(z);
        }
        if (z) {
            Iterator<C0CLD> it = this.j.iterator();
            while (it.hasNext()) {
                it.next().LJIIIZ(2);
            }
            C0CB7.LJJLJLI(this.d);
            return;
        }
        Iterator<C0CLD> it2 = this.j.iterator();
        while (it2.hasNext()) {
            it2.next().LJIIIZ(1);
        }
        C0CB7.LJLIIL(this.d);
    }

    @Override // X.C0CBI
    public final void LJLZ(String str) {
        String str2;
        C0C9Z c0c9zLIZ;
        String str3;
        String str4;
        ILinkMediaManager iLinkMediaManagerLJI = LJI();
        if (str == null) {
            str2 = "";
        } else {
            str2 = str;
        }
        iLinkMediaManagerLJI.LJLZ(str2);
        if (!this.c) {
            ILinkMediaManager iLinkMediaManagerLJI2 = LJI();
            if (str == null) {
                str4 = "";
            } else {
                str4 = str;
            }
            iLinkMediaManagerLJI2.LJJJJLI(str4);
        }
        boolean z = false;
        if (C0C92.LIZ() != null && !C0C9Z.al1() && !LJJIJ() && ((c0c9zLIZ = C0C92.LIZ()) == null || c0c9zLIZ.Zk1() != 10)) {
            this.y = true;
            ILinkMediaManager iLinkMediaManagerLJI3 = LJI();
            ILinkMediaManager.StreamType streamType = ILinkMediaManager.StreamType.AUDIO;
            if (str == null) {
                str3 = "";
            } else {
                str3 = str;
            }
            iLinkMediaManagerLJI3.LLIIIJ(streamType, str3);
        }
        if (str == null) {
            str = "";
        }
        if (C0C92.LIZ() != null && C0C9Z.al1()) {
            z = true;
        }
        C0CB7.LJLJLJ(str, true, z, LJJIJ());
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0041  */
    @Override // X.C0CBI
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LL(java.lang.String r6) {
        /*
            r5 = this;
            boolean r0 = r5.c
            java.lang.String r4 = ""
            if (r0 != 0) goto L10
            com.bytedance.android.live.livelink.api.multilink.media.ILinkMediaManager r1 = r5.LJI()
            if (r6 != 0) goto L47
            r0 = r4
        Ld:
            r1.LJJJJL(r0)
        L10:
            com.bytedance.android.live.livelink.api.multilink.media.ILinkMediaManager r1 = r5.LJI()
            if (r6 != 0) goto L45
            r0 = r4
        L17:
            r1.LL(r0)
            r3 = 0
            r5.y = r3
            com.bytedance.android.live.livelink.api.multilink.media.ILinkMediaManager r2 = r5.LJI()
            com.bytedance.android.live.livelink.api.multilink.media.ILinkMediaManager$StreamType r1 = com.bytedance.android.live.livelink.api.multilink.media.ILinkMediaManager.StreamType.AUDIO
            if (r6 != 0) goto L43
            r0 = r4
        L26:
            r2.LLIIIL(r1, r0)
            if (r6 != 0) goto L2c
            r6 = r4
        L2c:
            X.0C9Z r0 = X.C0C92.LIZ()
            if (r0 == 0) goto L41
            boolean r0 = X.C0C9Z.al1()
            r1 = 1
            if (r0 != r1) goto L41
        L39:
            boolean r0 = LJJIJ()
            X.C0CB7.LJLJLJ(r6, r3, r1, r0)
            return
        L41:
            r1 = 0
            goto L39
        L43:
            r0 = r6
            goto L26
        L45:
            r0 = r6
            goto L17
        L47:
            r0 = r6
            goto Ld
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C316200CKx.LL(java.lang.String):void");
    }

    @Override // X.C0CBI
    public final void LJJLIIIIJ(String str) throws JSONException {
        LiveCore.Builder builderLIZIZ;
        InterfaceC912590ZkM featureManager;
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
                LiveCore.Builder builderLIZIZ2 = this.e.LIZIZ();
                if (builderLIZIZ2 != null) {
                    numValueOf = Integer.valueOf(builderLIZIZ2.getAudioBitrate());
                }
                LJI().LLIIL(str);
                if (this.c) {
                    LJI().LLIZ(str);
                }
                this.A = str;
                IFeatureService iFeatureService = (IFeatureService) ServiceManager.getService(IFeatureService.class);
                if (iFeatureService != null && (featureManager = iFeatureService.getFeatureManager()) != null) {
                    featureManager.LJIILL("is_strategy_support_scene", Boolean.FALSE, FeatureType.MONITOR);
                }
                this.v.LIZ(LJFF(), this.e);
                if (numValueOf != null && (builderLIZIZ = this.e.LIZIZ()) != null) {
                    if (numValueOf.intValue() != builderLIZIZ.getAudioBitrate()) {
                        this.x = numValueOf;
                    }
                }
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v39, types: [X.0CBV] */
    public C316200CKx(InterfaceC313400CAd linkService) {
        boolean z;
        IRoom mRoom;
        Intrinsics.checkNotNullParameter(linkService, "linkService");
        this.a = linkService;
        C0C9Z c0c9zLIZ = C0C92.LIZ();
        this.b = (c0c9zLIZ == null || (mRoom = c0c9zLIZ.getMRoom()) == null) ? (IRoom) C21248617yr.LIZLLL(IRoom.class) : mRoom;
        C0C9Z c0c9zLIZ2 = C0C92.LIZ();
        if (c0c9zLIZ2 != null && c0c9zLIZ2.isAnchor()) {
            z = true;
        } else {
            z = false;
        }
        this.c = z;
        C0C58 c0c58LJIIL = C0C58.LJIIL();
        Intrinsics.checkNotNullExpressionValue(c0c58LJIIL, "inst(...)");
        this.d = c0c58LJIIL;
        this.e = new C0CL3();
        this.g = new C314720CFf(this);
        TransmitHandler transmitHandler = new TransmitHandler();
        QmiHandler.setName2(transmitHandler, "MultiLinkRtcManager_<init>_rtcHandler");
        this.h = transmitHandler;
        this.i = new CopyOnWriteArraySet<>();
        this.j = new CopyOnWriteArrayList<>();
        CompositeDisposable compositeDisposable = new CompositeDisposable();
        this.l = compositeDisposable;
        this.n = new LinkedHashMap();
        this.o = new LinkedHashMap();
        this.q = true;
        this.s = new HashSet<>();
        this.f1443t = new HashSet<>();
        this.u = new HashSet<>();
        this.v = new C0CFT();
        this.w = true;
        String str = C0C58.LJIIL().LJIIJ;
        this.z = str == null ? "" : str;
        String str2 = C0C58.LJIIL().LJIIL;
        this.A = str2 == null ? "" : str2;
        this.B = "";
        PublishSubject<Unit> publishSubjectCreate = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate, "create(...)");
        this.C = publishSubjectCreate;
        Observable<Unit> observableDebounce = publishSubjectCreate.debounce(((Number) C0Q6W.LJZ.getValue(null, C0Q6W.LIZ[94])).longValue(), TimeUnit.MILLISECONDS);
        Intrinsics.checkNotNullExpressionValue(observableDebounce, "debounce(...)");
        RxUtilKt.LIZIZ(RxUtilKt.LJ(observableDebounce).subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS890S0100000_6(this, 348), 170), new AConsumerS94S0100000_6((Function1) AFLambdaS358S0000000_6.get$arr$(113), 170)), compositeDisposable);
        this.E = new C0CLC() { // from class: X.0CBV
            @Override // X.C0CLC
            public final /* synthetic */ Pair LIZIZ() {
                return C313020C8r.LIZ();
            }

            @Override // X.C0CLC
            public final /* synthetic */ Pair LIZJ(ILinkMicMessageBridge iLinkMicMessageBridge) {
                return C313020C8r.LJFF(iLinkMicMessageBridge);
            }

            @Override // X.C0CLC
            public final /* synthetic */ Pair LIZLLL(ILinkMicMessage iLinkMicMessage) {
                return C313020C8r.LIZLLL(iLinkMicMessage);
            }

            @Override // X.C0CLC
            public final /* synthetic */ Pair LJ(ILinkMicMessageBridge iLinkMicMessageBridge) {
                return C313020C8r.LJII(iLinkMicMessageBridge);
            }

            @Override // X.C0CLC
            public final /* synthetic */ Pair LJFF(ILinkerMessageBridge iLinkerMessageBridge) {
                return C313020C8r.LJIIL(iLinkerMessageBridge);
            }

            @Override // X.C0CLC
            public final /* synthetic */ Pair LJI() {
                return C313020C8r.LIZIZ();
            }

            @Override // X.C0CLC
            public final /* synthetic */ Pair LJII() {
                return C313020C8r.LJ();
            }

            @Override // X.C0CLC
            public final /* synthetic */ Pair LJIIIIZZ(int i, int i2, long j, String str3, String str4) {
                return C313020C8r.LJIIIZ(str3, str4);
            }

            @Override // X.C0CLC
            public final /* synthetic */ Pair LJIIJ() {
                return C313020C8r.LJI();
            }

            @Override // X.C0CLC
            public final /* synthetic */ Pair LJIIJJI() {
                return C313020C8r.LJIIIIZZ();
            }

            @Override // X.C0CLC
            public final /* synthetic */ Pair LJIIL() {
                return C313020C8r.LIZJ();
            }

            @Override // X.C0CLC
            public final Pair<Boolean, String> LJIIIZ() {
                this.LIZ.LJJLIIIJJIZ();
                return TuplesKt.to(Boolean.FALSE, "pre handle before stop rtc engine");
            }

            @Override // X.C0CLC
            public final Pair<Boolean, String> LIZ() throws JSONException {
                LiveCore liveCore;
                C0CB7.LJJZZIII(this.LIZ.d);
                C0CKR.LJJJ(this.LIZ.d);
                this.LIZ.f1442m = System.currentTimeMillis();
                Iterator<C0CL2> it = this.LIZ.i.iterator();
                while (it.hasNext()) {
                    it.next().R1();
                }
                C316200CKx c316200CKx = this.LIZ;
                C0CL3 c0cl3 = c316200CKx.e;
                InterfaceC316240CLb interfaceC316240CLbLLILIL = c316200CKx.LJI().LLILIL();
                InterfaceC639450Ovs liveStream = null;
                if (interfaceC316240CLbLLILIL != null) {
                    liveCore = interfaceC316240CLbLLILIL.getLiveCore();
                } else {
                    liveCore = null;
                }
                c0cl3.LIZIZ = liveCore;
                C316200CKx c316200CKx2 = this.LIZ;
                C0CL3 c0cl32 = c316200CKx2.e;
                InterfaceC316240CLb interfaceC316240CLbLLILIL2 = c316200CKx2.LJI().LLILIL();
                if (interfaceC316240CLbLLILIL2 != null) {
                    liveStream = interfaceC316240CLbLLILIL2.getLiveStream();
                }
                c0cl32.LIZ = liveStream;
                C316200CKx c316200CKx3 = this.LIZ;
                if (!c316200CKx3.c) {
                    c316200CKx3.q = true;
                }
                if (C316200CKx.LJJJLL()) {
                    Iterator<C0CL2> it2 = c316200CKx3.i.iterator();
                    while (it2.hasNext()) {
                        it2.next().i4();
                    }
                }
                return TuplesKt.to(Boolean.FALSE, "multi link rtc manager interceptor");
            }
        };
        this.F = new C0CJO(this);
    }

    public final void LJJZ(String str) {
        Integer numValueOf;
        String strValueOf;
        C0CCE value;
        C0C5M c0c5mLJJIII;
        C0CCE value2;
        C0C5M c0c5mLJJIII2;
        boolean z;
        String str2;
        String str3;
        boolean zBooleanValue;
        String str4;
        Boolean bool;
        InterfaceC312270C5u value3;
        C312290C5w c312290C5wLJJIII;
        Integer numValueOf2;
        InterfaceC312270C5u value4;
        C312290C5w c312290C5wLJJIII2;
        Integer numValueOf3 = null;
        Map map = (Map) C668970Q5s.x1.getValue(null, C668970Q5s.LIZ[360]);
        if (map != null) {
            if (LJJIJLIJ()) {
                InterfaceC1702406ep<InterfaceC312270C5u> interfaceC1702406epLJJ = C309360Bxj.LJFF().LJJ();
                if (interfaceC1702406epLJJ != null && (value4 = interfaceC1702406epLJJ.getValue()) != null && (c312290C5wLJJIII2 = value4.LJJIII()) != null) {
                    numValueOf2 = Integer.valueOf(c312290C5wLJJIII2.LIZ);
                } else {
                    numValueOf2 = null;
                }
                strValueOf = String.valueOf(numValueOf2);
            } else {
                InterfaceC1702406ep<C0CCE> interfaceC1702406epLLIIZ = C309360Bxj.LJFF().LLIIZ();
                if (interfaceC1702406epLLIIZ != null && (value = interfaceC1702406epLLIIZ.getValue()) != null && (c0c5mLJJIII = value.LJJIII()) != null) {
                    numValueOf = Integer.valueOf(c0c5mLJJIII.LIZ);
                } else {
                    numValueOf = null;
                }
                strValueOf = String.valueOf(numValueOf);
            }
            if (LJJIJLIJ()) {
                InterfaceC1702406ep<InterfaceC312270C5u> interfaceC1702406epLJJ2 = C309360Bxj.LJFF().LJJ();
                if (interfaceC1702406epLJJ2 != null && (value3 = interfaceC1702406epLJJ2.getValue()) != null && (c312290C5wLJJIII = value3.LJJIII()) != null) {
                    numValueOf3 = Integer.valueOf(c312290C5wLJJIII.LIZIZ);
                }
            } else {
                InterfaceC1702406ep<C0CCE> interfaceC1702406epLLIIZ2 = C309360Bxj.LJFF().LLIIZ();
                if (interfaceC1702406epLLIIZ2 != null && (value2 = interfaceC1702406epLLIIZ2.getValue()) != null && (c0c5mLJJIII2 = value2.LJJIII()) != null) {
                    numValueOf3 = Integer.valueOf(c0c5mLJJIII2.LIZJ);
                }
            }
            boolean zIsMultiChorusEnable = ((IKtvService) ServiceManager.LJIIJ(IKtvService.class)).isMultiChorusEnable();
            if (((IKtvService) ServiceManager.LJIIJ(IKtvService.class)).isInRealTimeChorus() || (numValueOf3 != null && (numValueOf3.intValue() == 63 || numValueOf3.intValue() == 62))) {
                z = true;
            } else {
                z = false;
            }
            if (map.containsKey(strValueOf)) {
                if (!zIsMultiChorusEnable) {
                    if (!z) {
                        try {
                            Map map2 = (Map) map.get(strValueOf);
                            if (map2 != null) {
                                if (this.c) {
                                    str3 = "anchor";
                                } else {
                                    str3 = "guest";
                                }
                                Map map3 = (Map) map2.get(str3);
                                if (map3 != null) {
                                    Object obj = map3.get("enable");
                                    Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Boolean");
                                    boolean zBooleanValue2 = ((Boolean) obj).booleanValue();
                                    Object obj2 = map3.get("select_count");
                                    Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type kotlin.Double");
                                    double dDoubleValue = ((Double) obj2).doubleValue();
                                    Object obj3 = map3.get("is_audio_select_v2");
                                    if (!(obj3 instanceof Boolean) || (bool = (Boolean) obj3) == null) {
                                        zBooleanValue = false;
                                    } else {
                                        zBooleanValue = bool.booleanValue();
                                    }
                                    ArrayList<String> arrayList = new ArrayList<>();
                                    if (!this.c && zBooleanValue) {
                                        String[] strArr = new String[1];
                                        C0C58 c0c58LJIIL = C0C58.LJIIL();
                                        if (c0c58LJIIL == null || (str4 = c0c58LJIIL.LJ) == null) {
                                            str4 = "";
                                        }
                                        strArr[0] = str4;
                                        arrayList = CollectionsKt__CollectionsKt.arrayListOf(strArr);
                                    }
                                    if (zBooleanValue2) {
                                        LJI().LLIILII(true, (int) dDoubleValue, arrayList, str);
                                        return;
                                    } else {
                                        LJJLJLI(str);
                                        return;
                                    }
                                }
                                return;
                            }
                            return;
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.b.a.l.liv1.rt.mul43", "uausel", "java/lang/Exception", ProfileManager.VERSION);
                            ALogger.e("RtcManager", "parse audio select config error " + e);
                            LJJLJLI("audio select config parse error " + e);
                            return;
                        }
                    }
                    str2 = "unknown reason";
                } else {
                    str2 = "chorus open not support ";
                }
            } else {
                str2 = "scene " + strValueOf + " is not in config map";
            }
            LJJLJLI(str2);
        }
    }

    @Override // X.C0CBI
    public final void LJZL(boolean z, String reason) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        if (!z) {
            LJI().LJLZ(reason);
        } else {
            LJI().LL(reason);
        }
    }

    @Override // X.C0CBI
    public final void LJJIJL(int i, String source) {
        Intrinsics.checkNotNullParameter(source, "source");
        Client clientLJFF = LJFF();
        if (clientLJFF != null) {
            clientLJFF.setAudioScenario(i);
        }
        if (Intrinsics.areEqual(source, "currentUserSingerChanged")) {
            if (i == 4) {
                LJI().LJIIJJI(RtcAudioScene.REAL_TIME_CHORUS.getValue());
            } else {
                LJI().LJIIJJI(RtcAudioScene.NORMAL.getValue());
            }
        }
    }

    @Override // X.C0CBI
    public final void LJJLIIIJ(String reason, boolean z) throws JSONException {
        Intrinsics.checkNotNullParameter(reason, "reason");
        LJZL(z, reason);
        if (!LinkPanelUtilKt.LJIILIIL(null)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("switchAudioMuteAndPublish ");
            sb.append(!z);
            LJJJJLL(StringBuilderCache.release(sb), !z);
        }
    }

    @Override // X.C0CBI
    public final void LJJLIIIJJI(String interactId, boolean z) {
        Intrinsics.checkNotNullParameter(interactId, "interactId");
        if (z) {
            LJI().LLILL(ILinkMediaManager.StreamType.VIDEO, interactId, "");
            this.u.add(interactId);
        } else {
            LJI().LLJ(ILinkMediaManager.StreamType.VIDEO, interactId, "");
            this.u.remove(interactId);
        }
    }

    @Override // X.C0CBI
    public final void LJJZZI(String interactId, boolean z) {
        Intrinsics.checkNotNullParameter(interactId, "interactId");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("keepMuteRemoteAudioStream, interactId: ");
        sb.append(interactId);
        sb.append(", keepMute: ");
        sb.append(z);
        ALogger.i("RtcManager", StringBuilderCache.release(sb));
        if (z) {
            this.s.add(interactId);
        } else {
            this.s.remove(interactId);
        }
    }

    @Override // X.C0CBI
    public final void LLILLJJLI(boolean z, String reason) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        if (LJFF() != null) {
            if (z) {
                LJI().LLILII(ILinkMediaManager.StreamType.AUDIO, reason);
            } else {
                LJI().LLJI(ILinkMediaManager.StreamType.AUDIO, reason);
            }
            C0CB7.LJJLJ(this.d, z, reason);
            return;
        }
        ALogger.e("RtcManager", "muteAllRemoteAudioStreams but rtc off");
    }

    @Override // X.C0CBI
    public final void LJJII(int i, String source) {
        Intrinsics.checkNotNullParameter(source, "source");
        RtcAudioScene rtcAudioSceneLIZ = C0CL7.LIZ(i);
        if (LJFF() != null) {
            LJI().LJIIJJI(rtcAudioSceneLIZ.getValue());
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
    public final void LJJJJLL(String reason, boolean z) throws JSONException {
        int i;
        boolean z2;
        Intrinsics.checkNotNullParameter(reason, "reason");
        this.y = z;
        if (z) {
            LJI().LLIIIJ(ILinkMediaManager.StreamType.AUDIO, reason);
        } else {
            LJI().LLIIIL(ILinkMediaManager.StreamType.AUDIO, reason);
        }
        boolean z3 = true;
        if (!z) {
            i = 1;
        } else {
            i = 2;
        }
        Iterator<C0CLD> it = this.j.iterator();
        while (it.hasNext()) {
            it.next().LJI(i);
        }
        if (!z) {
            z2 = true;
        } else {
            z2 = false;
        }
        InteractLinkFullLinkMonitor.LJJLIIIJ(z2, reason);
        C0C9E c0c9e = this.d;
        if (z) {
            z3 = false;
        }
        C0CB7.LJLIIIL(c0c9e, z3, reason);
    }

    @Override // X.C0CBI
    public final void LJJJLZIJ(String reason, boolean z) {
        InterfaceC639450Ovs interfaceC639450OvsLIZIZ;
        LiveCore liveCore;
        ILayerControl.ILayer localOriginLayer;
        ILayerControl.ILayer localOriginLayer2;
        Intrinsics.checkNotNullParameter(reason, "reason");
        if (((Boolean) C0Q6W.LJLZ.getValue(null, C0Q6W.LIZ[93])).booleanValue() && (interfaceC639450OvsLIZIZ = LIZIZ()) != null && (liveCore = interfaceC639450OvsLIZIZ.getLiveCore()) != null) {
            boolean z2 = this.q;
            this.q = z;
            if (z) {
                ILayerControl layerControl = liveCore.getLayerControl();
                if (layerControl != null && (localOriginLayer2 = layerControl.getLocalOriginLayer()) != null) {
                    localOriginLayer2.resume();
                }
            } else {
                ILayerControl layerControl2 = liveCore.getLayerControl();
                if (layerControl2 != null && (localOriginLayer = layerControl2.getLocalOriginLayer()) != null) {
                    localOriginLayer.pause();
                }
            }
            C0CB7.LJIIL(reason, z, z2);
        }
    }

    @Override // X.C0CBI
    public final void LJJI(C0CLP rtcManagerData, InterfaceC641520OzD interfaceC641520OzD) {
        InterfaceC316240CLb interfaceC316240CLb;
        Intrinsics.checkNotNullParameter(rtcManagerData, "rtcManagerData");
        Client client = rtcManagerData.LIZ;
        if (client != null) {
            ILinkMediaManager iLinkMediaManagerLJI = LJI();
            StringBuilder sb = StringBuilderCache.get();
            sb.append(C316200CKx.class.getSimpleName());
            sb.append(" setClient");
            iLinkMediaManagerLJI.LLI(client, StringBuilderCache.release(sb));
        }
        Object obj = rtcManagerData.LJFF;
        C641020OyP config = null;
        if ((obj instanceof InterfaceC316240CLb) && (interfaceC316240CLb = (InterfaceC316240CLb) obj) != null) {
            ILinkMediaManager iLinkMediaManagerLJI2 = LJI();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(C316200CKx.class.getSimpleName());
            sb2.append(" setClient");
            iLinkMediaManagerLJI2.LLJIJIL(interfaceC316240CLb, StringBuilderCache.release(sb2));
        }
        C0CL3 c0cl3 = this.e;
        c0cl3.LIZIZ = rtcManagerData.LIZLLL;
        c0cl3.LIZ = LIZIZ();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<String, Object> entry : rtcManagerData.LIZJ.entrySet()) {
            linkedHashMap.put(entry.getKey(), new C0CLT(0, 0, entry.getValue()));
        }
        LJI().LLJILJIL(linkedHashMap);
        if (this.c) {
            Client clientLJFF = LJFF();
            if (clientLJFF != null) {
                config = clientLJFF.getConfig();
            }
            if ((config instanceof C641020OyP) && config != null) {
                config.LJJJLL = interfaceC641520OzD;
            }
        }
        ALogger.e("RtcManager", "GuestLink setClient " + rtcManagerData.LIZJ);
        LJIILL();
    }

    @Override // X.C0CBI
    public final void LJJJI(String str, ByteBuffer byteBuffer, int i) {
        Iterator<C0CLD> it = this.j.iterator();
        while (it.hasNext()) {
            it.next().LIZJ(byteBuffer, i);
        }
    }

    @Override // X.C0CBI
    public final void LLLLLLZZ(String interactId, boolean z, String reason, boolean z2) {
        Intrinsics.checkNotNullParameter(interactId, "interactId");
        Intrinsics.checkNotNullParameter(reason, "reason");
        if (!z) {
            if (this.s.contains(interactId)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("unMuteRemoteAudioStream failed, cause: ");
                sb.append(interactId);
                sb.append(" keep mute, reason: ");
                sb.append(reason);
                ALogger.i("RtcManager", StringBuilderCache.release(sb));
                return;
            }
            LJI().LLJ(ILinkMediaManager.StreamType.AUDIO, interactId, reason);
        } else {
            LJI().LLILL(ILinkMediaManager.StreamType.AUDIO, interactId, reason);
        }
        if (z2) {
            LIZLLL();
        }
        if (z) {
            this.f1443t.add(interactId);
        } else {
            this.f1443t.remove(interactId);
        }
    }
}
