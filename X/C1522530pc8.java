package X;

import com.GlobalProxyLancet;
import com.bytedance.ies.argus.base.ArgusInitializer;
import com.bytedance.ies.argus.repository.ArgusConfigManager;
import com.bytedance.lynx.service.security.LynxSecurityService;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.sdk.xbridge.cn.auth.PermissionConfigV2Parser;
import com.bytedance.sdk.xbridge.cn.auth.bean.AuthConfigType;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.Deferred;
import kotlinx.coroutines.Job;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0pc8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1522530pc8 {
    public static final C1522530pc8 LIZ = new C1522530pc8();
    public static volatile ArgusInitializer LIZIZ;

    public static void LIZ() {
        ArgusInitializer argusInitializer = LIZIZ;
        if (argusInitializer != null && !argusInitializer.LJ) {
            List<? extends Pair<? extends ArgusInitializer.TaskPriority, ? extends Deferred<Unit>>> list = argusInitializer.LIZIZ;
            if (list != null) {
                if (!(list instanceof Collection) || !list.isEmpty()) {
                    Iterator<T> it = list.iterator();
                    while (it.hasNext()) {
                        Pair pair = (Pair) it.next();
                        if (pair.getFirst() != ArgusInitializer.TaskPriority.HIGH || ((Job) pair.getSecond()).isCompleted()) {
                        }
                    }
                }
                argusInitializer.LJ = true;
                argusInitializer.LIZIZ = null;
                return;
            }
            if (!argusInitializer.LIZLLL.compareAndSet(false, true)) {
                return;
            }
            synchronized (argusInitializer) {
                argusInitializer.LIZJ();
            }
        }
    }

    public static void LIZIZ() throws JSONException {
        Lazy<ArgusConfigManager> lazy = ArgusConfigManager.LJIIJJI;
        ArgusConfigManager argusConfigManagerLIZ = C1522490pc4.LIZ();
        argusConfigManagerLIZ.getClass();
        int iLIZLLL = PermissionConfigV2Parser.LIZLLL("");
        Integer num = argusConfigManagerLIZ.LJI;
        if (num != null && num.intValue() == iLIZLLL) {
            return;
        }
        argusConfigManagerLIZ.LJI = Integer.valueOf(iLIZLLL);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : PermissionConfigV2Parser.LJFF().entrySet()) {
            Object key = entry.getKey();
            C1522300pbl c1522300pbl = (C1522300pbl) entry.getValue();
            if (c1522300pbl.LIZ == AuthConfigType.LYNX) {
                linkedHashMap.put(key, c1522300pbl.LIZJ.LIZ);
            }
        }
        JSONObject jSONObject = new JSONObject();
        for (Map.Entry entry2 : linkedHashMap.entrySet()) {
            jSONObject.put((String) entry2.getKey(), entry2.getValue());
        }
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "jsonObject.toString()");
        LynxSecurityService.LIZ.LIZ(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("update public keys success, package version: ");
        sb.append(iLIZLLL);
        sb.append(", keys length: ");
        sb.append(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString.length());
        sb.append(", config from: ");
        String str = PermissionConfigV2Parser.LJI;
        if (str == null) {
            str = "unknown";
        }
        sb.append(str);
        C1524950pg2.LIZJ("ArgusConfigManager", StringBuilderCache.release(sb));
    }
}
