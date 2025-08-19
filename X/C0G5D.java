package X;

import com.ss.android.ugc.aweme.shortvideo.api.PublishPermissionApi;
import com.ss.android.ugc.aweme.shortvideo.api.SearchUserResponse;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0G5D, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C0G5D {
    public static final /* synthetic */ int LIZ = 0;

    public static Observable LIZ(long j, String str) {
        PublishPermissionApi.LIZ.getClass();
        Observable<SearchUserResponse> observableObserveOn = C0G5P.LIZ().searchUserList(j, str, 10, 1, 1, 0, "exclude").subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread());
        Intrinsics.checkNotNullExpressionValue(observableObserveOn, "observeOn(...)");
        return observableObserveOn;
    }
}
