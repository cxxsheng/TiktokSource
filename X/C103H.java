package X;

import com.bytedance.ies.ugc.aweme.book.book.model.LearningBookDetailApi;
import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.ss.android.ugc.aweme.app.api.Api;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.103H, reason: invalid class name */
/* loaded from: classes33.dex */
public final class C103H {
    public static final /* synthetic */ C103H LIZ = new C103H();

    public static LearningBookDetailApi LIZ() {
        Object objCreate = RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder(Api.LIZIZ).build().create(LearningBookDetailApi.class);
        Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
        return (LearningBookDetailApi) objCreate;
    }
}
