package X;

import com.bytedance.ies.ugc.aweme.learning.model.FeedLearningApi;
import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.ss.android.ugc.aweme.app.api.Api;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1047, reason: invalid class name */
/* loaded from: classes33.dex */
public final class AnonymousClass1047 {
    public static final /* synthetic */ AnonymousClass1047 LIZ = new AnonymousClass1047();

    public static FeedLearningApi LIZ() {
        Object objCreate = RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder(Api.LIZIZ).build().create(FeedLearningApi.class);
        Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
        return (FeedLearningApi) objCreate;
    }
}
