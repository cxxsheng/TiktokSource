package X;

import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.ss.android.ugc.aweme.app.api.Api;
import com.ss.android.ugc.aweme.following.repository.FollowWidgetEventReportApi;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0FxO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C411070FxO {
    public static final /* synthetic */ C411070FxO LIZ = new C411070FxO();

    public static FollowWidgetEventReportApi LIZ() {
        Object objCreate = RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder(Api.LIZIZ).build().create(FollowWidgetEventReportApi.class);
        Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
        return (FollowWidgetEventReportApi) objCreate;
    }
}
