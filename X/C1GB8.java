package X;

import com.bytedance.pia.core.tracing.OnlineTracing;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1GB8, reason: invalid class name */
/* loaded from: classes47.dex */
public final class C1GB8 {
    @JvmStatic
    public final synchronized long LIZ(String name) {
        long jLongValue;
        Intrinsics.checkNotNullParameter(name, "name");
        Long l = OnlineTracing.LJIJI.get(name);
        if (l != null) {
            jLongValue = l.longValue();
        } else {
            jLongValue = 0;
        }
        return jLongValue;
    }

    @JvmStatic
    public final synchronized void LIZIZ(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        OnlineTracing.LJIJI.put(name, Long.valueOf(System.currentTimeMillis()));
    }
}
