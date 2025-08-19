package X;

import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0kPJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1322380kPJ {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append('[');
        sb.append("SubtitleAudioPlayer");
        sb.append(']');
        sb.append(str);
        ALogger.i("ConvContentPlayer", StringBuilderCache.release(sb));
    }
}
