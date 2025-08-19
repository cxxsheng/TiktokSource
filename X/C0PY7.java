package X;

import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0PY7, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0PY7 {
    public static void LIZ(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(C269880Ab9.LIZIZ());
        sb.append("-lyric-");
        sb.append("KtvLyricsResourceManager");
        String strRelease = StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(str);
        sb2.append(", invoke class :");
        sb2.append(C0PY7.class.getSimpleName());
        ALogger.i(strRelease, StringBuilderCache.release(sb2));
    }
}
