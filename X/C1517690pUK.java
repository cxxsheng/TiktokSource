package X;

import android.util.Log;
import androidx.lifecycle.Lifecycle;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.bridge.AbsBridgeLifeCycleModule;
import com.bytedance.sdk.bridge.BridgeConfig;
import com.bytedance.sdk.bridge.BridgeManager;
import com.bytedance.sdk.bridge.BridgeMethodInfo;
import com.bytedance.sdk.bridge.IBridgeAuthenticator;
import com.bytedance.sdk.bridge.Logger;
import com.bytedance.sdk.bridge.SubscriberInfo;
import com.bytedance.sdk.bridge.js.JsBridgeManager;
import com.bytedance.sdk.bridge.js.spec.JsBridgeContext;
import com.bytedance.sdk.bridge.monitor.BridgeMonitor;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.tt.miniapp.audio.background.BgAudioManagerClient;
import com.xiaomi.mipush.sdk.Constants;
import java.lang.ref.WeakReference;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0pUK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1517690pUK {
    public static final ConcurrentHashMap<String, List<C1517730pUO>> LIZ = new ConcurrentHashMap<>();
    public static final ConcurrentHashMap<WeakReference<Object>, ConcurrentHashMap<String, C1517730pUO>> LIZIZ = new ConcurrentHashMap<>();
    public static final ConcurrentHashMap<String, BridgeMethodInfo> LIZJ = new ConcurrentHashMap<>();
    public static final CopyOnWriteArrayList<C1517740pUP> LIZLLL = new CopyOnWriteArrayList<>();
    public static final ConcurrentHashMap<WeakReference<Object>, CopyOnWriteArrayList<C1517740pUP>> LJ = new ConcurrentHashMap<>();
    public static final CopyOnWriteArrayList<String> LJFF = new CopyOnWriteArrayList<>();
    public static final TransmitHandler LJI;

    static {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "JsBridgeRegistry_<clinit>_mainHander");
        LJI = transmitHandler;
    }

    public static void LJII() {
        Boolean boolIsDebug;
        BridgeConfig bridgeConfig = BridgeManager.INSTANCE.getBridgeConfig();
        if (bridgeConfig != null) {
            boolIsDebug = bridgeConfig.isDebug();
        } else {
            boolIsDebug = null;
        }
        if (!Intrinsics.areEqual(boolIsDebug, Boolean.TRUE)) {
            return;
        }
        StringBuilder sb = new StringBuilder("--------- Current JsBridgeMethod --------\n");
        Collection<List<C1517730pUO>> collectionValues = LIZ.values();
        Intrinsics.checkExpressionValueIsNotNull(collectionValues, "jsMethodInfoContainer.values");
        for (List<C1517730pUO> infos : collectionValues) {
            Intrinsics.checkExpressionValueIsNotNull(infos, "infos");
            for (C1517730pUO c1517730pUO : infos) {
                sb.append(c1517730pUO.LIZ);
                sb.append(Constants.COLON_SEPARATOR);
                sb.append(c1517730pUO.LIZIZ.getBridgeMethodName());
                sb.append("\n");
            }
        }
        Logger logger = Logger.INSTANCE;
        String string = sb.toString();
        Intrinsics.checkExpressionValueIsNotNull(string, "sb.toString()");
        logger.d("JsBridgeRegistry", string);
    }

    public static void LJIIIZ(Object obj) {
        Iterator<Map.Entry<WeakReference<Object>, CopyOnWriteArrayList<C1517740pUP>>> it = LJ.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry<WeakReference<Object>, CopyOnWriteArrayList<C1517740pUP>> next = it.next();
            Object obj2 = next.getKey().get();
            if (obj2 == null || Intrinsics.areEqual(obj2, obj)) {
                Iterator<T> it2 = next.getValue().iterator();
                while (it2.hasNext()) {
                    Object obj3 = ((C1517740pUP) it2.next()).LIZ;
                    if (!(obj3 instanceof AbsBridgeLifeCycleModule)) {
                        obj3 = null;
                    }
                    AbsBridgeLifeCycleModule absBridgeLifeCycleModule = (AbsBridgeLifeCycleModule) obj3;
                    if (absBridgeLifeCycleModule != null) {
                        absBridgeLifeCycleModule.onUnRegistered();
                    }
                }
                it.remove();
            }
        }
    }

    public static boolean LIZ(JsBridgeContext jsBridgeContext, BridgeMethodInfo bridgeMethodInfo) {
        JsBridgeManager jsBridgeManager = JsBridgeManager.INSTANCE;
        if (jsBridgeManager.getJsBridgeAuthenticator() != null && jsBridgeContext.getUri() != null) {
            IBridgeAuthenticator<String> jsBridgeAuthenticator = jsBridgeManager.getJsBridgeAuthenticator();
            if (jsBridgeAuthenticator == null) {
                Intrinsics.throwNpe();
            }
            String uri = jsBridgeContext.getUri();
            if (uri == null) {
                Intrinsics.throwNpe();
            }
            return jsBridgeAuthenticator.auth(uri, bridgeMethodInfo);
        }
        return true;
    }

    public static void LJIIIIZZ(Object obj, Lifecycle lifecycle) {
        Logger logger = Logger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(" registerJsBridge ");
        sb.append(obj.getClass().getSimpleName());
        logger.d("JsBridgeRegistry", StringBuilderCache.release(sb));
        LIZLLL.add(new C1517740pUP(obj, lifecycle, 2));
        C1517670pUI.LJ.size();
    }

    public static ConcurrentHashMap LIZJ(Object obj, boolean z) {
        Iterator<Map.Entry<WeakReference<Object>, ConcurrentHashMap<String, C1517730pUO>>> it = LIZIZ.entrySet().iterator();
        ConcurrentHashMap<String, C1517730pUO> value = null;
        while (it.hasNext()) {
            Map.Entry<WeakReference<Object>, ConcurrentHashMap<String, C1517730pUO>> next = it.next();
            Object obj2 = next.getKey().get();
            if (obj2 == null) {
                it.remove();
            } else if (Intrinsics.areEqual(obj2, obj)) {
                value = next.getValue();
            }
        }
        if (z && value == null) {
            ConcurrentHashMap<String, C1517730pUO> concurrentHashMap = new ConcurrentHashMap<>();
            LIZIZ.put(new WeakReference<>(obj), concurrentHashMap);
            return concurrentHashMap;
        }
        return value;
    }

    public static void LJIIJ(Object obj, Object obj2) throws JSONException {
        Logger logger = Logger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(" unregister ");
        sb.append(obj.getClass().getSimpleName());
        logger.d("JsBridgeRegistry", StringBuilderCache.release(sb));
        ConcurrentHashMap concurrentHashMapLIZJ = LIZJ(obj2, false);
        if (concurrentHashMapLIZJ != null) {
            SubscriberInfo subscriberInfoLIZIZ = C1512260pLZ.LIZIZ(obj.getClass());
            if (subscriberInfoLIZIZ != null) {
                try {
                    for (BridgeMethodInfo methodInfo : subscriberInfoLIZIZ.getMethodInfos()) {
                        Intrinsics.checkExpressionValueIsNotNull(methodInfo, "methodInfo");
                        String bridgeMethodName = methodInfo.getBridgeMethodName();
                        concurrentHashMapLIZJ.remove(bridgeMethodName);
                        Logger logger2 = Logger.INSTANCE;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("unregister  ");
                        sb2.append(obj2);
                        sb2.append(" -- ");
                        sb2.append(bridgeMethodName);
                        logger2.d("JsBridgeRegistry", StringBuilderCache.release(sb2));
                    }
                } catch (ClassCastException e) {
                    CatcherTrace.reportThrowable(e, "c.b.sd.br.js.JsBridgeRegistry", "unr1", "java/lang/ClassCastException", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("error_msg", Log.getStackTraceString(e));
                    jSONObject.put("error_code", 2);
                    jSONObject.put("event_type", BgAudioManagerClient.API_CALLBACK_EXCEPTION);
                    BridgeMonitor.INSTANCE.monitorEvent(2, BgAudioManagerClient.API_CALLBACK_EXCEPTION, new JSONObject(), jSONObject, null);
                }
            }
            LJIIIZ(obj2);
            LJII();
        }
    }

    public static C1517730pUO LIZLLL(String str, Object obj, Lifecycle lifecycle) {
        ConcurrentHashMap concurrentHashMapLIZJ;
        Boolean boolIsIgnoreNameSpace;
        List listSplit$default;
        C1517730pUO c1517730pUOLJI;
        C1517730pUO c1517730pUOLJI2;
        if (obj != null) {
            concurrentHashMapLIZJ = LIZJ(obj, false);
            if (concurrentHashMapLIZJ != null && (c1517730pUOLJI2 = LJI(obj, str, concurrentHashMapLIZJ)) != null) {
                return c1517730pUOLJI2;
            }
        } else {
            concurrentHashMapLIZJ = null;
        }
        ConcurrentHashMap<String, List<C1517730pUO>> concurrentHashMap = LIZ;
        C1517730pUO c1517730pUOLJ = LJ(str, concurrentHashMap, lifecycle);
        if (c1517730pUOLJ == null && (c1517730pUOLJ = C1517700pUL.LIZJ(lifecycle, str)) == null) {
            BridgeConfig bridgeConfig = BridgeManager.INSTANCE.getBridgeConfig();
            if (bridgeConfig != null) {
                boolIsIgnoreNameSpace = bridgeConfig.isIgnoreNameSpace();
            } else {
                boolIsIgnoreNameSpace = null;
            }
            if (!(!Intrinsics.areEqual(boolIsIgnoreNameSpace, Boolean.FALSE)) || (listSplit$default = StringsKt__StringsKt.split$default((CharSequence) str, new String[]{"."}, false, 0, 6, (Object) null)) == null || listSplit$default.size() <= 1) {
                return null;
            }
            String str2 = (String) listSplit$default.get(CollectionsKt__CollectionsKt.getLastIndex(listSplit$default));
            if (concurrentHashMapLIZJ != null && (c1517730pUOLJI = LJI(obj, str2, concurrentHashMapLIZJ)) != null) {
                return c1517730pUOLJI;
            }
            C1517730pUO c1517730pUOLJ2 = LJ(str2, concurrentHashMap, lifecycle);
            if (c1517730pUOLJ2 == null) {
                return C1517700pUL.LIZJ(lifecycle, str2);
            }
            return c1517730pUOLJ2;
        }
        return c1517730pUOLJ;
    }

    public static CopyOnWriteArrayList LJFF(Object obj, Object obj2, boolean z) {
        CopyOnWriteArrayList<C1517740pUP> copyOnWriteArrayList = new CopyOnWriteArrayList<>();
        Iterator<Map.Entry<WeakReference<Object>, CopyOnWriteArrayList<C1517740pUP>>> it = LJ.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry<WeakReference<Object>, CopyOnWriteArrayList<C1517740pUP>> next = it.next();
            Object obj3 = next.getKey().get();
            if (obj3 == null) {
                it.remove();
            } else if (Intrinsics.areEqual(obj3, obj)) {
                copyOnWriteArrayList = next.getValue();
            }
        }
        if (z && obj2 != null) {
            copyOnWriteArrayList.add(new C1517740pUP(obj2, null, 6));
            LJ.put(new WeakReference<>(obj), copyOnWriteArrayList);
        }
        return copyOnWriteArrayList;
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0074  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean LIZIZ(java.lang.Object r11, java.lang.String r12, java.lang.String r13) {
        /*
            com.bytedance.sdk.bridge.js.JsBridgeManager r4 = com.bytedance.sdk.bridge.js.JsBridgeManager.INSTANCE
            com.bytedance.sdk.bridge.IBridgeAuthenticator r0 = r4.getJsBridgeAuthenticator()
            r3 = 1
            if (r0 == 0) goto L83
            if (r12 == 0) goto L83
            java.util.concurrent.ConcurrentHashMap<java.lang.String, com.bytedance.sdk.bridge.BridgeMethodInfo> r2 = X.C1517690pUK.LIZJ
            r5 = r13
            java.lang.Object r0 = r2.get(r5)
            com.bytedance.sdk.bridge.BridgeMethodInfo r0 = (com.bytedance.sdk.bridge.BridgeMethodInfo) r0
            if (r0 != 0) goto L66
            java.util.concurrent.ConcurrentHashMap<java.lang.String, com.bytedance.sdk.bridge.BridgeMethodInfo> r0 = X.C1517700pUL.LIZIZ
            java.lang.Object r0 = r0.get(r5)
            com.bytedance.sdk.bridge.BridgeMethodInfo r0 = (com.bytedance.sdk.bridge.BridgeMethodInfo) r0
            r10 = 0
            if (r0 != 0) goto L66
            com.bytedance.sdk.bridge.BridgeManager r0 = com.bytedance.sdk.bridge.BridgeManager.INSTANCE
            com.bytedance.sdk.bridge.BridgeConfig r0 = r0.getBridgeConfig()
            if (r0 == 0) goto L7f
            java.lang.Boolean r1 = r0.isIgnoreNameSpace()
        L2d:
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            r0 = r0 ^ 1
            if (r0 == 0) goto L74
            java.lang.String r0 = "."
            java.lang.String[] r6 = new java.lang.String[]{r0}
            r7 = 0
            r9 = 6
            r8 = r7
            java.util.List r1 = kotlin.text.StringsKt.split$default(r5, r6, r7, r8, r9, r10)
            if (r1 == 0) goto L74
            int r0 = r1.size()
            if (r0 <= r3) goto L74
            int r0 = kotlin.collections.CollectionsKt.getLastIndex(r1)
            java.lang.Object r1 = r1.get(r0)
            java.lang.Object r0 = r2.get(r1)
            com.bytedance.sdk.bridge.BridgeMethodInfo r0 = (com.bytedance.sdk.bridge.BridgeMethodInfo) r0
            if (r0 != 0) goto L64
            java.util.concurrent.ConcurrentHashMap<java.lang.String, com.bytedance.sdk.bridge.BridgeMethodInfo> r0 = X.C1517700pUL.LIZIZ
            java.lang.Object r0 = r0.get(r1)
            com.bytedance.sdk.bridge.BridgeMethodInfo r0 = (com.bytedance.sdk.bridge.BridgeMethodInfo) r0
        L64:
            if (r0 == 0) goto L74
        L66:
            com.bytedance.sdk.bridge.IBridgeAuthenticator r1 = r4.getJsBridgeAuthenticator()
            if (r1 != 0) goto L6f
            kotlin.jvm.internal.Intrinsics.throwNpe()
        L6f:
            boolean r0 = r1.auth(r12, r0)
            return r0
        L74:
            X.0pUO r0 = LIZLLL(r5, r11, r10)
            if (r0 == 0) goto L81
            com.bytedance.sdk.bridge.BridgeMethodInfo r0 = r0.LIZIZ
            if (r0 == 0) goto L81
            goto L66
        L7f:
            r1 = r10
            goto L2d
        L81:
            r0 = 0
            return r0
        L83:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1517690pUK.LIZIZ(java.lang.Object, java.lang.String, java.lang.String):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:48:0x00e5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static X.C1517730pUO LJI(java.lang.Object r12, java.lang.String r13, java.util.concurrent.ConcurrentHashMap r14) {
        /*
            Method dump skipped, instructions count: 348
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1517690pUK.LJI(java.lang.Object, java.lang.String, java.util.concurrent.ConcurrentHashMap):X.0pUO");
    }

    /* JADX WARN: Removed duplicated region for block: B:65:0x0129  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static X.C1517730pUO LJ(java.lang.String r13, java.util.concurrent.ConcurrentHashMap r14, androidx.lifecycle.Lifecycle r15) {
        /*
            Method dump skipped, instructions count: 550
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1517690pUK.LJ(java.lang.String, java.util.concurrent.ConcurrentHashMap, androidx.lifecycle.Lifecycle):X.0pUO");
    }
}
