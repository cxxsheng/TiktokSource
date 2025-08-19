package X;

import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Buo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C307550Buo {
    public static final void LIZ(String content) {
        Intrinsics.checkNotNullParameter(content, "content");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PlayModeIncompatible_");
        sb.append("PlayModeService");
        ALogger.d(StringBuilderCache.release(sb), content);
    }
}
