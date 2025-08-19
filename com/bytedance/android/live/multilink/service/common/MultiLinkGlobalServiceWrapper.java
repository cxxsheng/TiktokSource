package com.bytedance.android.live.multilink.service.common;

import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.multilink.external.api.core.service.IMultiLinkExternalService;
import com.bytedance.android.live.multilink.internal.api.core.service.IMultiLinkInternalService;
import com.bytedance.android.live.multilink.service.base.MultiLinkExposedWrapperBase;
import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes25.dex */
public class MultiLinkGlobalServiceWrapper extends MultiLinkExposedWrapperBase<IMultiLinkInternalService> implements IMultiLinkExternalService, IService {
    public MultiLinkGlobalServiceWrapper() {
        super(IMultiLinkInternalService.class);
    }

    @Override // com.bytedance.android.live.multilink.external.api.core.service.IMultiLinkExternalService
    public String getGlobalTestString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(getRealInstance().getGlobalTestString());
        sb.append("by Wrapper");
        return StringBuilderCache.release(sb);
    }
}
