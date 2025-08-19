package X;

import com.bytedance.ieslivestreamsdk.audio.AudioDeviceModule;
import com.bytedance.ieslivestreamsdk.legacy.LiveStreamKit;
import java.nio.ByteBuffer;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0OcW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C627450OcW implements InterfaceC627460OcX {
    public final InterfaceC627460OcX LIZ;
    public final AudioDeviceModule LIZIZ;
    public float LIZJ;
    public double LIZLLL;
    public double LJ;

    @Override // X.InterfaceC627460OcX
    public final void onAudioDataIsSilence() {
        InterfaceC627460OcX interfaceC627460OcX = this.LIZ;
        if (interfaceC627460OcX != null) {
            interfaceC627460OcX.onAudioDataIsSilence();
        }
    }

    @Override // X.InterfaceC627460OcX
    public final void onError(int i, Exception exc) {
        InterfaceC627460OcX interfaceC627460OcX = this.LIZ;
        if (interfaceC627460OcX != null) {
            interfaceC627460OcX.onError(i, exc);
        }
    }

    public C627450OcW(LiveStreamKit.AnonymousClass1 anonymousClass1, AudioDeviceModule module) {
        Intrinsics.checkNotNullParameter(module, "module");
        this.LIZIZ = module;
        module.enableOuterAudioFarend(true);
        this.LIZ = anonymousClass1;
        this.LIZJ = 0.0f;
    }

    @Override // X.InterfaceC627460OcX
    public final void onData(ByteBuffer byteBuffer, int i, int i2, int i3, long j) {
        this.LIZJ += (i * 1000.0f) / i2;
        double d = 0.0d;
        double d2 = 0.0d;
        for (int i4 = 0; i4 < i; i4++) {
            Intrinsics.checkNotNull(byteBuffer);
            int i5 = i4 * 2 * i3;
            short s = (short) ((byteBuffer.get(i5) & 255) | ((byteBuffer.get(i5 + 1) & 255) << 8));
            d += s * s;
            if (2 == i3) {
                short s2 = (short) (((byteBuffer.get(i5 + 3) & 255) << 8) | (byteBuffer.get(i5 + 2) & 255));
                d2 += s2 * s2;
            }
        }
        double d3 = i;
        double d4 = ((d * 0.2d) / d3) + (this.LIZLLL * 0.8d);
        this.LIZLLL = d4;
        this.LJ = ((d2 * 0.2d) / d3) + (this.LJ * 0.8d);
        if (this.LIZJ > 2000.0f) {
            double d5 = 1073676289;
            double d6 = 1.0E-20f;
            Math.log10((d4 / d5) + d6);
            Math.log10((this.LJ / d5) + d6);
            this.LIZJ = 0.0f;
        }
        AudioDeviceModule audioDeviceModule = this.LIZIZ;
        if (audioDeviceModule != null) {
            audioDeviceModule.pushOuterAudioFarend(byteBuffer, i, i2, i3, j);
        }
        InterfaceC627460OcX interfaceC627460OcX = this.LIZ;
        if (interfaceC627460OcX != null) {
            interfaceC627460OcX.onData(byteBuffer, i, i2, i3, j);
        }
    }
}
