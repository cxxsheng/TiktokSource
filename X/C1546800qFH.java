package X;

import com.bytedance.ies.bullet.service.base.BulletLogger;
import com.bytedance.ies.bullet.service.base.api.LogLevel;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0qFH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1546800qFH extends C1546760qFD {
    @Override // X.C1546760qFD
    public final long LIZIZ(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        long jLIZIZ = super.LIZIZ(key);
        if (jLIZIZ < 0) {
            BulletLogger bulletLogger = BulletLogger.INSTANCE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("get negative duration: ");
            sb.append(key);
            sb.append(' ');
            sb.append(jLIZIZ);
            bulletLogger.printLog(StringBuilderCache.release(sb), LogLevel.W, "Monitor-Timeline");
            return 0L;
        }
        return jLIZIZ;
    }
}
