package com.bytedance.android.anniex.monitor;

import X.C1224980hsD;
import X.C1509930pHo;
import X.C1546740qFB;
import X.C1546750qFC;
import X.C1546760qFD;
import X.C1546780qFF;
import X.C1546800qFH;
import X.C1546810qFI;
import X.C1546850qFM;
import X.C790190UsQ;
import X.C790200UsR;
import android.net.Uri;
import android.os.Handler;
import com.bytedance.android.anniex.ability.service.IAnnieXContextProvider;
import com.bytedance.android.anniex.assemble.AnnieX;
import com.bytedance.android.anniex.monitor.salamander.SLMonitorCompat;
import com.bytedance.android.anniex.scene.core.SceneManager;
import com.bytedance.android.anniex.scene.settings.SwitchCenter;
import com.bytedance.android.anniex.ui.AnnieXLynxView;
import com.bytedance.android.monitorV2.standard.ContainerStandardApi;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.core.BulletRLContext;
import com.bytedance.ies.bullet.core.IBulletPerfClient;
import com.bytedance.ies.bullet.forest.ForestResourceInfo;
import com.bytedance.ies.bullet.kit.web.SSWebView;
import com.bytedance.ies.bullet.service.base.IConditionCallKt;
import com.bytedance.ies.bullet.service.base.ResourceInfo;
import com.bytedance.ies.bullet.service.base.utils.KitType;
import com.bytedance.ies.bullet.service.monitor.AbsBulletMonitorCallback;
import com.bytedance.ies.bullet.service.monitor.ContainerStandardMonitorWrapper;
import com.bytedance.salamander.anniex.SLContainerTiming;
import com.lynx.devtoolwrapper.LynxDevtool;
import com.lynx.tasm.LynxView;
import com.lynx.tasm.base.TraceEvent;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS306S0000000_10;
import kotlin.jvm.internal.AFLambdaS326S0000000_28;
import kotlin.jvm.internal.AFLambdaS329S0000000_31;
import kotlin.jvm.internal.ALambdaS10S3200000_31;
import kotlin.jvm.internal.ALambdaS126S1000000_31;
import kotlin.jvm.internal.ALambdaS13S1000100_31;
import kotlin.jvm.internal.ALambdaS159S1200000_31;
import kotlin.jvm.internal.ALambdaS18S3100000_31;
import kotlin.jvm.internal.ALambdaS1S3000100_31;
import kotlin.jvm.internal.ALambdaS207S1100000_31;
import kotlin.jvm.internal.ALambdaS37S1100100_31;
import kotlin.jvm.internal.ALambdaS44S2200000_31;
import kotlin.jvm.internal.ALambdaS46S2000000_31;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import org.json.JSONException;

/* loaded from: classes26.dex */
public final class MonitorManager {
    public static final MonitorManager LIZ = new MonitorManager();
    public static final Map<String, C1546810qFI> LIZIZ = new LinkedHashMap();
    public static final Map<String, C1546800qFH> LIZJ = new LinkedHashMap();
    public static final Map<String, C1546810qFI> LIZLLL = new LinkedHashMap();
    public static final Map<String, C1546800qFH> LJ = new LinkedHashMap();
    public static final Map<String, C1546810qFI> LJFF = new LinkedHashMap();
    public static final Map<String, C1546800qFH> LJI = new LinkedHashMap();
    public static final Map<String, AtomicInteger> LJII = new LinkedHashMap();
    public static final Map<String, C1546750qFC> LJIIIIZZ = new LinkedHashMap();
    public static final Map<String, BulletRLContext> LJIIIZ = new LinkedHashMap();
    public static final Map<String, C1546850qFM> LJIIJ = new LinkedHashMap();
    public static final Lazy LJIIJJI = LazyKt__LazyJVMKt.lazy(AFLambdaS306S0000000_10.get$arr$(6));
    public static final CopyOnWriteArraySet<String> LJIIL = new CopyOnWriteArraySet<>();
    public static final Lazy LJIILIIL = LazyKt__LazyJVMKt.lazy(AFLambdaS329S0000000_31.get$arr$(54));
    public static final Lazy LJIILJJIL = LazyKt__LazyJVMKt.lazy(AFLambdaS326S0000000_28.get$arr$(0));
    public static final boolean LJIILL = IConditionCallKt.enableViewAttachStack();

    public static AtomicInteger LIZ(String str) {
        Map<String, AtomicInteger> map = LJII;
        if (map.containsKey(str)) {
            Object obj = ((LinkedHashMap) map).get(str);
            Intrinsics.checkNotNull(obj);
            return (AtomicInteger) obj;
        }
        AtomicInteger atomicInteger = new AtomicInteger(0);
        map.put(str, atomicInteger);
        return atomicInteger;
    }

    public static String LIZJ(AbsBulletMonitorCallback.ErrStage errStage) {
        int i = C1546780qFF.LIZ[errStage.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    return "load_fail";
                }
                return "load_template_fail";
            }
            return "load_plugin_fail";
        }
        return "load_container_fail";
    }

    public static C1546750qFC LJFF(String str) {
        Map<String, C1546750qFC> map = LJIIIIZZ;
        if (map.containsKey(str)) {
            Object obj = ((LinkedHashMap) map).get(str);
            Intrinsics.checkNotNull(obj);
            return (C1546750qFC) obj;
        }
        C1546750qFC c1546750qFC = new C1546750qFC(str);
        c1546750qFC.LIZIZ = str;
        map.put(str, c1546750qFC);
        return c1546750qFC;
    }

    public static void LJIIJ(String sessionId) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        long jCurrentTimeMillis = System.currentTimeMillis();
        MonitorManager monitorManager = LIZ;
        ALambdaS13S1000100_31 aLambdaS13S1000100_31 = new ALambdaS13S1000100_31(sessionId, jCurrentTimeMillis, 0);
        monitorManager.getClass();
        LJJJZ(sessionId, aLambdaS13S1000100_31);
    }

    public static void LJIIJJI(String sessionId) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        long jCurrentTimeMillis = System.currentTimeMillis();
        MonitorManager monitorManager = LIZ;
        ALambdaS13S1000100_31 aLambdaS13S1000100_31 = new ALambdaS13S1000100_31(sessionId, jCurrentTimeMillis, 1);
        monitorManager.getClass();
        LJJJZ(sessionId, aLambdaS13S1000100_31);
    }

    public static void LJIIL(String sessionId) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        long jCurrentTimeMillis = System.currentTimeMillis();
        MonitorManager monitorManager = LIZ;
        ALambdaS13S1000100_31 aLambdaS13S1000100_31 = new ALambdaS13S1000100_31(sessionId, jCurrentTimeMillis, 2);
        monitorManager.getClass();
        LJJJZ(sessionId, aLambdaS13S1000100_31);
    }

    public static void LJIILIIL(String sessionId) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        long jCurrentTimeMillis = System.currentTimeMillis();
        TraceEvent.beginSection("create_lynxview");
        MonitorManager monitorManager = LIZ;
        ALambdaS13S1000100_31 aLambdaS13S1000100_31 = new ALambdaS13S1000100_31(sessionId, jCurrentTimeMillis, 3);
        monitorManager.getClass();
        LJJJZ(sessionId, aLambdaS13S1000100_31);
    }

    public static void LJIJ(String sessionId) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        long jCurrentTimeMillis = System.currentTimeMillis();
        MonitorManager monitorManager = LIZ;
        ALambdaS13S1000100_31 aLambdaS13S1000100_31 = new ALambdaS13S1000100_31(sessionId, jCurrentTimeMillis, 4);
        monitorManager.getClass();
        LJJJZ(sessionId, aLambdaS13S1000100_31);
    }

    public static void LJIJJ(String sessionId) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        long jCurrentTimeMillis = System.currentTimeMillis();
        MonitorManager monitorManager = LIZ;
        ALambdaS13S1000100_31 aLambdaS13S1000100_31 = new ALambdaS13S1000100_31(sessionId, jCurrentTimeMillis, 5);
        monitorManager.getClass();
        LJJJZ(sessionId, aLambdaS13S1000100_31);
        TraceEvent.endSection("lynx_model_init");
    }

    public static void LJIJJLI(String sessionId) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        long jCurrentTimeMillis = System.currentTimeMillis();
        MonitorManager monitorManager = LIZ;
        ALambdaS13S1000100_31 aLambdaS13S1000100_31 = new ALambdaS13S1000100_31(sessionId, jCurrentTimeMillis, 6);
        monitorManager.getClass();
        LJJJZ(sessionId, aLambdaS13S1000100_31);
        TraceEvent.beginSection("read_template");
    }

    public static void LJJI(String sessionId) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        long jCurrentTimeMillis = System.currentTimeMillis();
        MonitorManager monitorManager = LIZ;
        ALambdaS13S1000100_31 aLambdaS13S1000100_31 = new ALambdaS13S1000100_31(sessionId, jCurrentTimeMillis, 7);
        monitorManager.getClass();
        LJJJZ(sessionId, aLambdaS13S1000100_31);
        TraceEvent.endSection("rl_to_render");
    }

    public static void LJJIFFI(String sessionId) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        long jCurrentTimeMillis = System.currentTimeMillis();
        MonitorManager monitorManager = LIZ;
        ALambdaS13S1000100_31 aLambdaS13S1000100_31 = new ALambdaS13S1000100_31(sessionId, jCurrentTimeMillis, 8);
        monitorManager.getClass();
        LJJJZ(sessionId, aLambdaS13S1000100_31);
    }

    public static void LJJIII(String sessionId) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        long jCurrentTimeMillis = System.currentTimeMillis();
        MonitorManager monitorManager = LIZ;
        ALambdaS13S1000100_31 aLambdaS13S1000100_31 = new ALambdaS13S1000100_31(sessionId, jCurrentTimeMillis, 9);
        monitorManager.getClass();
        LJJJZ(sessionId, aLambdaS13S1000100_31);
    }

    public static void LJJIIJZLJL(String sessionId) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        long jCurrentTimeMillis = System.currentTimeMillis();
        MonitorManager monitorManager = LIZ;
        ALambdaS13S1000100_31 aLambdaS13S1000100_31 = new ALambdaS13S1000100_31(sessionId, jCurrentTimeMillis, 11);
        monitorManager.getClass();
        LJJJZ(sessionId, aLambdaS13S1000100_31);
        TraceEvent.endSection("download_template");
    }

    public static void LJJIIZ(String sessionId) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        long jCurrentTimeMillis = System.currentTimeMillis();
        MonitorManager monitorManager = LIZ;
        ALambdaS13S1000100_31 aLambdaS13S1000100_31 = new ALambdaS13S1000100_31(sessionId, jCurrentTimeMillis, 12);
        monitorManager.getClass();
        LJJJZ(sessionId, aLambdaS13S1000100_31);
    }

    public static void LJJIIZI(String sessionId) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        long jCurrentTimeMillis = System.currentTimeMillis();
        MonitorManager monitorManager = LIZ;
        ALambdaS13S1000100_31 aLambdaS13S1000100_31 = new ALambdaS13S1000100_31(sessionId, jCurrentTimeMillis, 13);
        monitorManager.getClass();
        LJJJZ(sessionId, aLambdaS13S1000100_31);
    }

    public static void LJJIJ(String sessionId) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        long jCurrentTimeMillis = System.currentTimeMillis();
        MonitorManager monitorManager = LIZ;
        ALambdaS13S1000100_31 aLambdaS13S1000100_31 = new ALambdaS13S1000100_31(sessionId, jCurrentTimeMillis, 14);
        monitorManager.getClass();
        LJJJZ(sessionId, aLambdaS13S1000100_31);
    }

    public static void LJJIJIIJI(String sessionId) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        long jCurrentTimeMillis = System.currentTimeMillis();
        MonitorManager monitorManager = LIZ;
        ALambdaS13S1000100_31 aLambdaS13S1000100_31 = new ALambdaS13S1000100_31(sessionId, jCurrentTimeMillis, 15);
        monitorManager.getClass();
        LJJJZ(sessionId, aLambdaS13S1000100_31);
    }

    public static void LJJIJIIJIL(String sessionId) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        long jCurrentTimeMillis = System.currentTimeMillis();
        MonitorManager monitorManager = LIZ;
        ALambdaS13S1000100_31 aLambdaS13S1000100_31 = new ALambdaS13S1000100_31(sessionId, jCurrentTimeMillis, 16);
        monitorManager.getClass();
        LJJJZ(sessionId, aLambdaS13S1000100_31);
    }

    public static void LJJIJIL(String sessionId) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        long jCurrentTimeMillis = System.currentTimeMillis();
        MonitorManager monitorManager = LIZ;
        ALambdaS13S1000100_31 aLambdaS13S1000100_31 = new ALambdaS13S1000100_31(sessionId, jCurrentTimeMillis, 17);
        monitorManager.getClass();
        LJJJZ(sessionId, aLambdaS13S1000100_31);
    }

    public static void LJJIJL(String sessionId) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        long jCurrentTimeMillis = System.currentTimeMillis();
        MonitorManager monitorManager = LIZ;
        ALambdaS13S1000100_31 aLambdaS13S1000100_31 = new ALambdaS13S1000100_31(sessionId, jCurrentTimeMillis, 18);
        monitorManager.getClass();
        LJJJZ(sessionId, aLambdaS13S1000100_31);
    }

    public static void LJJIJLIJ(String sessionId) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        long jCurrentTimeMillis = System.currentTimeMillis();
        MonitorManager monitorManager = LIZ;
        ALambdaS13S1000100_31 aLambdaS13S1000100_31 = new ALambdaS13S1000100_31(sessionId, jCurrentTimeMillis, 19);
        monitorManager.getClass();
        LJJJZ(sessionId, aLambdaS13S1000100_31);
    }

    public static void LJJJI(String sessionId) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        long jCurrentTimeMillis = System.currentTimeMillis();
        MonitorManager monitorManager = LIZ;
        ALambdaS13S1000100_31 aLambdaS13S1000100_31 = new ALambdaS13S1000100_31(sessionId, jCurrentTimeMillis, 20);
        monitorManager.getClass();
        LJJJZ(sessionId, aLambdaS13S1000100_31);
    }

    public static void LJJJJI(String sessionId) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        long jCurrentTimeMillis = System.currentTimeMillis();
        MonitorManager monitorManager = LIZ;
        ALambdaS13S1000100_31 aLambdaS13S1000100_31 = new ALambdaS13S1000100_31(sessionId, jCurrentTimeMillis, 22);
        monitorManager.getClass();
        LJJJZ(sessionId, aLambdaS13S1000100_31);
        TraceEvent.endSection("web_model_init");
    }

    public static void LJJJJIZL(String sessionId) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        long jCurrentTimeMillis = System.currentTimeMillis();
        MonitorManager monitorManager = LIZ;
        ALambdaS13S1000100_31 aLambdaS13S1000100_31 = new ALambdaS13S1000100_31(sessionId, jCurrentTimeMillis, 23);
        monitorManager.getClass();
        LJJJZ(sessionId, aLambdaS13S1000100_31);
    }

    public static void LJJJJJ(String sessionId) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        long jCurrentTimeMillis = System.currentTimeMillis();
        MonitorManager monitorManager = LIZ;
        ALambdaS13S1000100_31 aLambdaS13S1000100_31 = new ALambdaS13S1000100_31(sessionId, jCurrentTimeMillis, 24);
        monitorManager.getClass();
        LJJJZ(sessionId, aLambdaS13S1000100_31);
    }

    public static void LJJJJZ(String sessionId) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        LJJJZ(sessionId, new ALambdaS126S1000000_31(sessionId, 0));
        CopyOnWriteArraySet<String> copyOnWriteArraySet = LJIIL;
        if (copyOnWriteArraySet.contains(sessionId)) {
            ContainerStandardApi.INSTANCE.invalidateID(sessionId);
            copyOnWriteArraySet.remove(sessionId);
        }
    }

    public static BulletRLContext LJJJLZIJ(String str) {
        Map<String, BulletRLContext> map = LJIIIZ;
        if (map.containsKey(str)) {
            Object obj = ((LinkedHashMap) map).get(str);
            Intrinsics.checkNotNull(obj);
            return (BulletRLContext) obj;
        }
        BulletRLContext bulletRLContext = new BulletRLContext();
        map.put(str, bulletRLContext);
        return bulletRLContext;
    }

    public static void LJJIIJ(String sessionId) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        long jCurrentTimeMillis = System.currentTimeMillis();
        TraceEvent.beginSection("resource_load");
        TraceEvent.beginSection("download_template");
        MonitorManager monitorManager = LIZ;
        ALambdaS13S1000100_31 aLambdaS13S1000100_31 = new ALambdaS13S1000100_31(sessionId, jCurrentTimeMillis, 10);
        monitorManager.getClass();
        LJJJZ(sessionId, aLambdaS13S1000100_31);
    }

    public static void LJJJJLL(String sessionId) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        if (!IConditionCallKt.enableAnnieXVID()) {
            return;
        }
        ContainerStandardMonitorWrapper containerStandardMonitorWrapper = ContainerStandardMonitorWrapper.INSTANCE;
        String strValueOf = String.valueOf(LJIILIIL.getValue());
        containerStandardMonitorWrapper.getClass();
        ContainerStandardMonitorWrapper.LIZ(sessionId, "anniex_vid", strValueOf);
    }

    public static void LJJIL(String str) {
        IBulletPerfClient iBulletPerfClient;
        if (LIZ(str).get() > 2 && (iBulletPerfClient = (IBulletPerfClient) C1509930pHo.LIZ(str).provideInstance(IBulletPerfClient.class)) != null) {
            MonitorManager monitorManager = LIZ;
            Map<String, C1546810qFI> map = LIZLLL;
            monitorManager.getClass();
            iBulletPerfClient.onSetup(C1546740qFB.LIZ(LJJL(str, map), LIZIZ(str, LJ)), C1546740qFB.LIZ(LJJL(str, LIZIZ), LIZIZ(str, LIZJ)));
            TraceEvent.enableTrace();
        }
    }

    public static C1546800qFH LIZIZ(String str, Map map) {
        if (map.containsKey(str)) {
            Object obj = ((LinkedHashMap) map).get(str);
            Intrinsics.checkNotNull(obj);
            return (C1546800qFH) obj;
        }
        C1546800qFH c1546800qFH = new C1546800qFH();
        map.put(str, c1546800qFH);
        return c1546800qFH;
    }

    public static void LJII(String sessionId, String viewType) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        Intrinsics.checkNotNullParameter(viewType, "viewType");
        LJJJZ(sessionId, new ALambdaS46S2000000_31(sessionId, viewType, 0));
    }

    public static void LJIIZILJ(AnnieXCardScene annieXCardScene, String sessionId) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        Intrinsics.checkNotNullParameter(annieXCardScene, "annieXCardScene");
        LJJJZ(sessionId, new ALambdaS207S1100000_31(annieXCardScene, sessionId, 1));
    }

    public static void LJJJJL(long j, String sessionId) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        TraceEvent.beginSection("create_webview");
        LJJJZ(sessionId, new ALambdaS13S1000100_31(sessionId, j, 25));
    }

    public static void LJJJLIIL(String bid, String sessionId) {
        Intrinsics.checkNotNullParameter(bid, "bid");
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        LJJJZ(sessionId, new ALambdaS46S2000000_31(sessionId, bid, 1));
    }

    public static void LJJJZ(String str, final Function0 function0) {
        if (!LJIIL.contains(str)) {
            ((Handler) LJIIJJI.getValue()).post(new Runnable() { // from class: X.0JZW
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    function0.invoke();
                }
            });
        }
    }

    public static C1546810qFI LJJL(String str, Map map) {
        if (map.containsKey(str)) {
            Object obj = ((LinkedHashMap) map).get(str);
            Intrinsics.checkNotNull(obj);
            return (C1546810qFI) obj;
        }
        C1546810qFI c1546810qFI = new C1546810qFI();
        map.put(str, c1546810qFI);
        return c1546810qFI;
    }

    public static void LJJLI(Uri uri, String sessionId) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        Intrinsics.checkNotNullParameter(uri, "uri");
        LJJJZ(sessionId, new ALambdaS207S1100000_31(sessionId, uri, 2));
    }

    public static Long LIZLLL(String sessionId, String key) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        Intrinsics.checkNotNullParameter(key, "key");
        C1546760qFD c1546760qFD = (C1546760qFD) ((LinkedHashMap) LIZIZ).get(sessionId);
        if (c1546760qFD != null) {
            return Long.valueOf(c1546760qFD.LIZIZ(key));
        }
        return null;
    }

    public static void LJ(Long l, String sessionId) {
        long jCurrentTimeMillis;
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        if (l != null) {
            jCurrentTimeMillis = l.longValue();
        } else {
            jCurrentTimeMillis = System.currentTimeMillis();
        }
        MonitorManager monitorManager = LIZ;
        Map<String, C1546810qFI> map = LIZIZ;
        monitorManager.getClass();
        LJJL(sessionId, map).LIZJ(Long.valueOf(jCurrentTimeMillis), "open_time");
        ContainerStandardApi.INSTANCE.collectLong(sessionId, "open_time", jCurrentTimeMillis);
        SLMonitorCompat sLMonitorCompat = SLMonitorCompat.LIZ;
        SLContainerTiming sLContainerTiming = SLContainerTiming.OpenTime;
        sLMonitorCompat.getClass();
        SLMonitorCompat.LIZLLL(sessionId, sLContainerTiming, jCurrentTimeMillis);
    }

    public static void LJI(final String sessionId, final String str) {
        String strValueOf;
        String strLIZIZ;
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        if (!LJIILL) {
            return;
        }
        final boolean zBooleanValue = ((Boolean) SwitchCenter.LIZLLL.getValue()).booleanValue();
        if (zBooleanValue) {
            SceneManager sceneManagerLIZ = C790190UsQ.LIZ();
            if (str == null) {
                C1224980hsD c1224980hsD = LJFF(sessionId).LJIIJJI;
                if (c1224980hsD != null) {
                    strLIZIZ = c1224980hsD.LIZIZ();
                } else {
                    strLIZIZ = null;
                }
                strValueOf = String.valueOf(strLIZIZ);
            } else {
                strValueOf = str;
            }
            sceneManagerLIZ.LJIIIZ(sessionId, strValueOf);
        }
        LJJJZ(sessionId, new Function0<Unit>() { // from class: com.bytedance.android.anniex.monitor.MonitorManager$onAttachToWindow$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                C790200UsR c790200UsRLJJL;
                String strLIZIZ2;
                if (!zBooleanValue) {
                    SceneManager sceneManagerLIZ2 = C790190UsQ.LIZ();
                    String str2 = sessionId;
                    String strValueOf2 = str;
                    if (strValueOf2 == null) {
                        MonitorManager.LIZ.getClass();
                        C1224980hsD c1224980hsD2 = MonitorManager.LJFF(str2).LJIIJJI;
                        if (c1224980hsD2 != null) {
                            strLIZIZ2 = c1224980hsD2.LIZIZ();
                        } else {
                            strLIZIZ2 = null;
                        }
                        strValueOf2 = String.valueOf(strLIZIZ2);
                    }
                    sceneManagerLIZ2.LJIIIZ(str2, strValueOf2);
                }
                ContainerStandardMonitorWrapper containerStandardMonitorWrapper = ContainerStandardMonitorWrapper.INSTANCE;
                String str3 = sessionId;
                containerStandardMonitorWrapper.getClass();
                ContainerStandardMonitorWrapper.LIZ(str3, "is_attached", ProfileManager.VERSION);
                AnnieX.INSTANCE.getClass();
                IAnnieXContextProvider iAnnieXContextProvider = (IAnnieXContextProvider) AnnieX.LJI(IAnnieXContextProvider.class, "default_bid");
                if (iAnnieXContextProvider != null && (c790200UsRLJJL = iAnnieXContextProvider.LJJL()) != null) {
                    ContainerStandardMonitorWrapper.LIZ(sessionId, "attach_scene", c790200UsRLJJL.LIZ);
                }
                return Unit.INSTANCE;
            }
        });
    }

    public static void LJIILJJIL(AnnieXLynxView lynxView, String sessionId) {
        Intrinsics.checkNotNullParameter(lynxView, "lynxView");
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        long jCurrentTimeMillis = System.currentTimeMillis();
        MonitorManager monitorManager = LIZ;
        ALambdaS37S1100100_31 aLambdaS37S1100100_31 = new ALambdaS37S1100100_31(sessionId, jCurrentTimeMillis, lynxView, 0);
        monitorManager.getClass();
        LJJJZ(sessionId, aLambdaS37S1100100_31);
        TraceEvent.endSection("create_lynxview");
    }

    public static void LJJJIL(AnnieXCardScene annieXCardScene, String sessionId) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        Intrinsics.checkNotNullParameter(annieXCardScene, "annieXCardScene");
        LJIIZILJ(annieXCardScene, sessionId);
        long jCurrentTimeMillis = System.currentTimeMillis();
        MonitorManager monitorManager = LIZ;
        ALambdaS13S1000100_31 aLambdaS13S1000100_31 = new ALambdaS13S1000100_31(sessionId, jCurrentTimeMillis, 21);
        monitorManager.getClass();
        LJJJZ(sessionId, aLambdaS13S1000100_31);
    }

    public static void LJJJJJL(String sessionId, BulletRLContext rlContext) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        Intrinsics.checkNotNullParameter(rlContext, "rlContext");
        long jCurrentTimeMillis = System.currentTimeMillis();
        MonitorManager monitorManager = LIZ;
        ALambdaS37S1100100_31 aLambdaS37S1100100_31 = new ALambdaS37S1100100_31(sessionId, jCurrentTimeMillis, rlContext, 1);
        monitorManager.getClass();
        LJJJZ(sessionId, aLambdaS37S1100100_31);
        TraceEvent.endSection("download_template");
    }

    public static void LJJIZ(String sessionId, Map map, LynxDevtool lynxDevtool) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        LJJJZ(sessionId, new ALambdaS159S1200000_31(sessionId, (String) map, (Map<String, Object>) lynxDevtool, (LynxDevtool) 1));
    }

    public static void LJJJJLI(String sessionId, long j, SSWebView webView) {
        Intrinsics.checkNotNullParameter(webView, "webView");
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        LJJJZ(sessionId, new ALambdaS37S1100100_31(sessionId, j, webView, 2));
        TraceEvent.endSection("create_webview");
    }

    public static void LJIJI(String bid, String sessionId, String str) {
        Intrinsics.checkNotNullParameter(bid, "bid");
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        long jCurrentTimeMillis = System.currentTimeMillis();
        TraceEvent.beginSection("lynx_model_init");
        MonitorManager monitorManager = LIZ;
        ALambdaS1S3000100_31 aLambdaS1S3000100_31 = new ALambdaS1S3000100_31(sessionId, str, bid, jCurrentTimeMillis, 0);
        monitorManager.getClass();
        LJJJZ(sessionId, aLambdaS1S3000100_31);
    }

    public static void LJJII(final String originalSessionId, final String sessionId, final AnnieXCardScene annieXCardScene) {
        Intrinsics.checkNotNullParameter(originalSessionId, "originalSessionId");
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        Intrinsics.checkNotNullParameter(annieXCardScene, "annieXCardScene");
        final long jCurrentTimeMillis = System.currentTimeMillis();
        MonitorManager monitorManager = LIZ;
        Function0<Unit> function0 = new Function0<Unit>() { // from class: com.bytedance.android.anniex.monitor.MonitorManager$onLynxViewReused$1$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() throws JSONException {
                TraceEvent.enableTrace();
                MonitorManager monitorManager2 = MonitorManager.LIZ;
                Map<String, C1546810qFI> map = MonitorManager.LIZIZ;
                String str = sessionId;
                monitorManager2.getClass();
                C1546810qFI c1546810qFILJJL = MonitorManager.LJJL(str, map);
                long j = jCurrentTimeMillis;
                AnnieXCardScene annieXCardScene2 = annieXCardScene;
                c1546810qFILJJL.LIZJ(Long.valueOf(j), "containerInitTime");
                c1546810qFILJJL.LIZJ(Long.valueOf(j), "prepare_component_start");
                c1546810qFILJJL.LIZJ(Long.valueOf(j), "prepare_component_end");
                AnnieXCardScene annieXCardScene3 = AnnieXCardScene.RELOAD;
                if (annieXCardScene2 != annieXCardScene3) {
                    c1546810qFILJJL.LIZJ(Long.valueOf(j), "read_template_end");
                }
                ContainerStandardMonitorWrapper containerStandardMonitorWrapper = ContainerStandardMonitorWrapper.INSTANCE;
                String str2 = sessionId;
                long j2 = jCurrentTimeMillis;
                containerStandardMonitorWrapper.collect(str2, "prepare_component_start", Long.valueOf(j2));
                containerStandardMonitorWrapper.collect(str2, "prepare_component_end", Long.valueOf(j2));
                C1546800qFH c1546800qFHLIZIZ = MonitorManager.LIZIZ(sessionId, MonitorManager.LIZJ);
                AnnieXCardScene annieXCardScene4 = annieXCardScene;
                c1546800qFHLIZIZ.LIZJ(0L, "create_lynxview");
                c1546800qFHLIZIZ.LIZJ(0L, "jsb_register");
                if (annieXCardScene4 != annieXCardScene3) {
                    c1546800qFHLIZIZ.LIZJ(0L, "download_template");
                    c1546800qFHLIZIZ.LIZJ(0L, "read_template");
                }
                AnnieXCardScene annieXCardScene5 = annieXCardScene;
                if ((annieXCardScene5 == AnnieXCardScene.REUSE || annieXCardScene5 == AnnieXCardScene.UPDATE_DATA || annieXCardScene5 == AnnieXCardScene.RESET_DATA) && MonitorManager.LJIIJ.containsKey(originalSessionId)) {
                    BulletRLContext bulletRLContextLJJJLZIJ = MonitorManager.LJJJLZIJ(originalSessionId);
                    BulletRLContext bulletRLContextLJJJLZIJ2 = MonitorManager.LJJJLZIJ(sessionId);
                    bulletRLContextLJJJLZIJ2.setResFrom(bulletRLContextLJJJLZIJ.LIZ);
                    bulletRLContextLJJJLZIJ2.LIZJ = bulletRLContextLJJJLZIJ.LIZJ;
                    bulletRLContextLJJJLZIJ2.LIZLLL = bulletRLContextLJJJLZIJ.LIZLLL;
                }
                C1546850qFM c1546850qFM = (C1546850qFM) ((LinkedHashMap) MonitorManager.LJIIJ).get(sessionId);
                if (c1546850qFM != null) {
                    String value = annieXCardScene.getValue();
                    Intrinsics.checkNotNullParameter(value, "<set-?>");
                    c1546850qFM.LIZLLL = value;
                }
                return Unit.INSTANCE;
            }
        };
        monitorManager.getClass();
        LJJJZ(sessionId, function0);
    }

    public static void LJJJJ(String bid, String sessionId, String str) {
        Intrinsics.checkNotNullParameter(bid, "bid");
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        long jCurrentTimeMillis = System.currentTimeMillis();
        TraceEvent.beginSection("web_model_init");
        MonitorManager monitorManager = LIZ;
        ALambdaS1S3000100_31 aLambdaS1S3000100_31 = new ALambdaS1S3000100_31(sessionId, str, bid, jCurrentTimeMillis, 1);
        monitorManager.getClass();
        LJJJZ(sessionId, aLambdaS1S3000100_31);
    }

    public static void LJIIIIZZ(String bid, String sessionId, String pageType) throws JSONException {
        Intrinsics.checkNotNullParameter(bid, "bid");
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        long jCurrentTimeMillis = System.currentTimeMillis();
        LIZ.getClass();
        C1546750qFC c1546750qFCLJFF = LJFF(sessionId);
        if (!c1546750qFCLJFF.LIZJ) {
            c1546750qFCLJFF.LIZ(Long.valueOf(jCurrentTimeMillis), sessionId, pageType);
            c1546750qFCLJFF.LJIIJ = bid;
        }
        LJJL(sessionId, LIZIZ).LIZJ(Long.valueOf(jCurrentTimeMillis), "container_init_start");
        ContainerStandardMonitorWrapper.INSTANCE.collect(sessionId, "container_init_start", Long.valueOf(jCurrentTimeMillis));
        SLMonitorCompat sLMonitorCompat = SLMonitorCompat.LIZ;
        SLContainerTiming sLContainerTiming = SLContainerTiming.ContainerInitStart;
        sLMonitorCompat.getClass();
        SLMonitorCompat.LIZLLL(sessionId, sLContainerTiming, jCurrentTimeMillis);
    }

    public static void LJJJ(String sessionId, String str, Map map, Map map2) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        LJJJZ(sessionId, new ALambdaS44S2200000_31(sessionId, (String) map, (Map<String, Object>) map2, (Map<String, Long>) str, (String) 0));
    }

    public static void LJIIIZ(String bid, String sessionId, AbsBulletMonitorCallback.ErrStage errStage, String errMessage) {
        Intrinsics.checkNotNullParameter(bid, "bid");
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        Intrinsics.checkNotNullParameter(errStage, "errStage");
        Intrinsics.checkNotNullParameter(errMessage, "errMessage");
        LJJJZ(sessionId, new ALambdaS18S3100000_31(sessionId, bid, errStage, errMessage, 0));
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    /* JADX WARN: Removed duplicated region for block: B:39:0x012d A[PHI: r3 r4
      0x012d: PHI (r3v18 com.bytedance.salamander.anniex.SLEndToEndStatus) = 
      (r3v17 com.bytedance.salamander.anniex.SLEndToEndStatus)
      (r3v17 com.bytedance.salamander.anniex.SLEndToEndStatus)
      (r3v17 com.bytedance.salamander.anniex.SLEndToEndStatus)
      (r3v17 com.bytedance.salamander.anniex.SLEndToEndStatus)
      (r3v20 com.bytedance.salamander.anniex.SLEndToEndStatus)
      (r3v17 com.bytedance.salamander.anniex.SLEndToEndStatus)
      (r3v17 com.bytedance.salamander.anniex.SLEndToEndStatus)
      (r3v17 com.bytedance.salamander.anniex.SLEndToEndStatus)
      (r3v17 com.bytedance.salamander.anniex.SLEndToEndStatus)
      (r3v17 com.bytedance.salamander.anniex.SLEndToEndStatus)
      (r3v17 com.bytedance.salamander.anniex.SLEndToEndStatus)
      (r3v17 com.bytedance.salamander.anniex.SLEndToEndStatus)
      (r3v17 com.bytedance.salamander.anniex.SLEndToEndStatus)
      (r3v17 com.bytedance.salamander.anniex.SLEndToEndStatus)
      (r3v17 com.bytedance.salamander.anniex.SLEndToEndStatus)
      (r3v17 com.bytedance.salamander.anniex.SLEndToEndStatus)
     binds: [B:34:0x0120, B:36:0x0124, B:38:0x012a, B:68:0x01a5, B:69:0x01a7, B:65:0x019a, B:66:0x019c, B:63:0x018e, B:61:0x0185, B:58:0x0176, B:55:0x0167, B:52:0x0158, B:49:0x014d, B:50:0x014f, B:46:0x0142, B:47:0x0144] A[DONT_GENERATE, DONT_INLINE]
      0x012d: PHI (r4v6 com.bytedance.salamander.anniex.SLEndToEndStage) = 
      (r4v5 com.bytedance.salamander.anniex.SLEndToEndStage)
      (r4v5 com.bytedance.salamander.anniex.SLEndToEndStage)
      (r4v5 com.bytedance.salamander.anniex.SLEndToEndStage)
      (r4v5 com.bytedance.salamander.anniex.SLEndToEndStage)
      (r4v8 com.bytedance.salamander.anniex.SLEndToEndStage)
      (r4v5 com.bytedance.salamander.anniex.SLEndToEndStage)
      (r4v9 com.bytedance.salamander.anniex.SLEndToEndStage)
      (r4v5 com.bytedance.salamander.anniex.SLEndToEndStage)
      (r4v5 com.bytedance.salamander.anniex.SLEndToEndStage)
      (r4v5 com.bytedance.salamander.anniex.SLEndToEndStage)
      (r4v5 com.bytedance.salamander.anniex.SLEndToEndStage)
      (r4v5 com.bytedance.salamander.anniex.SLEndToEndStage)
      (r4v5 com.bytedance.salamander.anniex.SLEndToEndStage)
      (r4v14 com.bytedance.salamander.anniex.SLEndToEndStage)
      (r4v5 com.bytedance.salamander.anniex.SLEndToEndStage)
      (r4v15 com.bytedance.salamander.anniex.SLEndToEndStage)
     binds: [B:34:0x0120, B:36:0x0124, B:38:0x012a, B:68:0x01a5, B:69:0x01a7, B:65:0x019a, B:66:0x019c, B:63:0x018e, B:61:0x0185, B:58:0x0176, B:55:0x0167, B:52:0x0158, B:49:0x014d, B:50:0x014f, B:46:0x0142, B:47:0x0144] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJJJJZI(com.bytedance.android.anniex.monitor.MonitorManager r15, java.lang.String r16, java.lang.String r17, int r18) {
        /*
            Method dump skipped, instructions count: 498
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.anniex.monitor.MonitorManager.LJJJJZI(com.bytedance.android.anniex.monitor.MonitorManager, java.lang.String, java.lang.String, int):void");
    }

    public static void LJIILL(String bid, AbsBulletMonitorCallback.ErrStage errStage, String sessionId, String errMessage, SSWebView sSWebView) {
        Intrinsics.checkNotNullParameter(bid, "bid");
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        Intrinsics.checkNotNullParameter(errStage, "errStage");
        Intrinsics.checkNotNullParameter(errMessage, "errMessage");
        TraceEvent.enableTrace();
        LJJJZ(sessionId, new ALambdaS10S3200000_31(sessionId, errStage, errMessage, bid, sSWebView, 1));
    }

    public static void LJIILLIIL(String bid, AbsBulletMonitorCallback.ErrStage errStage, String sessionId, String errMessage, LynxView lynxView) {
        Intrinsics.checkNotNullParameter(bid, "bid");
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        Intrinsics.checkNotNullParameter(errStage, "errStage");
        Intrinsics.checkNotNullParameter(errMessage, "errMessage");
        TraceEvent.enableTrace();
        LJJJZ(sessionId, new ALambdaS10S3200000_31(sessionId, errStage, errMessage, bid, lynxView, 0));
    }

    public static void LJIL(final String sessionId, final ForestResourceInfo forestResourceInfo, final String customResFrom, final long j, final double d) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        Intrinsics.checkNotNullParameter(customResFrom, "customResFrom");
        final long jCurrentTimeMillis = System.currentTimeMillis();
        MonitorManager monitorManager = LIZ;
        Function0<Unit> function0 = new Function0<Unit>() { // from class: com.bytedance.android.anniex.monitor.MonitorManager$onLynxReadTemplateEnd$1$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() throws JSONException, InterruptedException {
                double dRoundToInt;
                ResourceInfo resourceInfo = forestResourceInfo;
                if (resourceInfo != null) {
                    String statisticFrom = resourceInfo.getStatisticFrom();
                    long version = forestResourceInfo.getVersion();
                    boolean zIsFromMemory = forestResourceInfo.isFromMemory();
                    ContainerStandardMonitorWrapper.INSTANCE.collect(sessionId, "template_res_type", statisticFrom);
                    MonitorManager monitorManager2 = MonitorManager.LIZ;
                    String str = sessionId;
                    monitorManager2.getClass();
                    BulletRLContext bulletRLContextLJJJLZIJ = MonitorManager.LJJJLZIJ(str);
                    ResourceInfo resourceInfo2 = forestResourceInfo;
                    bulletRLContextLJJJLZIJ.setResFrom(statisticFrom);
                    bulletRLContextLJJJLZIJ.LIZJ = version;
                    bulletRLContextLJJJLZIJ.LIZLLL = zIsFromMemory;
                    if (resourceInfo2.provideByteArray() != null) {
                        dRoundToInt = MathKt__MathJVMKt.roundToInt((r0.length / 1024.0d) * 100) / 100.0d;
                    } else {
                        dRoundToInt = 0.0d;
                    }
                    bulletRLContextLJJJLZIJ.LIZIZ = dRoundToInt;
                    TraceEvent.enableTrace();
                } else {
                    ContainerStandardMonitorWrapper.INSTANCE.collect(sessionId, "template_res_type", customResFrom);
                    MonitorManager monitorManager3 = MonitorManager.LIZ;
                    String str2 = sessionId;
                    monitorManager3.getClass();
                    BulletRLContext bulletRLContextLJJJLZIJ2 = MonitorManager.LJJJLZIJ(str2);
                    String str3 = customResFrom;
                    long j2 = j;
                    double d2 = d;
                    bulletRLContextLJJJLZIJ2.setResFrom(str3);
                    bulletRLContextLJJJLZIJ2.LIZJ = j2;
                    bulletRLContextLJJJLZIJ2.LIZLLL = true;
                    bulletRLContextLJJJLZIJ2.LIZIZ = d2;
                }
                MonitorManager monitorManager4 = MonitorManager.LIZ;
                Map<String, C1546810qFI> map = MonitorManager.LIZIZ;
                String str4 = sessionId;
                monitorManager4.getClass();
                C1546810qFI c1546810qFILJJL = MonitorManager.LJJL(str4, map);
                c1546810qFILJJL.LIZJ(Long.valueOf(jCurrentTimeMillis), "read_template_end");
                C1546800qFH c1546800qFHLIZIZ = MonitorManager.LIZIZ(sessionId, MonitorManager.LIZJ);
                c1546800qFHLIZIZ.LIZJ(Long.valueOf(c1546810qFILJJL.LJ("prepare_template_end", "read_template_end")), "read_template");
                c1546800qFHLIZIZ.LIZJ(Long.valueOf(c1546810qFILJJL.LJ("prepare_template_start", "read_template_end")), "resource_load");
                BulletRLContext bulletRLContextLJJJLZIJ3 = MonitorManager.LJJJLZIJ(sessionId);
                String str5 = sessionId;
                SLMonitorCompat sLMonitorCompat = SLMonitorCompat.LIZ;
                long j3 = bulletRLContextLJJJLZIJ3.LIZJ;
                String str6 = bulletRLContextLJJJLZIJ3.LIZ;
                sLMonitorCompat.getClass();
                SLMonitorCompat.LJ(j3, str5, str6);
                return Unit.INSTANCE;
            }
        };
        monitorManager.getClass();
        LJJJZ(sessionId, function0);
        TraceEvent.endSection("read_template");
        TraceEvent.endSection("resource_load");
        TraceEvent.beginSection("rl_to_render");
    }

    public static void LJJJLL(MonitorManager monitorManager, final String sessionId, boolean z, Function1 function1, KitType kitType, boolean z2, int i) {
        final boolean z3 = z2;
        final KitType kitType2 = kitType;
        final Function1 function12 = function1;
        final boolean z4 = z;
        if ((i & 2) != 0) {
            z4 = false;
        }
        if ((i & 4) != 0) {
            function12 = null;
        }
        if ((i & 8) != 0) {
            kitType2 = KitType.LYNX;
        }
        if ((i & 16) != 0) {
            z3 = true;
        }
        monitorManager.getClass();
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        Intrinsics.checkNotNullParameter(kitType2, "kitType");
        LJJJZ(sessionId, new Function0<Unit>() { // from class: com.bytedance.android.anniex.monitor.MonitorManager$reportInfo$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(0);
            }

            /* JADX WARN: Removed duplicated region for block: B:111:0x037f  */
            /* JADX WARN: Removed duplicated region for block: B:24:0x0088  */
            /* JADX WARN: Removed duplicated region for block: B:59:0x0243  */
            /* JADX WARN: Removed duplicated region for block: B:66:0x027a  */
            /* JADX WARN: Removed duplicated region for block: B:69:0x0289  */
            /* JADX WARN: Removed duplicated region for block: B:72:0x029d  */
            /* JADX WARN: Removed duplicated region for block: B:82:0x02e1  */
            /* JADX WARN: Removed duplicated region for block: B:95:0x0333  */
            @Override // kotlin.jvm.functions.Function0
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public /* bridge */ /* synthetic */ kotlin.Unit invoke() throws org.json.JSONException {
                /*
                    Method dump skipped, instructions count: 1016
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.anniex.monitor.MonitorManager$reportInfo$1.invoke():java.lang.Object");
            }
        });
    }
}
