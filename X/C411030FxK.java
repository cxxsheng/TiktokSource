package X;

import Y.ACallableS396S0100000_9;
import com.ss.android.constants.CommonConstants;
import com.ss.android.ugc.aweme.report.api.ReportApi;
import com.ss.android.ugc.aweme.services.RetrofitService;

/* renamed from: X.0FxK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C411030FxK extends C0G80 {
    public static final ReportApi a = (ReportApi) RetrofitService.createIRetrofitServicebyMonsterPlugin(false).createNewRetrofit(CommonConstants.LIZIZ).create(ReportApi.class);

    @Override // X.C0G80
    public final boolean checkParams(Object... objArr) {
        if (objArr != null && objArr.length == 2) {
            return true;
        }
        return false;
    }

    @Override // X.C0G80
    public final boolean sendRequest(Object... objArr) {
        if (!super.sendRequest(objArr)) {
            return false;
        }
        C1008460cEz.LIZIZ().LIZ(this.mHandler, new ACallableS396S0100000_9(objArr, 30), 0);
        return true;
    }
}
