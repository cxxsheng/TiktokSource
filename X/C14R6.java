package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.dsp.MDPageKey;

/* renamed from: X.14R6, reason: invalid class name */
/* loaded from: classes37.dex */
public final class C14R6 {
    public static MDPageKey LIZ(int i, String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(i);
        sb.append('_');
        sb.append(System.currentTimeMillis());
        sb.append('_');
        sb.append(str);
        return new MDPageKey(StringBuilderCache.release(sb));
    }
}
