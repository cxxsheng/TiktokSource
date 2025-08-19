package com.bytedance.android.livesdk.chatroom.replay.enter.preload;

import X.AbstractC2306981FBt;
import X.AnonymousClass0701;
import X.C2307041FBz;
import X.C651402Zh;
import X.InterfaceC2306961FBr;
import Y.AFunctionS481S0100000_50;
import com.bytedance.android.livesdk.chatroom.replay_api.model.IReplayPreLoadRequest;
import com.bytedance.android.livesdk.chatroom.replay_api.model.ReplayVideoPositionInfo;
import com.bytedance.android.livesdk.chatroom.replay_api.utils.UidPreloadRequest;
import com.bytedance.android.livesdk.chatroom.vs_base.base.api.ReplayVideoInfoApi;
import com.bytedance.android.livesdkapi.depend.model.live.episode.Episode;
import io.reactivex.Observable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.AFLambdaS320S0000000_22;
import kotlin.jvm.internal.ALambdaS889S0100000_5;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public final class ReplayUidRequestHandler extends AbstractC2306981FBt<UidPreloadRequest> {
    public final Lazy LIZIZ;

    @Override // X.AbstractC2306981FBt
    public final boolean LIZ(IReplayPreLoadRequest request) {
        Intrinsics.checkNotNullParameter(request, "request");
        return true;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ReplayUidRequestHandler(InterfaceC2306961FBr preloadCallback) {
        super(preloadCallback);
        Intrinsics.checkNotNullParameter(preloadCallback, "preloadCallback");
        this.LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(434));
    }

    @Override // X.AbstractC2306981FBt
    public final Observable LIZIZ(IReplayPreLoadRequest iReplayPreLoadRequest) {
        Episode episode;
        boolean zLIZ;
        UidPreloadRequest request = (UidPreloadRequest) iReplayPreLoadRequest;
        Intrinsics.checkNotNullParameter(request, "request");
        request.getClass();
        Intrinsics.checkNotNullParameter(null, "userId");
        Pair pair = (Pair) ((C651402Zh) this.LIZIZ.getValue()).get(null);
        if (System.currentTimeMillis() - ((Number) pair.getSecond()).longValue() < 180000) {
            episode = (Episode) pair.getFirst();
        } else {
            episode = null;
        }
        if (episode != null && request.getConfig().LIZ) {
            zLIZ = this.LIZ.LIZ(episode.getId());
        } else if (episode != null) {
            zLIZ = true;
        } else {
            zLIZ = false;
        }
        if (zLIZ) {
            return null;
        }
        if (request.getConfig().LIZ && episode != null) {
            ReplayVideoInfoApi.EpisodeInfoResponseData episodeInfoResponseData = new ReplayVideoInfoApi.EpisodeInfoResponseData();
            episodeInfoResponseData.c = CollectionsKt__CollectionsKt.mutableListOf(episode);
            return Observable.just(episodeInfoResponseData);
        }
        return ((ReplayVideoInfoApi) AnonymousClass0701.LJIILIIL().getService(ReplayVideoInfoApi.class)).preQueryVSRoomData(null, null).map(new AFunctionS481S0100000_50(new ALambdaS889S0100000_5(request, 94), 0));
    }

    @Override // X.AbstractC2306981FBt
    public final ReplayVideoPositionInfo LIZJ(C2307041FBz request, Episode episode) {
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(episode, "episode");
        request.getClass();
        return null;
    }

    @Override // X.AbstractC2306981FBt
    public final void LIZLLL(IReplayPreLoadRequest request, Episode episode) {
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(episode, "episode");
        super.LIZLLL(request, episode);
        ((C651402Zh) this.LIZIZ.getValue()).put(null, new Pair(episode, Long.valueOf(System.currentTimeMillis())));
    }
}
