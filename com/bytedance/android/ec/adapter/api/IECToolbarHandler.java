package com.bytedance.android.ec.adapter.api;

import android.content.Context;
import android.view.View;

/* loaded from: classes50.dex */
public interface IECToolbarHandler {
    View getView(Context context);

    boolean onClick();

    void onDestroy();
}
