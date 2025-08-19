package com.bytedance.android.ad.security.api.adlp;

import com.bytedance.android.ad.security.adlp.AdLpSecServiceImpl;
import com.bytedance.news.common.service.manager.IServiceProxy;
import java.util.Map;

/* loaded from: classes14.dex */
public class IAdLpSecService__ServiceProxy implements IServiceProxy<IAdLpSecService> {
    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.news.common.service.manager.IServiceProxy
    public IAdLpSecService newInstance() {
        return new AdLpSecServiceImpl();
    }

    @Override // com.bytedance.news.common.service.manager.IServiceProxy
    public void collectService(Map<String, String> map) {
        map.put("com.bytedance.android.ad.security.api.adlp.IAdLpSecService", "com.bytedance.android.ad.security.adlp.AdLpSecServiceImpl");
    }
}
