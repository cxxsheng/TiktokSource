package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.portrait.api.PortraitCenterService;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.106X, reason: invalid class name */
/* loaded from: classes33.dex */
public final class C106X {
    public static final Keva LIZ = Keva.getRepo("strategy_portrait_cache");
    public static final ConcurrentHashMap<String, C192219101u> LIZIZ = new ConcurrentHashMap<>();

    public static void LIZ(String str) {
        ConcurrentHashMap<String, String> concurrentHashMap;
        boolean z;
        int i;
        int i2;
        try {
            C192219101u c192219101u = LIZIZ.get(str);
            if (c192219101u != null) {
                concurrentHashMap = c192219101u.LIZ;
            } else {
                concurrentHashMap = null;
            }
            boolean z2 = false;
            if (c192219101u != null) {
                z = c192219101u.LIZLLL;
            } else {
                z = false;
            }
            if (concurrentHashMap != null && z) {
                return;
            }
            if (c192219101u == null) {
                i = 0;
                i2 = 0;
            } else {
                i = c192219101u.LIZIZ;
                i2 = c192219101u.LIZJ;
            }
            boolean z3 = true;
            if (C106Z.LIZ) {
                if (i < 5) {
                    PortraitCenterService.LJIIJ.getClass();
                    ConcurrentHashMap<String, String> concurrentHashMapLJIIIZ = C19929112rW.LIZ().LJIIIZ(str);
                    if (concurrentHashMapLJIIIZ != null) {
                        LIZ.storeString(str, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(new JSONObject(concurrentHashMapLJIIIZ)));
                        concurrentHashMap = concurrentHashMapLJIIIZ;
                        z = true;
                    }
                    i++;
                    z2 = true;
                }
            } else {
                C106Y.LIZ = true;
            }
            if (concurrentHashMap == null && i2 <= 0) {
                String string = LIZ.getString(str, "");
                if (string != null && !Intrinsics.areEqual(string, "")) {
                    concurrentHashMap = new ConcurrentHashMap<>();
                    JSONObject jSONObject = new JSONObject(string);
                    Iterator<String> itKeys = jSONObject.keys();
                    Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
                    while (itKeys.hasNext()) {
                        String next = itKeys.next();
                        concurrentHashMap.put(next, jSONObject.optString(next));
                    }
                }
                i2++;
            } else {
                z3 = z2;
                if (z3) {
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("buildMemoryCache strategyName: ");
                sb.append(str);
                sb.append(", changed: ");
                sb.append(z3);
                sb.append(", fetchServiceCnt: ");
                sb.append(i);
                sb.append(", fetchKVCnt: ");
                sb.append(i2);
                sb.append(", fromService: ");
                sb.append(z);
                sb.append(", portraits: ");
                sb.append(concurrentHashMap);
                sb.append(" memoryCache:");
                sb.append(LIZIZ.get(str));
                StringBuilderCache.release(sb);
            }
            if (c192219101u == null) {
                LIZIZ.put(str, new C192219101u(concurrentHashMap, i, i2, z));
            } else {
                c192219101u.LIZ = concurrentHashMap;
                c192219101u.LIZIZ = i;
                c192219101u.LIZJ = i2;
                c192219101u.LIZLLL = z;
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("buildMemoryCache strategyName: ");
            sb2.append(str);
            sb2.append(", changed: ");
            sb2.append(z3);
            sb2.append(", fetchServiceCnt: ");
            sb2.append(i);
            sb2.append(", fetchKVCnt: ");
            sb2.append(i2);
            sb2.append(", fromService: ");
            sb2.append(z);
            sb2.append(", portraits: ");
            sb2.append(concurrentHashMap);
            sb2.append(" memoryCache:");
            sb2.append(LIZIZ.get(str));
            StringBuilderCache.release(sb2);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ml.fea.por.inf1.str32", "bumem2ca", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }
}
