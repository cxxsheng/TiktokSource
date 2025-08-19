package X;

import com.bytedance.classroom.hostapi.dependency.video.IEPVideoResolution;
import com.bytedance.ies.ugc.aweme.classroom.player.info.state.EPPlayerState;
import java.util.List;

/* renamed from: X.0Wv7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public interface InterfaceC842820Wv7 {
    boolean LIZ();

    boolean LIZIZ();

    boolean LIZJ();

    List<IEPVideoResolution> LIZLLL();

    boolean LJ();

    long LJFF();

    boolean LJI();

    long getCurrentPlayPosition();

    IEPVideoResolution getCurrentResolution();

    float getCurrentSpeed();

    EPPlayerState getCurrentState();

    long getDurationMs();

    long getStartPlayPosition();

    boolean isFullScreen();

    boolean isLoop();

    boolean isPaused();

    boolean isPlayed();

    boolean isPlaying();

    boolean isVideoPlayCompleted();
}
