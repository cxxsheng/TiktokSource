package X;

import android.util.LruCache;
import com.bytedance.ies.bullet.service.base.IConditionCallKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0piB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1526280piB {
    public static final C1526280piB LIZ = new C1526280piB();
    public static final LruCache<String, AbstractC1527950pks> LIZIZ = new LruCache<>(IConditionCallKt.annieXFlowCacheSize());

    public final synchronized AbstractC1527950pks LIZ(String sessionId) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        return LIZIZ.get(sessionId);
    }
}
