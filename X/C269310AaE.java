package X;

import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0AaE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C269310AaE {
    public static final void LIZ(String tag, String str) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ChorusConstant_");
        sb.append(tag);
        ALogger.d(StringBuilderCache.release(sb), str);
    }
}
