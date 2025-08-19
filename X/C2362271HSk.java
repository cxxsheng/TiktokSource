package X;

import com.bytedance.common.utility.NetworkUtils;
import com.ss.ttvideoengine.Resolution;
import com.ss.ttvideoengine.model.VideoInfo;
import com.ss.ttvideoengine.model.VideoModel;
import com.ss.ttvideoengine.model.VideoRef;

/* renamed from: X.1HSk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2362271HSk implements InterfaceC2362341HSr {
    @Override // X.InterfaceC2362341HSr
    public final boolean interceptPlay(NetworkUtils.NetworkType networkType) {
        return false;
    }

    @Override // X.InterfaceC2362341HSr
    public final boolean interceptPlayWhenVideoInfoReady(VideoRef videoRef) {
        return false;
    }

    @Override // X.InterfaceC2362341HSr
    public final VideoInfo selectVideoInfoToPlay(VideoModel videoModel) {
        return null;
    }

    @Override // X.InterfaceC2362341HSr
    public final VideoInfo selectVideoInfoToPlay(VideoRef videoRef) {
        return C0IPA.LIZJ(videoRef).get(Resolution.Standard.getIndex());
    }
}
