package cn.ever.cloud.sdk.depend;

import cn.ever.cloud.sdk.entity.EcRequest;
import cn.ever.cloud.sdk.entity.EcResponse;
import kotlin.coroutines.Continuation;

/* loaded from: classes4.dex */
public interface NetworkDelegate {
    Object execute(EcRequest ecRequest, Continuation<? super EcResponse> continuation);

    boolean isBoe();

    String userAgent();
}
