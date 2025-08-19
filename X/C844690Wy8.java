package X;

import com.bytedance.classroom.hostapi.dependency.video.FirstFrameEvent;
import com.bytedance.classroom.hostapi.dependency.video.IEPVideoResolution;
import com.bytedance.ies.ugc.aweme.classroom.player.info.EPVideoStateInquirer;
import com.bytedance.ies.ugc.aweme.classroom.player.info.state.EPPlayerState;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* renamed from: X.0Wy8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C844690Wy8 implements InterfaceC2362161HRz {
    public C844670Wy6 a;

    @Override // X.InterfaceC2362161HRz
    public final void screenOrientationChangeBySensorRotate(int i, boolean z, boolean z2) {
    }

    @Override // X.InterfaceC2362161HRz
    public final void onPrepare(EPVideoStateInquirer videoStateInquirer, String str) {
        Intrinsics.checkNotNullParameter(videoStateInquirer, "videoStateInquirer");
    }

    @Override // X.InterfaceC2362161HRz
    public final void onVideoPause(EPVideoStateInquirer videoStateInquirer, String str) {
        Intrinsics.checkNotNullParameter(videoStateInquirer, "videoStateInquirer");
    }

    @Override // X.InterfaceC2362161HRz
    public final void onVideoPlay(EPVideoStateInquirer videoStateInquirer, String str) {
        Intrinsics.checkNotNullParameter(videoStateInquirer, "videoStateInquirer");
    }

    @Override // X.InterfaceC2362161HRz
    public final void onVideoReplay(EPVideoStateInquirer videoStateInquirer, String str) {
        Intrinsics.checkNotNullParameter(videoStateInquirer, "videoStateInquirer");
    }

    @Override // X.InterfaceC2362161HRz
    public final void onVideoResume(EPVideoStateInquirer videoStateInquirer, String str) {
        Intrinsics.checkNotNullParameter(videoStateInquirer, "videoStateInquirer");
    }

    @Override // X.InterfaceC2362161HRz
    public final void onVideoStop(EPVideoStateInquirer videoStateInquirer, String str) {
        Intrinsics.checkNotNullParameter(videoStateInquirer, "videoStateInquirer");
    }

    @Override // X.InterfaceC2362161HRz
    public final void onSeekStart(EPVideoStateInquirer videoStateInquirer, long j) {
        Intrinsics.checkNotNullParameter(videoStateInquirer, "videoStateInquirer");
        C844670Wy6 c844670Wy6 = this.a;
        if (c844670Wy6 != null) {
            c844670Wy6.LJJ = true;
        }
    }

    @Override // X.InterfaceC2362161HRz
    public final void onVideoCompleted(EPVideoStateInquirer videoStateInquirer, String str) throws JSONException {
        Intrinsics.checkNotNullParameter(videoStateInquirer, "videoStateInquirer");
        C844670Wy6 c844670Wy6 = this.a;
        if (c844670Wy6 != null) {
            c844670Wy6.LIZIZ();
        }
    }

    @Override // X.InterfaceC2362161HRz
    public final void onVideoRelease(EPVideoStateInquirer videoStateInquirer, String str) throws JSONException {
        Intrinsics.checkNotNullParameter(videoStateInquirer, "videoStateInquirer");
        C844670Wy6 c844670Wy6 = this.a;
        if (c844670Wy6 != null) {
            c844670Wy6.LIZIZ();
        }
    }

    @Override // X.InterfaceC2362161HRz
    public final void onSeekEnd(EPVideoStateInquirer videoStateInquirer, boolean z, long j) {
        Intrinsics.checkNotNullParameter(videoStateInquirer, "videoStateInquirer");
        C844670Wy6 c844670Wy6 = this.a;
        if (c844670Wy6 != null) {
            c844670Wy6.LJJ = false;
        }
    }

    @Override // X.InterfaceC2362161HRz
    public final void onSeepedChange(EPVideoStateInquirer videoStateInquirer, float f, float f2) {
        Intrinsics.checkNotNullParameter(videoStateInquirer, "videoStateInquirer");
        C844670Wy6 c844670Wy6 = this.a;
        if (c844670Wy6 != null) {
            c844670Wy6.LJIL = f2;
        }
    }

    @Override // X.InterfaceC2362161HRz
    public final void onBuffering(EPVideoStateInquirer videoStateInquirer, String str, boolean z) {
        Intrinsics.checkNotNullParameter(videoStateInquirer, "videoStateInquirer");
        C844670Wy6 c844670Wy6 = this.a;
        if (c844670Wy6 != null) {
            if (z) {
                c844670Wy6.LJIJ++;
                c844670Wy6.LJJI = System.currentTimeMillis();
                if (c844670Wy6.LJJ) {
                    c844670Wy6.LJIJJ++;
                    return;
                }
                return;
            }
            int iCurrentTimeMillis = (int) (System.currentTimeMillis() - c844670Wy6.LJJI);
            c844670Wy6.LJIJI += iCurrentTimeMillis;
            c844670Wy6.LJJI = 0L;
            c844670Wy6.LJIJJLI += iCurrentTimeMillis;
        }
    }

    @Override // X.InterfaceC2362161HRz
    public final void onVideoRenderStart(InterfaceC842820Wv7 stateInquirer, String str, FirstFrameEvent event) {
        int i;
        Intrinsics.checkNotNullParameter(stateInquirer, "stateInquirer");
        Intrinsics.checkNotNullParameter(event, "event");
        C844740WyD.LIZIZ(stateInquirer, event);
        C844670Wy6 c844670Wy6 = this.a;
        if (c844670Wy6 != null) {
            C2362151HRy c2362151HRy = ((EPVideoStateInquirer) stateInquirer).LIZLLL;
            if (c2362151HRy != null) {
                i = c2362151HRy.LJIIJJI;
            } else {
                i = 0;
            }
            c844670Wy6.LJIIZILJ = i;
            c844670Wy6.LJFF();
        }
        C844670Wy6 c844670Wy62 = this.a;
        if (c844670Wy62 != null) {
            c844670Wy62.LIZLLL();
        }
    }

    @Override // X.InterfaceC2362161HRz
    public final void onPlayStateChange(EPVideoStateInquirer ePVideoStateInquirer, String str, EPPlayerState ePPlayerState, EPPlayerState ePPlayerState2) {
        C844740WyD.LIZ(ePVideoStateInquirer, ePPlayerState, ePPlayerState2);
    }

    @Override // X.InterfaceC2362161HRz
    public final void onBufferedPercent(EPVideoStateInquirer videoStateInquirer, String str, long j, int i) {
        Intrinsics.checkNotNullParameter(videoStateInquirer, "videoStateInquirer");
    }

    @Override // X.InterfaceC2362161HRz
    public final void onProgressUpdate(EPVideoStateInquirer videoStateInquirer, String str, long j, long j2) {
        Intrinsics.checkNotNullParameter(videoStateInquirer, "videoStateInquirer");
    }

    @Override // X.InterfaceC2362161HRz
    public final void onVideoError(EPVideoStateInquirer videoStateInquirer, String str, Integer num, String str2) {
        Intrinsics.checkNotNullParameter(videoStateInquirer, "videoStateInquirer");
    }

    @Override // X.InterfaceC2362161HRz
    public final void onVideoSizeChange(EPVideoStateInquirer videoStateInquirer, String str, int i, int i2) {
        Intrinsics.checkNotNullParameter(videoStateInquirer, "videoStateInquirer");
    }

    @Override // X.InterfaceC2362161HRz
    public final void onVideoBitrateChanged(EPVideoStateInquirer videoStateInquirer, String str, IEPVideoResolution iEPVideoResolution, int i) {
        C844670Wy6 c844670Wy6;
        Intrinsics.checkNotNullParameter(videoStateInquirer, "videoStateInquirer");
        if (iEPVideoResolution != null && (c844670Wy6 = this.a) != null) {
            String string = iEPVideoResolution.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            c844670Wy6.LJIILLIIL = string;
        }
    }

    @Override // X.InterfaceC2362161HRz
    public final void onFullScreenChange(EPVideoStateInquirer videoStateInquirer, boolean z, int i, boolean z2, boolean z3) {
        Intrinsics.checkNotNullParameter(videoStateInquirer, "videoStateInquirer");
    }

    @Override // X.InterfaceC2362161HRz
    public final boolean onInterceptFullScreenChange(EPVideoStateInquirer videoStateInquirer, boolean z, int i, boolean z2, boolean z3) {
        Intrinsics.checkNotNullParameter(videoStateInquirer, "videoStateInquirer");
        return false;
    }

    @Override // X.InterfaceC2362161HRz
    public final void onPreFullScreenChange(EPVideoStateInquirer videoStateInquirer, boolean z, int i, boolean z2, boolean z3) {
        Intrinsics.checkNotNullParameter(videoStateInquirer, "videoStateInquirer");
    }
}
