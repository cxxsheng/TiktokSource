package X;

import android.content.Context;
import android.graphics.Bitmap;
import android.util.SparseArray;
import com.ss.android.videoshop.api.IVideoContext;
import com.ss.android.videoshop.api.VideoStateInquirer;
import com.ss.ttm.player.PlaybackParams;
import com.ss.ttvideoengine.Resolution;
import com.ss.ttvideoengine.TTVideoEngine;
import com.ss.ttvideoengine.VideoEngineInfos;
import com.ss.ttvideoengine.model.VideoInfo;
import com.ss.ttvideoengine.model.VideoModel;
import java.util.List;

/* renamed from: X.1HSL, reason: invalid class name */
/* loaded from: classes48.dex */
public final class C1HSL implements VideoStateInquirer {
    public final C1HSJ LIZ;
    public final IVideoContext LIZIZ;

    @Override // com.ss.android.videoshop.api.VideoStateInquirer
    public final IVideoContext getVideoContext() {
        return this.LIZIZ;
    }

    @Override // com.ss.android.videoshop.api.VideoStateInquirer
    public final List<VideoInfo> getAllVideoInfoList() {
        C1HSJ c1hsj = this.LIZ;
        if (c1hsj != null) {
            return c1hsj.getAllVideoInfoList();
        }
        return null;
    }

    @Override // com.ss.android.videoshop.api.VideoStateInquirer
    public final Resolution getAutoResolution() {
        C1HSJ c1hsj = this.LIZ;
        if (c1hsj != null) {
            return c1hsj.getAutoResolution();
        }
        return null;
    }

    @Override // com.ss.android.videoshop.api.VideoStateInquirer
    public final Context getContext() {
        IVideoContext iVideoContext = this.LIZIZ;
        if (iVideoContext != null) {
            return iVideoContext.getContext();
        }
        return null;
    }

    @Override // com.ss.android.videoshop.api.VideoStateInquirer
    public final int getCurrentPosition() {
        C1HSJ c1hsj = this.LIZ;
        if (c1hsj != null) {
            return c1hsj.getCurrentPosition();
        }
        return 0;
    }

    @Override // com.ss.android.videoshop.api.VideoStateInquirer
    public final String getCurrentQualityDesc() {
        C1HSJ c1hsj = this.LIZ;
        if (c1hsj != null) {
            return c1hsj.getCurrentQualityDesc();
        }
        return "";
    }

    @Override // com.ss.android.videoshop.api.VideoStateInquirer
    public final VideoInfo getCurrentVideoInfo() {
        C1HSJ c1hsj = this.LIZ;
        if (c1hsj != null) {
            return c1hsj.getCurrentVideoInfo();
        }
        return null;
    }

    @Override // com.ss.android.videoshop.api.VideoStateInquirer
    public final int getDuration() {
        C1HSJ c1hsj = this.LIZ;
        if (c1hsj != null) {
            return c1hsj.getDuration();
        }
        return 0;
    }

    @Override // com.ss.android.videoshop.api.VideoStateInquirer
    public final int getEarDurationForLastLoop() {
        C1HSJ c1hsj = this.LIZ;
        if (c1hsj != null) {
            return c1hsj.getEarDurationForLastLoop();
        }
        return 0;
    }

    @Override // com.ss.android.videoshop.api.VideoStateInquirer
    public final float getMaxVolume() {
        C1HSJ c1hsj = this.LIZ;
        if (c1hsj != null) {
            return c1hsj.getMaxVolume();
        }
        return 0.0f;
    }

    @Override // com.ss.android.videoshop.api.VideoStateInquirer
    public final int getPlayStartType() {
        C1HSJ c1hsj = this.LIZ;
        if (c1hsj != null) {
            return c1hsj.getPlayStartType();
        }
        return 1;
    }

    @Override // com.ss.android.videoshop.api.VideoStateInquirer
    public final PlaybackParams getPlaybackParams() {
        C1HSJ c1hsj = this.LIZ;
        if (c1hsj != null) {
            return c1hsj.getPlaybackParams();
        }
        return null;
    }

    @Override // com.ss.android.videoshop.api.VideoStateInquirer
    public final Resolution getResolution() {
        C1HSJ c1hsj = this.LIZ;
        if (c1hsj != null) {
            return c1hsj.getResolution();
        }
        return null;
    }

    @Override // com.ss.android.videoshop.api.VideoStateInquirer
    public final int getResolutionCount() {
        C1HSJ c1hsj = this.LIZ;
        if (c1hsj != null) {
            return c1hsj.getResolutionCount();
        }
        return 0;
    }

    @Override // com.ss.android.videoshop.api.VideoStateInquirer
    public final long getStartPlayPosition() {
        C1HSJ c1hsj = this.LIZ;
        if (c1hsj != null) {
            return c1hsj.getStartPlayPosition();
        }
        return 0L;
    }

    @Override // com.ss.android.videoshop.api.VideoStateInquirer
    public final TTVideoEngine getVideoEngine() {
        C1HSJ c1hsj = this.LIZ;
        if (c1hsj != null) {
            return c1hsj.getVideoEngine();
        }
        return null;
    }

    @Override // com.ss.android.videoshop.api.VideoStateInquirer
    public final SparseArray<VideoInfo> getVideoInfos() {
        C1HSJ c1hsj = this.LIZ;
        if (c1hsj != null) {
            return c1hsj.getVideoInfos();
        }
        return null;
    }

    @Override // com.ss.android.videoshop.api.VideoStateInquirer
    public final VideoModel getVideoModel() {
        C1HSJ c1hsj = this.LIZ;
        if (c1hsj != null) {
            return c1hsj.getVideoModel();
        }
        return null;
    }

    @Override // com.ss.android.videoshop.api.VideoStateInquirer
    public final float getVolume() {
        C1HSJ c1hsj = this.LIZ;
        if (c1hsj != null) {
            return c1hsj.getVolume();
        }
        return 0.0f;
    }

    @Override // com.ss.android.videoshop.api.VideoStateInquirer
    public final int getWatchedDuration() {
        C1HSJ c1hsj = this.LIZ;
        if (c1hsj != null) {
            return c1hsj.getWatchedDuration();
        }
        return 0;
    }

    @Override // com.ss.android.videoshop.api.VideoStateInquirer
    public final int getWatchedDurationForLastLoop() {
        C1HSJ c1hsj = this.LIZ;
        if (c1hsj != null) {
            return c1hsj.getWatchedDurationForLastLoop();
        }
        return 0;
    }

    @Override // com.ss.android.videoshop.api.VideoStateInquirer
    public final boolean isCurrentAutoQuality() {
        C1HSJ c1hsj = this.LIZ;
        if (c1hsj != null) {
            return c1hsj.isCurrentAutoQuality();
        }
        return false;
    }

    @Override // com.ss.android.videoshop.api.VideoStateInquirer
    public final boolean isDashSource() {
        C1HSJ c1hsj = this.LIZ;
        if (c1hsj != null && c1hsj.isDashSource()) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.videoshop.api.VideoStateInquirer
    public final boolean isEnteringFullScreen() {
        IVideoContext iVideoContext = this.LIZIZ;
        if (iVideoContext != null && iVideoContext.isEnteringFullScreen()) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.videoshop.api.VideoStateInquirer
    public final boolean isError() {
        C1HSJ c1hsj = this.LIZ;
        if (c1hsj != null && c1hsj.isError()) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.videoshop.api.VideoStateInquirer
    public final boolean isExitingFullScreen() {
        IVideoContext iVideoContext = this.LIZIZ;
        if (iVideoContext != null && iVideoContext.isExitingFullScreen()) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.videoshop.api.VideoStateInquirer
    public final boolean isFullScreen() {
        IVideoContext iVideoContext = this.LIZIZ;
        if (iVideoContext != null && iVideoContext.isFullScreen()) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.videoshop.api.VideoStateInquirer
    public final boolean isFullScreening() {
        IVideoContext iVideoContext = this.LIZIZ;
        if (iVideoContext != null && iVideoContext.isFullScreening()) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.videoshop.api.VideoStateInquirer
    public final boolean isHalfScreen() {
        IVideoContext iVideoContext = this.LIZIZ;
        if (iVideoContext != null && iVideoContext.isHalfScreen()) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.videoshop.api.VideoStateInquirer
    public final boolean isLoading() {
        C1HSJ c1hsj = this.LIZ;
        if (c1hsj != null && c1hsj.isLoading()) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.videoshop.api.VideoStateInquirer
    public final boolean isLoop() {
        C1HSJ c1hsj = this.LIZ;
        if (c1hsj != null && c1hsj.isLoop()) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.videoshop.api.VideoStateInquirer
    public final boolean isOpenSR() {
        C1HSJ c1hsj = this.LIZ;
        if (c1hsj != null) {
            return c1hsj.isPlayUsedSR();
        }
        return false;
    }

    @Override // com.ss.android.videoshop.api.VideoStateInquirer
    public final boolean isPaused() {
        C1HSJ c1hsj = this.LIZ;
        if (c1hsj != null && c1hsj.isPaused()) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.videoshop.api.VideoStateInquirer
    public final boolean isPlayed() {
        C1HSJ c1hsj = this.LIZ;
        if (c1hsj != null && c1hsj.isPlayed()) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.videoshop.api.VideoStateInquirer
    public final boolean isPlaying() {
        C1HSJ c1hsj = this.LIZ;
        if (c1hsj != null && c1hsj.isPlaying()) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.videoshop.api.VideoStateInquirer
    public final boolean isPrepared() {
        C1HSJ c1hsj = this.LIZ;
        if (c1hsj != null && c1hsj.isPrepared()) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.videoshop.api.VideoStateInquirer
    public final boolean isReleaseEngineEnabled() {
        C1HSJ c1hsj = this.LIZ;
        if (c1hsj != null) {
            return c1hsj.isReleaseEngineEnabled();
        }
        return false;
    }

    @Override // com.ss.android.videoshop.api.VideoStateInquirer
    public final boolean isReleased() {
        C1HSJ c1hsj = this.LIZ;
        if (c1hsj != null && c1hsj.isReleased()) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.videoshop.api.VideoStateInquirer
    public final boolean isRenderStarted() {
        C1HSJ c1hsj = this.LIZ;
        if (c1hsj != null && c1hsj.isRenderStarted()) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.videoshop.api.VideoStateInquirer
    public final boolean isShouldPlay() {
        C1HSJ c1hsj = this.LIZ;
        if (c1hsj != null && c1hsj.isShouldPlay()) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.videoshop.api.VideoStateInquirer
    public final boolean isStarted() {
        C1HSJ c1hsj = this.LIZ;
        if (c1hsj != null && c1hsj.isStarted()) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.videoshop.api.VideoStateInquirer
    public final boolean isSupportRealAbr() {
        C1HSJ c1hsj = this.LIZ;
        if (c1hsj != null && c1hsj.isSupportRealAbr()) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.videoshop.api.VideoStateInquirer
    public final boolean isSystemPlayer() {
        C1HSJ c1hsj = this.LIZ;
        if (c1hsj != null && c1hsj.isSystemPlayer()) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.videoshop.api.VideoStateInquirer
    public final boolean isUseSurfaceView() {
        C1HSJ c1hsj = this.LIZ;
        if (c1hsj != null) {
            return c1hsj.isUseSurfaceView();
        }
        return false;
    }

    @Override // com.ss.android.videoshop.api.VideoStateInquirer
    public final boolean isVideoPlayCompleted() {
        C1HSJ c1hsj = this.LIZ;
        if (c1hsj != null && c1hsj.isVideoPlayCompleted()) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.videoshop.api.VideoStateInquirer
    public final List<String> supportedQualityInfoList() {
        C1HSJ c1hsj = this.LIZ;
        if (c1hsj != null && c1hsj.supportedQualityInfos() != null) {
            return this.LIZ.supportedQualityInfos();
        }
        return null;
    }

    @Override // com.ss.android.videoshop.api.VideoStateInquirer
    public final Object getEngineLongOptionValue(int i) {
        C1HSJ c1hsj = this.LIZ;
        if (c1hsj != null) {
            return c1hsj.getEngineLongOptionValue(i);
        }
        return null;
    }

    @Override // com.ss.android.videoshop.api.VideoStateInquirer
    public final Resolution getTargetResolutionByQuality(String str) {
        C1HSJ c1hsj = this.LIZ;
        if (c1hsj != null) {
            return c1hsj.getTargetResolutionByQuality(str);
        }
        return null;
    }

    @Override // com.ss.android.videoshop.api.VideoStateInquirer
    public final VideoEngineInfos getVideoEngineInfos(String str) {
        C1HSJ c1hsj = this.LIZ;
        if (c1hsj != null) {
            return c1hsj.getVideoEngineInfos(str);
        }
        return null;
    }

    @Override // com.ss.android.videoshop.api.VideoStateInquirer
    public final int getCurrentPosition(boolean z) {
        C1HSJ c1hsj = this.LIZ;
        if (c1hsj != null) {
            return c1hsj.getCurrentPosition(z);
        }
        return 0;
    }

    public C1HSL(C1HSJ c1hsj, IVideoContext iVideoContext) {
        this.LIZ = c1hsj;
        this.LIZIZ = iVideoContext;
    }

    @Override // com.ss.android.videoshop.api.VideoStateInquirer
    public final Bitmap getBitmap(int i, int i2) {
        IVideoContext iVideoContext = this.LIZIZ;
        if (iVideoContext != null) {
            return iVideoContext.getVideoFrame(i, i2);
        }
        return null;
    }

    @Override // com.ss.android.videoshop.api.VideoStateInquirer
    public final void getBitmap(C1HTI c1hti, int i, int i2) {
        IVideoContext iVideoContext = this.LIZIZ;
        if (iVideoContext != null) {
            iVideoContext.getVideoFrame(c1hti, i, i2);
        } else {
            c1hti.LIZ(null);
        }
    }

    @Override // com.ss.android.videoshop.api.VideoStateInquirer
    public final Bitmap getBitmapMax(int i, int i2, boolean z) {
        IVideoContext iVideoContext = this.LIZIZ;
        if (iVideoContext != null) {
            return iVideoContext.getVideoFrameMax(i, i2, z);
        }
        return null;
    }

    @Override // com.ss.android.videoshop.api.VideoStateInquirer
    public final void getBitmapMax(C1HTI c1hti, int i, int i2, boolean z) {
        IVideoContext iVideoContext = this.LIZIZ;
        if (iVideoContext != null) {
            iVideoContext.getVideoFrameMax(c1hti, i, i2, z);
        } else {
            c1hti.LIZ(null);
        }
    }
}
