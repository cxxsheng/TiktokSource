package X;

import com.bytedance.ieslivestreamsdk.audio.AudioDeviceModule;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0P7l, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class RunnableC643940P7l implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ float a;
    public final /* synthetic */ AudioDeviceModule.AudioRenderSink b;

    @Override // java.lang.Runnable
    public final void run() {
        AudioDeviceModule.nativeRenderSinkSetVolume(this.b.mNativeObj, this.a);
    }

    public RunnableC643940P7l(AudioDeviceModule.AudioRenderSink audioRenderSink, float f) {
        this.b = audioRenderSink;
        this.a = f;
    }
}
