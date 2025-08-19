package X;

import Y.ARunnableS351S0100000_15;
import android.os.Handler;
import android.text.TextUtils;
import androidx.core.view.MotionEventCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.livelinksdk.Client;
import com.bytedance.android.livelinksdk.livertc.RTCEngineProxy;
import com.bytedance.android.livelinksdk.model.Config;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.realx.base.ThreadUtils;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadHandlerThreadV2;
import com.ss.avframework.effect.EffectWrapper;
import com.ss.avframework.engine.AudioDeviceModule;
import com.ss.avframework.livestreamv2.core.LiveCore;
import com.ss.avframework.livestreamv2.filter.FindContourInfo;
import com.ss.avframework.livestreamv2.filter.IFilterManager;
import com.ss.avframework.livestreamv2.utils.TinyGLTextureFrameBufferPool;
import com.ss.avframework.livestreamv2.utils.TinyTextureBufferPool;
import com.ss.avframework.livestreamv2.utils.ZlibCompressUtils;
import com.ss.avframework.opengl.GLThreadManager;
import com.ss.avframework.utils.AVLog;
import com.ss.avframework.utils.LibraryLoader;
import com.ss.bytertc.engine.RTCEngine;
import com.ss.bytertc.engine.data.SEICountPerFrame;
import com.ss.bytertc.engine.data.StreamIndex;
import com.ss.bytertc.engine.loader.RTCNativeLibraryLoader;
import com.ss.bytertc.engine.utils.LogUtil;
import com.xiaomi.mipush.sdk.Constants;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0Oxq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C640670Oxq implements InterfaceC630700Ohl, InterfaceC640650Oxo, LiveCore.ILiveForInteractListener, IFilterManager.FindContourListener {
    public static final AtomicInteger LJIJJ = new AtomicInteger(0);
    public final C639920Owd LIZIZ;
    public final Map<String, Integer> LIZJ;
    public C641020OyP LIZLLL;
    public Runnable LJ;
    public boolean LJFF;
    public final C639860OwX LJII;
    public final ArrayList<Client> LJIIIIZZ;
    public String LJIIIZ;
    public C641990Ozy LJIIJ;
    public final LiveCore LJIILJJIL;
    public final LiveCore.Builder.ILogMonitor LJIILL;
    public final JSONObject LJIILLIIL;
    public InterfaceC631650OjI LJIIZILJ;
    public final Object LJI = new Object();
    public JSONObject LJIIJJI = null;
    public String LJIIL = "";
    public String LJIILIIL = "";
    public boolean LJIJ = false;
    public boolean LJIJI = false;

    public static void LIZLLL(LiveCore liveCore, List list) {
        if (HeliosOptimize.shouldSkip(9200017, liveCore)) {
            liveCore.start((List<String>) list);
            return;
        }
        Object[] objArr = {list};
        if (HeliosOptimize.shouldSkip(9200017, liveCore, objArr)) {
            liveCore.start((List<String>) list);
            return;
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Ljava/util/List;)V");
        extraInfo.setHashTokenValue(2028483972);
        extraInfo.psm = 0;
        if (heliosApiHook.preInvoke(9200017, "com/ss/avframework/livestreamv2/core/LiveCore", "start", liveCore, objArr, "void", extraInfo).isIntercept()) {
            return;
        }
        liveCore.start((List<String>) list);
    }

    @Override // com.ss.avframework.livestreamv2.core.LiveCore.ILiveForInteractListener
    public final void onWarning(int i, int i2, int i3, Object... objArr) {
    }

    public final void LJIILL() {
        synchronized (this.LJI) {
            Runnable runnable = this.LJ;
            if (runnable != null) {
                runnable.run();
            }
            this.LJ = null;
        }
    }

    public final synchronized void LIZIZ() {
        ArrayList<Client> arrayList = this.LJIIIIZZ;
        if (arrayList != null && arrayList.size() == 0 && C640690Oxs.LIZJ() != null && !C640690Oxs.LIZJ().post(new Runnable() { // from class: X.0Oxu
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C640670Oxq c640670Oxq = this.a;
                C641990Ozy c641990Ozy = c640670Oxq.LJIIJ;
                if (c641990Ozy != null) {
                    c641990Ozy.LJFF();
                    c640670Oxq.LJIIJ = null;
                }
                this.a.LJIIJ = null;
            }
        })) {
            C641990Ozy c641990Ozy = this.LJIIJ;
            if (c641990Ozy != null) {
                c641990Ozy.LJFF();
                this.LJIIJ = null;
            }
            this.LJIIJ = null;
        }
    }

    public final boolean LIZJ() {
        int iCurrentTimeMillis = (int) (System.currentTimeMillis() % 100);
        try {
            JSONObject jSONObject = this.LJIIJJI;
            if (jSONObject != null && !jSONObject.isNull("byte")) {
                if (JSONObjectProtectorUtils.getInt(JSONObjectProtectorUtils.getJSONObject(this.LJIIJJI, "byte"), this.LIZLLL.LJIILJJIL.toString()) <= iCurrentTimeMillis) {
                    return false;
                }
                return true;
            }
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.liv6.int8", "chvenclimixper14", "org/json/JSONException", ProfileManager.VERSION);
        }
        return false;
    }

    public final void LJIIIZ() {
        C641020OyP c641020OyP = this.LIZLLL;
        if (c641020OyP != null) {
            c641020OyP.LJJJLIIL = null;
        }
        ArrayList<Client> arrayList = this.LJIIIIZZ;
        if (arrayList != null && !arrayList.isEmpty()) {
            synchronized (this.LJIIIIZZ) {
                Iterator<Client> it = this.LJIIIIZZ.iterator();
                while (it.hasNext()) {
                    Client next = it.next();
                    if (next instanceof C641090OyW) {
                        final C641090OyW c641090OyW = (C641090OyW) next;
                        c641090OyW.getClass();
                        C640690Oxs.LJFF(new Runnable() { // from class: X.0Oxw
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                C641100OyX c641100OyX;
                                C640920OyF c640920OyF;
                                AVLog.ioi("ClientImpl", "restartServerMix");
                                c641090OyW.LJII.LJI("sendSdkControlMsg", "restartServerMix");
                                C641020OyP c641020OyP2 = c641090OyW.LJIIJJI;
                                if (c641020OyP2.LJIIJJI == Config.Character.ANCHOR && c641020OyP2.LJJIJIIJI != Config.MixStreamType.NONE && c641020OyP2.LJJJLL != null && !c641020OyP2.LIZIZ() && (c640920OyF = (c641100OyX = c641090OyW.LJIIL).LJIIJ) != null && c641100OyX.LJIIL != null) {
                                    c640920OyF.LJ();
                                    String strLIZLLL = c641100OyX.LIZ.LIZ().LIZLLL();
                                    c641100OyX.LJIIL.LJIJ();
                                    String strLIZLLL2 = c641100OyX.LIZ.LIZ().LIZLLL();
                                    StringBuilder sb = StringBuilderCache.get();
                                    sb.append("change server mix url from: ");
                                    sb.append(strLIZLLL);
                                    sb.append(", to: ");
                                    sb.append(strLIZLLL2);
                                    AVLog.ioi("StreamMixManager", StringBuilderCache.release(sb));
                                    String strReplace = UUID.randomUUID().toString().replace(Constants.ACCEPT_TIME_SEPARATOR_SERVER, "");
                                    c641100OyX.LJIL = strReplace;
                                    c641100OyX.LJIIJ = new C640910OyE(c641100OyX.LIZIZ, c641100OyX, strReplace, c641100OyX.LIZ, false);
                                    c641100OyX.LIZJ();
                                    c641100OyX.LJIIIZ.LJJLIIIJLLLLLLLZ();
                                }
                            }
                        });
                    }
                }
            }
        }
    }

    @Override // X.InterfaceC630700Ohl
    public final synchronized void dispose() {
        if (this.LJFF) {
            return;
        }
        this.LJFF = true;
        IFilterManager videoFilterMgr = this.LJIILJJIL.getVideoFilterMgr();
        if (videoFilterMgr != null) {
            videoFilterMgr.setFindContourListener(null);
        }
        LJIILJJIL();
        C639860OwX c639860OwX = this.LJII;
        if (c639860OwX != null) {
            LiveCore liveCore = c639860OwX.a;
            if (liveCore != null) {
                liveCore.removeTextureFrameAvailableListener(c639860OwX);
                c639860OwX.a.removeAudioFrameAvailableListener(c639860OwX);
            }
            c639860OwX.h = false;
        }
        C640690Oxs.LJFF(new Runnable() { // from class: X.0Owa
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C639860OwX c639860OwX2 = this.a.LJII;
                if (c639860OwX2 != null) {
                    if (c639860OwX2.f != null) {
                        c639860OwX2.f = null;
                    }
                    if (c639860OwX2.e != null) {
                        c639860OwX2.e = null;
                    }
                    C639930Owe c639930Owe = c639860OwX2.d;
                    if (c639930Owe != null) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("AudioSink create count ");
                        sb.append(c639930Owe.LIZLLL);
                        sb.append(", destroy count ");
                        sb.append(c639930Owe.LJ);
                        AVLog.iow("InteractAudioSinkFactory", StringBuilderCache.release(sb));
                        c639860OwX2.d = null;
                    }
                    C639880OwZ c639880OwZ = c639860OwX2.c;
                    if (c639880OwZ != null) {
                        if (!((ConcurrentHashMap) c639880OwZ.LJ).isEmpty()) {
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append(((ConcurrentHashMap) c639880OwZ.LJ).size());
                            sb2.append(" InteractVideoSink has not been released.");
                            String strRelease = StringBuilderCache.release(sb2);
                            AVLog.iow("InteractVideoSinkFactory", strRelease);
                            AVLog.logKibana(5, "InteractVideoSinkFactory", strRelease, null);
                            Iterator it = ((ConcurrentHashMap) c639880OwZ.LJ).entrySet().iterator();
                            while (it.hasNext()) {
                                C639910Owc c639910Owc = (C639910Owc) ((Map.Entry) it.next()).getValue();
                                if (c639910Owc != null) {
                                    c639910Owc.LIZLLL();
                                    it.remove();
                                }
                            }
                        }
                        TinyTextureBufferPool tinyTextureBufferPool = c639880OwZ.LIZIZ;
                        if (tinyTextureBufferPool != null) {
                            c639880OwZ.LIZLLL.post(new ARunnableS351S0100000_15(tinyTextureBufferPool, 0));
                        }
                        TinyGLTextureFrameBufferPool tinyGLTextureFrameBufferPool = c639880OwZ.LIZJ;
                        if (tinyGLTextureFrameBufferPool != null) {
                            c639880OwZ.LIZLLL.post(new ARunnableS351S0100000_15(tinyGLTextureFrameBufferPool, 1));
                        }
                        c639860OwX2.c = null;
                    }
                }
            }
        });
        C640690Oxs.LIZ();
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0076  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIL() {
        /*
            r10 = this;
            java.lang.String r1 = "InteractEngineImpl"
            java.lang.String r0 = "Start RtcMixStream"
            com.ss.avframework.utils.AVLog.iod(r1, r0)
            X.0Owd r0 = r10.LIZIZ
            com.ss.avframework.livestreamv2.core.LiveCore r6 = r0.LIZ()
            if (r6 == 0) goto L59
            java.lang.String r0 = "livecore switch audio mode to MODE_VOICE_COMMUNICATION"
            com.ss.avframework.utils.AVLog.iod(r1, r0)
            r0 = 7
            r6.switchAudioMode(r0)
            X.0Owd r0 = r10.LIZIZ
            com.bytedance.android.livelinksdk.model.Config$MixStreamType r1 = r0.LIZJ
            com.bytedance.android.livelinksdk.model.Config$MixStreamType r0 = com.bytedance.android.livelinksdk.model.Config.MixStreamType.SERVER_MIX
            if (r1 != r0) goto L59
            r2 = 9200027(0x8c619b, float:1.2891984E-38)
            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r2, r6)
            if (r0 != 0) goto L76
            r1 = 0
            java.lang.Object[] r7 = new java.lang.Object[r1]
            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r2, r6, r7)
            if (r0 != 0) goto L76
            com.bytedance.helios.statichook.api.HeliosApiHook r2 = new com.bytedance.helios.statichook.api.HeliosApiHook
            r2.<init>()
            com.bytedance.helios.statichook.api.ExtraInfo r9 = new com.bytedance.helios.statichook.api.ExtraInfo
            java.lang.String r0 = "()V"
            r9.<init>(r1, r0)
            r0 = -1237301164(0xffffffffb6404854, float:-2.865233E-6)
            r9.setHashTokenValue(r0)
            r9.psm = r1
            r3 = 9200027(0x8c619b, float:1.2891984E-38)
            java.lang.String r4 = "com/ss/avframework/livestreamv2/core/LiveCore"
            java.lang.String r5 = "stop"
            java.lang.String r8 = "void"
            com.bytedance.helios.statichook.api.Result r0 = r2.preInvoke(r3, r4, r5, r6, r7, r8, r9)
            boolean r0 = r0.isIntercept()
            if (r0 == 0) goto L76
        L59:
            X.0OyP r0 = r10.LIZLLL
            boolean r0 = r0.LJL
            if (r0 == 0) goto L75
            X.0Owd r0 = r10.LIZIZ
            java.lang.String r1 = r0.LIZIZ
            r0.LIZIZ()
            X.0Owd r0 = r10.LIZIZ
            java.lang.String r0 = r0.LIZIZ
            boolean r0 = r1.equals(r0)
            r0 = r0 ^ 1
            if (r0 == 0) goto L75
            r10.LJIIIZ()
        L75:
            return
        L76:
            r6.stop()
            goto L59
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C640670Oxq.LJIIL():void");
    }

    public final void LJIILJJIL() {
        synchronized (this.LJIIIIZZ) {
            ArrayList<Client> arrayList = this.LJIIIIZZ;
            if (arrayList != null && arrayList.size() > 0) {
                Iterator<Client> it = this.LJIIIIZZ.iterator();
                while (it.hasNext()) {
                    Client next = it.next();
                    if (next != null) {
                        next.stop();
                    }
                }
                this.LJIIIIZZ.clear();
            }
        }
        if (C640690Oxs.LIZJ() != null && !C640690Oxs.LIZJ().post(new Runnable() { // from class: X.0Oxt
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C640670Oxq c640670Oxq = this.a;
                C641990Ozy c641990Ozy = c640670Oxq.LJIIJ;
                if (c641990Ozy != null) {
                    c641990Ozy.LJFF();
                    c640670Oxq.LJIIJ = null;
                }
                this.a.LJIIJ = null;
            }
        })) {
            C641990Ozy c641990Ozy = this.LJIIJ;
            if (c641990Ozy != null) {
                c641990Ozy.LJFF();
                this.LJIIJ = null;
            }
            this.LJIIJ = null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x003f A[PHI: r0
      0x003f: PHI (r0v10 int) = (r0v9 int), (r0v80 int) binds: [B:8:0x0039, B:10:0x003d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x006c A[PHI: r3
      0x006c: PHI (r3v2 float) = (r3v1 float), (r3v7 float) binds: [B:19:0x0064, B:21:0x006a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00b9 A[PHI: r0
      0x00b9: PHI (r0v33 int) = (r0v32 int), (r0v73 int) binds: [B:35:0x00b3, B:37:0x00b7] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:6:0x002e A[PHI: r0
      0x002e: PHI (r0v7 int) = (r0v6 int), (r0v81 int) binds: [B:3:0x0028, B:5:0x002c] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIJ() {
        /*
            Method dump skipped, instructions count: 424
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C640670Oxq.LJIJ():void");
    }

    @Override // X.InterfaceC630700Ohl
    public final void LIZ(C644960PBj c644960PBj) {
        this.LJIIZILJ = c644960PBj;
    }

    public final void LJIIIIZZ(final String str) {
        Handler handlerLIZIZ = C640690Oxs.LIZIZ();
        if (handlerLIZIZ != null) {
            handlerLIZIZ.post(new Runnable() { // from class: X.0HB7
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() throws JSONException {
                    JSONObject jSONObject = new JSONObject();
                    try {
                        jSONObject.put("event_key", "create_interact_client_fail");
                        jSONObject.put("message", str);
                        LiveCore.Builder.ILogMonitor iLogMonitor = this.b.LJIILL;
                        if (iLogMonitor != null) {
                            iLogMonitor.onLogMonitor("live_client_monitor_log", jSONObject);
                        }
                    } catch (JSONException e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.liv6.InteractEngineImpl$3", "ru", "org/json/JSONException", ProfileManager.VERSION);
                        AVLog.ioe("live_client_monitor_log", String.valueOf(e));
                    }
                }
            });
        }
    }

    public final int LJII(String str) {
        synchronized (this.LIZJ) {
            for (Map.Entry entry : ((HashMap) this.LIZJ).entrySet()) {
                if (((String) entry.getKey()).equals(str)) {
                    return ((Integer) entry.getValue()).intValue();
                }
            }
            int iIncrementAndGet = LJIJJ.incrementAndGet();
            ((HashMap) this.LIZJ).put(str, Integer.valueOf(iIncrementAndGet));
            return iIncrementAndGet;
        }
    }

    public final int LJIIJ(C641020OyP c641020OyP) throws JSONException {
        try {
            JSONObject jSONObject = this.LJIILLIIL;
            if (jSONObject == null) {
                return -1;
            }
            jSONObject.put("rtc.aid", c641020OyP.LJII);
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put(Constants.EXTRA_KEY_APP_VERSION, c641020OyP.LJIIIIZZ);
            jSONObject2.put("app_min_version", c641020OyP.LJIIIZ);
            jSONObject2.put("app_channel", c641020OyP.LJI);
            jSONObject.put("rtc.common_extra_info", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2));
            return 0;
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.liv6.int8", "sertpar2", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return 0;
        }
    }

    public final void LJIIJJI(C641090OyW c641090OyW) throws JSONException {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Start client： ");
        sb.append(c641090OyW);
        sb.append("");
        AVLog.iod("InteractEngineImpl", StringBuilderCache.release(sb));
        LJIIL();
        C639860OwX c639860OwX = this.LJII;
        if (c639860OwX != null && !c639860OwX.h) {
            LiveCore liveCore = c639860OwX.a;
            if (liveCore != null) {
                liveCore.addTextureFrameAvailableListener(c639860OwX);
                c639860OwX.a.addAudioFrameAvailableListener(c639860OwX);
            }
            c639860OwX.h = true;
        }
        AudioDeviceModule adm = this.LJIILJJIL.getADM();
        if (adm != null) {
            adm.enableBuiltInNS(false);
        }
    }

    public final void LJIIZILJ(int i) {
        ArrayList<Client> arrayList = this.LJIIIIZZ;
        if (arrayList != null && !arrayList.isEmpty()) {
            synchronized (this.LJIIIIZZ) {
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("fps", i);
                    JSONObject jSONObjectPut = new JSONObject().put("PushBase", jSONObject);
                    Iterator<Client> it = this.LJIIIIZZ.iterator();
                    while (it.hasNext()) {
                        Client next = it.next();
                        if (next instanceof C641090OyW) {
                            next.updateSdkParams(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectPut));
                        }
                    }
                } finally {
                }
            }
        }
    }

    @Override // X.InterfaceC630700Ohl
    public final Client LJLJJL(final C641020OyP c641020OyP) throws JSONException {
        boolean z;
        boolean z2;
        Config.MixStreamType mixStreamType;
        String str = c641020OyP.LJJLIIIJ;
        if (str != null) {
            try {
                JSONObject jSONObject = this.LJIILLIIL;
                if (jSONObject != null) {
                    jSONObject.put("rtc.ab_label", str);
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.liv6.int8", "deaint4con", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
            boolean zLJFF = LJFF(c641020OyP.LJJLIIIJ, "rtc_ab_android_client_mixer_setup_program_v2", "rtc_enable_client_mixer_setup_program_v2", true);
            boolean zLJFF2 = LJFF(c641020OyP.LJJLIIIJ, "rtc_ab_server_mix_switch_opt", "rtc_enable_server_mix_switch_opt", false);
            c641020OyP.LJL = zLJFF2;
            try {
                this.LJIILLIIL.put("rtc.enable_video_mixer_setup_program_v2", zLJFF);
            } catch (JSONException e2) {
                CatcherTrace.reportThrowable(e2, "c.b.a.liv6.int8", "deaint4con", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
            }
            try {
                this.LJIILLIIL.put("rtc.rtc_enable_server_mix_switch_opt", zLJFF2);
            } catch (JSONException e3) {
                CatcherTrace.reportThrowable(e3, "c.b.a.liv6.int8", "deaint4con", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e3);
            }
        }
        if (c641020OyP.LJIJI && !this.LJIILJJIL.getBuilder().isAlignTo16()) {
            c641020OyP.LJIJI = false;
        }
        this.LJIILJJIL.setPublishMixBgColor(c641020OyP.LJIIL());
        this.LIZLLL = c641020OyP;
        C640570Oxg c640570Oxg = this.LIZIZ.LJIIIIZZ;
        if (c640570Oxg != null) {
            if (c641020OyP.LJIIJJI == Config.Character.ANCHOR) {
                z = true;
                if (c641020OyP.LJJIJIIJI == Config.MixStreamType.NONE) {
                    c641020OyP.LJJIJIIJI = Config.MixStreamType.SERVER_MIX;
                }
            } else {
                z = false;
            }
            if (z) {
                Config.MixStreamType mixStreamType2 = c641020OyP.LJJIJIIJI;
                Config.MixStreamType mixStreamType3 = Config.MixStreamType.NONE;
                if (mixStreamType2 != mixStreamType3 && c641020OyP.LJJIJIL) {
                    JSONObject jSONObject2 = c640570Oxg.mixOnClient;
                    this.LJIIJJI = jSONObject2;
                    if (jSONObject2 != null) {
                        try {
                            AVLog.logKibana(5, "InteractEngineImpl", "mixOnClient Params:" + GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(this.LJIIJJI), null);
                            boolean zLIZJ = LIZJ();
                            C641020OyP c641020OyP2 = this.LIZLLL;
                            if (c641020OyP2.LJJIJIIJI != mixStreamType3) {
                                if (zLIZJ) {
                                    if (this.LIZIZ.LJIIIIZZ.interactUsingRtcClientMix) {
                                        c641020OyP2.LJJIJIIJI = Config.MixStreamType.RTC_CLIENT_MIX;
                                    } else {
                                        c641020OyP2.LJJIJIIJI = Config.MixStreamType.CLIENT_MIX;
                                    }
                                } else {
                                    c641020OyP2.LJJIJIIJI = Config.MixStreamType.SERVER_MIX;
                                }
                            }
                        } catch (Exception e4) {
                            CatcherTrace.reportThrowable(e4, "c.b.a.liv6.int8", "chmixoclip", "java/lang/Exception", ProfileManager.VERSION);
                        }
                    }
                    try {
                        int i = JSONObjectProtectorUtils.getInt(JSONObjectProtectorUtils.getJSONObject(new JSONObject(this.LIZLLL.LIZLLL), "live_rtc_video_param"), "rtc_mix_type");
                        if (i >= 0 && i <= 3 && (i == 0 || i == 1)) {
                            C641020OyP c641020OyP3 = this.LIZLLL;
                            if (i == 1) {
                                mixStreamType = Config.MixStreamType.CLIENT_MIX;
                            } else {
                                mixStreamType = Config.MixStreamType.SERVER_MIX;
                            }
                            c641020OyP3.LJJIJIIJI = mixStreamType;
                        }
                    } catch (JSONException e5) {
                        CatcherTrace.reportThrowable(e5, "c.b.a.liv6.livertc.RTCEngineWrapper", "getMixType", "org/json/JSONException", ProfileManager.VERSION);
                        LogUtil.w("LiveRtcEngine", "parseRTCExtInfo happen exception" + e5.getStackTrace().toString());
                    }
                }
            }
            c641020OyP.LJJIIZI = 5;
            c641020OyP.LJIJ = true;
            c641020OyP.LJJL = false;
            c641020OyP.LJJLI = true;
            LiveCore.Builder builder = this.LIZIZ.LIZ().getBuilder();
            if (z) {
                LJIJ();
            } else {
                Config.MixStreamType mixStreamType4 = c641020OyP.LJJIJIIJI;
                Config.MixStreamType mixStreamType5 = Config.MixStreamType.NONE;
                if (mixStreamType4 != mixStreamType5) {
                    AVLog.iow("InteractEngineImpl", "Guest doesn't need mix stream!");
                    c641020OyP.LJJIJIIJI = mixStreamType5;
                }
            }
            C639920Owd c639920Owd = this.LIZIZ;
            c639920Owd.LIZJ = c641020OyP.LJJIJIIJI;
            if (builder.getAdmType() == 1) {
                z2 = true;
            } else {
                z2 = false;
            }
            c639920Owd.LJII = z2;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("AdmType: ");
            sb.append(builder.getAdmType());
            AVLog.w("InteractEngineImpl", StringBuilderCache.release(sb));
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("AdmType: ");
            sb2.append(builder.getAdmType());
            AVLog.iow("InteractEngineImpl", StringBuilderCache.release(sb2));
            c641020OyP.LIZJ = GLThreadManager.getEGLContext();
            if (c641020OyP.LIZ == null) {
                c641020OyP.LIZ = C640690Oxs.LIZJ();
            }
        }
        final Client[] clientArr = new Client[1];
        Handler handlerLIZJ = C640690Oxs.LIZJ();
        if (handlerLIZJ != null) {
            ThreadUtils.invokeAtFrontUninterruptibly(handlerLIZJ, new Runnable() { // from class: X.0Oxr
                public CallbackRunnable _d_p;

                /* JADX WARN: Removed duplicated region for block: B:101:0x02dd  */
                /* JADX WARN: Removed duplicated region for block: B:104:0x02e4  */
                /* JADX WARN: Removed duplicated region for block: B:112:0x031f  */
                /* JADX WARN: Removed duplicated region for block: B:118:0x0362  */
                /* JADX WARN: Removed duplicated region for block: B:131:0x03b4  */
                /* JADX WARN: Removed duplicated region for block: B:134:0x03f1  */
                /* JADX WARN: Removed duplicated region for block: B:7:0x002f  */
                /* JADX WARN: Removed duplicated region for block: B:94:0x0296  */
                /* JADX WARN: Removed duplicated region for block: B:97:0x02ac  */
                /* JADX WARN: Removed duplicated region for block: B:98:0x02ae  */
                @Override // java.lang.Runnable
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void run() throws org.json.JSONException {
                    /*
                        Method dump skipped, instructions count: 1011
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.RunnableC640680Oxr.run():void");
                }
            });
        }
        return clientArr[0];
    }

    public final void LJ(final String str, JSONObject jSONObject) {
        Handler handlerLIZIZ = C640690Oxs.LIZIZ();
        try {
            final JSONObject jSONObject2 = new JSONObject(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
            if (handlerLIZIZ != null) {
                handlerLIZIZ.post(new Runnable() { // from class: X.0HB8
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        LiveCore.Builder.ILogMonitor iLogMonitor = this.c.LJIILL;
                        if (iLogMonitor != null) {
                            iLogMonitor.onLogMonitor(str, jSONObject2);
                        }
                    }
                });
            }
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.liv6.int8", "olr", "org/json/JSONException", ProfileManager.VERSION);
            AVLog.logToIODevice(6, "InteractEngineImpl", "log report function error", e);
        }
    }

    public final void LJIILLIIL(int i, JSONObject jSONObject) {
        Client.FrameType frameType = Client.FrameType.SEI;
        if (i != 1) {
            if (i != 2) {
                if (i != 3 && i == 4) {
                    frameType = Client.FrameType.METADATA_SEI;
                }
            } else {
                frameType = Client.FrameType.METADATA;
            }
        } else {
            frameType = Client.FrameType.DEFAULT_OCCUPY;
        }
        ArrayList<Client> arrayList = this.LJIIIIZZ;
        if (arrayList != null) {
            Iterator<Client> it = arrayList.iterator();
            while (it.hasNext()) {
                it.next().LLJJIJIL(jSONObject, frameType);
            }
        }
    }

    public C640670Oxq(LiveCore liveCore, C639920Owd c639920Owd) throws NoSuchMethodException, SecurityException {
        this.LJIILJJIL = liveCore;
        synchronized (C640690Oxs.class) {
            if (C640690Oxs.LIZ == null && C640690Oxs.LIZIZ == null) {
                PthreadHandlerThreadV2 pthreadHandlerThreadV2 = new PthreadHandlerThreadV2("InteractWorkThread");
                C640690Oxs.LIZ = pthreadHandlerThreadV2;
                ThreadMethodProxy.start(pthreadHandlerThreadV2);
                TransmitHandler transmitHandler = new TransmitHandler(C640690Oxs.LIZ.getLooper());
                QmiHandler.setName2(transmitHandler, "InteractThreadUtils_initThread_mWorkThreadHandler");
                C640690Oxs.LIZJ = transmitHandler;
                PthreadHandlerThreadV2 pthreadHandlerThreadV22 = new PthreadHandlerThreadV2("InteractLogUploadThread");
                C640690Oxs.LIZIZ = pthreadHandlerThreadV22;
                ThreadMethodProxy.start(pthreadHandlerThreadV22);
                TransmitHandler transmitHandler2 = new TransmitHandler(C640690Oxs.LIZIZ.getLooper());
                QmiHandler.setName2(transmitHandler2, "InteractThreadUtils_initThread_mLogUploadThreadHandler");
                C640690Oxs.LIZLLL = transmitHandler2;
            }
        }
        this.LIZIZ = c639920Owd;
        this.LJIILL = liveCore.getBuilder().getLogMonitor();
        this.LJII = new C639860OwX(this, liveCore, c639920Owd);
        RTCEngine.setRtcNativeLibraryLoader(new RTCNativeLibraryLoader() { // from class: X.0Oiv
            @Override // com.ss.bytertc.engine.loader.RTCNativeLibraryLoader
            public final boolean load(String str) throws JSONException {
                int i;
                try {
                    if (str.contains("bytenn")) {
                        return true;
                    }
                    boolean zLoadLibrary = LibraryLoader.loadLibrary(str);
                    AVLog.ioi("InteractEngineImpl", "RtcNativeLibraryLoader load(" + str + "): " + zLoadLibrary);
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("event_key", "load_rtc_library");
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("loadLibraryPath", str);
                    jSONObject2.put("LibraryLoaderName", "LibraryLoader");
                    jSONObject.put("message", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2));
                    if (zLoadLibrary) {
                        i = 0;
                    } else {
                        i = -1;
                    }
                    jSONObject.put("error_code", i);
                    this.LIZ.LJ("live_client_monitor_log", jSONObject);
                    return zLoadLibrary;
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.liv6.InteractEngineImpl$1", "lo", "java/lang/Exception", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    AVLog.logToIODevice(6, "InteractEngineImpl", "RtcNativeLibraryLoader load(" + str + ") error", e);
                    return false;
                }
            }
        });
        this.LIZJ = new HashMap();
        this.LJIIIIZZ = new ArrayList<>();
        this.LJIILLIIL = new JSONObject();
        try {
            Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.ss.video.rtc.engine.RtcEngine");
            Class<?> clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName2 = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.ss.video.rtc.engine.utils.RtcEglContextChecker");
            Method method = clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getMethod("setRtcEglContextChecker", clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName2);
            if (method != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, null, new Object[]{GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ProxyLancet_newProxyInstance(C640670Oxq.class.getClassLoader(), new Class[]{clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName2}, new InvocationHandler() { // from class: X.0Oha
                    @Override // java.lang.reflect.InvocationHandler
                    public final Object invoke(Object obj, Method method2, Object[] objArr) {
                        boolean z = false;
                        if (objArr == null) {
                            objArr = new Object[0];
                        }
                        if (objArr.length == 0 && method2.getName().equals("EglContextDestoryStart")) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("invoke method: ");
                            sb.append(method2.getName());
                            AVLog.d("InteractEngineImpl", StringBuilderCache.release(sb));
                            GLThreadManager.lockSharedGLContext();
                            return obj;
                        }
                        if (objArr.length == 0 && method2.getName().equals("EglContextDestoryEnd")) {
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("invoke method: ");
                            sb2.append(method2.getName());
                            AVLog.d("InteractEngineImpl", StringBuilderCache.release(sb2));
                            GLThreadManager.unlockSharedGLContext();
                            return obj;
                        }
                        if (objArr.length == 0 && method2.getName().equals("hashCode")) {
                            return Integer.valueOf(hashCode());
                        }
                        if (objArr.length == 1 && method2.getName().equals("equals") && method2.getParameterTypes()[0] == Object.class) {
                            Object obj2 = objArr[0];
                            if (obj2 == null) {
                                return Boolean.FALSE;
                            }
                            if (obj == obj2) {
                                return Boolean.TRUE;
                            }
                            Class<?> cls = obj.getClass();
                            if ((cls.isInstance(obj2) || (Proxy.isProxyClass(obj2.getClass()) && Arrays.equals(obj2.getClass().getInterfaces(), cls.getInterfaces()))) && equals(Proxy.getInvocationHandler(obj2))) {
                                z = true;
                            }
                            return Boolean.valueOf(z);
                        }
                        if (objArr.length == 0 && method2.getName().equals("toString")) {
                            return toString();
                        }
                        return obj;
                    }
                })});
            }
        } catch (ClassNotFoundException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.liv6.int8", "serteglcon5che2", "java/lang/ClassNotFoundException", ProfileManager.VERSION);
        } catch (NoSuchMethodException e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.liv6.int8", "serteglcon5che2", "java/lang/NoSuchMethodException", ProfileManager.VERSION);
        } catch (Exception e3) {
            CatcherTrace.reportThrowable(e3, "c.b.a.liv6.int8", "serteglcon5che2", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e3);
        }
        this.LJIILJJIL.getVideoFilterMgr().setFindContourListener(this);
    }

    public final void LJIJI(Object obj, String str) throws JSONException {
        Object string;
        ByteBuffer byteBufferSlice;
        RTCEngineProxy rTCEngineProxy;
        int size;
        C639830OwU c639830OwU = this.LJII.e;
        if (c639830OwU != null) {
            synchronized (c639830OwU.a) {
                size = c639830OwU.a.size();
            }
            if (size > 0 && (obj instanceof JSONObject)) {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put(str, obj);
                    c639830OwU.LJ(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.liv6.InteractVideoClientFactory", "needSaveSei", "org/json/JSONException", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    AVLog.ioe("InteractVideoClientFactory", "Saving sei failed. ", e);
                }
            } else if ((obj instanceof ByteBuffer) && ZlibCompressUtils.isContourInfo((ByteBuffer) obj)) {
                c639830OwU.LJ(obj);
            } else {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Ignore sei size ");
                sb.append(size);
                sb.append(" is json ");
                sb.append(obj instanceof JSONObject);
                AVLog.logToIODevice2(6, "InteractVideoClientFactory", StringBuilderCache.release(sb), (Throwable) null, "sei-json", 1000);
            }
        }
        Iterator<Client> it = this.LJIIIIZZ.iterator();
        while (it.hasNext()) {
            Client next = it.next();
            if ((next instanceof C641090OyW) && ((C641090OyW) next).LJJJJJL.get()) {
                C641990Ozy c641990Ozy = this.LJIIJ;
                if (c641990Ozy != null && obj != null && obj.toString() != null && !obj.toString().isEmpty()) {
                    boolean z = obj instanceof ByteBuffer;
                    if (z) {
                        string = obj;
                    } else if (obj instanceof JSONObject) {
                        JSONObject jSONObject2 = new JSONObject();
                        try {
                            jSONObject2.put(str, obj);
                        } catch (JSONException e2) {
                            CatcherTrace.reportThrowable(e2, "c.b.a.liv6.livertc.RTCEngineWrapper", "getSEIObject", "org/json/JSONException", ProfileManager.VERSION);
                        }
                        string = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2);
                    } else {
                        string = obj.toString();
                    }
                    if (string instanceof ByteBuffer) {
                        byteBufferSlice = (ByteBuffer) string;
                    } else {
                        if (!(string instanceof String) || string == null) {
                            return;
                        }
                        String str2 = (String) string;
                        int length = str2.length();
                        ByteBuffer byteBuffer = c641990Ozy.LJIJI;
                        if (byteBuffer == null || byteBuffer.capacity() < length + 64) {
                            c641990Ozy.LJIJI = ByteBuffer.allocateDirect(length + 64);
                            if (length > 1024) {
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("sei length ");
                                sb2.append(length);
                                sb2.append(" is too large.");
                                AVLog.iow("LiveRtcEngine", StringBuilderCache.release(sb2));
                            }
                        }
                        int i = 3;
                        while (true) {
                            int i2 = i - 1;
                            if (i <= 0) {
                                return;
                            }
                            int iBuildBufferFromString = EffectWrapper.AlgorithmResult.buildBufferFromString(str2, c641990Ozy.LJIJI);
                            if (iBuildBufferFromString != 0) {
                                if (iBuildBufferFromString <= 0) {
                                    return;
                                }
                                c641990Ozy.LJIJI.position(0);
                                ByteBuffer byteBuffer2 = c641990Ozy.LJIJI;
                                byteBuffer2.limit(Math.min(iBuildBufferFromString, byteBuffer2.capacity()));
                                byteBufferSlice = c641990Ozy.LJIJI.slice();
                            } else {
                                c641990Ozy.LJIJI = ByteBuffer.allocateDirect(c641990Ozy.LJIJI.capacity() * 2);
                                i = i2;
                            }
                        }
                    }
                    if (byteBufferSlice != null && byteBufferSlice.hasRemaining()) {
                        byte[] bArr = new byte[byteBufferSlice.remaining()];
                        byteBufferSlice.get(bArr);
                        if (bArr.length > 0 && (rTCEngineProxy = c641990Ozy.LJIILL) != null) {
                            rTCEngineProxy.sendSEIMessage(StreamIndex.STREAM_INDEX_MAIN, bArr, 0, SEICountPerFrame.SEI_COUNT_PER_FRAME_SINGLE);
                            if (z) {
                                ((ByteBuffer) obj).position(0);
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            }
        }
    }

    public final void LJI(final int i, final String str, final ByteBuffer byteBuffer) {
        Handler handlerLIZJ = C640690Oxs.LIZJ();
        if (handlerLIZJ != null) {
            handlerLIZJ.post(new Runnable() { // from class: X.0OjH
                @Override // java.lang.Runnable
                public final void run() {
                    InterfaceC631650OjI interfaceC631650OjI;
                    C640670Oxq c640670Oxq = this.a;
                    ByteBuffer byteBuffer2 = byteBuffer;
                    int i2 = i;
                    String str2 = str;
                    LiveCore liveCore = c640670Oxq.LJIILJJIL;
                    if (liveCore != null) {
                        LiveCore.Builder builder = liveCore.getBuilder();
                        IFilterManager videoFilterMgr = liveCore.getVideoFilterMgr();
                        if (videoFilterMgr != null && videoFilterMgr.isEnableFindContour() && byteBuffer2 != null && ZlibCompressUtils.isContourInfo(byteBuffer2)) {
                            if (!builder.needMergeRtcExtraDataToLiveStream()) {
                                liveCore.addSeiField(null, byteBuffer2, 1, false, false);
                            }
                            FindContourInfo contourInfoFromByteBuffer = ZlibCompressUtils.getContourInfoFromByteBuffer(byteBuffer2);
                            IFilterManager.ContourDataCallBack contourDataCallBack = videoFilterMgr.getContourDataCallBack();
                            if (contourDataCallBack != null) {
                                contourDataCallBack.onReceivedRemoteData(contourInfoFromByteBuffer);
                            }
                        }
                        if (builder != null && (builder.needMergeRtcExtraDataToLiveStream() || i2 == 9999)) {
                            liveCore.addSeiField(null, byteBuffer2, 1, false, false);
                        }
                        if (i2 != 9999 && (interfaceC631650OjI = c640670Oxq.LJIIZILJ) != null && byteBuffer2 != null) {
                            C641020OyP c641020OyP = c640670Oxq.LIZLLL;
                            if (c641020OyP != null && c641020OyP.LJJIFFI) {
                                interfaceC631650OjI.LIZIZ(str2, byteBuffer2);
                            }
                            String stringFromByteBuffer = EffectWrapper.AlgorithmResult.parseStringFromByteBuffer(0, byteBuffer2);
                            if (stringFromByteBuffer != null) {
                                interfaceC631650OjI.LIZ(stringFromByteBuffer);
                            }
                        }
                    }
                }
            });
        }
    }

    @Override // com.ss.avframework.livestreamv2.filter.IFilterManager.FindContourListener
    public final void onSendFindContourSei(ByteBuffer byteBuffer, long j, int i) throws JSONException {
        if (byteBuffer != null) {
            if (i == 2) {
                LJIJI(byteBuffer, "contour_info");
                return;
            }
            if (i != 1) {
                return;
            }
            byte[] bArr = new byte[byteBuffer.remaining()];
            byteBuffer.get(bArr);
            byteBuffer.position(0);
            String strBytesToHexString = ZlibCompressUtils.bytesToHexString(bArr);
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("data", strBytesToHexString);
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.a.liv6.int8", "osenfincon45sei", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
            LJIJI(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject), "contour_info");
        }
    }

    public final void LJIILIIL(C641090OyW c641090OyW, C641020OyP c641020OyP, RunnableC640850Oy8 runnableC640850Oy8) throws JSONException {
        List<String> urls;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Stop clientFactory at client: ");
        sb.append(c641090OyW);
        AVLog.iod("InteractEngineImpl", StringBuilderCache.release(sb));
        synchronized (this.LJI) {
            this.LJ = runnableC640850Oy8;
        }
        LiveCore liveCoreLIZ = this.LIZIZ.LIZ();
        if (liveCoreLIZ != null) {
            AVLog.iod("InteractEngineImpl", "livecore switch audio mode to MODE_MIC");
            liveCoreLIZ.switchAudioMode(1);
            AudioDeviceModule adm = liveCoreLIZ.getADM();
            if (adm != null) {
                adm.EnableServerCfg();
                adm.enableBuiltInNS(true);
            }
            if (c641020OyP.LJL && this.LIZIZ.LIZJ == Config.MixStreamType.SERVER_MIX && c641020OyP.LJIIJJI == Config.Character.ANCHOR) {
                liveCoreLIZ.setShouldAutoReconnect(true);
                this.LJIILJJIL.setEnableServerMix(false);
                AVLog.ioe("ServerMixOpt", "interactEngine stop setShouldAutoReconnect true");
            }
            if (this.LIZIZ.LIZJ == Config.MixStreamType.SERVER_MIX && (urls = liveCoreLIZ.getUrls()) != null && !urls.isEmpty()) {
                liveCoreLIZ.setPushStreamAfterServerMix(true);
                List<String> urls2 = liveCoreLIZ.getUrls();
                if (!HeliosOptimize.shouldSkip(9200017, liveCoreLIZ)) {
                    Object[] objArr = {urls2};
                    if (!HeliosOptimize.shouldSkip(9200017, liveCoreLIZ, objArr)) {
                        HeliosApiHook heliosApiHook = new HeliosApiHook();
                        ExtraInfo extraInfo = new ExtraInfo(false, "(Ljava/util/List;)V");
                        extraInfo.setHashTokenValue(979252789);
                        extraInfo.psm = 0;
                        if (heliosApiHook.preInvoke(9200017, "com/ss/avframework/livestreamv2/core/LiveCore", "start", liveCoreLIZ, objArr, "void", extraInfo).isIntercept()) {
                            return;
                        }
                    }
                }
                liveCoreLIZ.start(urls2);
            }
        }
    }

    public static boolean LJFF(String str, String str2, String str3, boolean z) {
        if (!TextUtils.isEmpty(str)) {
            try {
                JSONObject jSONObject = new JSONObject(str);
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(str2);
                if (jSONObjectOptJSONObject != null) {
                    return jSONObjectOptJSONObject.optBoolean(str3);
                }
                if (jSONObject.get(str2) instanceof String) {
                    String strOptString = jSONObject.optString(str2);
                    if (!TextUtils.isEmpty(strOptString)) {
                        return new JSONObject(strOptString).optBoolean(str3);
                    }
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.liv6.int8", "paabte", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return z;
    }

    @Override // com.ss.avframework.livestreamv2.core.LiveCore.ILiveForInteractListener
    public final void onInfo(int i, int i2, int i3, Object... objArr) throws JSONException {
        Object obj;
        ArrayList<Client> arrayList;
        if (i != 2) {
            if (i != 3) {
                if (i != 4) {
                    if (i != 15) {
                        if (i != 34) {
                            if (i != 43) {
                                if (i != 39) {
                                    if (i != 40) {
                                        switch (i) {
                                            case MotionEventCompat.AXIS_GENERIC_14 /* 45 */:
                                                if (objArr == null || objArr.length != 4) {
                                                    return;
                                                }
                                                int iIntValue = ((Integer) objArr[0]).intValue();
                                                int iIntValue2 = ((Integer) objArr[1]).intValue();
                                                int iIntValue3 = ((Integer) objArr[2]).intValue();
                                                int iIntValue4 = ((Integer) objArr[3]).intValue();
                                                StringBuilder sb = StringBuilderCache.get();
                                                sb.append("setNetBandwidthCompetitionContrainsParam minBitrateKbps:");
                                                sb.append(iIntValue);
                                                sb.append(", initBitrateKbps:");
                                                sb.append(iIntValue2);
                                                sb.append(", maxBitrateKbps:");
                                                sb.append(iIntValue3);
                                                sb.append(", containScreenMinBitrateKbps:");
                                                sb.append(iIntValue4);
                                                AVLog.ioi("InteractEngineImpl", StringBuilderCache.release(sb));
                                                Iterator<Client> it = this.LJIIIIZZ.iterator();
                                                while (it.hasNext()) {
                                                    it.next().LLILL(iIntValue, iIntValue2, iIntValue3, iIntValue4);
                                                }
                                                return;
                                            case MotionEventCompat.AXIS_GENERIC_15 /* 46 */:
                                                if (objArr == null || objArr.length != 1) {
                                                    return;
                                                }
                                                float fFloatValue = ((Float) objArr[0]).floatValue();
                                                Iterator<Client> it2 = this.LJIIIIZZ.iterator();
                                                while (it2.hasNext()) {
                                                    it2.next().LJLJJL(fFloatValue);
                                                }
                                                return;
                                            case MotionEventCompat.AXIS_GENERIC_16 /* 47 */:
                                                if (objArr == null || objArr.length != 1) {
                                                    return;
                                                }
                                                boolean zBooleanValue = ((Boolean) objArr[0]).booleanValue();
                                                StringBuilder sb2 = StringBuilderCache.get();
                                                sb2.append("setNetBandwidthCompetitionStatus isCompetition:");
                                                sb2.append(zBooleanValue);
                                                AVLog.ioi("InteractEngineImpl", StringBuilderCache.release(sb2));
                                                Iterator<Client> it3 = this.LJIIIIZZ.iterator();
                                                while (it3.hasNext()) {
                                                    it3.next().LLILZ(zBooleanValue);
                                                }
                                                return;
                                            default:
                                                return;
                                        }
                                    }
                                    ArrayList<Client> arrayList2 = this.LJIIIIZZ;
                                    if (arrayList2 == null || arrayList2.isEmpty()) {
                                        return;
                                    }
                                    synchronized (this.LJIIIIZZ) {
                                        Iterator<Client> it4 = this.LJIIIIZZ.iterator();
                                        while (it4.hasNext()) {
                                            Client next = it4.next();
                                            if (next instanceof C641090OyW) {
                                                if (this.LJIILJJIL != null && this.LIZIZ.LIZJ == Config.MixStreamType.RTC_CLIENT_MIX) {
                                                    final C641090OyW c641090OyW = (C641090OyW) next;
                                                    c641090OyW.getClass();
                                                    C640690Oxs.LJFF(new Runnable() { // from class: X.0Oxi
                                                        public CallbackRunnable _d_p;

                                                        @Override // java.lang.Runnable
                                                        public final void run() {
                                                            Config.MixStreamType mixStreamType;
                                                            C641100OyX c641100OyX;
                                                            C640920OyF c640920OyF;
                                                            C641090OyW c641090OyW2 = c641090OyW;
                                                            C641020OyP c641020OyP = c641090OyW2.LJIIJJI;
                                                            if (c641020OyP.LJIIJJI == Config.Character.ANCHOR && (mixStreamType = c641020OyP.LJJIJIIJI) != Config.MixStreamType.NONE && c641020OyP.LJJJLL != null && (c641100OyX = c641090OyW2.LJIIL) != null && mixStreamType == Config.MixStreamType.RTC_CLIENT_MIX && (c640920OyF = c641100OyX.LJIIJ) != null && c640920OyF.LIZ) {
                                                                AVLog.iow("ClientImpl", "resetRtcClientMixVideoTrack!");
                                                                C640920OyF c640920OyF2 = c641090OyW.LJIIL.LJIIJ;
                                                                if (c640920OyF2 != null && (c640920OyF2 instanceof C640560Oxf) && c640920OyF2.LIZ) {
                                                                    final C640560Oxf c640560Oxf = (C640560Oxf) c640920OyF2;
                                                                    c640560Oxf.getClass();
                                                                    TransmitHandler transmitHandler = C640560Oxf.LJJIJIIJIL;
                                                                    if (transmitHandler != null && transmitHandler.getLooper() != null) {
                                                                        C640560Oxf.LJJIJIIJIL.post(new Runnable() { // from class: X.0Ox7
                                                                            public CallbackRunnable _d_p;

                                                                            @Override // java.lang.Runnable
                                                                            public final void run() {
                                                                                C640560Oxf c640560Oxf2 = c640560Oxf;
                                                                                if (c640560Oxf2.LJIIIIZZ != null && c640560Oxf2.LJII != null && c640560Oxf2.LIZ) {
                                                                                    AVLog.iow("RtcClientStreamMixer", "ReSet LiveCore Origin VideoTrack to RtcMix.");
                                                                                    C640560Oxf c640560Oxf3 = c640560Oxf;
                                                                                    c640560Oxf3.LJII.setOriginVideoTrack(c640560Oxf3.LJIIIIZZ.name());
                                                                                }
                                                                            }
                                                                        });
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    });
                                                }
                                                if (this.LJIILJJIL != null && this.LIZIZ.LIZJ == Config.MixStreamType.CLIENT_MIX) {
                                                    ((C641090OyW) next).LJJLIIIJLLLLLLLZ();
                                                }
                                            }
                                        }
                                    }
                                    return;
                                }
                                C639920Owd c639920Owd = this.LIZIZ;
                                String str = c639920Owd.LIZIZ;
                                c639920Owd.LIZIZ();
                                if (!(!str.equals(this.LIZIZ.LIZIZ))) {
                                    return;
                                }
                                LJIIIZ();
                                return;
                            }
                            C639920Owd c639920Owd2 = this.LIZIZ;
                            if (c639920Owd2.LIZJ != Config.MixStreamType.RTC_CLIENT_MIX) {
                                return;
                            }
                            LiveCore.Builder builder = c639920Owd2.LIZ().getBuilder();
                            C640660Oxp c640660OxpLIZ = this.LIZLLL.LIZ();
                            if ((builder.getVideoWidth() == c640660OxpLIZ.LIZ && builder.getVideoHeight() == c640660OxpLIZ.LIZIZ) || (arrayList = this.LJIIIIZZ) == null || arrayList.isEmpty()) {
                                return;
                            }
                            synchronized (this.LJIIIIZZ) {
                                AVLog.iod("InteractEngineImpl", "rtc client video resolution adjust");
                                LJIJ();
                                Iterator<Client> it5 = this.LJIIIIZZ.iterator();
                                while (it5.hasNext()) {
                                    Client next2 = it5.next();
                                    if ((next2 instanceof C641090OyW) && this.LJIILJJIL != null && this.LIZIZ.LIZJ == Config.MixStreamType.RTC_CLIENT_MIX) {
                                        next2.LIZLLL();
                                    }
                                }
                            }
                            return;
                        }
                        LJIIZILJ(i2);
                        return;
                    }
                } else {
                    if (objArr == null || objArr.length <= 1) {
                        return;
                    }
                    Object obj2 = objArr[0];
                    if (!(obj2 instanceof String) || (obj = objArr[1]) == null) {
                        return;
                    }
                    if (i2 == 1) {
                        try {
                            JSONObject jSONObject = new JSONObject();
                            jSONObject.put((String) objArr[0], new JSONObject((String) objArr[1]));
                            LJIILLIIL(3, jSONObject);
                            return;
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.b.a.liv6.int8", "oi", "java/lang/Exception", ProfileManager.VERSION);
                            AVLog.ioe("InteractEngineImpl", "send interact encrypt sei failed", e);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                            return;
                        }
                    }
                    LJIJI(obj, (String) obj2);
                    return;
                }
            } else {
                if (objArr == null || objArr.length <= 1 || !(objArr[0] instanceof String) || objArr[1] == null) {
                    return;
                }
                try {
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put((String) objArr[0], new JSONObject((String) objArr[1]));
                    LJIILLIIL(2, jSONObject2);
                    return;
                } catch (Exception e2) {
                    CatcherTrace.reportThrowable(e2, "c.b.a.liv6.int8", "oi", "java/lang/Exception", ProfileManager.VERSION);
                    AVLog.ioe("InteractEngineImpl", "send interact encrypt metadata failed", e2);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                    return;
                }
            }
        } else {
            ArrayList<Client> arrayList3 = this.LJIIIIZZ;
            if (arrayList3 != null && !arrayList3.isEmpty()) {
                synchronized (this.LJIIIIZZ) {
                    Iterator<Client> it6 = this.LJIIIIZZ.iterator();
                    while (it6.hasNext()) {
                        Client next3 = it6.next();
                        if (next3 instanceof C641090OyW) {
                            next3.LJJLIIIJLLLLLLLZ();
                        }
                    }
                }
            }
        }
        LJIILL();
    }
}
