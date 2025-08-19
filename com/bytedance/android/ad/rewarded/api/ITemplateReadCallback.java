package com.bytedance.android.ad.rewarded.api;

import com.ss.android.ad.lynx.api.model.TemplateDataInfo;

/* loaded from: classes6.dex */
public interface ITemplateReadCallback {
    void onFail();

    void onSuccess(TemplateDataInfo templateDataInfo);
}
