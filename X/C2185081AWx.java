package X;

import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.1AWx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2185081AWx {
    public static final String LIZ;

    static {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("https://");
        sb.append(AppContextManager.getApiHost().API_HOST_I_SNSSDK);
        sb.append("/aweme/v1/");
        LIZ = StringBuilderCache.release(sb);
    }
}
