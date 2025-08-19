package com.bytedance.android.livesdk.floatwindow;

import android.content.res.Configuration;
import android.view.View;
import android.view.WindowManager;

/* loaded from: classes25.dex */
public abstract class AbsFloatWindow {
    public abstract void dismiss();

    public abstract View getView();

    public abstract WindowManager.LayoutParams getWindowLayoutParams();

    public abstract int getX();

    public abstract int getY();

    public abstract void hide();

    public abstract boolean isShowing();

    public abstract void onConfigurationChanged(Configuration configuration);

    public abstract void show();

    public abstract void updateX(int i);

    public abstract void updateY(int i);
}
