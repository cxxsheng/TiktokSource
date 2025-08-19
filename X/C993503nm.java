package X;

import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.03nm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C993503nm {
    public static final String LIZ;

    static {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("https://");
        sb.append(AppContextManager.getApiHost().API_HOST_I_SNSSDK);
        LIZ = StringBuilderCache.release(sb);
    }
}
