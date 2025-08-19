package com.byted.cast.sdk.core;

import android.os.Handler;
import android.os.HandlerThread;
import com.byted.cast.sdk.IRTCEngineEventListener;
import com.byted.cast.sdk.RTCEngine;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadHandlerThreadV2;

/* loaded from: classes43.dex */
public class RTCEventNotifier implements IRTCEngineEventListener {
    public Handler mHandler;
    public HandlerThread mHandlerThread;
    public IRTCEngineEventListener mRTCEngineEventListener;

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onKilled$4() {
        this.mRTCEngineEventListener.onKilled();
    }

    @Override // com.byted.cast.sdk.IRTCEngineEventListener
    public void onCancelSuccess() {
        this.mHandler.post(new Runnable() { // from class: com.byted.cast.sdk.core.RTCEventNotifier.6
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                RTCEventNotifier.this.mRTCEngineEventListener.onCancelSuccess();
            }
        });
    }

    @Override // com.byted.cast.sdk.IRTCEngineEventListener
    public void onCastSuccess() {
        this.mHandler.post(new Runnable() { // from class: com.byted.cast.sdk.core.RTCEventNotifier.5
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                RTCEventNotifier.this.mRTCEngineEventListener.onCastSuccess();
            }
        });
    }

    @Override // com.byted.cast.sdk.IRTCEngineEventListener
    public void onKilled() {
        this.mHandler.post(new Runnable() { // from class: X.1Bd4
            @Override // java.lang.Runnable
            public final void run() {
                this.a.lambda$onKilled$4();
            }
        });
    }

    @Override // com.byted.cast.sdk.IRTCEngineEventListener
    public void onPaused() {
        this.mHandler.post(new Runnable() { // from class: com.byted.cast.sdk.core.RTCEventNotifier.11
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                RTCEventNotifier.this.mRTCEngineEventListener.onPaused();
            }
        });
    }

    @Override // com.byted.cast.sdk.IRTCEngineEventListener
    public void onResumed() {
        this.mHandler.post(new Runnable() { // from class: com.byted.cast.sdk.core.RTCEventNotifier.10
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                RTCEventNotifier.this.mRTCEngineEventListener.onResumed();
            }
        });
    }

    @Override // com.byted.cast.sdk.IRTCEngineEventListener
    public void onStopped() {
        this.mHandler.post(new Runnable() { // from class: com.byted.cast.sdk.core.RTCEventNotifier.12
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                RTCEventNotifier.this.mRTCEngineEventListener.onStopped();
            }
        });
    }

    public void remove() {
        QmiHandler.removeCallbacksAndMessages2(this.mHandler, null);
        this.mHandlerThread.quit();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onFirstVideoFrame$8(String str) {
        this.mRTCEngineEventListener.onFirstVideoFrame(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onIntoBackground$5(String str) {
        this.mRTCEngineEventListener.onIntoBackground(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onIntoForeground$6(String str) {
        this.mRTCEngineEventListener.onIntoForeground(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onStat$0(String str) {
        this.mRTCEngineEventListener.onStat(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onStuckStat$1(String str) {
        this.mRTCEngineEventListener.onStuckStat(str);
    }

    @Override // com.byted.cast.sdk.IRTCEngineEventListener
    public void onCancelRequest(final String str) {
        this.mHandler.post(new Runnable() { // from class: com.byted.cast.sdk.core.RTCEventNotifier.15
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                RTCEventNotifier.this.mRTCEngineEventListener.onCancelRequest(str);
            }
        });
    }

    @Override // com.byted.cast.sdk.IRTCEngineEventListener
    public void onConnectStateChanged(final RTCEngine.ConnectState connectState) {
        this.mHandler.post(new Runnable() { // from class: com.byted.cast.sdk.core.RTCEventNotifier.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                RTCEventNotifier.this.mRTCEngineEventListener.onConnectStateChanged(connectState);
            }
        });
    }

    @Override // com.byted.cast.sdk.IRTCEngineEventListener
    public void onFirstVideoFrame(final String str) {
        this.mHandler.post(new Runnable() { // from class: X.1Bd6
            @Override // java.lang.Runnable
            public final void run() {
                this.a.lambda$onFirstVideoFrame$8(str);
            }
        });
    }

    @Override // com.byted.cast.sdk.IRTCEngineEventListener
    public void onIntoBackground(final String str) {
        this.mHandler.post(new Runnable() { // from class: X.1Bd3
            @Override // java.lang.Runnable
            public final void run() {
                this.a.lambda$onIntoBackground$5(str);
            }
        });
    }

    @Override // com.byted.cast.sdk.IRTCEngineEventListener
    public void onIntoForeground(final String str) {
        this.mHandler.post(new Runnable() { // from class: X.1Bd5
            @Override // java.lang.Runnable
            public final void run() {
                this.a.lambda$onIntoForeground$6(str);
            }
        });
    }

    @Override // com.byted.cast.sdk.IRTCEngineEventListener
    public void onRecvMetaData(final String str) {
        this.mHandler.post(new Runnable() { // from class: com.byted.cast.sdk.core.RTCEventNotifier.9
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                RTCEventNotifier.this.mRTCEngineEventListener.onRecvMetaData(str);
            }
        });
    }

    @Override // com.byted.cast.sdk.IRTCEngineEventListener
    public void onStat(final String str) {
        this.mHandler.post(new Runnable() { // from class: X.1BdB
            @Override // java.lang.Runnable
            public final void run() {
                this.a.lambda$onStat$0(str);
            }
        });
    }

    @Override // com.byted.cast.sdk.IRTCEngineEventListener
    public void onStuckStat(final String str) {
        this.mHandler.post(new Runnable() { // from class: X.1BdA
            @Override // java.lang.Runnable
            public final void run() {
                this.a.lambda$onStuckStat$1(str);
            }
        });
    }

    public RTCEventNotifier(IRTCEngineEventListener iRTCEngineEventListener) {
        PthreadHandlerThreadV2 pthreadHandlerThreadV2 = new PthreadHandlerThreadV2("RTCEventNotifier");
        this.mHandlerThread = pthreadHandlerThreadV2;
        ThreadMethodProxy.start(pthreadHandlerThreadV2);
        TransmitHandler transmitHandler = new TransmitHandler(this.mHandlerThread.getLooper());
        QmiHandler.setName2(transmitHandler, "RTCEventNotifier_<init>_mHandler");
        this.mHandler = transmitHandler;
        this.mRTCEngineEventListener = iRTCEngineEventListener;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onMonitorEvent$3(String str, String str2) {
        this.mRTCEngineEventListener.onMonitorEvent(str, str2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onSinkLatencyStat$7(String str, String str2) {
        this.mRTCEngineEventListener.onSinkLatencyStat(str, str2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onSinkStuckStat$2(String str, String str2) {
        this.mRTCEngineEventListener.onSinkStuckStat(str, str2);
    }

    @Override // com.byted.cast.sdk.IRTCEngineEventListener
    public boolean onCastRequest(String str, String str2) {
        return this.mRTCEngineEventListener.onCastRequest(str, str2);
    }

    @Override // com.byted.cast.sdk.IRTCEngineEventListener
    public void onCastControl(final int i, final int i2) {
        this.mHandler.post(new Runnable() { // from class: com.byted.cast.sdk.core.RTCEventNotifier.7
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                RTCEventNotifier.this.mRTCEngineEventListener.onCastControl(i, i2);
            }
        });
    }

    @Override // com.byted.cast.sdk.IRTCEngineEventListener
    public void onConnect(final String str, final String str2) {
        this.mHandler.post(new Runnable() { // from class: com.byted.cast.sdk.core.RTCEventNotifier.13
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                RTCEventNotifier.this.mRTCEngineEventListener.onConnect(str, str2);
            }
        });
    }

    @Override // com.byted.cast.sdk.IRTCEngineEventListener
    public void onDisconnect(final RTCEngine.ExitReason exitReason, final String str) {
        this.mHandler.post(new Runnable() { // from class: com.byted.cast.sdk.core.RTCEventNotifier.8
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                RTCEventNotifier.this.mRTCEngineEventListener.onDisconnect(exitReason, str);
            }
        });
    }

    @Override // com.byted.cast.sdk.IRTCEngineEventListener
    public void onError(final int i, final String str) {
        this.mHandler.post(new Runnable() { // from class: com.byted.cast.sdk.core.RTCEventNotifier.3
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                RTCEventNotifier.this.mRTCEngineEventListener.onError(i, str);
            }
        });
    }

    @Override // com.byted.cast.sdk.IRTCEngineEventListener
    public void onLogMonitor(final String str, final String[][] strArr) {
        this.mHandler.post(new Runnable() { // from class: com.byted.cast.sdk.core.RTCEventNotifier.2
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                RTCEventNotifier.this.mRTCEngineEventListener.onLogMonitor(str, strArr);
            }
        });
    }

    @Override // com.byted.cast.sdk.IRTCEngineEventListener
    public void onMonitorEvent(final String str, final String str2) {
        this.mHandler.post(new Runnable() { // from class: X.1Bd8
            @Override // java.lang.Runnable
            public final void run() {
                this.a.lambda$onMonitorEvent$3(str, str2);
            }
        });
    }

    @Override // com.byted.cast.sdk.IRTCEngineEventListener
    public void onSinkLatencyStat(final String str, final String str2) {
        this.mHandler.post(new Runnable() { // from class: X.1Bd9
            @Override // java.lang.Runnable
            public final void run() {
                this.a.lambda$onSinkLatencyStat$7(str, str2);
            }
        });
    }

    @Override // com.byted.cast.sdk.IRTCEngineEventListener
    public void onSinkStuckStat(final String str, final String str2) {
        this.mHandler.post(new Runnable() { // from class: X.1Bd7
            @Override // java.lang.Runnable
            public final void run() {
                this.a.lambda$onSinkStuckStat$2(str, str2);
            }
        });
    }

    @Override // com.byted.cast.sdk.IRTCEngineEventListener
    public void onRecvMetaData(final String str, final String str2) {
        this.mHandler.post(new Runnable() { // from class: com.byted.cast.sdk.core.RTCEventNotifier.16
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                RTCEventNotifier.this.mRTCEngineEventListener.onRecvMetaData(str, str2);
            }
        });
    }

    @Override // com.byted.cast.sdk.IRTCEngineEventListener
    public void onAudioSetVolume(final String str, final float f, final float f2) {
        this.mHandler.post(new Runnable() { // from class: com.byted.cast.sdk.core.RTCEventNotifier.17
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                RTCEventNotifier.this.mRTCEngineEventListener.onAudioSetVolume(str, f, f2);
            }
        });
    }

    @Override // com.byted.cast.sdk.IRTCEngineEventListener
    public void onConnectSuccess(final int i, final int i2, final int i3) {
        this.mHandler.post(new Runnable() { // from class: com.byted.cast.sdk.core.RTCEventNotifier.4
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                RTCEventNotifier.this.mRTCEngineEventListener.onConnectSuccess(i, i2, i3);
            }
        });
    }

    @Override // com.byted.cast.sdk.IRTCEngineEventListener
    public void onDisconnect(final String str, final RTCEngine.ExitReason exitReason, final String str2) {
        this.mHandler.post(new Runnable() { // from class: com.byted.cast.sdk.core.RTCEventNotifier.14
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                RTCEventNotifier.this.mRTCEngineEventListener.onDisconnect(str, exitReason, str2);
            }
        });
    }

    @Override // com.byted.cast.sdk.IRTCEngineEventListener
    public void OnVideoSizeChanged(final String str, final int i, final int i2, final int i3) {
        this.mHandler.post(new Runnable() { // from class: com.byted.cast.sdk.core.RTCEventNotifier.18
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                RTCEventNotifier.this.mRTCEngineEventListener.OnVideoSizeChanged(str, i, i2, i3);
            }
        });
    }

    @Override // com.byted.cast.sdk.IRTCEngineEventListener
    public void onVideoEncoder(final String str, final int i, final int i2, final int i3, final int i4, final boolean z, final int i5) {
        this.mHandler.post(new Runnable() { // from class: com.byted.cast.sdk.core.RTCEventNotifier.19
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                RTCEventNotifier.this.mRTCEngineEventListener.onVideoEncoder(str, i, i2, i3, i4, z, i5);
            }
        });
    }
}
