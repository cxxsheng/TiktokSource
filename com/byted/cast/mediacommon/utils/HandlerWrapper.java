package com.byted.cast.mediacommon.utils;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.bytedance.qmi.handler.base.QmiHandler;

/* loaded from: classes.dex */
public class HandlerWrapper {
    public final Handler mHandler;

    public Handler getHandler() {
        return this.mHandler;
    }

    public Looper getLooper() {
        return this.mHandler.getLooper();
    }

    public HandlerWrapper(Handler handler) {
        this.mHandler = handler;
    }

    public boolean post(Runnable runnable) {
        return this.mHandler.post(runnable);
    }

    public void removeCallbacks(Runnable runnable) {
        QmiHandler.removeCallbacks2(this.mHandler, runnable);
    }

    public void removeMessages(int i) {
        QmiHandler.removeMessages2(this.mHandler, i);
    }

    public boolean postDelayed(Runnable runnable, long j) {
        return this.mHandler.postDelayed(runnable, j);
    }

    public void sendMessageDelayed(Message message, long j) {
        this.mHandler.sendMessageDelayed(message, j);
    }
}
