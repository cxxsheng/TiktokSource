package X;

import com.bytedance.bdp.appbase.base.entity.SandboxJsonObject;
import com.bytedance.bdp.appbase.context.service.operate.sync.ExtendDataFetchResult;
import com.bytedance.bdp.appbase.service.protocol.share.constant.ShareAppMsgError;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0JGn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractC493420JGn {
    public abstract void onBusinessError(String str, ShareAppMsgError shareAppMsgError, ExtendDataFetchResult<SandboxJsonObject, ShareAppMsgError> extendDataFetchResult);

    public abstract void onCommonError(String str, ExtendDataFetchResult<SandboxJsonObject, ShareAppMsgError> extendDataFetchResult);

    public abstract void onSuccess(String str, SandboxJsonObject sandboxJsonObject);

    public final void onCompleted(String innerExtra, ExtendDataFetchResult<SandboxJsonObject, ShareAppMsgError> operateResult) {
        Intrinsics.checkNotNullParameter(innerExtra, "innerExtra");
        Intrinsics.checkNotNullParameter(operateResult, "operateResult");
        if (operateResult.isSuccess()) {
            SandboxJsonObject data = operateResult.getData();
            Intrinsics.checkNotNull(data);
            onSuccess(innerExtra, data);
        } else {
            if (operateResult.isCustomerBizError()) {
                Enum failType = operateResult.getFailType();
                Intrinsics.checkNotNull(failType);
                onBusinessError(innerExtra, (ShareAppMsgError) failType, operateResult);
                return;
            }
            onCommonError(innerExtra, operateResult);
        }
    }
}
