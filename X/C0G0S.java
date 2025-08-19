package X;

import Y.ACallableS396S0100000_9;
import com.ss.android.ugc.aweme.app.api.Api;
import com.ss.android.ugc.aweme.feed.api.FeedStatsApi;
import com.ss.android.ugc.aweme.feed.model.PrivateUrlModel;
import com.ss.android.ugc.aweme.services.RetrofitService;

/* renamed from: X.0G0S, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C0G0S extends C0G80<PrivateUrlModel> {
    public static final FeedStatsApi a = (FeedStatsApi) RetrofitService.createIRetrofitServicebyMonsterPlugin(false).createNewRetrofit(Api.LIZIZ).create(FeedStatsApi.class);

    @Override // X.C0G80
    public final boolean checkParams(Object... objArr) {
        if (objArr != null) {
            if (objArr.length == 5 || objArr.length == 6) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // X.C0G80
    public final boolean sendRequest(Object... objArr) {
        if (!super.sendRequest(objArr)) {
            return false;
        }
        C1008460cEz.LIZIZ().LIZ(this.mHandler, new ACallableS396S0100000_9(objArr, 6), 0);
        return true;
    }
}
