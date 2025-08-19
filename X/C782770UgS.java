package X;

import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0UgS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C782770UgS {
    public static final String LIZ;

    static {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("https://");
        sb.append(AppContextManager.getApiHost().API_HOST_I_SNSSDK);
        LIZ = StringBuilderCache.release(sb);
    }
}
