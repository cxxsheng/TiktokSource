package com.bytedance.android.ec.model.order;

import X.InterfaceC337280D3z;
import java.util.Map;

/* loaded from: classes53.dex */
public interface IBuyNowQuery {
    Map<String, String> getAllQueryParams();

    InterfaceC337280D3z getCacheKey();

    String getMegaObjectJsonString();

    String getQueryParam(String str);

    void replaceOrAppendParam(String str, String str2);
}
