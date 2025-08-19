package X;

import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0AT0, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0AT0 {
    public static final void LIZ(String tag, String content) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(content, "content");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LinkMic_StarWish_");
        sb.append(tag);
        ALogger.i(StringBuilderCache.release(sb), content);
    }
}
