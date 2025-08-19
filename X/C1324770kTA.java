package X;

import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0kTA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1324770kTA {
    public final C1324760kT9 LIZ(String tag) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        ConcurrentHashMap<String, C1324760kT9> concurrentHashMap = C1324760kT9.LJFF;
        if (concurrentHashMap.get(tag) == null) {
            synchronized (this) {
                if (concurrentHashMap.get(tag) == null) {
                    concurrentHashMap.put(tag, new C1324760kT9(tag));
                }
            }
        }
        return concurrentHashMap.get(tag);
    }
}
