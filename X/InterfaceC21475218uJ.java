package X;

import com.ss.android.excitingvideo.model.VideoPlayModel;
import com.ss.android.excitingvideo.video.VideoStatusListener;

/* renamed from: X.18uJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public interface InterfaceC21475218uJ {
    int getCurrentPosition();

    int getDuration();

    int getPlayCount();

    boolean isVideoComplete();

    boolean isVideoPause();

    boolean isVideoPlaying();

    void pause();

    void play(VideoPlayModel videoPlayModel, boolean z);

    void preload(VideoPlayModel videoPlayModel, boolean z);

    void release();

    void resume();

    void setMute(boolean z);

    void setPlayStatus(String str);

    void setSpeed(float f);

    void setVideoStatusListener(VideoStatusListener videoStatusListener);
}
