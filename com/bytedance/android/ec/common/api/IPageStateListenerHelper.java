package com.bytedance.android.ec.common.api;

/* loaded from: classes53.dex */
public interface IPageStateListenerHelper {
    void onCreate();

    void onDestroy();

    void onPageExpandedStateChange(boolean z);

    void onPageHeightChange(int i, int i2, float f);

    void onPageScroll(int i);

    void onPause();

    void onResume();

    void onStart();

    void onStop();
}
