package X;

import com.bytedance.android.livesdkapi.roomplayer.VideoEffectMessageListener;
import com.ss.avframework.effect.IVideoEffectProcessor;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0P6i, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C643650P6i implements IVideoEffectProcessor.EffectMsgListener, VideoEffectMessageListener {
    public final C0P75 a;

    public C643650P6i(C0P75 impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        this.a = impl;
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.VideoEffectMessageListener
    public final void onMessage(int i, long j, long j2, String str) {
        this.a.LIZIZ(i, j, j2, str);
    }

    @Override // com.ss.avframework.effect.IVideoEffectProcessor.EffectMsgListener
    public final void onMessageReceived(int i, int i2, int i3, String str) {
        this.a.LIZIZ(i, i2, i3, str);
    }
}
