package X;

import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0AZG, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0AZG {
    public static final void LIZ(String tag, String str) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ttlive_ktv_RealTimeChorus_");
        sb.append(tag);
        ALogger.i(StringBuilderCache.release(sb), str);
    }
}
