package X;

import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.ss.android.constants.CommonConstants;
import com.ss.android.ugc.aweme.follow.api.FollowFeedIndicatorApi;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0FzD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C412200FzD {
    public static final /* synthetic */ C412200FzD LIZ = new C412200FzD();

    public static FollowFeedIndicatorApi LIZ() {
        Object objCreate = RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder(CommonConstants.LIZIZ).build().create(FollowFeedIndicatorApi.class);
        Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
        return (FollowFeedIndicatorApi) objCreate;
    }
}
