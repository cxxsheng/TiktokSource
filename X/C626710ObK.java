package X;

import com.ss.avframework.livestreamv2.core.LiveCore;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ObK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C626710ObK implements InterfaceC20946016r9 {
    public final LiveCore.Builder a;

    @Override // X.InterfaceC20946016r9, X.InterfaceC406280Fpf
    /* renamed from: LIZIZ, reason: merged with bridge method [inline-methods] */
    public LiveCore.Builder LIZ() {
        return this.a;
    }

    @Override // X.InterfaceC20946016r9
    public int LJIIZILJ() {
        return LIZ().getVideoFps();
    }

    @Override // X.InterfaceC20946016r9
    public int LJJJZ() {
        return LIZ().getVideoBitrate();
    }

    @Override // X.InterfaceC20946016r9
    public int LJLJLLL() {
        return LIZ().getAudioChannel();
    }

    @Override // X.InterfaceC20946016r9
    public int LLIILII() {
        return LIZ().getVideoCaptureHeight();
    }

    @Override // X.InterfaceC20946016r9
    public int LLILL() {
        return LIZ().getAudioSampleHZ();
    }

    @Override // X.InterfaceC20946016r9
    public int LLLIIIL() {
        return LIZ().getVideoCaptureWidth();
    }

    @Override // X.InterfaceC20946016r9
    public int getAudioBitrate() {
        return LIZ().getAudioBitrate();
    }

    @Override // X.InterfaceC20946016r9
    public int getVideoCaptureDevice() {
        return LIZ().getVideoCaptureDevice();
    }

    @Override // X.InterfaceC20946016r9
    public int getVideoHeight() {
        return LIZ().getVideoHeight();
    }

    @Override // X.InterfaceC20946016r9
    public int getVideoWidth() {
        return LIZ().getVideoWidth();
    }

    @Override // X.InterfaceC20946016r9
    public void LJLJJL(int i) {
        LIZ().setVideoCaptureHeight(i);
    }

    @Override // X.InterfaceC20946016r9
    public void LLFZ(int i) {
        LIZ().setVideoCaptureWidth(i);
    }

    public C626710ObK(LiveCore.Builder real) {
        Intrinsics.checkNotNullParameter(real, "real");
        this.a = real;
    }
}
