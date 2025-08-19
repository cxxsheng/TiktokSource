package com.bytedance.android.ec.common.api;

import java.util.Map;

/* loaded from: classes48.dex */
public interface IPageStateListener {
    void onCreate(Map<String, ? extends Object> map);

    void onDestroy(Map<String, ? extends Object> map);

    void onPageDidClose(Map<String, ? extends Object> map);

    void onPageDidOpen(Map<String, ? extends Object> map);

    void onPageExpandedStateChange(Map<String, ? extends Object> map, boolean z);

    void onPageHeightChange(Map<String, ? extends Object> map, int i, int i2, float f);

    void onPageScroll(Map<String, ? extends Object> map, int i);

    void onPageWillClose(Map<String, ? extends Object> map);

    void onPageWillOpen(Map<String, ? extends Object> map);

    void onPause(Map<String, ? extends Object> map);

    void onResume(Map<String, ? extends Object> map);

    void onStart(Map<String, ? extends Object> map);

    void onStop(Map<String, ? extends Object> map);
}
