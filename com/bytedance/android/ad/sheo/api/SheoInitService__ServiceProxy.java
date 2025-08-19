package com.bytedance.android.ad.sheo.api;

import com.bytedance.android.ad.sheo.impl.SheoInitServiceImpl;
import com.bytedance.news.common.service.manager.IServiceProxy;
import java.util.Map;

/* loaded from: classes14.dex */
public class SheoInitService__ServiceProxy implements IServiceProxy<SheoInitService> {
    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.news.common.service.manager.IServiceProxy
    public SheoInitService newInstance() {
        return new SheoInitServiceImpl();
    }

    @Override // com.bytedance.news.common.service.manager.IServiceProxy
    public void collectService(Map<String, String> map) {
        map.put("com.bytedance.android.ad.sheo.api.SheoInitService", "com.bytedance.android.ad.sheo.impl.SheoInitServiceImpl");
    }
}
