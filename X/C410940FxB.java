package X;

import com.ss.android.ugc.aweme.app.api.Api;
import com.ss.android.ugc.aweme.feed.api.FriendVideoMoreApi;
import com.ss.android.ugc.aweme.feed.model.FeedItemList;
import com.ss.android.ugc.aweme.services.RetrofitService;
import io.reactivex.Observable;
import io.reactivex.schedulers.Schedulers;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0FxB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C410940FxB {
    public static final FriendVideoMoreApi LIZ;

    static {
        Object objCreate = RetrofitService.createIRetrofitServicebyMonsterPlugin(false).createNewRetrofit(Api.LIZIZ).create(FriendVideoMoreApi.class);
        Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
        LIZ = (FriendVideoMoreApi) objCreate;
    }

    @JvmStatic
    public static final Observable<FeedItemList> LIZ(String str, long j, int i) {
        FriendVideoMoreApi friendVideoMoreApi = LIZ;
        if (str == null) {
            str = "";
        }
        return friendVideoMoreApi.getFriendMoreVideoAwemeList(str, j, i).subscribeOn(Schedulers.io());
    }
}
