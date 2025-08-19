package X;

import com.ss.android.ugc.aweme.app.api.Api;
import com.ss.android.ugc.aweme.framework.services.IRetrofit;
import com.ss.android.ugc.aweme.services.RetrofitService;

/* renamed from: X.0ims, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1260110ims {
    public static final IRetrofit LIZ = RetrofitService.createIRetrofitServicebyMonsterPlugin(false).createNewRetrofit(Api.LIZIZ);
    public static final IRetrofit LIZIZ = RetrofitService.createIRetrofitServicebyMonsterPlugin(false).createNewRetrofit("https://i.snssdk.com");
    public static final IRetrofit LIZJ = RetrofitService.createIRetrofitServicebyMonsterPlugin(false).createNewRetrofit("https://i.isnssdk.com");
}
