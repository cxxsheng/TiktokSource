package com.bytedance.android.ad.security.api.adlp;

import com.bytedance.news.common.service.manager.IServiceProxy;
import com.ss.android.ugc.aweme.bullet.module.AdLpMobileAIServiceImpl;
import java.util.Map;

/* loaded from: classes14.dex */
public class IAdMobileAISecService__ServiceProxy implements IServiceProxy<IAdMobileAISecService> {
    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.news.common.service.manager.IServiceProxy
    public IAdMobileAISecService newInstance() {
        return new AdLpMobileAIServiceImpl();
    }

    @Override // com.bytedance.news.common.service.manager.IServiceProxy
    public void collectService(Map<String, String> map) {
        map.put("com.bytedance.android.ad.security.api.adlp.IAdMobileAISecService", "com.ss.android.ugc.aweme.bullet.module.AdLpMobileAIServiceImpl");
    }
}
