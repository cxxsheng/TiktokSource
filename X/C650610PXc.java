package X;

import com.ss.avframework.engine.IShortVideoPushManager;
import com.ss.avframework.livestreamv2.core.LiveCore;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0PXc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C650610PXc implements InterfaceC627850OdA {
    public final InterfaceC639450Ovs a;
    public final int b;
    public final int c;
    public IShortVideoPushManager d;
    public final LiveCore e;

    public C650610PXc(InterfaceC639450Ovs liveStream, int i, int i2) {
        Intrinsics.checkNotNullParameter(liveStream, "liveStream");
        this.a = liveStream;
        this.b = i;
        this.c = i2;
        this.e = liveStream.getLiveCore();
    }

    @Override // X.InterfaceC627850OdA
    public final void onTextureFrameAvailable(int i, float[] fArr, long j) {
        LiveCore liveCore = this.e;
        if (liveCore != null) {
            liveCore.pushVideoFrame(i, false, this.b, this.c, 0, (float[]) null, j);
        }
    }
}
