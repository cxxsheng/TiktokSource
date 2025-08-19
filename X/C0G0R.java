package X;

import Y.ACallableS107S0200000_9;
import com.bytedance.ies.ugc.aweme.network.ext.RetrofitFactoryExtKt;
import com.ss.android.constants.CommonConstants;
import com.ss.android.ugc.aweme.feed.api.FeedStatsApi;
import com.ss.android.ugc.aweme.feed.model.PrivateUrlModel;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0G0R, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C0G0R extends C0G80<PrivateUrlModel> {
    public final FeedStatsApi a;

    public C0G0R() {
        String API_URL_PREFIX_SI = CommonConstants.LIZIZ;
        Intrinsics.checkNotNullExpressionValue(API_URL_PREFIX_SI, "API_URL_PREFIX_SI");
        this.a = (FeedStatsApi) RetrofitFactoryExtKt.createRetrofitBuilder(API_URL_PREFIX_SI).build().create(FeedStatsApi.class);
    }

    @Override // X.C0G80
    public final boolean checkParams(Object... params) {
        Intrinsics.checkNotNullParameter(params, "params");
        if (params.length != 3 && params.length != 4) {
            return false;
        }
        return true;
    }

    @Override // X.C0G80
    public final boolean sendRequest(Object... params) {
        Intrinsics.checkNotNullParameter(params, "params");
        if (!super.sendRequest(Arrays.copyOf(params, params.length))) {
            return false;
        }
        C1008460cEz.LIZIZ().LIZ(this.mHandler, new ACallableS107S0200000_9(params, this, 1), 0);
        return true;
    }
}
