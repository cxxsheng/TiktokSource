package X;

import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0BuA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C307150BuA {
    public static final void LIZ(String str, String content) {
        Intrinsics.checkNotNullParameter(content, "content");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("themedCompetition_");
        sb.append(str);
        ALogger.i(StringBuilderCache.release(sb), content);
    }
}
