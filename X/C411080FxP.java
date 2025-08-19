package X;

import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.ss.android.ugc.aweme.app.api.Api;
import com.ss.android.ugc.aweme.following.repository.FollowWidgetUpdateApi;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0FxP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C411080FxP {
    public static final /* synthetic */ C411080FxP LIZ = new C411080FxP();

    public static FollowWidgetUpdateApi LIZ() {
        Object objCreate = RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder(Api.LIZIZ).build().create(FollowWidgetUpdateApi.class);
        Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
        return (FollowWidgetUpdateApi) objCreate;
    }
}
