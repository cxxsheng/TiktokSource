package X;

import Y.ARunnableS10S0200100_22;
import Y.ARunnableS358S0100000_22;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.android.live.ai.api.anchor.IAudioCallback;
import com.bytedance.android.live.ai.impl.recognition.asr.engine.AsrEngine;
import com.bytedance.android.live.ai.impl.recognition.asr.task.RecognizeException;
import com.bytedance.android.live.ai.impl.services.asr.ASRModelManager;
import com.bytedance.android.live.ai.impl.services.asr.IASRModelManager$ModelStatus;
import com.bytedance.android.live.ai.impl.services.scheduling.manager.ServiceState;
import com.bytedance.android.live.ai.impl.services.scheduling.manager.ServiceType;
import com.bytedance.android.live.ai.impl.utils.FeatureUtils;
import com.bytedance.android.live.commonui.LiveSettingKeys;
import com.bytedance.android.live.feature.api.IFeatureService;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.foundation.IHostContext;
import com.bytedance.android.livehostapi.foundation.depend.PluginType;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.config.ai.LiveAiAsrConfig;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadHandlerThreadV2;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0Ztu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C918510Ztu extends AbstractC912730Zka implements IAudioCallback, InterfaceC918830ZuQ, InterfaceC918960Zud, InterfaceC918770ZuK, InterfaceC918370Ztg {
    public TransmitHandler h;
    public PthreadHandlerThreadV2 i;
    public C918550Zty j;
    public C918530Ztw k;
    public C918520Ztv l;

    /* renamed from: m, reason: collision with root package name */
    public AbstractC918570Zu0 f2691m;
    public InterfaceC918800ZuN n;
    public String p;
    public final AtomicInteger d = new AtomicInteger(0);
    public final AtomicInteger e = new AtomicInteger(0);
    public volatile boolean f = false;
    public volatile boolean g = false;
    public final ASRModelManager o = ASRModelManager.a;
    public final boolean q = LJJIIZI().isAsrServiceEnabled();
    public final List<InterfaceC918850ZuS> r = new ArrayList();

    @Override // X.InterfaceC918830ZuQ
    public final void LJIIZILJ() {
    }

    @Override // X.AbstractC912730Zka
    public final String LJJI() {
        return "aweme_live_asr";
    }

    @Override // X.AbstractC912730Zka
    public final boolean LJJIII() {
        return true;
    }

    @Override // X.InterfaceC918370Ztg
    public final void LJIIL() {
        LJJIJL();
    }

    @Override // X.InterfaceC912680ZkV
    public final ServiceType getServiceType() {
        return ServiceType.AI_ASR;
    }

    public static LiveAiAsrConfig LJJIIZI() {
        return LiveSettingKeys.LIVE_AI_ASR_CONFIG.getValue();
    }

    public static boolean LJJIJIIJI() {
        String currentUserIdStr;
        IUserService iUserService = (IUserService) ServiceManager.getService(IUserService.class);
        if (iUserService != null && iUserService.user() != null && iUserService.user().getCurrentUserIdStr() != null) {
            currentUserIdStr = iUserService.user().getCurrentUserIdStr();
        } else {
            currentUserIdStr = "0";
        }
        return LiveSettingKeys.LIVE_AI_ASR_CONFIG.getValue().LIZIZ(currentUserIdStr);
    }

    public final InterfaceC918800ZuN LJJIIZ() {
        String str = this.o.LJIIIZ().LIZ;
        C918720ZuF c918720ZuF = new C918720ZuF();
        c918720ZuF.LIZ = new InterfaceC940350aT8() { // from class: X.0aSy
            @Override // X.InterfaceC940350aT8
            public final AsrEngine LIZ(C918710ZuE c918710ZuE) {
                String str2 = c918710ZuE.LIZIZ;
                LiveAiAsrConfig value = C917970Zt2.LJIIIZ.getValue();
                C940270aT0 c940270aT0 = new C940270aT0();
                c940270aT0.LIZJ = ((IHostContext) ServiceManager.getService(IHostContext.class)).appId();
                c940270aT0.LJI = c918710ZuE.LIZJ;
                c940270aT0.LJ = str2;
                c940270aT0.LJFF = AsrEngine.AsrMode.STREAM;
                c940270aT0.LIZLLL = value.getEngineReSampleEnable();
                c940270aT0.LJII = value.getEngineOriginalSampleRate();
                c940270aT0.LIZIZ = value.getEngineOutputVolumeEnable();
                c940270aT0.LIZ = value.getEngineOriginalChannelNum();
                c940270aT0.LJIIIIZZ = value.getEngineReSampleRate();
                if (c940270aT0.LJFF != null) {
                    return new AsrEngine(c940270aT0);
                }
                throw new AssertionError("asr mode not specified");
            }
        };
        c918720ZuF.LIZIZ = str;
        c918720ZuF.LIZJ = false;
        C918710ZuE c918710ZuE = new C918710ZuE(c918720ZuF);
        if (LJJIIZI().LJIILLIIL() == 2) {
            return new C940210aSu(c918710ZuE);
        }
        return new C940220aSv(c918710ZuE);
    }

    public final void LJJIJ() {
        if (this.j == null) {
            this.j = new C918550Zty();
        }
        if (this.k == null) {
            this.k = new C918530Ztw();
        }
        if (this.l == null) {
            this.l = new C918520Ztv();
        }
    }

    public final void LJJIJIL() {
        InterfaceC918800ZuN interfaceC918800ZuN;
        if (this.f) {
            return;
        }
        try {
            if (!this.g || !C936560aN1.LIZJ()) {
                return;
            }
            LJJIJ();
            if (this.n == null) {
                this.n = LJJIIZ();
            }
            if (this.a == ServiceState.ACTIVE && (interfaceC918800ZuN = this.n) != null) {
                interfaceC918800ZuN.LJ(this);
            }
            this.f = true;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.ai.im.rec4.asr.AnchorAsrService", "tryEnableAsrEngine", "java/lang/Exception", ProfileManager.VERSION);
            this.f = false;
        }
    }

    public final void LJJIJL() {
        boolean z;
        TransmitHandler transmitHandler;
        boolean z2 = this.g;
        this.o.getClass();
        if (ASRModelManager.h == IASRModelManager$ModelStatus.VALID) {
            z = true;
        } else {
            z = false;
        }
        this.g = z;
        if (z2 != this.g) {
            if (this.g) {
                if (this.a == ServiceState.ACTIVE && (transmitHandler = this.h) != null) {
                    transmitHandler.post(new ARunnableS358S0100000_22(this, 10));
                    return;
                }
                return;
            }
            this.f = false;
        }
    }

    @Override // X.AbstractC912730Zka
    public final boolean LJJIIJ() {
        try {
            this.f = false;
            this.g = false;
            this.o.getClass();
            ASRModelManager.g.remove(this);
            ((ArrayList) this.r).clear();
            PthreadHandlerThreadV2 pthreadHandlerThreadV2 = this.i;
            if (pthreadHandlerThreadV2 != null) {
                pthreadHandlerThreadV2.quitSafely();
                try {
                    ThreadMethodProxy.join(this.i, 1000L);
                } catch (InterruptedException e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.l.ai.im.rec4.asr.AnchorAsrService", "onDestroyInternal", "java/lang/InterruptedException", ProfileManager.VERSION);
                    ThreadMethodProxy.currentThread().interrupt();
                }
                this.i = null;
                this.h = null;
            }
            this.f2691m = null;
            this.n = null;
            this.j = null;
            this.k = null;
            this.l = null;
            this.p = null;
            this.d.set(0);
            this.e.set(0);
            return true;
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.l.ai.im.rec4.asr.AnchorAsrService", "onDestroyInternal", "java/lang/Exception", ProfileManager.VERSION);
            return false;
        }
    }

    @Override // X.AbstractC912730Zka
    public final boolean LJJII() {
        InterfaceC912590ZkM featureManager;
        try {
            IFeatureService iFeatureService = (IFeatureService) ServiceManager.getService(IFeatureService.class);
            if (iFeatureService == null || (featureManager = iFeatureService.getFeatureManager()) == null) {
                return false;
            }
            List<String> listLJIIJJI = LJJIIZI().LJIIJJI();
            if (listLJIIJJI != null && !listLJIIJJI.contains(featureManager.getFeature("start_live_mode", ""))) {
                return false;
            }
            this.d.set(0);
            this.e.set(0);
            AbstractC918570Zu0 abstractC918570Zu0 = this.f2691m;
            if (abstractC918570Zu0 != null) {
                if (!((ArrayList) abstractC918570Zu0.LJFF).contains(this)) {
                    ((ArrayList) abstractC918570Zu0.LJFF).add(this);
                }
                this.f2691m.LJFF();
                if (RoomContext.vo1().getRoom().getValue() != null) {
                    RoomContext.vo1().getRoom().getValue().getCreateTime();
                }
            }
            C918520Ztv c918520Ztv = this.l;
            if (!((ArrayList) c918520Ztv.LIZ).contains(this)) {
                ((ArrayList) c918520Ztv.LIZ).add(this);
            }
            LJJIJIL();
            return true;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.ai.im.rec4.asr.AnchorAsrService", "onActivateInternal", "java/lang/Exception", ProfileManager.VERSION);
            return false;
        }
    }

    @Override // X.AbstractC912730Zka
    public final boolean LJJIIJZLJL() {
        if (!this.q) {
            return false;
        }
        ASRModelManager aSRModelManager = ASRModelManager.a;
        String str = FeatureUtils.a;
        String packageName = PluginType.AsrSo.getPackageName();
        Intrinsics.checkNotNullExpressionValue(packageName, "getPackageName(...)");
        Integer numLIZ = FeatureUtils.LIZ(packageName);
        if (numLIZ != null && numLIZ.intValue() > 0) {
            int iIntValue = numLIZ.intValue();
            LiveAiAsrConfig liveAiAsrConfig = ASRModelManager.b;
            if (iIntValue >= liveAiAsrConfig.getMinAsrPluginVersion() && numLIZ.intValue() <= liveAiAsrConfig.LJIIL()) {
                List<Integer> asrPluginVersionBlackList = liveAiAsrConfig.getAsrPluginVersionBlackList();
                if (asrPluginVersionBlackList != null && asrPluginVersionBlackList.contains(numLIZ)) {
                    boolean z = C911390ZiQ.LIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("ASR plugin version is blacklisted: ");
                    sb.append(numLIZ);
                    C911390ZiQ.LIZ("LAI-ASRModelManager", StringBuilderCache.release(sb));
                    return false;
                }
                try {
                    LJJIJ();
                    if (this.i == null) {
                        PthreadHandlerThreadV2 pthreadHandlerThreadV2 = new PthreadHandlerThreadV2("ASR-Service", -16);
                        this.i = pthreadHandlerThreadV2;
                        ThreadMethodProxy.start(pthreadHandlerThreadV2);
                        TransmitHandler transmitHandler = new TransmitHandler(this.i.getLooper());
                        QmiHandler.setName2(transmitHandler, "AnchorAsrService_onInitializeInternal_mHandler");
                        this.h = transmitHandler;
                    }
                    if (this.f2691m == null) {
                        if (C918860ZuT.LIZ == null) {
                            if (C917970Zt2.LJIIIZ.getValue().isStreamRecognizeEnabled()) {
                                C918860ZuT.LIZ = new AbstractC918610Zu4() { // from class: X.0Zu1
                                    public long LJIIJ;
                                    public long LJIIJJI;
                                    public int LJIIL;

                                    @Override // X.InterfaceC918870ZuU
                                    public final void LIZ() {
                                        StringBuilder sb2 = StringBuilderCache.get();
                                        sb2.append("flushAudioBuffer: force flush audio buffer, slice index= ");
                                        sb2.append(this.LJ);
                                        sb2.append(", duration= ");
                                        sb2.append(this.LIZJ - this.LIZ);
                                        sb2.append("(ms)");
                                        C918790ZuM.LIZ("ASR-SliceStrategy", StringBuilderCache.release(sb2));
                                        synchronized (this.LJIIIIZZ) {
                                            if (!this.LJI.isEmpty()) {
                                                LIZJ(this.LJ, this.LIZ, this.LIZJ, C284720Az5.LIZ(this.LJI));
                                                ((LinkedList) this.LJI).clear();
                                            }
                                        }
                                        this.LIZ = 0L;
                                        this.LIZIZ = 0L;
                                    }

                                    @Override // X.AbstractC918570Zu0
                                    public final void LIZLLL(long j, long j2) {
                                        synchronized (this.LJIIIIZZ) {
                                            long j3 = this.LJ - j;
                                            if (j3 == 1 || j3 == 2) {
                                                long j4 = this.LIZIZ + j2;
                                                StringBuilder sb2 = StringBuilderCache.get();
                                                sb2.append("last slice index= ");
                                                sb2.append(j);
                                                sb2.append(", current slice index= ");
                                                sb2.append(this.LJ);
                                                sb2.append(",end ts= ");
                                                sb2.append(this.LIZIZ);
                                                sb2.append(" -> ");
                                                sb2.append(j4);
                                                sb2.append(", slice len= ");
                                                sb2.append(this.LIZIZ - this.LIZ);
                                                sb2.append(" -> ");
                                                sb2.append(j4 - this.LIZ);
                                                C918790ZuM.LIZIZ("ASR-SliceStrategy", StringBuilderCache.release(sb2));
                                                if (j4 < this.LIZ) {
                                                } else {
                                                    this.LIZIZ = j4;
                                                }
                                            }
                                        }
                                    }

                                    @Override // X.AbstractC918570Zu0
                                    public final void LIZIZ(long j, ByteBuffer byteBuffer) {
                                        byte[] bArr;
                                        if (this.LIZ == 0) {
                                            this.LIZ = j;
                                            this.LIZIZ = AbstractC918570Zu0.LJI() + j;
                                            LJ(this.LJ);
                                            this.LJIIL = 0;
                                            this.LJIIJJI = this.LIZ;
                                            this.LJIIJJI = this.LJIIJ + C917970Zt2.LJIIIZ.getValue().getAudioSliceDurationStream();
                                            LJII(this.LJ, this.LJIIL);
                                            StringBuilder sb2 = StringBuilderCache.get();
                                            sb2.append("slice index: ");
                                            sb2.append(this.LJ);
                                            sb2.append(", micro slice index: ");
                                            sb2.append(this.LJIIL);
                                            C918790ZuM.LIZ("ASR-SliceStrategy", StringBuilderCache.release(sb2));
                                        }
                                        if (j <= this.LIZIZ) {
                                            synchronized (this.LJIIIIZZ) {
                                                List<byte[]> list = this.LJI;
                                                if (byteBuffer == null) {
                                                    bArr = new byte[0];
                                                } else {
                                                    int iRemaining = byteBuffer.remaining();
                                                    bArr = new byte[iRemaining];
                                                    byteBuffer.get(bArr, 0, iRemaining);
                                                }
                                                ((LinkedList) list).add(bArr);
                                            }
                                        }
                                        if (j >= this.LJIIJJI) {
                                            synchronized (this.LJIIIIZZ) {
                                                C284720Az5.LIZ(this.LJI);
                                                StringBuilder sb3 = StringBuilderCache.get();
                                                sb3.append("slice index: ");
                                                sb3.append(this.LJ);
                                                sb3.append(", micro slice index: ");
                                                sb3.append(this.LJIIL);
                                                C918790ZuM.LIZ("ASR-SliceStrategy", StringBuilderCache.release(sb3));
                                                Iterator it = ((ArrayList) this.LJFF).iterator();
                                                while (it.hasNext()) {
                                                    InterfaceC918830ZuQ interfaceC918830ZuQ = (InterfaceC918830ZuQ) it.next();
                                                    if (interfaceC918830ZuQ instanceof InterfaceC918840ZuR) {
                                                        ((InterfaceC918840ZuR) interfaceC918830ZuQ).LJI();
                                                    }
                                                }
                                                ((LinkedList) this.LJI).clear();
                                            }
                                            this.LJIIL++;
                                            this.LJIIJ = j;
                                            this.LJIIJJI = C917970Zt2.LJIIIZ.getValue().getAudioSliceDurationStream() + j;
                                            int i = this.LJ;
                                            LJII(i, i);
                                        }
                                        if (j >= this.LIZIZ) {
                                            synchronized (this.LJIIIIZZ) {
                                                LIZJ(this.LJ, this.LIZ, this.LIZIZ, C284720Az5.LIZ(this.LJI));
                                                ((LinkedList) this.LJI).clear();
                                            }
                                            StringBuilder sb4 = StringBuilderCache.get();
                                            sb4.append("slice index: ");
                                            sb4.append(this.LJ);
                                            sb4.append(", micro slice index: ");
                                            sb4.append(this.LJIIL);
                                            C918790ZuM.LIZ("ASR-SliceStrategy", StringBuilderCache.release(sb4));
                                            this.LJ++;
                                            this.LIZ = j;
                                            this.LIZIZ = AbstractC918570Zu0.LJI() + j;
                                            LJ(this.LJ);
                                            this.LJIIL = 0;
                                            this.LJIIJJI = this.LIZ;
                                            this.LJIIJJI = this.LJIIJ + C917970Zt2.LJIIIZ.getValue().getAudioSliceDurationStream();
                                            LJII(this.LJ, this.LJIIL);
                                        }
                                    }
                                };
                            } else {
                                C918860ZuT.LIZ = new AbstractC918570Zu0() { // from class: X.0Zu2
                                    @Override // X.InterfaceC918870ZuU
                                    public final void LIZ() {
                                        StringBuilder sb2 = StringBuilderCache.get();
                                        sb2.append("flushAudioBuffer: force flush audio buffer, slice index= ");
                                        sb2.append(this.LJ);
                                        sb2.append(", duration= ");
                                        sb2.append(this.LIZJ - this.LIZ);
                                        sb2.append("(ms)");
                                        C918790ZuM.LIZ("ASR-SliceStrategy", StringBuilderCache.release(sb2));
                                        synchronized (this.LJIIIIZZ) {
                                            if (!this.LJI.isEmpty()) {
                                                LIZJ(this.LJ, this.LIZ, this.LIZJ, C284720Az5.LIZ(this.LJI));
                                                ((LinkedList) this.LJI).clear();
                                            }
                                        }
                                        this.LIZ = 0L;
                                        this.LIZIZ = 0L;
                                    }

                                    @Override // X.AbstractC918570Zu0
                                    public final void LIZIZ(long j, ByteBuffer byteBuffer) {
                                        byte[] bArr;
                                        if (this.LIZ == 0) {
                                            this.LIZ = j;
                                            this.LIZIZ = AbstractC918570Zu0.LJI() + j;
                                            LJ(this.LJ);
                                        }
                                        if (j <= this.LIZIZ) {
                                            synchronized (this.LJIIIIZZ) {
                                                List<byte[]> list = this.LJI;
                                                if (byteBuffer == null) {
                                                    bArr = new byte[0];
                                                } else {
                                                    int iRemaining = byteBuffer.remaining();
                                                    bArr = new byte[iRemaining];
                                                    byteBuffer.get(bArr, 0, iRemaining);
                                                }
                                                ((LinkedList) list).add(bArr);
                                            }
                                        }
                                        if (j >= this.LIZIZ) {
                                            synchronized (this.LJIIIIZZ) {
                                                LIZJ(this.LJ, this.LIZ, this.LIZIZ, C284720Az5.LIZ(this.LJI));
                                                ((LinkedList) this.LJI).clear();
                                            }
                                            this.LJ++;
                                            this.LIZ = j;
                                            this.LIZIZ = j + AbstractC918570Zu0.LJI();
                                            LJ(this.LJ);
                                        }
                                    }

                                    @Override // X.AbstractC918570Zu0
                                    public final void LIZLLL(long j, long j2) {
                                        synchronized (this.LJIIIIZZ) {
                                            long j3 = this.LJ - j;
                                            if (j3 == 1 || j3 == 2) {
                                                long j4 = this.LIZIZ + j2;
                                                StringBuilder sb2 = StringBuilderCache.get();
                                                sb2.append("last slice index= ");
                                                sb2.append(j);
                                                sb2.append(", current slice index= ");
                                                sb2.append(this.LJ);
                                                sb2.append(",end ts= ");
                                                sb2.append(this.LIZIZ);
                                                sb2.append(" -> ");
                                                sb2.append(j4);
                                                sb2.append(", slice len= ");
                                                sb2.append(this.LIZIZ - this.LIZ);
                                                sb2.append(" -> ");
                                                sb2.append(j4 - this.LIZ);
                                                C918790ZuM.LIZIZ("ASR-SliceStrategy", StringBuilderCache.release(sb2));
                                                if (j4 < this.LIZ) {
                                                } else {
                                                    this.LIZIZ = j4;
                                                }
                                            }
                                        }
                                    }
                                };
                            }
                        }
                        this.f2691m = C918860ZuT.LIZ;
                    }
                    this.o.getClass();
                    CopyOnWriteArrayList<InterfaceC918370Ztg> copyOnWriteArrayList = ASRModelManager.g;
                    if (!copyOnWriteArrayList.contains(this)) {
                        copyOnWriteArrayList.add(this);
                    }
                    LJJIJL();
                    if (this.g) {
                        return true;
                    }
                    this.o.LIZJ();
                    return true;
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.l.ai.im.rec4.asr.AnchorAsrService", "onInitializeInternal", "java/lang/Exception", ProfileManager.VERSION);
                    return false;
                }
            }
            boolean z2 = C911390ZiQ.LIZ;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("ASR plugin version out of range: ");
            sb2.append(numLIZ);
            sb2.append(", min=");
            sb2.append(liveAiAsrConfig.getMinAsrPluginVersion());
            sb2.append(", max=");
            sb2.append(liveAiAsrConfig.LJIIL());
            C911390ZiQ.LIZ("LAI-ASRModelManager", StringBuilderCache.release(sb2));
            return false;
        }
        boolean z3 = C911390ZiQ.LIZ;
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("ASR plugin version is invalid: ");
        sb3.append(numLIZ);
        C911390ZiQ.LIZ("LAI-ASRModelManager", StringBuilderCache.release(sb3));
        return false;
    }

    @Override // X.InterfaceC918370Ztg
    public final void LJIILJJIL(IASRModelManager$ModelStatus iASRModelManager$ModelStatus) {
        if (this.a == ServiceState.ACTIVE && this.f && C918350Zte.LIZ[iASRModelManager$ModelStatus.ordinal()] == 1) {
            return;
        }
        LJJIJL();
    }

    public static void LJJIJIIJIL(Map map, boolean z) {
        String str;
        HashMap map2 = new HashMap();
        map2.put("anchor_id", null);
        if (z) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        map2.put("status", str);
        if (map != null) {
            map2.putAll(map);
        }
        C2359291HGy.LIZLLL().sendLog("livesdk_asr_recognize", map2, new C274780Aj3(), Room.class);
    }

    @Override // X.InterfaceC918770ZuK
    public final void LJ(C918600Zu3 c918600Zu3, C918780ZuL c918780ZuL) {
        C918820ZuP c918820ZuPLIZIZ;
        try {
            if (LJJIIZI().LJIIIZ() && this.f2691m != null && (c918820ZuPLIZIZ = this.j.LIZIZ(c918600Zu3, c918780ZuL)) != null) {
                AbstractC918570Zu0 abstractC918570Zu0 = this.f2691m;
                abstractC918570Zu0.getClass();
                if (c918820ZuPLIZIZ.LIZ) {
                    abstractC918570Zu0.LIZLLL(c918820ZuPLIZIZ.LIZIZ, c918820ZuPLIZIZ.LIZJ);
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.ai.im.rec4.asr.AnchorAsrService", "onReportSuccess", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v4, types: [X.0ZuJ] */
    @Override // X.InterfaceC918960Zud
    public final void LIZ(C918890ZuW c918890ZuW, RecognizeException recognizeException) {
        C918530Ztw c918530Ztw = this.k;
        c918530Ztw.getClass();
        C918600Zu3 c918600Zu3 = new C918600Zu3();
        c918600Zu3.LIZLLL(c918890ZuW.LIZ);
        String str = (String) ((HashMap) c918890ZuW.LJ).get("asr_model_version");
        if (!TextUtils.isEmpty(str)) {
            c918600Zu3.LJ(str);
        }
        c918600Zu3.LJIIIIZZ(((IUserService) ServiceManager.getService(IUserService.class)).user().getCurrentUser().getIdString());
        c918530Ztw.LIZIZ(c918600Zu3);
        c918530Ztw.LIZ(c918600Zu3, c918890ZuW.LIZIZ, c918890ZuW.LIZJ);
        ?? r1 = new Object() { // from class: X.0ZuJ

            @SerializedName("err_code")
            public int LIZ;

            @SerializedName("err_msg")
            public String LIZIZ;

            public final void LIZ(int i) {
                this.LIZ = i;
            }

            public final void LIZIZ(String str2) {
                this.LIZIZ = str2;
            }
        };
        r1.LIZ(recognizeException.getCode());
        if (!TextUtils.isEmpty(recognizeException.getMessage())) {
            r1.LIZIZ(recognizeException.getMessage());
        }
        C918540Ztx c918540ZtxLIZIZ = c918600Zu3.LIZIZ();
        C918540Ztx c918540Ztx = c918540ZtxLIZIZ;
        if (c918540ZtxLIZIZ == null) {
            c918540Ztx = new C918540Ztx();
        }
        c918540Ztx.LJI(r1);
        c918600Zu3.LJFF(c918540Ztx);
        this.l.LIZ(c918600Zu3);
    }

    /* JADX WARN: Type inference failed for: r3v2, types: [X.0Zu8, java.lang.Object] */
    @Override // X.InterfaceC918960Zud
    public final void LIZIZ(C918890ZuW c918890ZuW, C918700ZuD c918700ZuD) throws JSONException {
        C918530Ztw c918530Ztw = this.k;
        c918530Ztw.getClass();
        C918600Zu3 c918600Zu3 = new C918600Zu3();
        c918600Zu3.LIZLLL(c918890ZuW.LIZ);
        String str = (String) ((HashMap) c918890ZuW.LJ).get("asr_model_version");
        if (!TextUtils.isEmpty(str)) {
            c918600Zu3.LJ(str);
        }
        c918600Zu3.LJIIIIZZ(((IUserService) ServiceManager.getService(IUserService.class)).user().getCurrentUser().getIdString());
        c918530Ztw.LIZIZ(c918600Zu3);
        c918530Ztw.LIZ(c918600Zu3, c918890ZuW.LIZIZ, c918890ZuW.LIZJ);
        if (c918700ZuD != null) {
            C918540Ztx c918540ZtxLIZIZ = c918600Zu3.LIZIZ();
            if (c918540ZtxLIZIZ == null) {
                c918540ZtxLIZIZ = new C918540Ztx();
            }
            if (c918700ZuD.LIZIZ() != null && !c918700ZuD.LIZIZ().isEmpty()) {
                if (c918700ZuD.LIZ() != null) {
                    c918540ZtxLIZIZ.LJIIJ(c918700ZuD.LIZ().LIZ());
                }
                ArrayList arrayList = new ArrayList();
                Iterator<C918680ZuB> it = c918700ZuD.LIZIZ().iterator();
                while (it.hasNext()) {
                    List<C918690ZuC> listLIZIZ = it.next().LIZIZ();
                    if (listLIZIZ != null && !listLIZIZ.isEmpty()) {
                        for (C918690ZuC c918690ZuC : listLIZIZ) {
                            if (c918690ZuC != null && !c918690ZuC.LIZ().isEmpty()) {
                                for (C918660Zu9 c918660Zu9 : c918690ZuC.LIZ()) {
                                    ?? r3 = new Object() { // from class: X.0Zu8

                                        @SerializedName("confidence")
                                        public double LIZ;

                                        @SerializedName("end_time")
                                        public long LIZIZ;

                                        @SerializedName("start_time")
                                        public long LIZJ;

                                        @SerializedName("text")
                                        public String LIZLLL;

                                        public final void LIZ(double d) {
                                            this.LIZ = d;
                                        }

                                        public final void LIZIZ(long j) {
                                            this.LIZIZ = j;
                                        }

                                        public final void LIZJ(long j) {
                                            this.LIZJ = j;
                                        }

                                        public final void LIZLLL(String str2) {
                                            this.LIZLLL = str2;
                                        }
                                    };
                                    r3.LIZLLL(c918660Zu9.LIZLLL());
                                    r3.LIZJ(c918660Zu9.LIZJ());
                                    r3.LIZIZ(c918660Zu9.LIZIZ());
                                    r3.LIZ(c918660Zu9.LIZ());
                                    arrayList.add(r3);
                                }
                            }
                        }
                    }
                }
                c918540ZtxLIZIZ.LJIIJJI(arrayList);
            }
            c918600Zu3.LJFF(c918540ZtxLIZIZ);
            C918540Ztx c918540ZtxLIZIZ2 = c918600Zu3.LIZIZ();
            if (c918540ZtxLIZIZ2 == null) {
                c918540ZtxLIZIZ2 = new C918540Ztx();
            }
            if (c918700ZuD.LIZIZ() != null && !c918700ZuD.LIZIZ().isEmpty()) {
                JSONObject jSONObject = new JSONObject();
                Iterator<C918680ZuB> it2 = c918700ZuD.LIZIZ().iterator();
                while (it2.hasNext()) {
                    List<C918620Zu5> listLIZ = it2.next().LIZ();
                    if (listLIZ != null && !listLIZ.isEmpty()) {
                        for (C918620Zu5 c918620Zu5 : listLIZ) {
                            if (c918620Zu5.LIZ() != null) {
                                JSONObject jSONObject2 = new JSONObject();
                                try {
                                    jSONObject2.putOpt("prob", Float.valueOf(c918620Zu5.LIZ().LIZ()));
                                    jSONObject.putOpt("&lt;cant&gt;", jSONObject2);
                                } catch (JSONException e) {
                                    CatcherTrace.reportThrowable(e, "c.b.a.l.ai.im.rec4.asr.rep7.def10", "alan3det5", "org/json/JSONException", ProfileManager.VERSION);
                                }
                            }
                            if (c918620Zu5.LIZIZ() != null) {
                                JSONObject jSONObject3 = new JSONObject();
                                try {
                                    jSONObject3.putOpt("prob", Float.valueOf(c918620Zu5.LIZIZ().LIZ()));
                                    jSONObject.putOpt("&lt;mand&gt;", jSONObject3);
                                } catch (JSONException e2) {
                                    CatcherTrace.reportThrowable(e2, "c.b.a.l.ai.im.rec4.asr.rep7.def10", "alan3det5", "org/json/JSONException", ProfileManager.VERSION);
                                }
                            }
                            if (c918620Zu5.LIZJ() != null) {
                                JSONObject jSONObject4 = new JSONObject();
                                try {
                                    jSONObject4.putOpt("prob", Float.valueOf(c918620Zu5.LIZJ().LIZ()));
                                    jSONObject.putOpt("&lt;sc&gt;", jSONObject4);
                                } catch (JSONException e3) {
                                    CatcherTrace.reportThrowable(e3, "c.b.a.l.ai.im.rec4.asr.rep7.def10", "alan3det5", "org/json/JSONException", ProfileManager.VERSION);
                                }
                            }
                        }
                    }
                }
                c918540ZtxLIZIZ2.LJIIIIZZ(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
            }
            c918600Zu3.LJFF(c918540ZtxLIZIZ2);
        }
        this.l.LIZ(c918600Zu3);
        Iterator it3 = ((ArrayList) this.r).iterator();
        while (it3.hasNext()) {
            ((InterfaceC918850ZuS) it3.next()).LIZ();
        }
    }

    @Override // X.InterfaceC918830ZuQ
    public final void LJFF(int i, long j, long j2, byte[] bArr) {
        Long l;
        if (bArr.length != 0 && this.n != null && LJJIIZI().isAudioRecognizerEnabled() && this.a == ServiceState.ACTIVE && C912500ZkD.LIZ().isReady() && this.f2691m != null && this.g && this.f && this.n != null && this.g) {
            if (LJJIIZI().enableDynamicSkip()) {
                Pair<Boolean, Map<String, String>> pairLIZ = this.b.LIZ(LJJIIZI().LJIIIIZZ());
                if (!pairLIZ.getFirst().booleanValue()) {
                    LJJIJIIJIL(pairLIZ.getSecond(), false);
                    return;
                }
            }
            HashMap map = new HashMap();
            if (this.p == null && (l = this.o.LJIIIZ().LIZIZ) != null) {
                this.p = String.valueOf(l);
            }
            map.put("asr_model_version", this.p);
            this.n.LIZJ(new C918890ZuW(i, j, j2, bArr, map));
            LJJIJIIJIL(null, true);
        }
    }

    @Override // com.bytedance.android.live.ai.api.anchor.IAudioCallback
    public final void onAudioReceived(Buffer buffer, int i, int i2, int i3, long j) {
        this.d.incrementAndGet();
        TransmitHandler transmitHandler = this.h;
        if (transmitHandler != null) {
            transmitHandler.post(new ARunnableS10S0200100_22(this, buffer, i, i2, i3, j, 1));
        }
    }
}
