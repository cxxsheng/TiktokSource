package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.app.api.Api;
import com.ss.android.ugc.aweme.net.CommonApi;
import com.ss.android.ugc.aweme.services.RetrofitService;

/* renamed from: X.0Vhs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C809130Vhs {
    public static final String LIZ;
    public static final CommonApi LIZIZ;

    static {
        StringBuilder sb = StringBuilderCache.get();
        String str = Api.LIZIZ;
        sb.append(str);
        sb.append("/aweme/v1/check/in/");
        LIZ = StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(str);
        sb2.append("/aweme/v1/check/out/");
        StringBuilderCache.release(sb2);
        LIZIZ = (CommonApi) RetrofitService.createIRetrofitServicebyMonsterPlugin(false).createNewRetrofit(str).create(CommonApi.class);
    }
}
