package com.bytedance.android.livesdk.chatroom.ui.lanscape.gesture;

import android.view.MotionEvent;

/* loaded from: classes34.dex */
public interface IGestureViewManager {
    boolean handleOnTouchEvent(MotionEvent motionEvent);

    boolean resetPlayerView(String str);

    void setFullGroup(boolean z);

    public static final class DefaultImpls {
        public static /* synthetic */ boolean resetPlayerView$default(IGestureViewManager iGestureViewManager, String str, int i, Object obj) {
            if (obj == null) {
                if ((i & 1) != 0) {
                    str = "restore_button";
                }
                return iGestureViewManager.resetPlayerView(str);
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: resetPlayerView");
        }
    }
}
