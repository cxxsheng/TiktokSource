package X;

import com.bytedance.bdp.appbase.account.AccountHelper;
import com.bytedance.bdp.appbase.netapi.base.ReqParamError;
import com.bytedance.bdp.netapi.apt.miniappSe.service.AbsHistoryRequester;

/* renamed from: X.0Iev, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C476060Iev extends AbsHistoryRequester {
    @Override // com.bytedance.bdp.appbase.netapi.base.AbsNetRequester
    public final String getHostSessionParam() throws ReqParamError {
        String str = AccountHelper.INSTANCE.getUserInfo("").sessionId;
        if (str != null) {
            return str;
        }
        throw new ReqParamError("host session is empty");
    }
}
