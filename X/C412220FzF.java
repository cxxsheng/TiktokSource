package X;

import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.ss.android.constants.CommonConstants;
import com.ss.android.ugc.aweme.following.repository.FollowingCleanApi;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0FzF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C412220FzF {
    public static final /* synthetic */ C412220FzF LIZ = new C412220FzF();

    public static FollowingCleanApi LIZ() {
        Object objCreate = RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder(CommonConstants.LIZIZ).build().create(FollowingCleanApi.class);
        Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
        return (FollowingCleanApi) objCreate;
    }
}
