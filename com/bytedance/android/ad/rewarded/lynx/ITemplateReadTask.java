package com.bytedance.android.ad.rewarded.lynx;

import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.ad.rewarded.api.ITemplateReadCallback;
import com.ss.android.ad.lynx.api.model.TemplateDataInfo;

/* loaded from: classes6.dex */
public interface ITemplateReadTask {
    TemplateDataInfo LIZ();

    void cancel();

    void executeAsync(ITemplateReadCallback iTemplateReadCallback, LifecycleOwner lifecycleOwner);
}
