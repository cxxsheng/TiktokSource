package X;

import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.ss.android.constants.CommonConstants;
import com.ss.android.ugc.aweme.following.reminder.FollowSetUpdateApi;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ekF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1104720ekF {
    public static final /* synthetic */ C1104720ekF LIZ = new C1104720ekF();

    public static FollowSetUpdateApi LIZ() {
        Object objCreate = RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder(CommonConstants.LIZIZ).build().create(FollowSetUpdateApi.class);
        Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
        return (FollowSetUpdateApi) objCreate;
    }
}
