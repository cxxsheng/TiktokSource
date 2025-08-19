package com.bytedance.android.annie.depend;

import java.util.Map;

/* loaded from: classes2.dex */
public interface IHostNetworkDepend {
    IRetrofit createRetrofit(String str, boolean z);

    Map<String, Object> getAPIParams();
}
