package X;

import android.text.TextUtils;
import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.ss.android.constants.CommonConstants;
import com.ss.android.ugc.aweme.feedliveshare.api.IFeedLiveShareApi;
import io.reactivex.Single;
import java.util.concurrent.Callable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0G5y, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C414230G5y {
    public static final IFeedLiveShareApi LIZ = (IFeedLiveShareApi) RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder(CommonConstants.LIZIZ).build().create(IFeedLiveShareApi.class);

    public static Single LIZ(String awemeIds, String str, String from) {
        Intrinsics.checkNotNullParameter(awemeIds, "awemeIds");
        Intrinsics.checkNotNullParameter(from, "from");
        if (TextUtils.isEmpty(awemeIds)) {
            Single singleError = Single.error((Callable<? extends Throwable>) new Callable() { // from class: X.01S8
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    return new RuntimeException("awemeIds is null");
                }
            });
            Intrinsics.checkNotNullExpressionValue(singleError, "error(...)");
            return singleError;
        }
        return LIZ.getFeedShareBatchAwemeV2(awemeIds, str);
    }
}
