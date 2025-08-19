package X;

import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.ss.android.constants.CommonConstants;
import com.ss.android.ugc.aweme.following.recent.RecentUpdateApi;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0jsQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1301990jsQ {
    public static final /* synthetic */ C1301990jsQ LIZ = new C1301990jsQ();

    public static RecentUpdateApi LIZ() {
        Object objCreate = RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder(CommonConstants.LIZIZ).build().create(RecentUpdateApi.class);
        Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
        return (RecentUpdateApi) objCreate;
    }
}
