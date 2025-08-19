package X;

import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0PBh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C644940PBh {
    public static final void LIZ(String tag, String str) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("midiLog, ");
        sb.append(tag);
        sb.append(", ");
        sb.append(str);
        ALogger.i("ttlive_ktv_midi", StringBuilderCache.release(sb));
    }
}
