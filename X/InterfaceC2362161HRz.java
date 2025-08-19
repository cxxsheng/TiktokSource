package X;

import com.bytedance.classroom.hostapi.dependency.video.FirstFrameEvent;
import com.bytedance.classroom.hostapi.dependency.video.IEPVideoResolution;
import com.bytedance.ies.ugc.aweme.classroom.player.info.EPVideoStateInquirer;
import com.bytedance.ies.ugc.aweme.classroom.player.info.state.EPPlayerState;

/* renamed from: X.1HRz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public interface InterfaceC2362161HRz {
    void onBufferedPercent(EPVideoStateInquirer ePVideoStateInquirer, String str, long j, int i);

    void onBuffering(EPVideoStateInquirer ePVideoStateInquirer, String str, boolean z);

    void onFullScreenChange(EPVideoStateInquirer ePVideoStateInquirer, boolean z, int i, boolean z2, boolean z3);

    boolean onInterceptFullScreenChange(EPVideoStateInquirer ePVideoStateInquirer, boolean z, int i, boolean z2, boolean z3);

    void onPlayStateChange(EPVideoStateInquirer ePVideoStateInquirer, String str, EPPlayerState ePPlayerState, EPPlayerState ePPlayerState2);

    void onPreFullScreenChange(EPVideoStateInquirer ePVideoStateInquirer, boolean z, int i, boolean z2, boolean z3);

    void onPrepare(EPVideoStateInquirer ePVideoStateInquirer, String str);

    void onProgressUpdate(EPVideoStateInquirer ePVideoStateInquirer, String str, long j, long j2);

    void onSeekEnd(EPVideoStateInquirer ePVideoStateInquirer, boolean z, long j);

    void onSeekStart(EPVideoStateInquirer ePVideoStateInquirer, long j);

    void onSeepedChange(EPVideoStateInquirer ePVideoStateInquirer, float f, float f2);

    void onVideoBitrateChanged(EPVideoStateInquirer ePVideoStateInquirer, String str, IEPVideoResolution iEPVideoResolution, int i);

    void onVideoCompleted(EPVideoStateInquirer ePVideoStateInquirer, String str);

    void onVideoError(EPVideoStateInquirer ePVideoStateInquirer, String str, Integer num, String str2);

    void onVideoPause(EPVideoStateInquirer ePVideoStateInquirer, String str);

    void onVideoPlay(EPVideoStateInquirer ePVideoStateInquirer, String str);

    void onVideoRelease(EPVideoStateInquirer ePVideoStateInquirer, String str);

    void onVideoRenderStart(InterfaceC842820Wv7 interfaceC842820Wv7, String str, FirstFrameEvent firstFrameEvent);

    void onVideoReplay(EPVideoStateInquirer ePVideoStateInquirer, String str);

    void onVideoResume(EPVideoStateInquirer ePVideoStateInquirer, String str);

    void onVideoSizeChange(EPVideoStateInquirer ePVideoStateInquirer, String str, int i, int i2);

    void onVideoStop(EPVideoStateInquirer ePVideoStateInquirer, String str);

    void screenOrientationChangeBySensorRotate(int i, boolean z, boolean z2);
}
