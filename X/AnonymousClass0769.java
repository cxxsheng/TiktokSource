package X;

import Y.AFunctionS481S0100000_50;
import android.os.Looper;
import com.GlobalProxyLancet;
import com.bytedance.android.live.broadcastgame.api.model.InteractEntranceCell;
import com.bytedance.android.livesdk.chatroom.replay.enter.preload.BasePreLoadExecutor;
import com.bytedance.android.livesdk.chatroom.replay.enter.preload.ReplayUidRequestHandler;
import com.bytedance.android.livesdk.chatroom.replay_api.model.IReplayPreLoadRequest;
import com.bytedance.android.livesdk.chatroom.replay_api.model.ReplayCacheConfig;
import com.bytedance.android.livesdk.chatroom.replay_api.model.ReplayVideoPositionInfo;
import com.bytedance.android.livesdk.chatroom.replay_api.utils.EpisodeIdListPreloadRequest;
import com.bytedance.android.livesdk.chatroom.replay_api.utils.EpisodeIdPreloadRequest;
import com.bytedance.android.livesdk.chatroom.replay_api.utils.UidPreloadRequest;
import com.bytedance.android.livesdk.chatroom.vs_base.base.api.ReplayVideoInfoApi;
import com.bytedance.android.livesdkapi.depend.model.live.episode.Episode;
import com.xiaomi.mipush.sdk.Constants;
import io.reactivex.Observable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS357S0000000_5;
import kotlin.jvm.internal.ALambdaS889S0100000_5;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0769, reason: invalid class name */
/* loaded from: classes34.dex */
public final class AnonymousClass0769 implements C073D, InterfaceC2306961FBr {
    public static final AnonymousClass0769 LIZ = new AnonymousClass0769();
    public static final C651402Zh<Long, Pair<Episode, Long>> LIZIZ = new C651402Zh<>(30);
    public static final C651402Zh<Long, Boolean> LIZJ = new C651402Zh<>(30);
    public static final Map<Class<? extends IReplayPreLoadRequest>, AbstractC2306981FBt<? extends C2307041FBz>> LIZLLL = new LinkedHashMap();
    public static final Map<Integer, ReplayCacheConfig> LJ;

    /* JADX WARN: Type inference failed for: r0v0, types: [X.1FBs] */
    @Override // X.C073D
    public final C2306971FBs LJI() {
        return new BasePreLoadExecutor(this) { // from class: X.1FBs
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Type inference failed for: r0v1, types: [X.0AYy] */
            {
                super(this, new InterfaceC2306941FBp() { // from class: X.0AYy
                    public final List<Episode> LIZ = new ArrayList();
                    public final List<Long> LIZIZ = new ArrayList();

                    @Override // X.InterfaceC2306941FBp
                    public final Episode LIZIZ() {
                        return (Episode) CollectionsKt___CollectionsKt.firstOrNull((List) this.LIZ);
                    }

                    @Override // X.InterfaceC2306941FBp
                    public final void clear() {
                        ((ArrayList) this.LIZIZ).clear();
                        ((ArrayList) this.LIZ).clear();
                    }

                    @Override // X.InterfaceC2306941FBp
                    public final void LIZ(long j) {
                        if (!((ArrayList) this.LIZIZ).contains(Long.valueOf(j))) {
                            return;
                        }
                        Iterator it = ((ArrayList) this.LIZ).iterator();
                        while (it.hasNext()) {
                            if (((Episode) it.next()).getId() == j) {
                                it.remove();
                            }
                        }
                        ((ArrayList) this.LIZIZ).remove(Long.valueOf(j));
                    }

                    @Override // X.InterfaceC2306941FBp
                    public final void LIZJ(List<? extends Episode> episodes) {
                        Intrinsics.checkNotNullParameter(episodes, "episodes");
                        for (Episode episode : episodes) {
                            if (!((ArrayList) this.LIZIZ).contains(Long.valueOf(episode.getId()))) {
                                ((ArrayList) this.LIZ).add(episode);
                                ((ArrayList) this.LIZIZ).add(Long.valueOf(episode.getId()));
                            }
                        }
                    }
                });
                Intrinsics.checkNotNullParameter(this, "preLoadCallback");
            }

            /* JADX WARN: Removed duplicated region for block: B:8:0x001b  */
            @Override // com.bytedance.android.livesdk.chatroom.replay.enter.preload.BasePreLoadExecutor
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final boolean LIZ(long r3) {
                /*
                    r2 = this;
                    java.util.HashMap<java.lang.Long, X.1FBu> r1 = r2.LJIIIIZZ
                    java.lang.Long r0 = java.lang.Long.valueOf(r3)
                    boolean r0 = r1.containsKey(r0)
                    if (r0 != 0) goto L1b
                    java.util.HashMap<java.lang.Long, X.1FBu> r0 = r2.LJIIIIZZ
                    int r0 = r0.size()
                    r1 = 1
                    if (r0 >= r1) goto L1b
                L15:
                    java.util.HashMap<java.lang.Long, X.1FBu> r0 = r2.LJIIIIZZ
                    r0.size()
                    return r1
                L1b:
                    r1 = 0
                    goto L15
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C2306971FBs.LIZ(long):boolean");
            }
        };
    }

    static {
        ReplayCacheConfig replayCacheConfig = ReplayCacheConfig.DISABLE;
        ReplayCacheConfig replayCacheConfig2 = ReplayCacheConfig.ONLY_CACHE_API;
        ReplayCacheConfig replayCacheConfig3 = ReplayCacheConfig.CACHE_API_AND_VIDEO;
        LJ = MapsKt__MapsKt.mutableMapOf(TuplesKt.to(Integer.valueOf(replayCacheConfig.getValue()), replayCacheConfig), TuplesKt.to(Integer.valueOf(replayCacheConfig2.getValue()), replayCacheConfig2), TuplesKt.to(Integer.valueOf(replayCacheConfig3.getValue()), replayCacheConfig3));
    }

    @Override // X.C073D
    public final String LIZJ(long j) {
        Episode episodeLIZIZ = LIZIZ(j);
        if (episodeLIZIZ != null) {
            return episodeLIZIZ.getPlayVideoModel();
        }
        return null;
    }

    @Override // X.C073D, X.InterfaceC2306961FBr
    public final boolean LIZ(long j) {
        Boolean bool = LIZJ.get(Long.valueOf(j));
        if (bool != null) {
            bool.booleanValue();
            if (LIZ.LIZJ(j) != null) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // X.C073D, X.InterfaceC2306961FBr
    public final Episode LIZIZ(long j) {
        Pair<Episode, Long> pair = LIZIZ.get(Long.valueOf(j));
        if (pair == null || System.currentTimeMillis() - pair.getSecond().longValue() >= 3600000) {
            return null;
        }
        return pair.getFirst();
    }

    @Override // X.InterfaceC2306961FBr
    public final void LJ(long j) {
        if (Intrinsics.areEqual(Looper.myLooper(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper())) {
            LIZJ.put(Long.valueOf(j), Boolean.TRUE);
            return;
        }
        throw new RuntimeException("must be calle from main thread.");
    }

    @Override // X.InterfaceC2306961FBr
    public final void LIZLLL(List<? extends Episode> episodeList) {
        Intrinsics.checkNotNullParameter(episodeList, "episodeList");
        if (Intrinsics.areEqual(Looper.myLooper(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper())) {
            for (Episode episode : episodeList) {
                LIZIZ.put(Long.valueOf(episode.getId()), new Pair<>(episode, Long.valueOf(System.currentTimeMillis())));
            }
            return;
        }
        throw new RuntimeException("must be calle from main thread.");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC2306961FBr
    public final <T extends IReplayPreLoadRequest> AbstractC2306981FBt<? extends C2307041FBz> LJFF(T request) {
        AbstractC2306981FBt<? extends C2307041FBz> replayUidRequestHandler;
        Intrinsics.checkNotNullParameter(request, "request");
        Class<?> cls = request.getClass();
        Map<Class<? extends IReplayPreLoadRequest>, AbstractC2306981FBt<? extends C2307041FBz>> map = LIZLLL;
        if (map.containsKey(cls)) {
            return (AbstractC2306981FBt) ((LinkedHashMap) map).get(cls);
        }
        if (Intrinsics.areEqual(cls, EpisodeIdPreloadRequest.class)) {
            replayUidRequestHandler = new AbstractC2306981FBt<EpisodeIdPreloadRequest>(this) { // from class: X.1FC1
                @Override // X.AbstractC2306981FBt
                public final boolean LIZ(IReplayPreLoadRequest request2) {
                    Intrinsics.checkNotNullParameter(request2, "request");
                    return true;
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(this);
                    Intrinsics.checkNotNullParameter(this, "preloadCallback");
                }

                @Override // X.AbstractC2306981FBt
                public final Observable LIZIZ(IReplayPreLoadRequest iReplayPreLoadRequest) {
                    EpisodeIdPreloadRequest request2 = (EpisodeIdPreloadRequest) iReplayPreLoadRequest;
                    Intrinsics.checkNotNullParameter(request2, "request");
                    Episode episodeLIZIZ = this.LIZ.LIZIZ(request2.LIZIZ);
                    if (request2.getConfig().LIZ) {
                        if (this.LIZ.LIZ(request2.LIZIZ)) {
                            return null;
                        }
                    } else if (episodeLIZIZ != null) {
                        return null;
                    }
                    if (request2.getConfig().LIZ && episodeLIZIZ != null) {
                        ReplayVideoInfoApi.EpisodeInfoResponseData episodeInfoResponseData = new ReplayVideoInfoApi.EpisodeInfoResponseData();
                        episodeInfoResponseData.c = CollectionsKt__CollectionsKt.mutableListOf(episodeLIZIZ);
                        return Observable.just(episodeInfoResponseData);
                    }
                    return ((ReplayVideoInfoApi) AnonymousClass0701.LJIILIIL().getService(ReplayVideoInfoApi.class)).preGetEpisode(Long.valueOf(request2.LIZIZ), "pre_load_video_info", null, "", request2.LIZLLL, null, null).map(new AFunctionS481S0100000_50(AFLambdaS357S0000000_5.get$arr$(49), 2));
                }

                @Override // X.AbstractC2306981FBt
                public final ReplayVideoPositionInfo LIZJ(C2307041FBz c2307041FBz, Episode episode) {
                    EpisodeIdPreloadRequest request2 = (EpisodeIdPreloadRequest) c2307041FBz;
                    Intrinsics.checkNotNullParameter(request2, "request");
                    Intrinsics.checkNotNullParameter(episode, "episode");
                    return request2.LIZJ;
                }
            };
        } else if (Intrinsics.areEqual(cls, EpisodeIdListPreloadRequest.class)) {
            replayUidRequestHandler = new AbstractC2306981FBt<EpisodeIdListPreloadRequest>(this) { // from class: X.1FC2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(this);
                    Intrinsics.checkNotNullParameter(this, "preloadCallback");
                }

                @Override // X.AbstractC2306981FBt
                public final boolean LIZ(IReplayPreLoadRequest request2) {
                    Intrinsics.checkNotNullParameter(request2, "request");
                    request2.getClass();
                    throw null;
                }

                @Override // X.AbstractC2306981FBt
                public final Observable LIZIZ(IReplayPreLoadRequest iReplayPreLoadRequest) {
                    C2307041FBz request2 = (C2307041FBz) iReplayPreLoadRequest;
                    Intrinsics.checkNotNullParameter(request2, "request");
                    ArrayList arrayList = new ArrayList();
                    request2.getClass();
                    arrayList.addAll(null);
                    ArrayList arrayList2 = new ArrayList();
                    Iterator it = arrayList.iterator();
                    boolean z = true;
                    while (it.hasNext()) {
                        long jLongValue = ((Number) it.next()).longValue();
                        Episode episodeLIZIZ = this.LIZ.LIZIZ(jLongValue);
                        if (episodeLIZIZ != null) {
                            it.remove();
                            arrayList2.add(episodeLIZIZ);
                            if (z && request2.getConfig().LIZ && !this.LIZ.LIZ(jLongValue)) {
                                z = false;
                            }
                        } else {
                            z = false;
                        }
                    }
                    if (z) {
                        return null;
                    }
                    if (arrayList.isEmpty()) {
                        ReplayVideoInfoApi.EpisodeInfoResponseData episodeInfoResponseData = new ReplayVideoInfoApi.EpisodeInfoResponseData();
                        episodeInfoResponseData.c = arrayList2;
                        return Observable.just(episodeInfoResponseData);
                    }
                    return ((ReplayVideoInfoApi) AnonymousClass0701.LJIILIIL().getService(ReplayVideoInfoApi.class)).preGetEpisode(null, "pre_load_video_info", null, "", null, null, CollectionsKt___CollectionsKt.joinToString$default(arrayList, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null)).map(new AFunctionS481S0100000_50(new ALambdaS889S0100000_5(arrayList2, (List<InteractEntranceCell>) 93), 1));
                }

                @Override // X.AbstractC2306981FBt
                public final ReplayVideoPositionInfo LIZJ(C2307041FBz request2, Episode episode) {
                    Intrinsics.checkNotNullParameter(request2, "request");
                    Intrinsics.checkNotNullParameter(episode, "episode");
                    request2.getClass();
                    return null;
                }
            };
        } else if (Intrinsics.areEqual(cls, UidPreloadRequest.class)) {
            replayUidRequestHandler = new ReplayUidRequestHandler(this);
        } else {
            replayUidRequestHandler = null;
        }
        map.put(cls, replayUidRequestHandler);
        return replayUidRequestHandler;
    }
}
