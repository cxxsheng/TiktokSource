package com.bytedance.android.livesdk.chatroom.widget.touchtrans;

import android.view.MotionEvent;

/* loaded from: classes27.dex */
public interface IMotionEventViewGroupParent {

    public interface OnDispatchTouchEventListener {
        void onDispatchTouchEvent(MotionEvent motionEvent);
    }

    MotionEvent createLastPosMotionEvent();

    boolean dispatchCustomTouchEvent(MotionEvent motionEvent);

    float getViewTouchSlop();

    void registerDispatchTouchEventListener(OnDispatchTouchEventListener onDispatchTouchEventListener);

    void unregisterDispatchTouchEventListener(OnDispatchTouchEventListener onDispatchTouchEventListener);
}
