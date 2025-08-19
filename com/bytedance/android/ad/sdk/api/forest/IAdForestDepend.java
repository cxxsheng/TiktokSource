package com.bytedance.android.ad.sdk.api.forest;

import com.bytedance.forest.model.RequestOperation;
import com.bytedance.forest.model.Response;

/* loaded from: classes26.dex */
public interface IAdForestDepend {
    RequestOperation LIZ(AdForestRequestParams adForestRequestParams);

    Response loadSync(AdForestRequestParams adForestRequestParams);
}
