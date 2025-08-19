package X;

import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.goldbooster.preload.PreloadRequest;

/* renamed from: X.03vF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C1039803vF {
    public static final PreloadRequest LIZ;

    static {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("https://");
        sb.append(AppContextManager.getApiHost().API_HOST_I_SNSSDK);
        LIZ = (PreloadRequest) RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder(StringBuilderCache.release(sb)).build().create(PreloadRequest.class);
    }
}
