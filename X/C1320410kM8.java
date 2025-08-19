package X;

import com.ss.android.ugc.aweme.app.api.Api;
import com.ss.android.ugc.aweme.hotspot.api.HotSearchApi;
import com.ss.android.ugc.aweme.services.RetrofitService;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0kM8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1320410kM8 {
    public static final /* synthetic */ C1320410kM8 LIZ = new C1320410kM8();
    public static final HotSearchApi LIZIZ;

    static {
        Object objCreate = RetrofitService.createIRetrofitServicebyMonsterPlugin(false).createNewRetrofit(Api.LIZIZ).create(HotSearchApi.class);
        Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
        LIZIZ = (HotSearchApi) objCreate;
    }
}
