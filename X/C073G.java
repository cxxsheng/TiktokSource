package X;

import com.bytedance.common.utility.NetworkUtils;
import com.ss.ttvideoengine.Resolution;
import com.ss.ttvideoengine.TTVideoEngine;
import com.ss.ttvideoengine.model.VideoInfo;
import com.ss.ttvideoengine.model.VideoModel;
import com.ss.ttvideoengine.model.VideoRef;
import java.util.Map;

/* renamed from: X.073G, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C073G implements InterfaceC2362341HSr {
    public Resolution a;
    public int b;
    public int c;
    public boolean d = true;

    @Override // X.InterfaceC2362341HSr
    public final boolean interceptPlay(NetworkUtils.NetworkType networkType) {
        return false;
    }

    @Override // X.InterfaceC2362341HSr
    public final boolean interceptPlayWhenVideoInfoReady(VideoRef videoRef) {
        return false;
    }

    @Override // X.InterfaceC2362341HSr
    public final VideoInfo selectVideoInfoToPlay(VideoRef videoRef) {
        return null;
    }

    @Override // X.InterfaceC2362341HSr
    public final VideoInfo selectVideoInfoToPlay(VideoModel videoModel) {
        if (videoModel == null) {
            return null;
        }
        VideoInfo videoInfo = videoModel.getVideoInfo(this.a, (Map<Integer, String>) null);
        if (videoInfo == null) {
            return videoModel.getVideoInfo(TTVideoEngine.findDefaultResolution(videoModel, this.a), (Map<Integer, String>) null);
        }
        return videoInfo;
    }
}
