package com.bytedance.android.livesdk.floatwindow;

import android.view.View;
import android.view.WindowManager;

/* loaded from: classes25.dex */
public abstract class AbsFloatView {
    public abstract void contentView(View view);

    public abstract void dismiss();

    public abstract View getContentView();

    public abstract WindowManager.LayoutParams getWindowLayoutParams();

    public int getX() {
        return 0;
    }

    public int getY() {
        return 0;
    }

    public abstract void gravity(int i, int i2, int i3);

    public abstract void init();

    public abstract void size(int i, int i2);

    public void updatePos(int i, int i2) {
    }

    public void updateX(int i) {
    }

    public void updateY(int i) {
    }
}
