package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.sdk.xbridge.cn.XBridge;
import com.bytedance.sdk.xbridge.cn.auth.IPermissionConfigProvider;
import com.bytedance.sdk.xbridge.cn.auth.PermissionConfigV2Parser;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import org.json.JSONArray;

/* renamed from: X.0pbe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1522230pbe {
    public static IPermissionConfigProvider LIZ;
    public static final ConcurrentHashMap<String, C1251390iYo> LIZIZ = new ConcurrentHashMap<>();

    public static C1251390iYo LIZ(String namespace) {
        Map<String, List<C1522310pbm>> map;
        int iProvideCacheConfigPermissionCapacity;
        ConcurrentHashMap<String, C411860Fyf> concurrentHashMap;
        C411860Fyf c411860Fyf;
        Map<String, JSONArray> map2;
        Map<String, List<C1522310pbm>> map3;
        C1251390iYo c1251390iYo = LIZIZ.get(namespace);
        Intrinsics.checkNotNullParameter(namespace, "namespace");
        ConcurrentHashMap<String, Boolean> concurrentHashMap2 = PermissionConfigV2Parser.LIZJ;
        if (concurrentHashMap2.get(namespace) != null) {
            Boolean bool = concurrentHashMap2.get(namespace);
            Intrinsics.checkNotNull(bool);
            if (!bool.booleanValue() && (c411860Fyf = (concurrentHashMap = PermissionConfigV2Parser.LIZIZ).get(namespace)) != null && c411860Fyf.LIZ != null) {
                synchronized (concurrentHashMap2) {
                    C411860Fyf c411860Fyf2 = concurrentHashMap.get(namespace);
                    if (c411860Fyf2 != null && (map2 = c411860Fyf2.LIZ) != null) {
                        for (Map.Entry<String, JSONArray> entry : map2.entrySet()) {
                            C785370Uke c785370Uke = PermissionConfigV2Parser.LIZ.get(namespace);
                            if (c785370Uke != null && (map3 = c785370Uke.LIZ) != null && map3.get(entry.getKey()) == null && TypeIntrinsics.isMutableMap(map3)) {
                                map3.put(entry.getKey(), PermissionConfigV2Parser.LJIIIZ(entry.getValue()));
                            }
                        }
                    }
                    PermissionConfigV2Parser.LIZJ.put(namespace, Boolean.TRUE);
                }
            }
        }
        C785370Uke c785370Uke2 = PermissionConfigV2Parser.LIZ.get(namespace);
        if (c785370Uke2 != null && (map = c785370Uke2.LIZ) != null) {
            if (c1251390iYo == null) {
                IPermissionConfigProvider iPermissionConfigProvider = LIZ;
                if (iPermissionConfigProvider != null) {
                    iProvideCacheConfigPermissionCapacity = iPermissionConfigProvider.provideCacheConfigPermissionCapacity();
                } else {
                    iProvideCacheConfigPermissionCapacity = 32;
                }
                c1251390iYo = new C1251390iYo(namespace, iProvideCacheConfigPermissionCapacity, map);
                LIZIZ.put(namespace, c1251390iYo);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("create config for namespace: ");
                sb.append(namespace);
                XBridge.LIZ(StringBuilderCache.release(sb));
            } else {
                c1251390iYo.LIZ = map;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("update config for namespace: ");
                sb2.append(namespace);
                XBridge.LIZ(StringBuilderCache.release(sb2));
                return c1251390iYo;
            }
        }
        return c1251390iYo;
    }
}
