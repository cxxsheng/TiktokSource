package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.app.api.Api;

/* renamed from: X.0VQa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C801650VQa {
    public static final String LIZ;

    static {
        String str = Api.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append("/passport/cancel/do/");
        LIZ = StringBuilderCache.release(sb);
    }
}
