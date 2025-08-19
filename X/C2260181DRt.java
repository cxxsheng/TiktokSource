package X;

import com.ss.android.ugc.aweme.music.model.KtvMusic;
import com.ss.android.ugc.aweme.music.service.KtvDownloadResponse;
import com.ss.android.ugc.music_legacy.DownloadException;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1DRt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2260181DRt implements InterfaceC2260051DRg {
    public final /* synthetic */ InterfaceC2260221DRx LIZ;

    public C2260181DRt(C752420TWr c752420TWr) {
        this.LIZ = c752420TWr;
    }

    @Override // X.InterfaceC2260051DRg
    public final void LIZLLL(String str) {
        this.LIZ.LIZJ();
    }

    @Override // X.InterfaceC2260051DRg
    public final void LIZ(KtvDownloadResponse response) {
        Intrinsics.checkNotNullParameter(response, "response");
        int shootDuration = response.getShootDuration();
        int auditionDuration = response.getAuditionDuration();
        C752480TWx c752480TWx = new C752480TWx(response.getOriginalAudioPath(), response.getAccompanimentAudioPath(), shootDuration, auditionDuration, response.getFullSongShootDuration(), response.getLyricPath(), response.getTuningMidiPath(), response.getSupportFullSong());
        InterfaceC2260221DRx interfaceC2260221DRx = this.LIZ;
        response.getKtvModel();
        interfaceC2260221DRx.LIZ(c752480TWx);
    }

    @Override // X.InterfaceC2260051DRg
    public final void LIZIZ(int i, DownloadException downloadException) {
        this.LIZ.onFailed();
    }

    @Override // X.InterfaceC2260051DRg
    public final void LIZJ(KtvDownloadResponse response, KtvMusic ktvModel) {
        Intrinsics.checkNotNullParameter(response, "response");
        Intrinsics.checkNotNullParameter(ktvModel, "ktvModel");
        this.LIZ.LIZIZ(new C752480TWx(null, null, response.getShootDuration(), response.getAuditionDuration(), response.getFullSongShootDuration(), null, null, response.getSupportFullSong()), ktvModel);
    }
}
