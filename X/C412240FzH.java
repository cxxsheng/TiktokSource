package X;

import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.ss.android.ugc.aweme.app.api.Api;
import com.ss.android.ugc.aweme.playlet.api.PlayletFeedRecommendApi;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0FzH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C412240FzH {
    public static final /* synthetic */ C412240FzH LIZ = new C412240FzH();

    public static PlayletFeedRecommendApi LIZ() {
        Object objCreate = RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder(Api.LIZIZ).build().create(PlayletFeedRecommendApi.class);
        Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
        return (PlayletFeedRecommendApi) objCreate;
    }
}
