package com.bytedance.android.ec.store.api;

import android.view.WindowManager;

/* loaded from: classes7.dex */
public interface IShopEventListener {
    void onDestroy();

    void onPause(String str);

    void onResume(String str);

    void onShow(WindowManager windowManager);
}
