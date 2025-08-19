package X;

import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.ss.android.constants.CommonConstants;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException;
import com.ss.android.ugc.aweme.mate.apply.IMateApplyApi;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ElM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C378130ElM {
    public static final IMateApplyApi LIZ;

    static {
        Object objCreate = RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).create(CommonConstants.LIZIZ).create(IMateApplyApi.class);
        Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
        LIZ = (IMateApplyApi) objCreate;
    }

    public static void LIZ(BaseResponse baseResponse) {
        if (baseResponse.status_code == 0) {
            return;
        }
        ApiServerException apiServerException = new ApiServerException(baseResponse.status_code);
        apiServerException.setErrorMsg(baseResponse.status_msg);
        apiServerException.setResponse(baseResponse);
        throw apiServerException;
    }
}
