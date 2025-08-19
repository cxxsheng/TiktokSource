package X;

import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.ss.android.constants.CommonConstants;
import com.ss.android.ugc.aweme.feed.recommend.api.FriendLikeUsersApi;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Fwk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C410670Fwk {
    public static final FriendLikeUsersApi LIZ;

    static {
        Object objCreate = RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder(CommonConstants.LIZIZ).build().create(FriendLikeUsersApi.class);
        Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
        LIZ = (FriendLikeUsersApi) objCreate;
    }
}
