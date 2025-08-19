package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.ugc.live.sdk.message.data.IDataSync;
import com.ss.ugc.live.sdk.message.wrds.IWRDSSupportMessage;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0AsJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C280520AsJ {
    public static final Set<Long> LIZ = new CopyOnWriteArraySet();
    public static final Map<Long, Map<String, IWRDSSupportMessage>> LIZIZ = new ConcurrentHashMap();
    public static final Map<Long, Map<String, IDataSync>> LIZJ = new ConcurrentHashMap();

    public static String LIZ(String key, String str) {
        Intrinsics.checkNotNullParameter(key, "key");
        if (str != null && str.length() != 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(key);
            sb.append("_");
            sb.append(str);
            return StringBuilderCache.release(sb);
        }
        return key;
    }
}
