package X;

import com.ss.ttvideoengine.Resolution;
import com.ss.ttvideoengine.VideoEngineInfos;
import com.ss.ttvideoengine.model.VideoModel;
import com.ss.ttvideoengine.utils.Error;

/* renamed from: X.1HSR, reason: invalid class name */
/* loaded from: classes48.dex */
public interface C1HSR {
    C2362261HSj buildVideoSourceInfo();

    void configPrepareToPlay();

    void doEnginePlay();

    void doPrepare();

    C1HSW generateEngineParam(boolean z);

    C469670INe getVideoInfoBean();

    C2362261HSj getVideoSourceInfo();

    int getVideoViewType();

    void initVideoEngine();

    boolean prepareCalledPlayNotCalled();

    void responseBufferingUpdate(int i);

    void responseCompleted();

    void responseEngineInitPlay();

    void responseError(Error error);

    boolean responseFetchedVideoModel(VideoModel videoModel);

    void responseLoadStateChanged(int i);

    void responseOnVideoPause();

    void responseOnVideoPlay();

    void responsePlaybackStateChanged(int i);

    void responsePrepare();

    void responsePrepared();

    void responseRenderStart();

    void responseSeekComplete(boolean z);

    void responseStreamChanged(int i);

    void responseVideoEngineInfos(VideoEngineInfos videoEngineInfos);

    void responseVideoSizeChanged(int i, int i2);

    void responseVideoStatusException(int i);

    void responseVideoStreamBitrateChanged(Resolution resolution, int i);
}
