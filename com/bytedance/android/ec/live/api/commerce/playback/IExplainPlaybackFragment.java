package com.bytedance.android.ec.live.api.commerce.playback;

import android.view.Surface;
import android.view.TextureView;
import androidx.fragment.app.Fragment;

/* loaded from: classes18.dex */
public interface IExplainPlaybackFragment {
    Surface getSurface();

    TextureView getVideoView();

    void onHolderPause();

    void onHolderResume();

    void onPageSelected();

    void onProgressChange(float f);

    void onViewHolderUnSelected();

    void resumeVideoPlayback();

    Fragment self();
}
