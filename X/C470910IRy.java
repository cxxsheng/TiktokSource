package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.concurrent.ConcurrentLinkedQueue;

/* renamed from: X.0IRy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C470910IRy {
    public static final C470910IRy LIZIZ = new C470910IRy();
    public final ConcurrentLinkedQueue<String> LIZ = new ConcurrentLinkedQueue<>();

    public final ArrayList<String> LIZ() {
        ConcurrentLinkedQueue<String> concurrentLinkedQueue = this.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(System.currentTimeMillis());
        sb.append(":report");
        concurrentLinkedQueue.offer(StringBuilderCache.release(sb));
        ArrayList<String> arrayList = new ArrayList<>(this.LIZ);
        this.LIZ.clear();
        return arrayList;
    }
}
