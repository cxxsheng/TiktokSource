package X;

import com.bytedance.android.livesdk.chatroom.replay_api.model.IReplayPreLoadRequest;
import com.bytedance.android.livesdk.chatroom.replay_api.model.ReplayVideoPositionInfo;
import com.bytedance.android.livesdk.chatroom.vs_base.base.api.ReplayVideoInfoApi;
import com.bytedance.android.livesdkapi.depend.model.live.episode.Episode;
import io.reactivex.Observable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1FBt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public abstract class AbstractC2306981FBt<T extends IReplayPreLoadRequest> {
    public final InterfaceC2306961FBr LIZ;

    public abstract boolean LIZ(T t2);

    public abstract Observable<ReplayVideoInfoApi.EpisodeInfoResponseData> LIZIZ(T t2);

    public abstract ReplayVideoPositionInfo LIZJ(C2307041FBz c2307041FBz, Episode episode);

    public void LIZLLL(T request, Episode episode) {
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(episode, "episode");
    }

    public AbstractC2306981FBt(InterfaceC2306961FBr preloadCallback) {
        Intrinsics.checkNotNullParameter(preloadCallback, "preloadCallback");
        this.LIZ = preloadCallback;
    }
}
