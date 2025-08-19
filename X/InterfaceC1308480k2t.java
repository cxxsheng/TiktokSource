package X;

import android.view.Surface;
import com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener;
import com.ss.android.ugc.aweme.simkit.api.IPlayListener;
import com.ss.android.ugc.aweme.video.PlayRequest;
import com.ss.android.ugc.aweme.video.simplayer.ISimPlayer;
import io.reactivex.Observable;

/* renamed from: X.0k2t, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public interface InterfaceC1308480k2t {
    public static final C1306240jzH G1 = C1306240jzH.LIZ;

    void LIZ(OnUIPlayListener onUIPlayListener);

    void LIZIZ(int i);

    void LIZJ(Surface surface, boolean z);

    Observable<C1399070mP0> LJ(float f);

    void LJFF();

    void LJI(IPlayListener iPlayListener);

    void LJII(PlayRequest playRequest);

    void LJIIJ(OnUIPlayListener onUIPlayListener);

    void LJIIJJI(IPlayListener iPlayListener);

    void LJIIL(OnUIPlayListener onUIPlayListener);

    ISimPlayer LLIIJLIL();

    void clear();

    long getCurPosition();

    void pause();

    void prepareNext(PlayRequest playRequest);

    void resume();

    void seek(float f);

    void setLoop(boolean z);

    void setSpeed(float f);

    void stop();

    void stopSamplePlayProgress();
}
