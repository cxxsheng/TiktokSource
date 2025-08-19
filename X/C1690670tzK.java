package X;

import android.view.Surface;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.player.sdk.api.IPlayer;
import com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener;
import com.ss.android.ugc.aweme.player.sdk.api.PlayerCommand;
import com.ss.android.ugc.aweme.player.sdk.model.IResolution;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.video.IPlayerManager;
import com.ss.android.ugc.aweme.video.IPlayerManagerProvider;
import com.ss.android.ugc.aweme.video.PlayRequest;
import com.ss.android.ugc.aweme.video.simplayer.ISimPlayer;
import com.ss.android.ugc.playerkit.model.PlayerConfig;
import com.ss.android.ugc.playerkit.simapicommon.model.SimVideoUrlModel;
import io.reactivex.Observable;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0tzK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1690670tzK implements IPlayerManager {
    public static IPlayerManagerProvider LIZIZ;
    public final IPlayerManager LIZ;

    @JvmStatic
    public static final IPlayerManager LJII() {
        return C1690690tzM.LIZJ();
    }

    @Override // com.ss.android.ugc.aweme.video.IPlayerManager
    public final IResolution[] LIZ() {
        return this.LIZ.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.video.IPlayerManager
    public final void LIZIZ(int i) {
        this.LIZ.LIZIZ(i);
    }

    @Override // com.ss.android.ugc.aweme.video.IPlayerInfoProvider
    public final float LIZJ() {
        return this.LIZ.LIZJ();
    }

    @Override // com.ss.android.ugc.aweme.video.IPlayerInfoProvider
    public final boolean LIZLLL() {
        return this.LIZ.LIZLLL();
    }

    @Override // com.ss.android.ugc.aweme.video.IPlayerManager
    public final Observable<C1399070mP0> LJ(float f) {
        return this.LIZ.LJ(f);
    }

    @Override // com.ss.android.ugc.aweme.video.IPlayerManager
    public final void LJFF() {
        this.LIZ.LJFF();
    }

    @Override // X.InterfaceC773690UGm
    public final String LJI(String str) {
        return this.LIZ.LJI(str);
    }

    public final /* synthetic */ String LJIIIIZZ(Video video, boolean z, String str, boolean z2) {
        return C20073813Zl.LIZ(this, video, z, str, false, "", z2, -1, -1);
    }

    @Override // com.ss.android.ugc.aweme.video.IPlayerManager
    public final void LJIIJ(Surface surface) {
        this.LIZ.LJIIJ(surface);
    }

    @Override // com.ss.android.ugc.aweme.video.IPlayerManager
    public final void LJIIJJI(float f, float f2) {
        this.LIZ.LJIIJJI(f, f2);
    }

    @Override // com.ss.android.ugc.aweme.video.IPlayerInfoProvider
    public final int LJIIL() {
        return this.LIZ.LJIIL();
    }

    public final /* synthetic */ String LJIILIIL(Video video, boolean z, String str) {
        return C20073813Zl.LIZIZ(this, video, z, str);
    }

    @Override // com.ss.android.ugc.aweme.video.IPlayerInfoProvider
    public final int LJIILJJIL() {
        return this.LIZ.LJIILJJIL();
    }

    @Override // com.ss.android.ugc.aweme.video.IPlayerInfoProvider
    public final int LJIILL() {
        return this.LIZ.LJIILL();
    }

    @Override // com.ss.android.ugc.aweme.video.IPlayerInfoProvider
    public final int LJIILLIIL() {
        return this.LIZ.LJIILLIIL();
    }

    @Override // com.ss.android.ugc.aweme.video.IPlayerInfoProvider
    public final int LJIIZILJ() {
        return this.LIZ.LJIIZILJ();
    }

    public final /* synthetic */ String LJIJI(Video video, int i) {
        return C20073813Zl.LJ(this, video, i);
    }

    @Override // com.ss.android.ugc.aweme.video.IPlayerManager
    public final void LJIJJ() {
        this.LIZ.LJIJJ();
    }

    public final /* synthetic */ String LJIJJLI(Video video, OnUIPlayListener onUIPlayListener, int i, String str) {
        return C20073813Zl.LJIIIIZZ(this, video, onUIPlayListener, i, str);
    }

    @Override // com.ss.android.ugc.aweme.video.IPlayerManager
    public final boolean LJIL(OnUIPlayListener onUIPlayListener) {
        return this.LIZ.LJIL(onUIPlayListener);
    }

    @Override // com.ss.android.ugc.aweme.video.IPlayerInfoProvider
    public final SimVideoUrlModel LJJII() {
        return this.LIZ.LJJII();
    }

    @Override // com.ss.android.ugc.aweme.video.IPlayerManager
    public final void LJLJJI() {
        this.LIZ.LJLJJI();
    }

    @Override // com.ss.android.ugc.aweme.video.IPlayerManager
    public final void LJLJJL() {
        this.LIZ.LJLJJL();
    }

    @Override // com.ss.android.ugc.aweme.video.IPlayerManager
    public final String LJLJJLL(C20077613aN c20077613aN) {
        return this.LIZ.LJLJJLL(c20077613aN);
    }

    @Override // com.ss.android.ugc.aweme.video.IPlayerManager
    public final void LJLJL(IPlayerManager.PlayHost playHost) {
        this.LIZ.LJLJL(playHost);
    }

    @Override // com.ss.android.ugc.aweme.video.IPlayerManager
    public final void LJLJLJ() {
        this.LIZ.LJLJLJ();
    }

    @Override // com.ss.android.ugc.aweme.video.IPlayerManager
    public final String LJLJLLL(PlayRequest playRequest) {
        return this.LIZ.LJLJLLL(playRequest);
    }

    @Override // com.ss.android.ugc.aweme.video.IPlayerManager
    public final /* synthetic */ String LJLLI(Video video, OnUIPlayListener onUIPlayListener, int i, String str, String str2) {
        return C20073813Zl.LJFF(this, video, onUIPlayListener, i, str, str2);
    }

    @Override // com.ss.android.ugc.aweme.video.IPlayerManager
    public final void LJLLILLLL(PlayRequest playRequest) {
        this.LIZ.LJLLILLLL(playRequest);
    }

    @Override // com.ss.android.ugc.aweme.video.IPlayerManager
    public final /* synthetic */ String LJLLJ(Video video, OnUIPlayListener onUIPlayListener, int i, String str, boolean z, String str2, boolean z2, boolean z3, int i2, int i3) {
        return C20073813Zl.LJII(this, video, onUIPlayListener, i, str, z, str2, z2, z3, i2, i3);
    }

    @Override // com.ss.android.ugc.aweme.video.IPlayerManager
    public final void LJLLL(C13VN c13vn) {
        this.LIZ.LJLLL(c13vn);
    }

    @Override // com.ss.android.ugc.aweme.video.IPlayerManager
    public final String LJLLLLLL(Video video, boolean z, int i, boolean z2, String str, boolean z3, String str2, boolean z4, int i2, int i3) {
        return this.LIZ.LJLLLLLL(video, z, i, z2, str, z3, str2, z4, i2, i3);
    }

    @Override // com.ss.android.ugc.aweme.video.IPlayerManager
    public final /* synthetic */ String LJLZ(Video video, OnUIPlayListener onUIPlayListener, int i, String str, String str2, boolean z) {
        return C20073813Zl.LJI(this, video, onUIPlayListener, i, str, str2, z);
    }

    @Override // com.ss.android.ugc.aweme.video.IPlayerManager
    public final IPlayerManager.PlayHost LJZ() {
        return this.LIZ.LJZ();
    }

    @Override // com.ss.android.ugc.aweme.video.IPlayerManager
    public final /* synthetic */ String LJZI(Video video, int i, boolean z, String str, String str2, boolean z2) {
        return C20073813Zl.LIZJ(this, video, i, z, str, str2, z2);
    }

    @Override // com.ss.android.ugc.aweme.video.IPlayerManager
    public final String LJZL(C13ZS c13zs, Aweme aweme) {
        return this.LIZ.LJZL(c13zs, aweme);
    }

    @Override // com.ss.android.ugc.aweme.video.IPlayerManager
    public final void LL() {
        this.LIZ.LL();
    }

    @Override // com.ss.android.ugc.aweme.video.IPlayerManager
    public final String LLF(Video video, OnUIPlayListener onUIPlayListener, int i, String str, boolean z, String str2, boolean z2, boolean z3, int i2, int i3) {
        return this.LIZ.LLF(video, onUIPlayListener, i, str, z, str2, z2, z3, i2, i3);
    }

    @Override // com.ss.android.ugc.aweme.video.IPlayerManager
    public final void LLFF(Aweme aweme) {
        this.LIZ.LLFF(aweme);
    }

    @Override // com.ss.android.ugc.aweme.video.IPlayerManager
    public final void LLFFF(Aweme aweme) {
        this.LIZ.LLFFF(aweme);
    }

    @Override // com.ss.android.ugc.aweme.video.IPlayerManager
    public final void LLFII() {
        this.LIZ.LLFII();
    }

    @Override // com.ss.android.ugc.aweme.video.IPlayerManager
    public final ISimPlayer LLIIJLIL() {
        return this.LIZ.LLIIJLIL();
    }

    @Override // com.ss.android.ugc.aweme.video.IPlayerManager
    public final void configResolution(IResolution iResolution) {
        this.LIZ.configResolution(iResolution);
    }

    @Override // com.ss.android.ugc.aweme.video.IPlayerInfoProvider
    public final <T> T execCommand(PlayerCommand<T> playerCommand) {
        return (T) this.LIZ.execCommand(playerCommand);
    }

    @Override // com.ss.android.ugc.aweme.video.IPlayerInfoProvider
    public final float getBitrate() {
        return this.LIZ.getBitrate();
    }

    @Override // com.ss.android.ugc.aweme.video.IPlayerInfoProvider, X.InterfaceC1690710tzO
    public final long getCurrentPosition() {
        return this.LIZ.getCurrentPosition();
    }

    @Override // com.ss.android.ugc.aweme.video.IPlayerManager
    public final IResolution getCurrentResolution() {
        return this.LIZ.getCurrentResolution();
    }

    @Override // com.ss.android.ugc.aweme.video.IPlayerInfoProvider
    public final long getDuration() {
        return this.LIZ.getDuration();
    }

    @Override // com.ss.android.ugc.aweme.video.IPlayerManager
    public final OnUIPlayListener getOnUIPlayListener() {
        return this.LIZ.getOnUIPlayListener();
    }

    @Override // com.ss.android.ugc.aweme.video.IPlayerInfoProvider
    public final PlayerConfig.Type getPlayerType() {
        return this.LIZ.getPlayerType();
    }

    @Override // com.ss.android.ugc.aweme.video.IPlayerInfoProvider
    public final int getVideoHeight() {
        return this.LIZ.getVideoHeight();
    }

    @Override // com.ss.android.ugc.aweme.video.IPlayerInfoProvider
    public final IPlayer.VideoInfo getVideoInfo() {
        return this.LIZ.getVideoInfo();
    }

    @Override // com.ss.android.ugc.aweme.video.IPlayerInfoProvider
    public final int getVideoWidth() {
        return this.LIZ.getVideoWidth();
    }

    @Override // X.InterfaceC1690710tzO
    public final long getWatchedDuration() {
        return this.LIZ.getWatchedDuration();
    }

    @Override // com.ss.android.ugc.aweme.video.IPlayerManager
    public final void init() {
        this.LIZ.init();
    }

    @Override // com.ss.android.ugc.aweme.video.IPlayerInfoProvider
    public final boolean isMute() {
        return this.LIZ.isMute();
    }

    @Override // com.ss.android.ugc.aweme.video.IPlayerInfoProvider
    public final boolean isPlaying() {
        return this.LIZ.isPlaying();
    }

    @Override // com.ss.android.ugc.aweme.video.IPlayerInfoProvider
    public final boolean isPrepared() {
        return this.LIZ.isPrepared();
    }

    @Override // com.ss.android.ugc.aweme.video.IPlayerManager
    public final void release() {
        this.LIZ.release();
    }

    @Override // com.ss.android.ugc.aweme.video.IPlayerManager
    public final void seek(float f) {
        this.LIZ.seek(f);
    }

    @Override // com.ss.android.ugc.aweme.video.IPlayerManager
    public final void setOnUIPlayListener(OnUIPlayListener onUIPlayListener) {
        this.LIZ.setOnUIPlayListener(onUIPlayListener);
    }

    @Override // com.ss.android.ugc.aweme.video.IPlayerManager
    public final void setSpeed(float f) {
        this.LIZ.setSpeed(f);
    }

    @Override // com.ss.android.ugc.aweme.video.IPlayerManager
    public final void setSurface(Surface surface) {
        this.LIZ.setSurface(surface);
    }

    @Override // com.ss.android.ugc.aweme.video.IPlayerManager
    public final void simSeek(float f) {
        this.LIZ.simSeek(f);
    }

    @Override // com.ss.android.ugc.aweme.video.IPlayerManager
    public final void startSamplePlayProgress() {
        this.LIZ.startSamplePlayProgress();
    }

    @Override // com.ss.android.ugc.aweme.video.IPlayerManager
    public final void stopPlay() {
        this.LIZ.stopPlay();
    }

    @Override // com.ss.android.ugc.aweme.video.IPlayerManager
    public final void stopSamplePlayProgress() {
        this.LIZ.stopSamplePlayProgress();
    }

    @Override // com.ss.android.ugc.aweme.video.IPlayerManager
    public final void LJIIIZ() {
        this.LIZ.LJIIIZ();
        EventBusWrapper.post(new C960930b0K(false));
    }

    @Override // com.ss.android.ugc.aweme.video.IPlayerManager
    public final void resumePlay() {
        this.LIZ.resumePlay();
        EventBusWrapper.post(new C960930b0K(true));
    }

    public C1690670tzK(C20073713Zk proxyPlayer) {
        Intrinsics.checkNotNullParameter(proxyPlayer, "proxyPlayer");
        this.LIZ = proxyPlayer;
    }

    public final String LJIJ(Video video, int i) {
        return LJIJI(video, i);
    }

    @Override // com.ss.android.ugc.aweme.video.IPlayerManager
    public final String LJLL(Video video, int i) {
        return LJIJ(video, i);
    }

    @Override // com.ss.android.ugc.aweme.video.IPlayerManager
    public final String LLFZ(Video video, C20167713ou c20167713ou) {
        return LLD(video, c20167713ou, 0, "player_manager");
    }

    @Override // com.ss.android.ugc.aweme.video.IPlayerManager
    public final String LLII(Video video, boolean z) {
        return LLI(video, z, "player_manager");
    }

    @Override // com.ss.android.ugc.aweme.video.IPlayerManager
    public final String LJLLLL(Video video, OnUIPlayListener onUIPlayListener, String str) {
        return LLD(video, onUIPlayListener, 0, str);
    }

    @Override // com.ss.android.ugc.aweme.video.IPlayerManager
    public final String LLI(Video video, boolean z, String str) {
        return LJIILIIL(video, z, str);
    }

    @Override // com.ss.android.ugc.aweme.video.IPlayerManager
    public final String LLD(Video video, OnUIPlayListener onUIPlayListener, int i, String str) {
        return LJIJJLI(video, onUIPlayListener, i, str);
    }

    @Override // com.ss.android.ugc.aweme.video.IPlayerManager
    public final String LLIFFJFJJ(Video video, boolean z, String str, boolean z2) {
        return LJIIIIZZ(video, z, str, z2);
    }
}
