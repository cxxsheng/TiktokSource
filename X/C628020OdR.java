package X;

import com.ss.avframework.livestreamv2.IInputVideoStream;
import com.ss.avframework.mixer.VideoMixer;
import java.nio.ByteBuffer;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0OdR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C628020OdR implements InterfaceC628030OdS {
    public final IInputVideoStream a;

    @Override // X.InterfaceC628030OdS, X.InterfaceC406280Fpf
    /* renamed from: LIZIZ, reason: merged with bridge method [inline-methods] */
    public IInputVideoStream LIZ() {
        return this.a;
    }

    @Override // X.InterfaceC628030OdS
    public void release() {
        LIZ().release();
    }

    @Override // X.InterfaceC628030OdS
    public void start() {
        LIZ().start();
    }

    @Override // X.InterfaceC628030OdS
    public C170O getMixerDescription() {
        VideoMixer.VideoMixerDescription mixerDescription = LIZ().getMixerDescription();
        if (mixerDescription != null) {
            return new C630680Ohj(mixerDescription);
        }
        return null;
    }

    public C628020OdR(IInputVideoStream real) {
        Intrinsics.checkNotNullParameter(real, "real");
        this.a = real;
    }

    @Override // X.InterfaceC628030OdS
    public void LLJJJJJIL(C170O c170o) {
        Object objLIZ;
        IInputVideoStream iInputVideoStreamLIZ = LIZ();
        VideoMixer.VideoMixerDescription videoMixerDescription = null;
        if (c170o != null) {
            objLIZ = c170o.LIZ();
        } else {
            objLIZ = null;
        }
        if (objLIZ instanceof VideoMixer.VideoMixerDescription) {
            videoMixerDescription = (VideoMixer.VideoMixerDescription) objLIZ;
        }
        iInputVideoStreamLIZ.setMixerDescription(videoMixerDescription);
    }

    @Override // X.InterfaceC628030OdS
    public void LLIIL(float f, float f2, float f3, float f4) {
        if (f == 0.0f && f2 == 0.0f && f3 == 1.0f && f4 == 1.0f) {
            LIZ().setInputCropRegion(null);
        } else {
            LIZ().setInputCropRegion(new VideoMixer.CropRegion(f, f2, f3, f4));
        }
    }

    @Override // X.InterfaceC628030OdS
    public void pushVideoFrame(ByteBuffer byteBuffer, int i, int i2, int i3, long j) {
        LIZ().pushVideoFrame(byteBuffer, i, i2, i3, j);
    }

    @Override // X.InterfaceC628030OdS
    public int pushVideoFrame(int i, boolean z, int i2, int i3, int i4, float[] fArr, long j) {
        return LIZ().pushVideoFrame(i, z, i2, i3, i4, fArr, j);
    }
}
