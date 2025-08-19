package X;

import android.content.Context;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.vcloud.strategy.ILogCallback;
import com.bytedance.vcloud.strategy.IStrategyEventListener;
import com.bytedance.vcloud.strategy.IStrategyStateSupplier;
import com.bytedance.vcloud.strategy.StrategyCenter;
import com.ss.ttvideoengine.DataLoaderHelper;
import com.ss.ttvideoengine.EngineGlobalConfig;
import com.ss.ttvideoengine.TTVideoEngine;
import com.ss.ttvideoengine.log.VideoEventManager;
import com.ss.ttvideoengine.model.IVideoModel;
import com.ss.ttvideoengine.selector.strategy.IGearStrategyListener;
import com.ss.ttvideoengine.utils.TTHelper;
import com.ss.ttvideoengine.utils.TTVideoEngineLog;
import com.xiaomi.mipush.sdk.Constants;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.locks.ReentrantLock;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0IOS, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C0IOS {
    public StrategyCenter LIZ;
    public C0IOM LIZIZ;
    public C0IOX LIZJ;
    public InterfaceC469970IOi LIZLLL;
    public boolean LJ;
    public long LJFF;
    public long LJI;
    public Context LJII;
    public int LJIIIZ;
    public boolean LJIIJ;
    public boolean LJIIJJI;
    public C0IOG LJIIL;
    public WeakReference<InterfaceC445700HSz> LJIILIIL;
    public int LJIIIIZZ = 5;
    public final ReentrantLock LJIILJJIL = new ReentrantLock();
    public C469950IOg LJIILL = null;
    public final Map<Integer, Integer> LJIILLIIL = new ConcurrentHashMap(5);
    public final C469910IOc LJIIZILJ = new C469910IOc();
    public final Map<Integer, Integer> LJIJ = new ConcurrentHashMap();
    public final Map<Integer, String> LJIJI = new ConcurrentHashMap();
    public final Map<Integer, String> LJIJJ = new ConcurrentHashMap();
    public final Map<Integer, Integer> LJIJJLI = new ConcurrentHashMap();
    public final CopyOnWriteArraySet<C0IOU> LJIL = new CopyOnWriteArraySet<>();
    public C0IOY LJJ = null;
    public int LJJI = 0;
    public boolean LJJIFFI = true;
    public float LJJII = -1.0f;
    public final ReentrantLock LJJIII = new ReentrantLock();

    public static final int LIZIZ(int i) {
        if (i == -1) {
            return 0;
        }
        if (i == 0) {
            return 20;
        }
        return (i == 2 || i == 3 || i == 1 || i == 4 || i == 6) ? 10 : -1;
    }

    public static C0IOS LJIIL() {
        return C0IOV.LIZ;
    }

    public final boolean LJIIZILJ() {
        return this.LJIIJJI;
    }

    public final boolean LJIILLIIL() {
        return !this.LJIIJ;
    }

    public final boolean LJIILJJIL() {
        return LJIIIZ().isRunning();
    }

    public final StrategyCenter LJIIIZ() {
        if (this.LIZ == null) {
            this.LJIILJJIL.lock();
            try {
                if (this.LIZ == null) {
                    this.LIZ = new StrategyCenter(new IStrategyEventListener(this) { // from class: X.0IOf
                        public final WeakReference<C0IOS> LIZ;

                        {
                            this.LIZ = new WeakReference<>(this);
                        }

                        @Override // com.bytedance.vcloud.strategy.IStrategyEventListener
                        public final void onEventLog(String str, String str2) {
                            if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("eventName: ");
                                sb.append(str);
                                sb.append(", logInfo: ");
                                sb.append(str2);
                                TTVideoEngineLog.d("VCStrategy", StringBuilderCache.release(sb));
                            }
                            if (!TextUtils.isEmpty(str2)) {
                                try {
                                    VideoEventManager.instance.addEventV2(true, new JSONObject(str2), str);
                                } catch (JSONException e) {
                                    CatcherTrace.reportThrowable(e, "c.s.tt.str1.str53", "oel", "org/json/JSONException", ProfileManager.VERSION);
                                    TTVideoEngineLog.d(e);
                                }
                            }
                        }

                        @Override // com.bytedance.vcloud.strategy.IStrategyEventListener
                        public final void strategyConfigGlobalOption(int i, int i2, Object obj) {
                            InterfaceC469970IOi interfaceC469970IOi;
                            if (i == 0) {
                                if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                                    StringBuilder sb = StringBuilderCache.get();
                                    sb.append("strategyConfigGlobalOption: ");
                                    sb.append(i2);
                                    sb.append(": ");
                                    sb.append(obj);
                                    TTVideoEngineLog.i("VCStrategy", StringBuilderCache.release(sb));
                                }
                                if (obj instanceof Long) {
                                    TTVideoEngine.setIntValue(i2, ((Long) obj).intValue());
                                    return;
                                } else if (obj instanceof Double) {
                                    TTVideoEngine.setFloatValue(i2, ((Double) obj).floatValue());
                                    return;
                                } else {
                                    if (!(obj instanceof String)) {
                                        return;
                                    }
                                    TTVideoEngine.setStringValue(i2, (String) obj);
                                    return;
                                }
                            }
                            if (i != 1 || (interfaceC469970IOi = this.LIZIZ.LIZLLL) == null) {
                                return;
                            }
                            interfaceC469970IOi.LIZ(i2, obj);
                        }

                        @Override // com.bytedance.vcloud.strategy.IStrategyEventListener
                        public void onEvent(final String str, final int i, final int i2, final String str2) {
                            C469950IOg c469950IOg;
                            if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("on event, videoID = ");
                                sb.append(str);
                                sb.append(", key = ");
                                sb.append(i);
                                sb.append(", value = ");
                                sb.append(i2);
                                sb.append(", info = ");
                                sb.append(str2);
                                TTVideoEngineLog.i("VCStrategy", StringBuilderCache.release(sb));
                            }
                            if (i == 2019) {
                                C0IOS c0ios = this.LIZ.get();
                                if (c0ios != null && (c469950IOg = c0ios.LJIILL) != null) {
                                    c469950IOg.getClass();
                                    switch (i2) {
                                        case 1:
                                            try {
                                                if (!c469950IOg.LIZ()) {
                                                    TTVideoEngineLog.e("VCStrategy", "create db fail.");
                                                    break;
                                                } else {
                                                    c469950IOg.LIZIZ();
                                                    break;
                                                }
                                            } catch (Throwable th) {
                                                CatcherTrace.reportThrowable(th, "c.s.tt.str1.str5", "lodb", "java/lang/Throwable", ProfileManager.VERSION);
                                                TTVideoEngineLog.d(th);
                                                return;
                                            }
                                        case 2:
                                            try {
                                                c469950IOg.LIZ.add(str);
                                                if (c469950IOg.LIZ.size() > 2000) {
                                                    c469950IOg.LIZIZ.removeString(c469950IOg.LIZ.remove(0));
                                                }
                                                c469950IOg.LIZJ();
                                                c469950IOg.LIZIZ.putString(str, str2);
                                                break;
                                            } catch (Throwable th2) {
                                                CatcherTrace.reportThrowable(th2, "c.s.tt.str1.str5", "sad", "java/lang/Throwable", ProfileManager.VERSION);
                                                if (!TTVideoEngineLog.disableStringBuilderOptimize()) {
                                                    return;
                                                }
                                                TTVideoEngineLog.e("VCStrategy", "save data fail. " + th2.toString());
                                                return;
                                            }
                                        case 3:
                                            try {
                                                c469950IOg.LIZ.remove(str);
                                                c469950IOg.LIZIZ.removeString(str);
                                                c469950IOg.LIZJ();
                                                break;
                                            } catch (Throwable th3) {
                                                CatcherTrace.reportThrowable(th3, "c.s.tt.str1.str5", "remd", "java/lang/Throwable", ProfileManager.VERSION);
                                                if (!TTVideoEngineLog.disableStringBuilderOptimize()) {
                                                    return;
                                                }
                                                TTVideoEngineLog.e("VCStrategy", "remove data fail. " + th3.toString());
                                                return;
                                            }
                                        case 4:
                                            try {
                                                c469950IOg.LIZIZ.putString(str, str2);
                                                break;
                                            } catch (Throwable th4) {
                                                CatcherTrace.reportThrowable(th4, "c.s.tt.str1.str5", "sakva", "java/lang/Throwable", ProfileManager.VERSION);
                                                if (!TTVideoEngineLog.disableStringBuilderOptimize()) {
                                                    return;
                                                }
                                                TTVideoEngineLog.e("VCStrategy", "save key value fail. " + th4.toString());
                                                return;
                                            }
                                        case 5:
                                            try {
                                                if (!c469950IOg.LIZ()) {
                                                    TTVideoEngineLog.e("VCStrategy", "create db fail.");
                                                    break;
                                                } else {
                                                    C0IOS c0ios2 = c469950IOg.LIZLLL.get();
                                                    if (c0ios2 != null) {
                                                        c0ios2.LJIIIZ().businessEvent(31212, c469950IOg.LIZIZ.getString(str));
                                                        break;
                                                    }
                                                }
                                            } catch (Throwable th5) {
                                                CatcherTrace.reportThrowable(th5, "c.s.tt.str1.str5", "lokva", "java/lang/Throwable", ProfileManager.VERSION);
                                                if (!TTVideoEngineLog.disableStringBuilderOptimize()) {
                                                    return;
                                                }
                                                TTVideoEngineLog.e("VCStrategy", "load key value fail. " + th5.toString());
                                                return;
                                            }
                                            break;
                                        case 6:
                                            try {
                                                c469950IOg.LIZIZ.clear();
                                                break;
                                            } catch (Throwable th6) {
                                                CatcherTrace.reportThrowable(th6, "c.s.tt.str1.str5", "cle", "java/lang/Throwable", ProfileManager.VERSION);
                                                if (!TTVideoEngineLog.disableStringBuilderOptimize()) {
                                                    return;
                                                }
                                                TTVideoEngineLog.e("VCStrategy", "clear fail. " + th6.toString());
                                                return;
                                            }
                                    }
                                    return;
                                }
                                return;
                            }
                            final C469910IOc c469910IOc = this.LIZIZ.LJIIZILJ;
                            c469910IOc.getClass();
                            try {
                                c469910IOc.LIZIZ(i, i2, str, str2);
                            } catch (Throwable th7) {
                                CatcherTrace.reportThrowable(th7, "c.s.tt.str1.str2", "e", "java/lang/Throwable", ProfileManager.VERSION);
                                ((ConcurrentLinkedQueue) c469910IOc.LIZJ).add(new HashMap<String, Object>(str, i, i2, str2, th7) { // from class: com.ss.ttvideoengine.strategrycenter.StrategyEvent$1
                                    public final /* synthetic */ Throwable val$e;
                                    public final /* synthetic */ String val$id;
                                    public final /* synthetic */ int val$key;
                                    public final /* synthetic */ String val$logInfo;
                                    public final /* synthetic */ int val$value;

                                    {
                                        this.val$id = str;
                                        this.val$key = i;
                                        this.val$value = i2;
                                        this.val$logInfo = str2;
                                        this.val$e = th7;
                                        put("id", str);
                                        put("key", Integer.valueOf(i));
                                        put("value", Integer.valueOf(i2));
                                        put("logInfo", str2);
                                        put("throwable", th7.toString());
                                    }
                                });
                            }
                            InterfaceC469970IOi interfaceC469970IOi = this.LIZIZ.LIZLLL;
                            if (interfaceC469970IOi != null) {
                                if (i == 2012 || i >= 2500) {
                                    interfaceC469970IOi.onEvent(str, i, i2, str2);
                                }
                            }
                        }
                    });
                }
            } finally {
                this.LJIILJJIL.unlock();
            }
        }
        return this.LIZ;
    }

    /* JADX WARN: Type inference failed for: r0v71, types: [X.0IOG] */
    public final void LJIILIIL() {
        JSONObject jSONObjectLIZIZ;
        String str;
        if (TTVideoEngineLog.disableStringBuilderOptimize()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("internalStart needLoadLibrary=");
            sb.append(true);
            TTVideoEngineLog.i("VCStrategy", StringBuilderCache.release(sb));
        }
        LJIIIZ().create(this.LJII, true);
        if (!LJIIIZ().isLoadLibrarySucceed()) {
            TTVideoEngineLog.i("VCStrategy", "internalStart isLoadLibrarySucceed false");
            return;
        }
        this.LJIILL = new C469950IOg(this, this.LJII, this);
        LJIIIZ().setIntValue(10000, this.LJIIIIZZ);
        LJIIIZ().setIntValue(801, C0IOW.LIZ);
        LJIIIZ().setIntValue(802, C0IOW.LIZIZ);
        for (Map.Entry entry : ((ConcurrentHashMap) this.LJIJI).entrySet()) {
            LJIIIZ().setAlgorithmJson(((Integer) entry.getKey()).intValue(), (String) entry.getValue());
        }
        for (Map.Entry entry2 : ((ConcurrentHashMap) this.LJIJ).entrySet()) {
            LJIIIZ().setIntValue(((Integer) entry2.getKey()).intValue(), ((Integer) entry2.getValue()).intValue());
        }
        if (this.LJIIL == null) {
            this.LJIIL = new InterfaceC445700HSz() { // from class: X.0IOG
                @Override // X.InterfaceC445700HSz
                public final void LIZIZ(int i, int i2) {
                    JSONObject jSONObject = new JSONObject();
                    try {
                        jSONObject.put("state", C0IOS.LIZIZ(i));
                        jSONObject.put("strength", i2);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.tt.str1.StrategyHelper$3", "onSignalStrengthChanged", "java/lang/Throwable", ProfileManager.VERSION);
                        TTVideoEngineLog.e("VCStrategy", th.toString());
                    }
                    this.LIZ.LJIIIZ().businessEvent(1211, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
                }

                @Override // X.InterfaceC445700HSz
                public final void LIZ(int i, int i2, int i3) {
                    if (i == 0) {
                        this.LIZ.LJIIIZ().businessEvent(1202, C0IOS.LIZIZ(i3));
                    }
                }
            };
            if (!C0HKT.LJ(EngineGlobalConfig.getInstance().LJIIL, 16L)) {
                this.LJIILIIL = new WeakReference<>(this.LJIIL);
                C445690HSy.LJFF().LJIIJ(this.LJIILIIL);
            }
        }
        if (((ConcurrentHashMap) this.LJIJI).get(31001) == null) {
            if (this.LJIIIZ == 32) {
                str = "{\"strategy_center_v1\":{\"feed\":{\"preload_strategy\":{\"name\":\"adaptive\",\"low_buf\":5,\"high_buf\":20,\"tasks\":[{\"count\":5,\"size\":800,\"offset\":0}]}},\"fullscreen_immersive\":{\"preload_strategy\":{\"name\":\"adaptive\",\"low_buf\":5,\"high_buf\":20,\"tasks\":[{\"count\":5,\"size\":800,\"offset\":0}]}},\"story\":{\"preload_strategy\":{\"name\":\"adaptive\",\"low_buf\":5,\"high_buf\":20,\"tasks\":[{\"count\":5,\"size\":800,\"offset\":0}]}}}}";
            } else {
                str = "{\"strategy_center_v1\":{\"engine_default\":{\"preload_strategy\":{\"name\":\"default\",\"tasks\":[{\"download_progress\":100,\"count\":5,\"offset\":0,\"size\":800}]}},\"video_range_request\":{\"enable_concurrent_download\":0,\"allowed_segment_download\":0,\"fixed_size\":3000,\"fixed_duration\":10}}}";
            }
            LJIJJLI(31001, str);
        }
        LJIIIZ().setIOManager(this.LJFF, this.LJI);
        if (!LJIIIZ().isIOManagerVersionMatch()) {
            TTVideoEngineLog.i("VCStrategy", "io manager interface not match, start fail.");
            return;
        }
        LJIIIZ().setLogCallback(new ILogCallback() { // from class: X.0IOT
            @Override // com.bytedance.vcloud.strategy.ILogCallback
            public final void log(String str2) {
                TTVideoEngineLog.i("VCStrategy", str2);
            }
        });
        if (this.LIZJ != null) {
            LJIIIZ().setAppServer(new C469920IOd(this));
        }
        C21717019sD c21717019sD = C0IN3.LIZ;
        if (c21717019sD.LJFF != 0 && (jSONObjectLIZIZ = c21717019sD.LIZ.LJ.get("vod").LIZIZ()) != null) {
            LJIIIZ().setSettingsInfo("vod", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectLIZIZ));
        }
        C469900IOb c469900IOb = new C469900IOb("engine_default");
        c469900IOb.LIZ = "engine_default";
        c469900IOb.LIZIZ = "engine_brief_default";
        c469900IOb.LIZJ = 1;
        c469900IOb.LIZLLL = 1;
        C0IOS c0ios = C0IOV.LIZ;
        c0ios.LJIIIZ().createScene(c469900IOb.LIZIZ());
        LJIIIZ().setStateSupplier(new IStrategyStateSupplier() { // from class: X.0IOJ
            @Override // com.bytedance.vcloud.strategy.IStrategyStateSupplier
            public final double getNetworkScore() {
                C0IT3.LIZ().getClass();
                return C0IT3.LIZJ;
            }

            @Override // com.bytedance.vcloud.strategy.IStrategyStateSupplier
            public final int getNetworkType() {
                return C0IOS.LIZIZ(C445690HSy.LJFF().LIZ);
            }

            @Override // com.bytedance.vcloud.strategy.IStrategyStateSupplier
            public final double getNetworkSpeed() {
                C0IOM c0iom = this.LIZ.LIZIZ;
                if (c0iom == null) {
                    return 0.0d;
                }
                if (((C0IOK) c0iom).LIZ.LJIJJ.getSpeedManager() == null) {
                    return 0.0d;
                }
                return r3.LIZ.LJIJJ.getSpeedManager().getAverageSpeedInKBps();
            }

            @Override // com.bytedance.vcloud.strategy.IStrategyStateSupplier
            public final String mediaInfoJsonString(String str2) {
                C0IOM c0iom = this.LIZ.LIZIZ;
                if (c0iom != null) {
                    c0iom.getClass();
                }
                return null;
            }

            @Override // com.bytedance.vcloud.strategy.IStrategyStateSupplier
            public final String downloadSourceJsonString(String str2) {
                C0IOL c0iol;
                int i = DataLoaderHelper.LJJLIL;
                C13SM c13smLJJJLIIL = C0IQ1.LIZ.LJJJLIIL(str2);
                if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("[originPreload] downloadSourceJsonString urlMedia:");
                    sb2.append(c13smLJJJLIIL);
                    TTVideoEngineLog.d("DataLoaderHelper", StringBuilderCache.release(sb2));
                }
                if (c13smLJJJLIIL != null && (c0iol = c13smLJJJLIIL.LJI) != null) {
                    String strLIZ = ((C13RM) c0iol).LIZ();
                    C13RM c13rm = (C13RM) c13smLJJJLIIL.LJI;
                    String strLJJZZI = c13rm.LJIIIZ.LJJZZI(c13rm.LJI.LIZ);
                    String[] strArrLIZJ = ((C13RM) c13smLJJJLIIL.LJI).LIZJ();
                    long jLIZIZ = ((C13RM) c13smLJJJLIIL.LJI).LIZIZ();
                    if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("[originPreload] downloadSourceJsonString , fileKey:");
                        sb3.append(strLIZ);
                        sb3.append(", customPath:");
                        sb3.append(strLJJZZI);
                        sb3.append(", urls:");
                        sb3.append(Arrays.toString(strArrLIZJ));
                        sb3.append(", preloadSize:");
                        sb3.append(jLIZIZ);
                        TTVideoEngineLog.w("DataLoaderHelper", StringBuilderCache.release(sb3));
                    }
                    if (strArrLIZJ != null && strArrLIZJ.length >= 1) {
                        HashMap map = new HashMap();
                        if (strLIZ != null) {
                            map.put("file_hash", strLIZ);
                        }
                        if (strLJJZZI != null) {
                            map.put("custom_path", strLJJZZI);
                        }
                        map.put("urls", strArrLIZJ);
                        map.put("preload_size", Long.valueOf(jLIZIZ));
                        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(new JSONObject(map));
                        if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                            StringBuilder sb4 = StringBuilderCache.get();
                            sb4.append("[originPreload] downloadSourceJsonString strResult: ");
                            sb4.append(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
                            TTVideoEngineLog.d("DataLoaderHelper", StringBuilderCache.release(sb4));
                        }
                        return strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
                    }
                    if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                        TTVideoEngineLog.w("DataLoaderHelper", "[originPreload] downloadSourceJsonString return null");
                        return null;
                    }
                    return null;
                }
                if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                    StringBuilder sb5 = StringBuilderCache.get();
                    sb5.append("[originPreload] downloadSourceJsonString vid: ");
                    sb5.append(str2);
                    sb5.append(" not found.");
                    TTVideoEngineLog.w("DataLoaderHelper", StringBuilderCache.release(sb5));
                    return "";
                }
                return "";
            }

            @Override // com.bytedance.vcloud.strategy.IStrategyStateSupplier
            public final String selectBitrateJsonString(String str2, int i) {
                C0IOM c0iom = this.LIZ.LIZIZ;
                if (c0iom != null) {
                    c0iom.getClass();
                }
                return null;
            }

            @Override // com.bytedance.vcloud.strategy.IStrategyStateSupplier
            public final String selectBitrateJsonString(String str2, String str3, int i) {
                C0IOM c0iom = this.LIZ.LIZIZ;
                if (c0iom != null) {
                    c0iom.getClass();
                }
                return null;
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r1v4, types: [com.ss.ttvideoengine.model.IVideoModel] */
            @Override // com.bytedance.vcloud.strategy.IStrategyStateSupplier
            public final String onBeforeSelect(String str2, String str3, int i, Object obj) {
                C0IL2 c0il2;
                IGearStrategyListener iGearStrategyListener;
                TTVideoEngine tTVideoEngine;
                Object obj2;
                C0IKX gearStrategyConfig;
                if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("[GearStrategy] StrategyHelper.onBeforeSelect type=");
                    sb2.append(i);
                    sb2.append(" context=");
                    sb2.append(obj);
                    TTVideoEngineLog.i("VCStrategy", StringBuilderCache.release(sb2));
                }
                C0IOH c0iohLIZIZ = null;
                TTVideoEngine tTVideoEngine2 = null;
                if (obj instanceof C0IL2) {
                    c0il2 = (C0IL2) obj;
                    iGearStrategyListener = c0il2.LIZ;
                } else {
                    c0il2 = null;
                    iGearStrategyListener = null;
                }
                if (iGearStrategyListener == null && (gearStrategyConfig = TTVideoEngine.getGearStrategyConfig()) != null) {
                    iGearStrategyListener = gearStrategyConfig.LIZ;
                }
                if (iGearStrategyListener == null) {
                    TTVideoEngineLog.i("VCStrategy", "listener is null");
                    return str3;
                }
                if (c0il2 != null) {
                    obj2 = c0il2.LIZIZ;
                    ?? r1 = c0il2.LIZJ;
                    WeakReference<TTVideoEngine> weakReference = c0il2.LIZLLL;
                    if (weakReference != null) {
                        tTVideoEngine2 = weakReference.get();
                    }
                    tTVideoEngine = tTVideoEngine2;
                    c0iohLIZIZ = r1;
                } else {
                    tTVideoEngine = null;
                    obj2 = null;
                }
                if (c0iohLIZIZ == null) {
                    c0iohLIZIZ = new C0IOI().LIZIZ();
                    try {
                        c0iohLIZIZ.LIZ(new JSONObject(str2));
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.tt.mo.bar3", "fmedijstr", "java/lang/Exception", ProfileManager.VERSION);
                        if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                            TTVideoEngineLog.i("TTVideoEngine.BareVideoModel", "[GearStrategy]fromMediaInfoJsonString exception=" + e);
                        }
                    }
                }
                HashMap map = new HashMap();
                this.LIZ.getClass();
                C0IOS.LIZLLL(str3, map);
                if (tTVideoEngine != null) {
                    tTVideoEngine.setLoggerLongOption(107, System.currentTimeMillis());
                }
                iGearStrategyListener.LIZIZ(c0iohLIZIZ, map, i, obj2);
                if (tTVideoEngine != null) {
                    tTVideoEngine.setLoggerLongOption(108, System.currentTimeMillis());
                }
                this.LIZ.LJIIIZ().updateMedia(c0iohLIZIZ.getVideoRefStr(2), "", c0iohLIZIZ.toMediaInfoJsonString());
                this.LIZ.getClass();
                return C0IOS.LIZ(map);
            }

            /* JADX WARN: Removed duplicated region for block: B:17:0x0042  */
            /* JADX WARN: Removed duplicated region for block: B:22:0x005d  */
            /* JADX WARN: Removed duplicated region for block: B:25:0x006b  */
            /* JADX WARN: Removed duplicated region for block: B:29:0x008c  */
            /* JADX WARN: Removed duplicated region for block: B:66:? A[RETURN, SYNTHETIC] */
            @Override // com.bytedance.vcloud.strategy.IStrategyStateSupplier
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.String onAfterSelect(java.lang.String r11, java.lang.String r12, int r13, java.lang.Object r14) {
                /*
                    Method dump skipped, instructions count: 283
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C0IOJ.onAfterSelect(java.lang.String, java.lang.String, int, java.lang.Object):java.lang.String");
            }
        });
        LJIIIZ().start(this.LJII, true);
        c0ios.LJIIIZ().switchToScene("engine_default");
        for (Map.Entry entry3 : ((ConcurrentHashMap) this.LJIJJ).entrySet()) {
            LJIIIZ().businessEvent(((Integer) entry3.getKey()).intValue(), (String) entry3.getValue());
        }
        for (Map.Entry entry4 : ((ConcurrentHashMap) this.LJIJJLI).entrySet()) {
            LJIIIZ().businessEvent(((Integer) entry4.getKey()).intValue(), ((Integer) entry4.getValue()).intValue());
        }
        Iterator<C0IOU> it = this.LJIL.iterator();
        while (it.hasNext()) {
            C0IOU next = it.next();
            if (next.LIZ == 1) {
                LJIIIZ().businessEvent(next.LIZIZ, next.LIZJ, next.LIZLLL);
            } else {
                LJIIIZ().businessEvent(next.LIZIZ, next.LIZJ, next.LJ);
            }
        }
        C469750INm c469750INm = C469760INn.LIZ;
        c469750INm.getClass();
        try {
            LJIIIZ().businessEvent(31214, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(new JSONObject(new HashMap(c469750INm.LIZ))));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.tt.str1.str6", "int1st", "java/lang/Exception", ProfileManager.VERSION);
        }
        C469760INn.LIZ.LIZIZ.add(new C0INN() { // from class: X.0INC
            @Override // X.C0INN
            public final void LIZ(Object obj, String str2) throws JSONException {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put(str2, obj);
                } catch (Exception e2) {
                    CatcherTrace.reportThrowable(e2, "c.s.tt.str1.StrategyHelper$2", "oporcha", "java/lang/Exception", ProfileManager.VERSION);
                }
                this.LIZ.LJIIIZ().businessEvent(31214, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
            }
        });
    }

    public final Map<String, Object> LJIJ(String str) {
        this.LJIIZILJ.getClass();
        return C469910IOc.LIZJ(0, str);
    }

    public final void LJII(int i) {
        if (i != -1 && LJIIIZ().isLoadLibrarySucceed()) {
            boolean z = true;
            this.LJIIJ = true;
            if (LJIIIZ().iPlayerVersion() != i) {
                z = false;
            }
            this.LJIIJJI = z;
        }
    }

    public final void LJIJI(String str) {
        C469910IOc c469910IOc = this.LJIIZILJ;
        c469910IOc.getClass();
        if (!TextUtils.isEmpty(str)) {
            ((ConcurrentHashMap) c469910IOc.LIZ).remove(str);
        }
    }

    public static String LIZ(Map map) throws JSONException {
        if (map == null) {
            return null;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            for (Map.Entry entry : ((HashMap) map).entrySet()) {
                String str = (String) entry.getKey();
                String str2 = (String) entry.getValue();
                if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
                    jSONObject.put(str, str2);
                }
            }
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.tt.str1.str6", "map5", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    public static String LIZJ(Map map) throws JSONException {
        try {
            JSONObject jSONObject = new JSONObject();
            for (Map.Entry entry : map.entrySet()) {
                String str = (String) entry.getKey();
                Object value = entry.getValue();
                if (!TextUtils.isEmpty(str) && value != null) {
                    jSONObject.put(str, value);
                }
            }
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.tt.str1.str6", "obj4", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    public final Map<String, Object> LJIIJ(String str) {
        Map map;
        C469910IOc c469910IOc = this.LJIIZILJ;
        c469910IOc.getClass();
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        Map map2 = (Map) ((ConcurrentHashMap) c469910IOc.LIZ).get(str);
        if (map2 != null) {
            map = C469910IOc.LIZ(map2);
        } else {
            map = new HashMap();
        }
        map.putAll(c469910IOc.LIZIZ);
        String stringValue = C0IOV.LIZ.LJIIIZ().getStringValue(31301, str);
        if (!TextUtils.isEmpty(stringValue)) {
            map.put("st_preload_sc_info", stringValue);
        }
        if (!((ConcurrentLinkedQueue) c469910IOc.LIZJ).isEmpty()) {
            map.put("st_throws", c469910IOc.LIZJ);
            ((ConcurrentLinkedQueue) c469910IOc.LIZJ).clear();
        }
        if (!TTVideoEngineLog.disableStringBuilderOptimize()) {
            return map;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("vid: ");
        sb.append(str);
        sb.append(", gotten log data: ");
        sb.append(map);
        TTVideoEngineLog.i("StrategyEvent", StringBuilderCache.release(sb));
        return map;
    }

    public final int LJIILL(int i) {
        if (!((ConcurrentHashMap) this.LJIILLIIL).containsKey(Integer.valueOf(i))) {
            if (!LJIIIZ().isRunning()) {
                return 0;
            }
            ((ConcurrentHashMap) this.LJIILLIIL).put(Integer.valueOf(i), Integer.valueOf(LJIIIZ().getIntValue(i, 0)));
        }
        Integer num = (Integer) ((ConcurrentHashMap) this.LJIILLIIL).get(Integer.valueOf(i));
        if (num == null) {
            num = 0;
        }
        return num.intValue();
    }

    public final void LJI(int i, String str) {
        if (LJIIIZ().isRunning()) {
            LJIIIZ().businessEvent(i, str);
            return;
        }
        ((ConcurrentHashMap) this.LJIJJ).put(Integer.valueOf(i), str);
    }

    public static void LIZLLL(String str, Map map) {
        if (!TextUtils.isEmpty(str)) {
            try {
                JSONObject jSONObject = new JSONObject(str);
                Iterator<String> itKeys = jSONObject.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    String string = JSONObjectProtectorUtils.getString(jSONObject, next);
                    if (!TextUtils.isEmpty(next) && !TextUtils.isEmpty(string)) {
                        ((HashMap) map).put(next, string);
                    }
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.tt.str1.str6", "str28", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
    }

    public final void LJIIIIZZ(String str, Map map) {
        if (!this.LJ && LJIIIZ().isLoadLibrarySucceed()) {
            LJIIIZ().setAppInfo(str);
            this.LJ = true;
        }
        if (map != null && map.containsKey("appid")) {
            this.LJIIIZ = TTHelper.LJIJJ(map.get("appid"));
        }
    }

    public final Map<String, Object> LJIIJJI(String str, String str2) {
        Map map;
        C469910IOc c469910IOc = this.LJIIZILJ;
        c469910IOc.getClass();
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2) && str2.equals("st_play_task_op") && (map = (Map) ((ConcurrentMap) ((ConcurrentHashMap) c469910IOc.LIZ).get(str)).get(str2)) != null) {
            return C469910IOc.LIZ(map);
        }
        return null;
    }

    public final void LJIJJLI(int i, String str) {
        if (TextUtils.isEmpty(str)) {
            if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("[preload] Algorithm json ");
                sb.append(str);
                TTVideoEngineLog.i("VCStrategy", StringBuilderCache.release(sb));
                return;
            }
            return;
        }
        if (LJIIIZ().isLoadLibrarySucceed()) {
            LJIIIZ().setAlgorithmJson(i, str);
            return;
        }
        ((ConcurrentHashMap) this.LJIJI).put(Integer.valueOf(i), str);
    }

    public static void LJ(String str, String str2, Map map) {
        List arrayList;
        try {
            ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) map;
            if (concurrentHashMap.containsKey("infos")) {
                arrayList = (List) concurrentHashMap.get("infos");
            } else {
                arrayList = new ArrayList();
            }
            HashMap map2 = new HashMap();
            map2.put("file_hash", str2);
            if (!TextUtils.isEmpty(str)) {
                map2.put("urls", new String[]{str});
            }
            map2.put("media_type", "mask");
            arrayList.add(map2);
            concurrentHashMap.put("infos", arrayList);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.tt.str1.str6", "bumasi", "java/lang/Throwable", ProfileManager.VERSION);
            TTVideoEngineLog.e("VCStrategy", th.toString());
        }
    }

    public static void LJFF(Map map, String str, String str2, String[] strArr) {
        List arrayList;
        try {
            if (map.containsKey("infos")) {
                arrayList = (List) map.get("infos");
            } else {
                arrayList = new ArrayList();
            }
            HashMap map2 = new HashMap();
            map2.put("urls", strArr);
            map2.put("file_hash", str2);
            arrayList.add(map2);
            if (TextUtils.isEmpty(str)) {
                str = str2;
            }
            map.put("vid", str);
            map.put("infos", arrayList);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.tt.str1.str6", "bumedi", "java/lang/Throwable", ProfileManager.VERSION);
            TTVideoEngineLog.e("VCStrategy", th.toString());
        }
    }

    public final Map<String, Integer> LJIJJ(IVideoModel iVideoModel, int i, Map<String, String> map, C0IL2 c0il2) {
        String strSelectBitrate = LJIIIZ().selectBitrate(iVideoModel.toMediaInfoJsonString(), i, LIZ(map), c0il2);
        HashMap map2 = null;
        if (TextUtils.isEmpty(strSelectBitrate)) {
            if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("[GearStrategy]StrategyHelper.selectResolution result invalid retString=");
                sb.append(strSelectBitrate);
                TTVideoEngineLog.d("VCStrategy", StringBuilderCache.release(sb));
            }
            return null;
        }
        if (strSelectBitrate != null && strSelectBitrate.length() >= 2) {
            map2 = new HashMap();
            for (String str : strSelectBitrate.split(Constants.ACCEPT_TIME_SEPARATOR_SP)) {
                try {
                    try {
                        String[] strArrSplit = str.split(Constants.COLON_SEPARATOR);
                        if (strArrSplit.length == 2) {
                            map2.put(strArrSplit[0], Integer.valueOf(Integer.parseInt(strArrSplit[1])));
                        }
                    } catch (NumberFormatException e) {
                        CatcherTrace.reportThrowable(e, "c.s.tt.str1.str6", "str27", "java/lang/NumberFormatException", ProfileManager.VERSION);
                        TTVideoEngineLog.d(e);
                    }
                } catch (Throwable unused) {
                }
            }
        }
        return map2;
    }
}
