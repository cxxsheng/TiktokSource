package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.framework.services.IRetrofitService;
import com.ss.android.ugc.aweme.services.RetrofitService;

/* renamed from: X.0kRL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1323640kRL {
    public static final /* synthetic */ C1323640kRL LIZ = new C1323640kRL();
    public static final String LIZIZ;
    public static final IRetrofitService LIZJ;

    static {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("https://");
        sb.append("aweme.snssdk.com");
        LIZIZ = StringBuilderCache.release(sb);
        LIZJ = RetrofitService.createIRetrofitServicebyMonsterPlugin(false);
    }
}
