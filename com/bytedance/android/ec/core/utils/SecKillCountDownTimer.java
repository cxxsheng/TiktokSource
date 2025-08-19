package com.bytedance.android.ec.core.utils;

import android.os.Handler;
import android.os.Message;
import android.os.SystemClock;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.collection.WeakHandler;
import com.bytedance.qmi.handler.base.QmiHandler;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes53.dex */
public class SecKillCountDownTimer implements WeakHandler.IHandler {
    public boolean mCancelled;
    public CountDownTimerListener mCountDownTimerListener;
    public List<CountDownTimerListener> mCountDownTimerListeners = new ArrayList();
    public final long mCountdownInterval;
    public boolean mFinished;
    public Handler mHandler;
    public final long mMillisInFuture;
    public boolean mPaused;
    public boolean mRunning;
    public long mStopTimeInFuture;
    public long mTimeOnPaused;

    public interface CountDownTimerListener {
        void onFinish();

        void onStart();

        void onTick(long j);
    }

    public CountDownTimerListener getCountDownTimerListener() {
        return this.mCountDownTimerListener;
    }

    public List<CountDownTimerListener> getCountDownTimerListeners() {
        return this.mCountDownTimerListeners;
    }

    public final synchronized void cancel() {
        this.mCancelled = true;
        this.mRunning = false;
        this.mPaused = false;
        QmiHandler.removeMessages2(this.mHandler, 1);
    }

    public synchronized void pause() {
        if (this.mRunning) {
            this.mPaused = true;
            QmiHandler.removeMessages2(this.mHandler, 1);
            this.mTimeOnPaused = SystemClock.elapsedRealtime();
        }
    }

    public synchronized void resume() {
        if (this.mPaused) {
            this.mPaused = false;
            long jElapsedRealtime = SystemClock.elapsedRealtime() - this.mTimeOnPaused;
            long j = this.mCountdownInterval;
            Handler handler = this.mHandler;
            handler.sendMessageDelayed(handler.obtainMessage(1), j - (jElapsedRealtime % j));
        }
    }

    public final synchronized SecKillCountDownTimer start() {
        this.mPaused = false;
        this.mCancelled = false;
        this.mFinished = false;
        this.mRunning = true;
        if (this.mMillisInFuture <= 0) {
            this.mFinished = true;
            this.mRunning = false;
            CountDownTimerListener countDownTimerListener = this.mCountDownTimerListener;
            if (countDownTimerListener != null) {
                countDownTimerListener.onFinish();
            }
            Iterator<CountDownTimerListener> it = this.mCountDownTimerListeners.iterator();
            while (it.hasNext()) {
                it.next().onFinish();
            }
            return this;
        }
        CountDownTimerListener countDownTimerListener2 = this.mCountDownTimerListener;
        if (countDownTimerListener2 != null) {
            countDownTimerListener2.onStart();
        }
        Iterator<CountDownTimerListener> it2 = this.mCountDownTimerListeners.iterator();
        while (it2.hasNext()) {
            it2.next().onStart();
        }
        this.mStopTimeInFuture = SystemClock.elapsedRealtime() + this.mMillisInFuture;
        Handler handler = this.mHandler;
        handler.sendMessage(handler.obtainMessage(1));
        return this;
    }

    public void addCountDownTimerListener(CountDownTimerListener countDownTimerListener) {
        this.mCountDownTimerListeners.add(countDownTimerListener);
    }

    public void removeCountDownListener(CountDownTimerListener countDownTimerListener) {
        this.mCountDownTimerListeners.remove(countDownTimerListener);
    }

    @Override // com.bytedance.common.utility.collection.WeakHandler.IHandler
    public void handleMsg(Message message) {
        synchronized (this) {
            if (!this.mCancelled && !this.mPaused) {
                long jElapsedRealtime = this.mStopTimeInFuture - SystemClock.elapsedRealtime();
                long j = 0;
                if (jElapsedRealtime <= 0) {
                    this.mFinished = true;
                    this.mRunning = false;
                    CountDownTimerListener countDownTimerListener = this.mCountDownTimerListener;
                    if (countDownTimerListener != null) {
                        countDownTimerListener.onFinish();
                    }
                    Iterator<CountDownTimerListener> it = this.mCountDownTimerListeners.iterator();
                    while (it.hasNext()) {
                        it.next().onFinish();
                    }
                } else {
                    long jElapsedRealtime2 = SystemClock.elapsedRealtime();
                    CountDownTimerListener countDownTimerListener2 = this.mCountDownTimerListener;
                    if (countDownTimerListener2 != null) {
                        countDownTimerListener2.onTick(jElapsedRealtime);
                    }
                    Iterator<CountDownTimerListener> it2 = this.mCountDownTimerListeners.iterator();
                    while (it2.hasNext()) {
                        it2.next().onTick(jElapsedRealtime);
                    }
                    long jElapsedRealtime3 = SystemClock.elapsedRealtime() - jElapsedRealtime2;
                    long j2 = this.mCountdownInterval;
                    if (jElapsedRealtime < j2) {
                        long j3 = jElapsedRealtime - jElapsedRealtime3;
                        if (j3 >= 0) {
                            j = j3;
                        }
                    } else {
                        long j4 = j2 - jElapsedRealtime3;
                        while (j4 < 0) {
                            j4 += this.mCountdownInterval;
                        }
                        j = j4;
                    }
                    Handler handler = this.mHandler;
                    handler.sendMessageDelayed(handler.obtainMessage(1), j);
                }
            }
        }
    }

    public SecKillCountDownTimer(long j, long j2, CountDownTimerListener countDownTimerListener) {
        this.mMillisInFuture = j;
        this.mCountdownInterval = j2;
        WeakHandler weakHandler = new WeakHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), this);
        QmiHandler.setName2(weakHandler, "SecKillCountDownTimer_<init>_mHandler");
        this.mHandler = weakHandler;
        this.mCountDownTimerListener = countDownTimerListener;
    }
}
