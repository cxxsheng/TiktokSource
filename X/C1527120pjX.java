package X;

import android.util.LruCache;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0pjX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1527120pjX {
    public static final C1527120pjX LIZ = new C1527120pjX();
    public static final LruCache<String, AbstractC1535220pwb> LIZIZ = new LruCache<>(2);
    public static final LruCache<String, Map<String, Object>> LIZJ = new LruCache<>(2);

    public final synchronized void LIZ(String sessionId) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        LIZIZ.remove(sessionId);
        LIZJ.remove(sessionId);
    }

    public final synchronized void LIZIZ(String sessionId, AbstractC1535220pwb anniexLifeCycle) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        Intrinsics.checkNotNullParameter(anniexLifeCycle, "anniexLifeCycle");
        LIZIZ.put(sessionId, anniexLifeCycle);
    }
}
