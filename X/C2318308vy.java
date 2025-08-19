package X;

import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.ss.android.ugc.aweme.app.api.Api;
import com.ss.android.ugc.aweme.feed.api.FeedTopViewLiveApi;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.08vy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2318308vy {
    public static final /* synthetic */ C2318308vy LIZ = new C2318308vy();

    public static FeedTopViewLiveApi LIZ() {
        Object objCreate = RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder(Api.LIZIZ).build().create(FeedTopViewLiveApi.class);
        Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
        return (FeedTopViewLiveApi) objCreate;
    }
}
