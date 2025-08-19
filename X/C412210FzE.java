package X;

import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.ss.android.constants.CommonConstants;
import com.ss.android.ugc.aweme.follow.card.api.FollowPoiCardUnsubscribeApi;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0FzE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C412210FzE {
    public static final /* synthetic */ C412210FzE LIZ = new C412210FzE();

    public static FollowPoiCardUnsubscribeApi LIZ() {
        Object objCreate = RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder(CommonConstants.LIZIZ).build().create(FollowPoiCardUnsubscribeApi.class);
        Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
        return (FollowPoiCardUnsubscribeApi) objCreate;
    }
}
