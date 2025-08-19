package com.bytedance.android.ec.adapter.api.browser;

import android.content.Intent;
import androidx.fragment.app.Fragment;

/* loaded from: classes26.dex */
public interface IECActivityResultListener {
    void onActivityResult(int i, int i2, Intent intent);

    void setFragment(Fragment fragment);
}
