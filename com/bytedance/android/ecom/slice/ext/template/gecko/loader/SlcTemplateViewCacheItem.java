package com.bytedance.android.ecom.slice.ext.template.gecko.loader;

import com.bytedance.android.ecom.arch.slice.render.SlcTemplateViewInfo;
import com.bytedance.android.ecom.slice.ext.template.gecko.SlcTemplateLoadResult;

/* loaded from: classes32.dex */
public final class SlcTemplateViewCacheItem {
    public final SlcTemplateViewInfo LIZ;
    public final SlcTemplateLoadResult LIZIZ;

    public final SlcTemplateLoadResult getTemplateResult() {
        return this.LIZIZ;
    }

    public final SlcTemplateViewInfo getViewInfo() {
        return this.LIZ;
    }

    public SlcTemplateViewCacheItem(SlcTemplateLoadResult slcTemplateLoadResult, SlcTemplateViewInfo slcTemplateViewInfo) {
        this.LIZ = slcTemplateViewInfo;
        this.LIZIZ = slcTemplateLoadResult;
    }
}
