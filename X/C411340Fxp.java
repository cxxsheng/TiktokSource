package X;

import Y.ACallableS107S0200000_9;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.app.api.Api;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.net.CommonApi;
import com.ss.android.ugc.aweme.services.RetrofitService;

/* renamed from: X.0Fxp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public class C411340Fxp extends C0G80<BaseResponse> {
    public final String a;
    public final CommonApi b;

    public C411340Fxp() {
        StringBuilder sb = StringBuilderCache.get();
        String str = Api.LIZIZ;
        sb.append(str);
        sb.append("/aweme/v1/contact/shield/");
        this.a = StringBuilderCache.release(sb);
        this.b = (CommonApi) RetrofitService.createIRetrofitServicebyMonsterPlugin(false).createNewRetrofit(str).create(CommonApi.class);
    }

    @Override // X.C0G80
    public final boolean checkParams(Object... objArr) {
        if (objArr != null && objArr.length == 1) {
            return true;
        }
        return false;
    }

    @Override // X.C0G80
    public final boolean sendRequest(Object... objArr) {
        if (!super.sendRequest(objArr)) {
            return false;
        }
        C1008460cEz.LIZIZ().LIZ(this.mHandler, new ACallableS107S0200000_9(objArr, this, 10), 0);
        return true;
    }
}
