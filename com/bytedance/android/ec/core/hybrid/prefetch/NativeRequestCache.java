package com.bytedance.android.ec.core.hybrid.prefetch;

import X.C607902Io;
import X.C608002Ip;
import X.C608102Iq;
import X.C613940Nvp;
import com.bytedance.android.ec.core.abtest.ECSettingKeys;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class NativeRequestCache {
    public final C613940Nvp LIZ;
    public final String LIZIZ;
    public final JSONObject LIZJ;
    public final Lazy LIZLLL;
    public final long LJ;
    public final AtomicBoolean LJFF;
    public final String LJI;

    public final Map<String, String> LIZIZ(Map<String, String> map, ParamsType paramType) {
        C607902Io c607902IoLIZ;
        List<String> listLIZIZ;
        C607902Io c607902IoLIZ2;
        List<String> listLIZ;
        Intrinsics.checkNotNullParameter(paramType, "paramType");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (map != null) {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                int i = C608102Iq.LIZ[paramType.ordinal()];
                if (i != 1) {
                    if (i != 2 && i != 3) {
                        throw new NoWhenBranchMatchedException();
                    }
                    C608002Ip c608002Ip = (C608002Ip) this.LIZLLL.getValue();
                    if (c608002Ip == null || (c607902IoLIZ = c608002Ip.LIZ()) == null || (listLIZIZ = c607902IoLIZ.LIZIZ()) == null || !listLIZIZ.contains(entry.getKey())) {
                        linkedHashMap.put(entry.getKey(), entry.getValue());
                    }
                } else {
                    C608002Ip c608002Ip2 = (C608002Ip) this.LIZLLL.getValue();
                    if (c608002Ip2 == null || (c607902IoLIZ2 = c608002Ip2.LIZ()) == null || (listLIZ = c607902IoLIZ2.LIZ()) == null || !listLIZ.contains(entry.getKey())) {
                        linkedHashMap.put(entry.getKey(), entry.getValue());
                    }
                }
            }
        }
        return linkedHashMap;
    }

    public NativeRequestCache(C613940Nvp nativeRequestConfig, String requestId, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(nativeRequestConfig, "nativeRequestConfig");
        Intrinsics.checkNotNullParameter(requestId, "requestId");
        this.LIZ = nativeRequestConfig;
        this.LIZIZ = requestId;
        this.LIZJ = jSONObject;
        this.LIZLLL = LazyKt__LazyJVMKt.lazy((NativeRequestCache$reuseConfig$2) new Function0<C608002Ip>() { // from class: com.bytedance.android.ec.core.hybrid.prefetch.NativeRequestCache$reuseConfig$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ C608002Ip invoke() {
                return ECSettingKeys.getNA_PREFETCH_REUSE_CONFIG();
            }
        });
        this.LJ = System.currentTimeMillis() + 20000;
        this.LJFF = new AtomicBoolean(false);
        this.LJI = "NativeRequestCache";
    }

    public final boolean LIZ(Map<String, String> map, Map<String, String> map2, ParamsType paramType) {
        Intrinsics.checkNotNullParameter(paramType, "paramType");
        Map<String, String> mapLIZIZ = LIZIZ(map, paramType);
        Map<String, String> mapLIZIZ2 = LIZIZ(map2, paramType);
        if (!Intrinsics.areEqual(Integer.valueOf(mapLIZIZ.size()), Integer.valueOf(mapLIZIZ2.size()))) {
            return false;
        }
        for (Map.Entry entry : ((LinkedHashMap) mapLIZIZ).entrySet()) {
            if (!Intrinsics.areEqual(entry.getValue(), ((LinkedHashMap) mapLIZIZ2).get(entry.getKey()))) {
                return false;
            }
        }
        return true;
    }
}
