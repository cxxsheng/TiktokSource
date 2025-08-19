package com.bytedance.android.live.revenue;

import X.C09R2;
import X.C1479970oVU;
import X.C1633160sUZ;
import X.C1643120skd;
import X.C1643140skf;
import X.C17SM;
import X.C17SQ;
import X.C17SU;
import X.C21095117a6;
import X.C21095217a7;
import X.C21095317a8;
import X.C21095817aD;
import X.C21234017wV;
import X.C669110Q6g;
import X.C923270a1a;
import X.InterfaceC1643050skW;
import X.InterfaceC1643070skY;
import android.util.Log;
import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.gson.BooleanTypeAdapter;
import com.bytedance.android.live.revenue.core.scope.RevenueGlobalScope;
import com.bytedance.android.live.revenue.platform.container.impl.JsLongTypeAdapter;
import com.bytedance.android.livesdkapi.init.LiveInitAssistant;
import com.bytedance.android.scope.ScopeManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.revenue.platform.api.serialize.Json;
import com.bytedance.tools.kcp.ultrasettings.runtime.UltraSettingsManager;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public final class RevenueInitializer {
    public static volatile boolean initialized;
    public static final RevenueInitializer INSTANCE = new RevenueInitializer();
    public static final C21095117a6 isCurThreadIniting = new ThreadLocal<Boolean>() { // from class: X.17a6
        @Override // java.lang.ThreadLocal
        public final Boolean initialValue() {
            return Boolean.FALSE;
        }
    };

    private final void initializeDeserializer() {
        C21095817aD.LIZJ(C1643140skf.LIZLLL);
        C21095817aD.LIZJ(C1643120skd.LIZJ);
        C21095817aD.LIZJ(C1633160sUZ.LIZIZ);
        C21095817aD.LIZJ(InterfaceC1643070skY.LJLJLLL);
        C21095817aD.LIZJ(InterfaceC1643050skW.LJLJLJ);
        C21095817aD.LIZJ(C17SM.LIZJ);
        C21095817aD.LIZJ(C17SQ.LIZJ);
    }

    private final void doInit() {
        C17SU.LIZ("modelx");
        C09R2.LJ.LIZIZ();
        if (!C21095317a8.LIZ) {
            ConcurrentHashMap<String, C669110Q6g> concurrentHashMap = UltraSettingsManager.LIZ;
            UltraSettingsManager.LIZIZ = new C923270a1a();
            C21095317a8.LIZ = true;
        }
        LiveInitAssistant liveInitAssistant = LiveInitAssistant.INSTANCE;
        liveInitAssistant.markTimeStart("revenue_service_register_duration");
        C17SU.LIZ("scope-modules");
        C1479970oVU c1479970oVU = C1479970oVU.LIZIZ;
        c1479970oVU.getClass();
        ScopeManager.LIZ.registerModule(c1479970oVU);
        liveInitAssistant.markTimeEnd("revenue_service_register_duration");
        liveInitAssistant.markTimeStart("revenue_global_scope_enter_duration");
        C21234017wV.LIZ(RevenueGlobalScope.Companion);
        liveInitAssistant.markTimeEnd("revenue_global_scope_enter_duration");
        Gson gson = GsonHelper.get();
        Intrinsics.checkNotNullExpressionValue(gson, "get(...)");
        Json.setGson(gson);
        GsonBuilder gsonBuilderNewBuilder = GsonHelper.get().newBuilder();
        gsonBuilderNewBuilder.registerTypeAdapter(Boolean.TYPE, new BooleanTypeAdapter());
        gsonBuilderNewBuilder.registerTypeAdapter(Boolean.class, new BooleanTypeAdapter());
        gsonBuilderNewBuilder.registerTypeAdapter(Long.TYPE, new JsLongTypeAdapter());
        gsonBuilderNewBuilder.registerTypeAdapter(Long.class, new JsLongTypeAdapter());
        Gson gsonCreate = gsonBuilderNewBuilder.create();
        Intrinsics.checkNotNullExpressionValue(gsonCreate, "create(...)");
        Gson gson2 = C21095217a7.LIZ;
        C21095217a7.LIZ = gsonCreate;
        initializeDeserializer();
    }

    public final void ensureInitialized() {
        if (initialized) {
            return;
        }
        C21095117a6 c21095117a6 = isCurThreadIniting;
        Boolean bool = c21095117a6.get();
        Boolean bool2 = Boolean.TRUE;
        if (Intrinsics.areEqual(bool, bool2)) {
            return;
        }
        synchronized (this) {
            if (initialized) {
                return;
            }
            try {
                c21095117a6.set(bool2);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("run doInit  ");
                sb.append(ThreadMethodProxy.currentThread().getName());
                sb.append("  ");
                sb.append(Log.getStackTraceString(new Throwable()));
                sb.append(' ');
                ALogger.i("RevenueInitializer", StringBuilderCache.release(sb));
                INSTANCE.doInit();
                initialized = true;
                ALogger.i("RevenueInitializer", "init down");
                c21095117a6.remove();
                ALogger.i("RevenueInitializer", "init finally");
            } finally {
            }
        }
    }

    private final <R> R measureWithLiveInitAssistant(String str, Function0<? extends R> function0) {
        LiveInitAssistant liveInitAssistant = LiveInitAssistant.INSTANCE;
        liveInitAssistant.markTimeStart(str);
        R rInvoke = function0.invoke();
        liveInitAssistant.markTimeEnd(str);
        return rInvoke;
    }
}
