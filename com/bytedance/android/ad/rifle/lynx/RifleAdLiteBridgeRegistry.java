package com.bytedance.android.ad.rifle.lynx;

import X.C1152870fzu;
import android.os.SystemClock;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.xbridge.XBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.model.context.XContextProviderFactory;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS909S0100000_25;

/* loaded from: classes19.dex */
public final class RifleAdLiteBridgeRegistry {
    public static final C1152870fzu Companion = new Object() { // from class: X.0fzu
    };
    public final List<Pair<Class<? extends XBridgeMethod>, XBridgePlatformType>> pendingBridges = new ArrayList();
    public final Map<XBridgePlatformType, Map<String, Class<? extends XBridgeMethod>>> bridgeMap = new LinkedHashMap();
    public final Map<XBridgePlatformType, Map<String, XBridgeMethod>> bridgeInstanceMap = new LinkedHashMap();

    public final void release() {
        Iterator<T> it = this.bridgeInstanceMap.entrySet().iterator();
        while (it.hasNext()) {
            Iterator it2 = ((Map) ((Map.Entry) it.next()).getValue()).entrySet().iterator();
            while (it2.hasNext()) {
                ((XBridgeMethod) ((Map.Entry) it2.next()).getValue()).release();
            }
        }
    }

    public final void flushPendingBridge() {
        if (this.pendingBridges.isEmpty()) {
            return;
        }
        synchronized (this.pendingBridges) {
            int size = this.pendingBridges.size();
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            CollectionsKt__MutableCollectionsKt.removeAll((List) this.pendingBridges, (Function1) new ALambdaS909S0100000_25(this, 1));
            StringBuilder sb = StringBuilderCache.get();
            sb.append("flushing bridges(");
            sb.append(size);
            sb.append(") cost ");
            sb.append(SystemClock.elapsedRealtime() - jElapsedRealtime);
            sb.append("ms");
            StringBuilderCache.release(sb);
        }
    }

    public final Map<String, Class<? extends XBridgeMethod>> getMethodList(XBridgePlatformType xBridgePlatformType) {
        if (xBridgePlatformType == XBridgePlatformType.NONE) {
            return null;
        }
        flushPendingBridge();
        return this.bridgeMap.get(xBridgePlatformType);
    }

    public final void registerMethod(Class<? extends XBridgeMethod> cls, XBridgePlatformType xBridgePlatformType) {
        this.pendingBridges.add(new Pair<>(cls, xBridgePlatformType));
    }

    private final Class<? extends XBridgeMethod> findMethodClass(XBridgePlatformType xBridgePlatformType, String str) {
        if (xBridgePlatformType == XBridgePlatformType.NONE) {
            return null;
        }
        flushPendingBridge();
        Map<String, Class<? extends XBridgeMethod>> map = this.bridgeMap.get(xBridgePlatformType);
        if (map == null) {
            return null;
        }
        return map.get(str);
    }

    public final void innerRegisterMethod(Class<? extends XBridgeMethod> cls, XBridgePlatformType xBridgePlatformType) {
        Map<String, Class<? extends XBridgeMethod>> linkedHashMap = this.bridgeMap.get(xBridgePlatformType);
        if (linkedHashMap == null) {
            linkedHashMap = new LinkedHashMap<>();
        }
        linkedHashMap.put(cls.newInstance().getName(), cls);
        this.bridgeMap.put(xBridgePlatformType, linkedHashMap);
    }

    public final XBridgeMethod provideMethod(XBridgePlatformType xBridgePlatformType, String str, XContextProviderFactory xContextProviderFactory) {
        try {
            Class<? extends XBridgeMethod> clsFindMethodClass = findMethodClass(xBridgePlatformType, str);
            if (clsFindMethodClass != null) {
                Map<String, XBridgeMethod> linkedHashMap = this.bridgeInstanceMap.get(xBridgePlatformType);
                if (linkedHashMap == null) {
                    linkedHashMap = new LinkedHashMap<>();
                    this.bridgeInstanceMap.put(xBridgePlatformType, linkedHashMap);
                }
                XBridgeMethod xBridgeMethod = linkedHashMap.get(str);
                if (xBridgeMethod == null) {
                    XBridgeMethod xBridgeMethodNewInstance = clsFindMethodClass.newInstance();
                    XBridgeMethod xBridgeMethod2 = xBridgeMethodNewInstance;
                    xBridgeMethod2.setProviderFactory(xContextProviderFactory);
                    linkedHashMap.put(str, xBridgeMethod2);
                    return xBridgeMethodNewInstance;
                }
                return xBridgeMethod;
            }
            return null;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.ad.rif.ly.RifleAdLiteBridgeRegistry", "provideMethod", "java/lang/Throwable", ProfileManager.VERSION);
            return null;
        }
    }
}
