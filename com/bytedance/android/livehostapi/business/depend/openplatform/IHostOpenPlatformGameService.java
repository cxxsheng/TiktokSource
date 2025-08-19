package com.bytedance.android.livehostapi.business.depend.openplatform;

import com.bytedance.android.livehostapi.business.depend.xplay.IXplayApi;

/* loaded from: classes25.dex */
public interface IHostOpenPlatformGameService {
    IXplayApi getXplayApiV2();

    void updateMicroRecord(String str);
}
