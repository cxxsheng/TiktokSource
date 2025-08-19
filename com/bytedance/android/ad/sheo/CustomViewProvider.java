package com.bytedance.android.ad.sheo;

import android.view.View;

/* loaded from: classes40.dex */
public interface CustomViewProvider {
    void onViewCreated(View view, String str, int i, int i2);

    View provideView(String str, String str2);
}
