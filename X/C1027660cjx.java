package X;

import android.view.View;
import androidx.fragment.app.Fragment;
import com.bytedance.android.ec.live.api.commerce.playback.IExplainPlaybackFragment;

/* renamed from: X.0cjx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1027660cjx implements InterfaceC927830a8w {
    public IExplainPlaybackFragment LIZ;

    @Override // X.InterfaceC927830a8w
    public final void onHolderPause() {
        IExplainPlaybackFragment iExplainPlaybackFragment = this.LIZ;
        if (iExplainPlaybackFragment != null) {
            iExplainPlaybackFragment.onHolderPause();
        }
    }

    @Override // X.InterfaceC927830a8w
    public final void onHolderResume() {
        IExplainPlaybackFragment iExplainPlaybackFragment = this.LIZ;
        if (iExplainPlaybackFragment != null) {
            iExplainPlaybackFragment.onHolderResume();
        }
    }

    @Override // X.InterfaceC927830a8w
    public final void onPageSelected() {
        IExplainPlaybackFragment iExplainPlaybackFragment = this.LIZ;
        if (iExplainPlaybackFragment != null) {
            iExplainPlaybackFragment.onPageSelected();
        }
    }

    @Override // X.InterfaceC927830a8w
    public final void onViewHolderUnSelected() {
        IExplainPlaybackFragment iExplainPlaybackFragment = this.LIZ;
        if (iExplainPlaybackFragment != null) {
            iExplainPlaybackFragment.onViewHolderUnSelected();
        }
    }

    @Override // X.InterfaceC927830a8w
    public final void resumeVideoPlayback() {
        IExplainPlaybackFragment iExplainPlaybackFragment = this.LIZ;
        if (iExplainPlaybackFragment != null) {
            iExplainPlaybackFragment.resumeVideoPlayback();
        }
    }

    @Override // X.InterfaceC927830a8w
    public final View getVideoView() {
        IExplainPlaybackFragment iExplainPlaybackFragment = this.LIZ;
        if (iExplainPlaybackFragment != null) {
            return iExplainPlaybackFragment.getVideoView();
        }
        return null;
    }

    @Override // X.InterfaceC927830a8w
    public final Fragment self() {
        IExplainPlaybackFragment iExplainPlaybackFragment = this.LIZ;
        if (iExplainPlaybackFragment != null) {
            return iExplainPlaybackFragment.self();
        }
        return null;
    }

    @Override // X.InterfaceC927830a8w
    public final void onProgressChange(float f) {
        IExplainPlaybackFragment iExplainPlaybackFragment = this.LIZ;
        if (iExplainPlaybackFragment != null) {
            iExplainPlaybackFragment.onProgressChange(f);
        }
    }
}
