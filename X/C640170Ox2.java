package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.LinkedList;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Ox2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C640170Ox2 {
    public final ConcurrentHashMap<String, C20040113Mm> LIZ = new ConcurrentHashMap<>();
    public final LinkedList<String> LIZIZ = new LinkedList<>();
    public final ReentrantLock LIZJ = new ReentrantLock();

    public final void LIZ(String sourceID, int i, C20040113Mm value) {
        Intrinsics.checkNotNullParameter(sourceID, "sourceID");
        Intrinsics.checkNotNullParameter(value, "value");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(sourceID);
        sb.append(',');
        sb.append(i);
        String strRelease = StringBuilderCache.release(sb);
        this.LIZJ.lock();
        try {
            if (this.LIZ.size() >= 20) {
                this.LIZ.remove(this.LIZIZ.removeFirst());
            }
            if (this.LIZ.containsKey(strRelease)) {
                this.LIZIZ.remove(strRelease);
            }
            this.LIZ.put(strRelease, value);
            this.LIZIZ.addLast(strRelease);
        } finally {
            this.LIZJ.unlock();
        }
    }
}
