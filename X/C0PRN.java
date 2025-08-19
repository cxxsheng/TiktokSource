package X;

import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.HashMap;
import java.util.LinkedList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0PRN, reason: invalid class name */
/* loaded from: classes8.dex */
public abstract class C0PRN<T> {
    public final HashMap<Long, LinkedList<C0PRR<T>>> LIZ = new HashMap<>();

    public abstract long LIZJ(T t2);

    public abstract void LIZLLL(Object obj, String str);

    public final LinkedList<C0PRR<T>> LIZIZ(long j) {
        LinkedList<C0PRR<T>> linkedList = this.LIZ.get(Long.valueOf(j));
        if (linkedList == null) {
            LinkedList<C0PRR<T>> linkedList2 = new LinkedList<>();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("new queue:");
            sb.append(j);
            String content = StringBuilderCache.release(sb);
            Intrinsics.checkNotNullParameter(content, "content");
            ALogger.i("AbsChainMonitorQueue", content);
            this.LIZ.put(Long.valueOf(j), linkedList2);
            return linkedList2;
        }
        return linkedList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LIZ(Object obj, String path) {
        Intrinsics.checkNotNullParameter(path, "path");
        long jLIZJ = LIZJ(obj);
        LinkedList<C0PRR<T>> linkedListLIZIZ = LIZIZ(jLIZJ);
        linkedListLIZIZ.add(new C0PRR<>(path, obj));
        StringBuilder sb = StringBuilderCache.get();
        sb.append("finish node,path：");
        sb.append(path);
        sb.append(", param:");
        sb.append(obj);
        String content = StringBuilderCache.release(sb);
        Intrinsics.checkNotNullParameter(content, "content");
        ALogger.w("AbsChainMonitorQueue", content);
        for (C0PRR<T> c0prrPollFirst = linkedListLIZIZ.pollFirst(); c0prrPollFirst != null; c0prrPollFirst = linkedListLIZIZ.pollFirst()) {
            LIZLLL(c0prrPollFirst.LIZIZ, c0prrPollFirst.LIZ);
        }
        this.LIZ.remove(Long.valueOf(jLIZJ));
    }
}
