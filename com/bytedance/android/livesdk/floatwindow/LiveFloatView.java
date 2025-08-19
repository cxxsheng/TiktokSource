package com.bytedance.android.livesdk.floatwindow;

import android.content.Context;
import android.os.Build;
import android.view.View;
import android.view.WindowManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.window.WindowViewHook;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* loaded from: classes25.dex */
public class LiveFloatView extends AbsFloatView {
    public final WindowManager LIZ;
    public View LIZIZ;
    public int LIZJ;
    public int LIZLLL;
    public boolean LJ = true;
    public final WindowManager.LayoutParams mLayoutParams;

    @Override // com.bytedance.android.livesdk.floatwindow.AbsFloatView
    public View getContentView() {
        return this.LIZIZ;
    }

    public View getView() {
        return this.LIZIZ;
    }

    @Override // com.bytedance.android.livesdk.floatwindow.AbsFloatView
    public final WindowManager.LayoutParams getWindowLayoutParams() {
        return this.mLayoutParams;
    }

    @Override // com.bytedance.android.livesdk.floatwindow.AbsFloatView
    public int getX() {
        return this.LIZJ;
    }

    @Override // com.bytedance.android.livesdk.floatwindow.AbsFloatView
    public int getY() {
        return this.LIZLLL;
    }

    @Override // com.bytedance.android.livesdk.floatwindow.AbsFloatView
    public void dismiss() {
        if (this.LJ) {
            return;
        }
        this.LJ = true;
        WindowManager windowManager = this.LIZ;
        View view = this.LIZIZ;
        WindowViewHook.onWindowViewRemoved(new Object[]{view});
        windowManager.removeView(view);
    }

    @Override // com.bytedance.android.livesdk.floatwindow.AbsFloatView
    public void init() {
        if (Build.VERSION.SDK_INT >= 26) {
            this.mLayoutParams.type = 2038;
        } else {
            this.mLayoutParams.type = 2002;
        }
        try {
            WindowManager windowManager = this.LIZ;
            View view = this.LIZIZ;
            WindowManager.LayoutParams layoutParams = this.mLayoutParams;
            WindowViewHook.onWindowViewAdded(new Object[]{view, layoutParams});
            windowManager.addView(view, layoutParams);
        } catch (IllegalStateException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.fl.liv475", "in", "java/lang/IllegalStateException", ProfileManager.VERSION);
            String message = e.getMessage();
            if (message != null && message.contains("has already been added to the window manager")) {
                WindowManager windowManager2 = this.LIZ;
                View view2 = this.LIZIZ;
                WindowViewHook.onWindowViewRemoved(new Object[]{view2});
                windowManager2.removeView(view2);
                WindowManager windowManager3 = this.LIZ;
                View view3 = this.LIZIZ;
                WindowManager.LayoutParams layoutParams2 = this.mLayoutParams;
                WindowViewHook.onWindowViewAdded(new Object[]{view3, layoutParams2});
                windowManager3.addView(view3, layoutParams2);
            } else {
                throw e;
            }
        }
        this.LJ = false;
    }

    @Override // com.bytedance.android.livesdk.floatwindow.AbsFloatView
    public void contentView(View view) {
        this.LIZIZ = view;
    }

    public void setFlag(int i) {
        if (i == -1) {
            return;
        }
        this.mLayoutParams.flags = i;
    }

    public void setTitle(String str) {
        if (str.isEmpty()) {
            return;
        }
        this.mLayoutParams.setTitle(str);
    }

    @Override // com.bytedance.android.livesdk.floatwindow.AbsFloatView
    public void updateX(int i) {
        if (this.LJ) {
            return;
        }
        WindowManager.LayoutParams layoutParams = this.mLayoutParams;
        layoutParams.x = i;
        this.LIZJ = i;
        this.LIZ.updateViewLayout(this.LIZIZ, layoutParams);
    }

    @Override // com.bytedance.android.livesdk.floatwindow.AbsFloatView
    public void updateY(int i) {
        if (this.LJ) {
            return;
        }
        WindowManager.LayoutParams layoutParams = this.mLayoutParams;
        layoutParams.y = i;
        this.LIZLLL = i;
        this.LIZ.updateViewLayout(this.LIZIZ, layoutParams);
    }

    public LiveFloatView(Context context) {
        this.LIZ = (WindowManager) context.getSystemService("window");
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
        this.mLayoutParams = layoutParams;
        layoutParams.format = 1;
        layoutParams.flags = 552;
        layoutParams.windowAnimations = 0;
    }

    @Override // com.bytedance.android.livesdk.floatwindow.AbsFloatView
    public void size(int i, int i2) {
        WindowManager.LayoutParams layoutParams = this.mLayoutParams;
        layoutParams.width = i;
        layoutParams.height = i2;
    }

    @Override // com.bytedance.android.livesdk.floatwindow.AbsFloatView
    public void updatePos(int i, int i2) {
        if (this.LJ) {
            return;
        }
        WindowManager.LayoutParams layoutParams = this.mLayoutParams;
        layoutParams.x = i;
        this.LIZJ = i;
        layoutParams.y = i2;
        this.LIZLLL = i2;
        this.LIZ.updateViewLayout(this.LIZIZ, layoutParams);
    }

    public void updateWH(int i, int i2) {
        if (this.LJ) {
            return;
        }
        WindowManager.LayoutParams layoutParams = this.mLayoutParams;
        layoutParams.width = i;
        layoutParams.height = i2;
        this.LIZ.updateViewLayout(this.LIZIZ, layoutParams);
    }

    @Override // com.bytedance.android.livesdk.floatwindow.AbsFloatView
    public void gravity(int i, int i2, int i3) {
        WindowManager.LayoutParams layoutParams = this.mLayoutParams;
        layoutParams.gravity = i;
        layoutParams.x = i2;
        this.LIZJ = i2;
        layoutParams.y = i3;
        this.LIZLLL = i3;
    }
}
