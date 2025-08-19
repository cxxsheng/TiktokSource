package Y;

import X.C2190621Ahd;
import X.C2194871AoU;
import X.C2194881AoV;
import X.C2194891AoW;
import com.ss.android.ugc.aweme.dsp.anchor.FeedCreateMusicPlaylistFragmentViewModel;
import com.ss.android.ugc.aweme.dsp.anchor.FeedMusicPlaylistDetailFragmentViewModel;
import com.ss.android.ugc.aweme.dsp.playerservice.playlist.LunaDailyMixPlaylist;
import com.ss.android.ugc.aweme.dsp.playerservice.playlist.LunaSearchPlaylist;
import com.ss.android.ugc.aweme.dsp.playlist.addsong.MusicPlaylistAddSongViewModel;
import com.ss.android.ugc.aweme.musiccard.basedialog.BaseMusicCardPlaylistViewModel;
import com.ss.android.ugc.aweme.playlet.cinema.middleware.PlayletCinemaLoadDataMiddleware;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Action;

/* loaded from: classes42.dex */
public class AActionS604S0100000_46 implements Action {
    public final int $t;
    public Object l0;

    @Override // io.reactivex.functions.Action
    public final void run() {
        switch (this.$t) {
            case 0:
                run$0(this);
                break;
            case 1:
                run$1(this);
                break;
            case 2:
                run$2(this);
                break;
            case 3:
                run$3(this);
                break;
            case 4:
                run$4(this);
                break;
            case 5:
                run$5(this);
                break;
            case 6:
                run$6(this);
                break;
            case 7:
                run$7(this);
                break;
            case 8:
                run$8(this);
                break;
            case 9:
                run$9(this);
                break;
            case 10:
                run$10(this);
                break;
            case 11:
                run$11(this);
                break;
            case 12:
                run$12(this);
                break;
            case 13:
                run$13(this);
                break;
            case 14:
                run$14(this);
                break;
        }
    }

    public static final void run$0(AActionS604S0100000_46 aActionS604S0100000_46) {
        ((FeedCreateMusicPlaylistFragmentViewModel) aActionS604S0100000_46.l0).f9571m = null;
    }

    public static final void run$3(AActionS604S0100000_46 aActionS604S0100000_46) {
        ((LunaDailyMixPlaylist.LunaRecommendDataLoader) aActionS604S0100000_46.l0).LIZLLL = false;
    }

    public static final void run$4(AActionS604S0100000_46 aActionS604S0100000_46) {
        ((LunaDailyMixPlaylist.LunaRecommendDataLoader) aActionS604S0100000_46.l0).LIZJ = false;
    }

    public static final void run$1(AActionS604S0100000_46 aActionS604S0100000_46) {
        ((FeedMusicPlaylistDetailFragmentViewModel) aActionS604S0100000_46.l0).g.postValue(Boolean.FALSE);
    }

    public static final void run$10(AActionS604S0100000_46 aActionS604S0100000_46) {
        ((C2194881AoV) aActionS604S0100000_46.l0).c.postValue(Boolean.FALSE);
    }

    public static final void run$11(AActionS604S0100000_46 aActionS604S0100000_46) {
        ((BaseMusicCardPlaylistViewModel) aActionS604S0100000_46.l0).c.postValue(Boolean.FALSE);
    }

    public static final void run$12(AActionS604S0100000_46 aActionS604S0100000_46) {
        ((C2194871AoU) aActionS604S0100000_46.l0).c.postValue(Boolean.FALSE);
    }

    public static final void run$13(AActionS604S0100000_46 aActionS604S0100000_46) {
        ((C2194891AoW) aActionS604S0100000_46.l0).c.postValue(Boolean.FALSE);
    }

    public static final void run$2(AActionS604S0100000_46 aActionS604S0100000_46) {
        ((FeedMusicPlaylistDetailFragmentViewModel) aActionS604S0100000_46.l0).s.postValue(Boolean.TRUE);
    }

    public static final void run$5(AActionS604S0100000_46 aActionS604S0100000_46) {
        ((LunaSearchPlaylist.DataLoader) aActionS604S0100000_46.l0).LJ.set(false);
    }

    public static final void run$6(AActionS604S0100000_46 aActionS604S0100000_46) {
        MusicPlaylistAddSongViewModel musicPlaylistAddSongViewModel = (MusicPlaylistAddSongViewModel) aActionS604S0100000_46.l0;
        musicPlaylistAddSongViewModel.I = "";
        musicPlaylistAddSongViewModel.F = "";
    }

    public static final void run$7(AActionS604S0100000_46 aActionS604S0100000_46) {
        ((C2190621Ahd) aActionS604S0100000_46.l0).i.postValue(Boolean.FALSE);
    }

    public static final void run$8(AActionS604S0100000_46 aActionS604S0100000_46) {
        ((C2190621Ahd) aActionS604S0100000_46.l0).i.postValue(Boolean.FALSE);
    }

    public static final void run$9(AActionS604S0100000_46 aActionS604S0100000_46) {
        ((C2190621Ahd) aActionS604S0100000_46.l0).i.postValue(Boolean.FALSE);
    }

    public static final void run$14(AActionS604S0100000_46 aActionS604S0100000_46) {
        Disposable disposable = ((PlayletCinemaLoadDataMiddleware) aActionS604S0100000_46.l0).LJFF;
        if (disposable != null) {
            disposable.dispose();
        }
        ((PlayletCinemaLoadDataMiddleware) aActionS604S0100000_46.l0).LJFF = null;
    }

    public AActionS604S0100000_46(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }
}
