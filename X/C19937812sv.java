package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.ml.ab.SmartDynamicServiceSettings;
import com.ss.ugc.clientai.core.api.SmartService;
import com.ss.ugc.clientai.core.api.SmartServiceManager;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: X.12sv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C19937812sv {
    public static final ConcurrentHashMap<String, C19968312xq> LIZ = new ConcurrentHashMap<>();

    public static void LIZ(String str) {
        for (String str2 : SmartDynamicServiceSettings.INSTANCE.getInitServiceSceneConfigs(str)) {
            SmartService service = SmartServiceManager.Companion.instance().getService(str2);
            if (service != null) {
                if (service instanceof C19968312xq) {
                    ((C19968312xq) service).LJIILLIIL();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("checkAndInitWithType type:");
                    sb.append(str);
                    sb.append(" serviceName:");
                    sb.append(str2);
                    sb.append(" service:");
                    sb.append(service);
                    sb.append(" checkAndInit()");
                    StringBuilderCache.release(sb);
                } else {
                    service.enable();
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("checkAndInitWithType type:");
                    sb2.append(str);
                    sb2.append(" serviceName:");
                    sb2.append(str2);
                    sb2.append(" service:");
                    sb2.append(service);
                    sb2.append(" enable()");
                    StringBuilderCache.release(sb2);
                }
            }
        }
    }
}
