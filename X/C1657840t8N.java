package X;

import com.bytedance.android.chainlog.ChainLogLevel;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0t8N, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1657840t8N {
    public static C1664430tJ0 LIZ(ChainLogLevel level, String where, String what, InterfaceC1664450tJ2 log) {
        Intrinsics.checkNotNullParameter(level, "level");
        Intrinsics.checkNotNullParameter(where, "where");
        Intrinsics.checkNotNullParameter(what, "what");
        Intrinsics.checkNotNullParameter(log, "log");
        C1664430tJ0 c1664430tJ0 = new C1664430tJ0(log);
        c1664430tJ0.LIZJ = level;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(where);
        sb.append('.');
        sb.append(what);
        String strRelease = StringBuilderCache.release(sb);
        if (strRelease != null) {
            c1664430tJ0.LIZIZ = strRelease;
        }
        return c1664430tJ0;
    }
}
