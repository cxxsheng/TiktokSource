package X;

import com.ss.android.ugc.aweme.video.simplayer.ISimPlayer;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0tFP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1662200tFP implements InterfaceC1662220tFR {
    public final InterfaceC1662260tFV LIZ;

    @Override // X.InterfaceC1662220tFR
    public final void LJII(InterfaceC20120813hL renderInfo) {
        Intrinsics.checkNotNullParameter(renderInfo, "renderInfo");
    }

    @Override // X.InterfaceC1662220tFR
    public final void pause() {
        InterfaceC1662260tFV interfaceC1662260tFV = this.LIZ;
        if (interfaceC1662260tFV != null) {
            interfaceC1662260tFV.pause();
        }
    }

    @Override // X.InterfaceC1662220tFR
    public final void release() {
        InterfaceC1662260tFV interfaceC1662260tFV = this.LIZ;
        if (interfaceC1662260tFV != null) {
            interfaceC1662260tFV.release();
        }
    }

    @Override // X.InterfaceC1662220tFR
    public final void resume() {
        InterfaceC1662260tFV interfaceC1662260tFV = this.LIZ;
        if (interfaceC1662260tFV != null) {
            interfaceC1662260tFV.resume();
        }
    }

    @Override // X.InterfaceC1662220tFR
    public final void stop() {
        InterfaceC1662260tFV interfaceC1662260tFV = this.LIZ;
        if (interfaceC1662260tFV != null) {
            interfaceC1662260tFV.stop();
        }
    }

    @Override // X.InterfaceC1662220tFR
    public final boolean LIZJ() {
        ISimPlayer.IPlayState iPlayStateLJIILIIL = LJIILIIL();
        if (iPlayStateLJIILIIL != null && iPlayStateLJIILIIL.LIZJ()) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC1662220tFR
    public final boolean isLoading() {
        ISimPlayer.IPlayState iPlayStateLJIILIIL = LJIILIIL();
        if (iPlayStateLJIILIIL != null && iPlayStateLJIILIIL.isLoading()) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC1662220tFR
    public final boolean isPaused() {
        ISimPlayer.IPlayState iPlayStateLJIILIIL = LJIILIIL();
        if (iPlayStateLJIILIIL != null && iPlayStateLJIILIIL.isPaused()) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC1662220tFR
    public final boolean isPlaying() {
        ISimPlayer.IPlayState iPlayStateLJIILIIL = LJIILIIL();
        if (iPlayStateLJIILIIL != null && iPlayStateLJIILIIL.isPlaying()) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC1662220tFR
    public final void mute() {
        InterfaceC1664750tJW configSetter;
        InterfaceC1662260tFV interfaceC1662260tFV = this.LIZ;
        if (interfaceC1662260tFV != null && (configSetter = interfaceC1662260tFV.getConfigSetter()) != null) {
            configSetter.mute();
        }
    }

    @Override // X.InterfaceC1662220tFR
    public final void unMute() {
        InterfaceC1664750tJW configSetter;
        InterfaceC1662260tFV interfaceC1662260tFV = this.LIZ;
        if (interfaceC1662260tFV != null && (configSetter = interfaceC1662260tFV.getConfigSetter()) != null) {
            configSetter.unmute();
        }
    }

    @Override // X.InterfaceC1662220tFR
    public final ISimPlayer.IVideoInfoProvider LJI() {
        ISimPlayer iSimPlayerLLIIJLIL;
        InterfaceC1662260tFV interfaceC1662260tFV = this.LIZ;
        if (interfaceC1662260tFV != null && (iSimPlayerLLIIJLIL = interfaceC1662260tFV.LLIIJLIL()) != null) {
            return iSimPlayerLLIIJLIL.getVideoInfoProvider();
        }
        return null;
    }

    @Override // X.InterfaceC1662220tFR
    public final ISimPlayer.IPlayState LJIILIIL() {
        ISimPlayer iSimPlayerLLIIJLIL;
        InterfaceC1662260tFV interfaceC1662260tFV = this.LIZ;
        if (interfaceC1662260tFV != null && (iSimPlayerLLIIJLIL = interfaceC1662260tFV.LLIIJLIL()) != null) {
            return iSimPlayerLLIIJLIL.getPlayState();
        }
        return null;
    }

    @Override // X.InterfaceC1662220tFR
    public final long getCurrentPosition() {
        InterfaceC20180213qv videoInfoProvider;
        InterfaceC1662260tFV interfaceC1662260tFV = this.LIZ;
        if (interfaceC1662260tFV != null && (videoInfoProvider = interfaceC1662260tFV.getVideoInfoProvider()) != null) {
            return videoInfoProvider.getCurrentPosition();
        }
        return 0L;
    }

    public C1662200tFP(InterfaceC1662260tFV interfaceC1662260tFV) {
        this.LIZ = interfaceC1662260tFV;
    }

    @Override // X.InterfaceC1662220tFR
    public final void LJ(List<? extends InterfaceC20076613aD> list) {
        InterfaceC1662260tFV interfaceC1662260tFV = this.LIZ;
        if (interfaceC1662260tFV != null) {
            interfaceC1662260tFV.LJFF(list);
        }
    }

    @Override // X.InterfaceC1662220tFR
    public final void LJIIIIZZ(C20180913r2 c20180913r2) {
        InterfaceC1662260tFV interfaceC1662260tFV = this.LIZ;
        if (interfaceC1662260tFV != null) {
            interfaceC1662260tFV.LJIIIZ(c20180913r2);
        }
    }

    @Override // X.InterfaceC1662220tFR
    public final void seek(float f) {
        InterfaceC1662260tFV interfaceC1662260tFV = this.LIZ;
        if (interfaceC1662260tFV != null) {
            interfaceC1662260tFV.seek(f);
        }
    }

    @Override // X.InterfaceC1662220tFR
    public final void setSpeed(float f) {
        InterfaceC1662260tFV interfaceC1662260tFV = this.LIZ;
        if (interfaceC1662260tFV != null) {
            interfaceC1662260tFV.setSpeed(f);
        }
    }

    @Override // X.InterfaceC1662220tFR
    public final void LIZ(InterfaceC20076613aD playRequest) {
        Intrinsics.checkNotNullParameter(playRequest, "playRequest");
        InterfaceC1662260tFV interfaceC1662260tFV = this.LIZ;
        if (interfaceC1662260tFV != null) {
            interfaceC1662260tFV.LIZ(playRequest);
        }
    }

    @Override // X.InterfaceC1662220tFR
    public final void LIZIZ(InterfaceC20091213cZ host) {
        Intrinsics.checkNotNullParameter(host, "host");
        InterfaceC1662260tFV interfaceC1662260tFV = this.LIZ;
        if (interfaceC1662260tFV != null) {
            interfaceC1662260tFV.LIZIZ(host);
        }
    }

    @Override // X.InterfaceC1662220tFR
    public final void LIZLLL(InterfaceC20091213cZ host) {
        Intrinsics.checkNotNullParameter(host, "host");
        InterfaceC1662260tFV interfaceC1662260tFV = this.LIZ;
        if (interfaceC1662260tFV != null) {
            interfaceC1662260tFV.LIZLLL(host);
        }
    }

    @Override // X.InterfaceC1662220tFR
    public final void LJFF(List<? extends InterfaceC20076613aD> list) {
        InterfaceC1662260tFV interfaceC1662260tFV = this.LIZ;
        if (interfaceC1662260tFV != null) {
            interfaceC1662260tFV.LJI("horizon_impl", list);
        }
    }
}
