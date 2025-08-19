package com.bytedance.android.ad.sdk.api.ui;

import X.C1067503zi;
import X.C1545810qDg;
import android.app.Dialog;
import android.content.Context;

/* loaded from: classes26.dex */
public interface IAdHostUIDepend {
    Dialog LIZ(C1545810qDg c1545810qDg);

    float LIZIZ();

    C1067503zi createLoadingView(Context context);

    String getSkinName();

    String getSkinType();

    float getSystemFontScale();

    void showToast(Context context, String str);
}
