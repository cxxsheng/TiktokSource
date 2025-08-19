package X;

import com.ss.android.ugc.aweme.app.api.Api;
import com.ss.android.ugc.aweme.recentlyremoved.RemovedFriendListApi;
import com.ss.android.ugc.aweme.services.RetrofitService;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0G5K, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C0G5K {
    public static final /* synthetic */ C0G5K LIZ = new C0G5K();
    public static final RemovedFriendListApi LIZIZ;

    static {
        Object objCreate = RetrofitService.createIRetrofitServicebyMonsterPlugin(false).createNewRetrofit(Api.LIZIZ).create(RemovedFriendListApi.class);
        Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
        LIZIZ = (RemovedFriendListApi) objCreate;
    }
}
