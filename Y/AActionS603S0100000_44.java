package Y;

import com.ss.android.ugc.aweme.dsp.playlist.addsong.MusicPlaylistAddSongViewModel;
import com.ss.android.ugc.aweme.dsp.playlist.daily.DailyPlaylistViewModel;
import com.ss.android.ugc.aweme.familiar.service.FamiliarTaskServiceImpl;
import com.ss.android.ugc.aweme.shortvideo.upload.speedprobe.UploadSpeedProbe;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Action;
import kotlin.jvm.internal.ALambdaS875S0100000_44;

/* loaded from: classes40.dex */
public class AActionS603S0100000_44 implements Action {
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
        }
    }

    public static final void run$4(AActionS603S0100000_44 aActionS603S0100000_44) {
        ALambdaS875S0100000_44.invoke$closeProbe$0((UploadSpeedProbe.StateMachine) aActionS603S0100000_44.l0);
    }

    public static final void run$5(AActionS603S0100000_44 aActionS603S0100000_44) {
        ALambdaS875S0100000_44.invoke$closeProbe$2((UploadSpeedProbe.StateMachine) aActionS603S0100000_44.l0);
    }

    public static final void run$0(AActionS603S0100000_44 aActionS603S0100000_44) {
        ((MusicPlaylistAddSongViewModel) aActionS603S0100000_44.l0).P.postValue(0);
    }

    public static final void run$1(AActionS603S0100000_44 aActionS603S0100000_44) {
        ((MusicPlaylistAddSongViewModel) aActionS603S0100000_44.l0).K.postValue(Boolean.FALSE);
    }

    public static final void run$2(AActionS603S0100000_44 aActionS603S0100000_44) {
        ((DailyPlaylistViewModel) aActionS603S0100000_44.l0).c.postValue(Boolean.FALSE);
    }

    public static final void run$3(AActionS603S0100000_44 aActionS603S0100000_44) {
        Disposable disposable = ((FamiliarTaskServiceImpl) aActionS603S0100000_44.l0).LIZJ;
        if (disposable != null) {
            disposable.dispose();
        }
    }

    public AActionS603S0100000_44(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }
}
