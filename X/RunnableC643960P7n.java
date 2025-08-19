package X;

import com.bytedance.ieslivestreamsdk.audio.AudioDeviceModule;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0P7n, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class RunnableC643960P7n implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ AudioDeviceModule.AudioRenderSink a;

    @Override // java.lang.Runnable
    public final void run() {
        AudioDeviceModule.nativeStartAudioRenderSink(this.a.mNativeObj);
    }

    public RunnableC643960P7n(AudioDeviceModule.AudioRenderSink audioRenderSink) {
        this.a = audioRenderSink;
    }
}
