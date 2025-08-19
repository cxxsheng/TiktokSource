package X;

import com.ss.android.ugc.aweme.app.api.Api;
import com.ss.android.ugc.aweme.following.group.FollowingGroupApi;
import com.ss.android.ugc.aweme.services.RetrofitService;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0okU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1489270okU {
    public static final /* synthetic */ C1489270okU LIZ = new C1489270okU();

    public static FollowingGroupApi LIZ() {
        Object objCreate = RetrofitService.createIRetrofitServicebyMonsterPlugin(false).createNewRetrofit(Api.LIZIZ).create(FollowingGroupApi.class);
        Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
        return (FollowingGroupApi) objCreate;
    }
}
