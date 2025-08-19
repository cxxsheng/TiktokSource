package X;

import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.live_ad.api.ILiveAdComponentApi;

/* renamed from: X.19Fo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21550919Fo {
    public static final C21550919Fo LIZ = new C21550919Fo();
    public static final String LIZIZ;
    public static ILiveAdComponentApi LIZJ;

    static {
        String str = AppContextManager.getApiHost().API_HOST_I_SNSSDK;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("https://");
        sb.append(str);
        LIZIZ = StringBuilderCache.release(sb);
    }
}
