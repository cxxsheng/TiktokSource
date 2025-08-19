package X;

import android.app.Application;
import com.bytedance.android.annie.ng.AnnieBizConfig;
import com.bytedance.android.annie.ng.AnnieGlobalConfig;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0oa3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1482800oa3 {
    public static Application LIZ;
    public static AnnieGlobalConfig LIZIZ;
    public static final ConcurrentHashMap<String, AnnieBizConfig> LIZJ = new ConcurrentHashMap<>();
    public static final ConcurrentHashMap<String, C1483070oaU> LIZLLL = new ConcurrentHashMap<>();
    public static final C1486280off LJ = new C1486280off();
    public static final List<String> LJFF;
    public static volatile boolean LJI;

    public static final Application LIZ() {
        Application application = LIZ;
        if (application != null) {
            return application;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mApplication");
        return null;
    }

    public static final AnnieGlobalConfig LIZIZ() {
        AnnieGlobalConfig annieGlobalConfig = LIZIZ;
        if (annieGlobalConfig != null) {
            return annieGlobalConfig;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mGlobalConfig");
        return null;
    }

    static {
        List<String> listSynchronizedList = Collections.synchronizedList(CollectionsKt__CollectionsKt.mutableListOf("host", "webcast", "default"));
        Intrinsics.checkNotNullExpressionValue(listSynchronizedList, "synchronizedList(mutable…_BIZ_DEFAULT_VALUE\n    ))");
        LJFF = listSynchronizedList;
    }

    public static void LIZLLL(String moduleKey, InterfaceC1483140oab initGlobalConfigCallBack) {
        Intrinsics.checkNotNullParameter(moduleKey, "moduleKey");
        Intrinsics.checkNotNullParameter(initGlobalConfigCallBack, "initGlobalConfigCallBack");
        Map<String, InterfaceC1483140oab> map = C1482900oaD.LIZIZ;
        synchronized (map) {
            if (((LinkedHashMap) map).get(moduleKey) == null) {
                map.put(moduleKey, initGlobalConfigCallBack);
            }
        }
    }

    public static void LIZJ(String bizKey, String moduleKey, InterfaceC1483130oaa initBizConfigCallBack) {
        Intrinsics.checkNotNullParameter(bizKey, "bizKey");
        Intrinsics.checkNotNullParameter(moduleKey, "moduleKey");
        Intrinsics.checkNotNullParameter(initBizConfigCallBack, "initBizConfigCallBack");
        Map<String, Map<String, InterfaceC1483130oaa>> map = C1482900oaD.LIZ;
        synchronized (map) {
            if (((LinkedHashMap) map).get(bizKey) == null) {
                map.put(bizKey, new LinkedHashMap());
            }
            Object obj = ((LinkedHashMap) map).get(bizKey);
            Intrinsics.checkNotNull(obj);
            if (((Map) obj).get(moduleKey) == null) {
                Object obj2 = ((LinkedHashMap) map).get(bizKey);
                Intrinsics.checkNotNull(obj2);
                ((Map) obj2).put(moduleKey, initBizConfigCallBack);
            }
        }
    }
}
