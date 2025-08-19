package X;

import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0PTP, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0PTP {
    public static final void LIZ(String tag, String str) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("lyricLog , ");
        sb.append(tag);
        sb.append(", ");
        sb.append(str);
        ALogger.i("ttlive_ktv_karaoke_lyric", StringBuilderCache.release(sb));
    }
}
