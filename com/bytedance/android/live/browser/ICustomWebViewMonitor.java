package com.bytedance.android.live.browser;

import java.util.HashMap;

/* loaded from: classes25.dex */
public interface ICustomWebViewMonitor {
    void onLoadCancel(long j, HashMap<String, Object> map);

    void onLoadPageStart(HashMap<String, Object> map);

    void onLoadSuccess(long j, HashMap<String, Object> map);

    void onPageFailed(long j, HashMap<String, Object> map);
}
