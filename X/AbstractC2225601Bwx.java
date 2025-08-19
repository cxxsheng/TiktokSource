package X;

import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsTwinApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;

/* renamed from: X.1Bwx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public abstract class AbstractC2225601Bwx extends AbsTwinApiHandler {
    public BdpAppContext mContext;

    public abstract ApiCallbackData handleApi(C2225591Bww c2225591Bww, ApiInvokeInfo apiInvokeInfo);

    public BdpAppContext getContext() {
        return this.mContext;
    }

    @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsSyncApiHandler
    public final ApiCallbackData handleApi(ApiInvokeInfo apiInvokeInfo) {
        C2225591Bww c2225591Bww = new C2225591Bww(apiInvokeInfo);
        ApiCallbackData apiCallbackData = c2225591Bww.LIZ;
        if (apiCallbackData != null) {
            return apiCallbackData;
        }
        return handleApi(c2225591Bww, apiInvokeInfo);
    }

    public AbstractC2225601Bwx(IApiRuntime iApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(iApiRuntime, apiInfoEntity);
        this.mContext = iApiRuntime.getAppContext();
    }
}
