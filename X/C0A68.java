package X;

import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0A68, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0A68 {
    public static final void LIZ(String tag, String str) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MultiChorus_");
        sb.append(tag);
        ALogger.i(StringBuilderCache.release(sb), str);
    }
}
