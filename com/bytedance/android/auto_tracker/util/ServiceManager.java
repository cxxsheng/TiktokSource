package com.bytedance.android.auto_tracker.util;

import X.C01XQ;
import X.C01XR;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes.dex */
public final class ServiceManager {
    public static final ConcurrentHashMap<Class<?>, C01XR> LIZ = new ConcurrentHashMap<>();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy((ServiceManager$defaultServices$2) new Function0<ConcurrentHashMap<Class<?>, C01XR>>() { // from class: com.bytedance.android.auto_tracker.util.ServiceManager$defaultServices$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ ConcurrentHashMap<Class<?>, C01XR> invoke() {
            ConcurrentHashMap<Class<?>, C01XR> concurrentHashMap = new ConcurrentHashMap<>();
            concurrentHashMap.put(C01XQ.class, new C01XQ() { // from class: X.01Mg
                @Override // X.C01XQ
                public void onEvent(Map<String, ? extends Object> map) {
                    Unit unit;
                    StringBuilder sb = new StringBuilder();
                    if (map != null) {
                        try {
                            for (Map.Entry<String, ? extends Object> entry : map.entrySet()) {
                                if (!TextUtils.isEmpty(entry.getKey())) {
                                    sb.append(entry.getKey() + " = " + entry.getValue().toString());
                                    sb.append('\n');
                                }
                            }
                            unit = Unit.INSTANCE;
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.b.a.hostapi.DefaultHostTrackService", "oe", "java/lang/Throwable", ProfileManager.VERSION);
                            Result.m1866constructorimpl(ResultKt.createFailure(th));
                            return;
                        }
                    } else {
                        unit = null;
                    }
                    Result.m1866constructorimpl(unit);
                }
            });
            return concurrentHashMap;
        }
    });
}
