package X;

import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.ss.android.ugc.aweme.app.api.Api;
import com.ss.android.ugc.aweme.following.repository.FollowerGroupApi;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0FxQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C411090FxQ {
    public static final /* synthetic */ C411090FxQ LIZ = new C411090FxQ();

    public static FollowerGroupApi LIZ() {
        Object objCreate = RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder(Api.LIZIZ).build().create(FollowerGroupApi.class);
        Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
        return (FollowerGroupApi) objCreate;
    }
}
