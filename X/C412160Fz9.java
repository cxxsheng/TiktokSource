package X;

import com.bytedance.ies.ugc.aweme.book.model.FeedLearningApi;
import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.ss.android.ugc.aweme.app.api.Api;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Fz9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C412160Fz9 {
    public static final /* synthetic */ C412160Fz9 LIZ = new C412160Fz9();

    public static FeedLearningApi LIZ() {
        Object objCreate = RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder(Api.LIZIZ).build().create(FeedLearningApi.class);
        Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
        return (FeedLearningApi) objCreate;
    }
}
