package com.bytedance.android.gamecp.base.gamedetail;

import android.content.Context;
import android.graphics.drawable.Drawable;

/* loaded from: classes35.dex */
public interface CommonButtonUIStyle {
    Integer getBackgroundColor(Context context);

    Drawable getBackgroundDrawable(Context context);

    Integer getButtonTextColor(Context context);

    Integer getProcessViewColor(Context context);

    Integer getStrokeColor(Context context);

    Float getStrokeWidthDp(Context context);
}
