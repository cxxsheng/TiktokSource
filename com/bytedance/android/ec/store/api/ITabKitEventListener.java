package com.bytedance.android.ec.store.api;

import android.view.WindowManager;

/* loaded from: classes7.dex */
public interface ITabKitEventListener {
    void onDestroy();

    void onLoadFinish();

    void onShow(WindowManager windowManager);
}
