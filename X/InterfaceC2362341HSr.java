package X;

import com.bytedance.common.utility.NetworkUtils;
import com.ss.ttvideoengine.model.VideoInfo;
import com.ss.ttvideoengine.model.VideoModel;
import com.ss.ttvideoengine.model.VideoRef;

/* renamed from: X.1HSr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public interface InterfaceC2362341HSr {
    boolean interceptPlay(NetworkUtils.NetworkType networkType);

    boolean interceptPlayWhenVideoInfoReady(VideoRef videoRef);

    VideoInfo selectVideoInfoToPlay(VideoModel videoModel);

    VideoInfo selectVideoInfoToPlay(VideoRef videoRef);
}
