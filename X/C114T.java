package X;

import com.ss.android.ugc.aweme.services.RetrofitService;
import com.ss.android.ugc.aweme.socialnotice.api.QueryLikeUserListApi;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.114T, reason: invalid class name */
/* loaded from: classes33.dex */
public final class C114T {
    public static final /* synthetic */ C114T LIZ = new C114T();

    public static QueryLikeUserListApi LIZ() {
        Object objCreate = RetrofitService.createIRetrofitServicebyMonsterPlugin(false).createNewRetrofit("https://aweme.snssdk.com").create(QueryLikeUserListApi.class);
        Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
        return (QueryLikeUserListApi) objCreate;
    }
}
