package X;

import com.bytedance.im.core.model.Message;
import com.google.common.cache.CacheBuilder;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.SplitDataEx;
import com.ss.android.ugc.aweme.utils.ConcurrentHashSet;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ucx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1715240ucx {
    public static final C1715240ucx LIZ = new C1715240ucx();
    public static final Map<String, ConcurrentMap<Integer, SplitDataEx<?>>> LIZIZ = new LinkedHashMap();
    public static final Map<String, ConcurrentHashSet<Integer>> LIZJ = new LinkedHashMap();

    public final SplitDataEx<?> LIZIZ(Message message) {
        Intrinsics.checkNotNullParameter(message, "message");
        String conversationId = message.getConversationId();
        Intrinsics.checkNotNullExpressionValue(conversationId, "getConversationId(...)");
        return LIZJ(conversationId).get(Integer.valueOf(message.memoryHashCode));
    }

    public final synchronized ConcurrentMap<Integer, SplitDataEx<?>> LIZJ(String str) {
        ConcurrentMap<Integer, SplitDataEx<?>> concurrentMapAsMap;
        Map<String, ConcurrentMap<Integer, SplitDataEx<?>>> map = LIZIZ;
        concurrentMapAsMap = (ConcurrentMap) ((LinkedHashMap) map).get(str);
        if (concurrentMapAsMap == null) {
            CacheBuilder<Object, Object> cacheBuilderNewBuilder = CacheBuilder.newBuilder();
            cacheBuilderNewBuilder.maximumSize(100L);
            concurrentMapAsMap = cacheBuilderNewBuilder.build().asMap();
            Intrinsics.checkNotNull(concurrentMapAsMap);
            map.put(str, concurrentMapAsMap);
        }
        return concurrentMapAsMap;
    }

    public final SplitDataEx<?> LIZLLL(Message message) {
        ConcurrentHashSet<Integer> concurrentHashSet;
        Intrinsics.checkNotNullParameter(message, "message");
        String conversationId = message.getConversationId();
        Intrinsics.checkNotNullExpressionValue(conversationId, "getConversationId(...)");
        ConcurrentMap<Integer, SplitDataEx<?>> concurrentMapLIZJ = LIZJ(conversationId);
        String conversationId2 = message.getConversationId();
        Intrinsics.checkNotNullExpressionValue(conversationId2, "getConversationId(...)");
        synchronized (this) {
            Map<String, ConcurrentHashSet<Integer>> map = LIZJ;
            if (map != null) {
                concurrentHashSet = (ConcurrentHashSet) ((LinkedHashMap) map).get(conversationId2);
                if (concurrentHashSet == null) {
                    concurrentHashSet = new ConcurrentHashSet<>();
                    map.put(conversationId2, concurrentHashSet);
                }
            } else {
                concurrentHashSet = null;
            }
        }
        return LIZ(message, concurrentMapLIZJ, concurrentHashSet);
    }

    public final synchronized SplitDataEx<?> LIZ(Message message, ConcurrentMap<Integer, SplitDataEx<?>> concurrentMap, ConcurrentHashSet<Integer> concurrentHashSet) {
        SplitDataEx<?> splitDataExLIZJ;
        Intrinsics.checkNotNullParameter(message, "message");
        splitDataExLIZJ = concurrentMap.get(Integer.valueOf(message.memoryHashCode));
        if (splitDataExLIZJ == null) {
            splitDataExLIZJ = C574440MYd.LIZJ(message);
            if (splitDataExLIZJ == null) {
                splitDataExLIZJ = new C574430MYc(message);
            }
            concurrentMap.put(Integer.valueOf(message.memoryHashCode), splitDataExLIZJ);
            if (concurrentHashSet != null) {
                concurrentHashSet.add(Integer.valueOf(message.memoryHashCode));
            }
        }
        return splitDataExLIZJ;
    }
}
