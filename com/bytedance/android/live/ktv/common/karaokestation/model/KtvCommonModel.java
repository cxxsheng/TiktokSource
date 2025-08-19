package com.bytedance.android.live.ktv.common.karaokestation.model;

import X.AbstractC19783912Ly;
import X.C12M5;
import X.C1637570sbg;
import X.C945080aal;
import Y.AConsumerS93S0100000_5;
import com.bytedance.android.live.api.KtExtFunsKt;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.ktv.common.api.KtvCommonApi;
import com.bytedance.android.live.ktv.common.model.api.GetListenSongListResponse;
import com.bytedance.android.live.ktv.common.model.api.GetSongListResponse;
import com.bytedance.android.live.ktv.common.model.api.GetTabListResponse;
import com.bytedance.android.live.ktv.common.model.api.KtvSearchGuessResponse;
import com.bytedance.android.live.ktv.common.model.api.KtvSearchHotWordsResponse;
import com.bytedance.android.live.ktv.common.model.api.KtvSearchSongsResponse;
import com.bytedance.android.live.ktv.common.model.api.PromptsResult;
import com.bytedance.android.live.network.LiveClient;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS34S0100100_5;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class KtvCommonModel {
    public static final /* synthetic */ int LIZ = 0;

    public final Disposable LIZ(long j, long j2, int i, Function1<? super AbstractC19783912Ly, Unit> successCallback, Function1<? super Throwable, Unit> failCallback) {
        Intrinsics.checkNotNullParameter(successCallback, "successCallback");
        Intrinsics.checkNotNullParameter(failCallback, "failCallback");
        Observable<AbstractC19783912Ly> observableAddFavorite = ((KtvCommonApi) LiveClient.get().getService(KtvCommonApi.class)).addFavorite(j2, i);
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        return observableAddFavorite.compose(new C945080aal()).subscribe(new AConsumerS93S0100000_5((Function1) new ALambdaS34S0100100_5(j, (long) successCallback, (Function1<? super AbstractC19783912Ly, Unit>) 0), 3), new AConsumerS93S0100000_5((Function1) new ALambdaS34S0100100_5(j, (long) failCallback, (Function1<? super AbstractC19783912Ly, Unit>) 1), 3));
    }

    public final Disposable LIZJ(long j, long j2, int i, Function1<? super AbstractC19783912Ly, Unit> successCallback, Function1<? super Throwable, Unit> failCallback) {
        Intrinsics.checkNotNullParameter(successCallback, "successCallback");
        Intrinsics.checkNotNullParameter(failCallback, "failCallback");
        Observable<AbstractC19783912Ly> observableDelFavorite = ((KtvCommonApi) LiveClient.get().getService(KtvCommonApi.class)).delFavorite(j2, i);
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        return observableDelFavorite.compose(new C945080aal()).subscribe(new AConsumerS93S0100000_5((Function1) new ALambdaS34S0100100_5(j, (long) successCallback, (Function1<? super AbstractC19783912Ly, Unit>) 4), 3), new AConsumerS93S0100000_5((Function1) new ALambdaS34S0100100_5(j, (long) failCallback, (Function1<? super AbstractC19783912Ly, Unit>) 5), 3));
    }

    public final Disposable LIZLLL(long j, long j2, int i, Function1<? super C12M5<KtvSearchHotWordsResponse>, Unit> successCallback, Function1<? super Throwable, Unit> failCallback) {
        Observable<C12M5<KtvSearchHotWordsResponse>> hotWords;
        Intrinsics.checkNotNullParameter(successCallback, "successCallback");
        Intrinsics.checkNotNullParameter(failCallback, "failCallback");
        KtvCommonApi ktvCommonApi = (KtvCommonApi) LiveClient.get().getService(KtvCommonApi.class);
        if (ktvCommonApi != null && (hotWords = ktvCommonApi.getHotWords(j2, i)) != null) {
            C1637570sbg c1637570sbg = RxUtil.LIZ;
            Observable<R> observableCompose = hotWords.compose(new C945080aal());
            if (observableCompose != 0) {
                return observableCompose.subscribe(new AConsumerS93S0100000_5((Function1) new ALambdaS34S0100100_5(j, (long) successCallback, (Function1<? super AbstractC19783912Ly, Unit>) 6), 3), new AConsumerS93S0100000_5((Function1) new ALambdaS34S0100100_5(j, (long) failCallback, (Function1<? super AbstractC19783912Ly, Unit>) 7), 3));
            }
            return null;
        }
        return null;
    }

    public final Disposable LJFF(long j, String keyword, long j2, int i, Function1<? super C12M5<KtvSearchGuessResponse>, Unit> successCallback, Function1<? super Throwable, Unit> failCallback) {
        Observable<C12M5<KtvSearchGuessResponse>> searchSug;
        Intrinsics.checkNotNullParameter(keyword, "keyword");
        Intrinsics.checkNotNullParameter(successCallback, "successCallback");
        Intrinsics.checkNotNullParameter(failCallback, "failCallback");
        KtvCommonApi ktvCommonApi = (KtvCommonApi) LiveClient.get().getService(KtvCommonApi.class);
        if (ktvCommonApi != null && (searchSug = ktvCommonApi.getSearchSug(keyword, j2, i)) != null) {
            C1637570sbg c1637570sbg = RxUtil.LIZ;
            Observable<R> observableCompose = searchSug.compose(new C945080aal());
            if (observableCompose != 0) {
                return observableCompose.subscribe(new AConsumerS93S0100000_5((Function1) new ALambdaS34S0100100_5(j, (long) successCallback, (Function1<? super AbstractC19783912Ly, Unit>) 10), 3), new AConsumerS93S0100000_5((Function1) new ALambdaS34S0100100_5(j, (long) failCallback, (Function1<? super AbstractC19783912Ly, Unit>) 11), 3));
            }
            return null;
        }
        return null;
    }

    public final Disposable LJII(long j, long j2, Integer num, int i, Function1<? super C12M5<GetTabListResponse>, Unit> successCallback, Function1<? super Throwable, Unit> failCallback) {
        Observable<C12M5<GetTabListResponse>> tabList;
        Intrinsics.checkNotNullParameter(successCallback, "successCallback");
        Intrinsics.checkNotNullParameter(failCallback, "failCallback");
        KtvCommonApi ktvCommonApi = (KtvCommonApi) LiveClient.get().getService(KtvCommonApi.class);
        if (ktvCommonApi != null && (tabList = ktvCommonApi.getTabList(j2, num, i)) != null) {
            C1637570sbg c1637570sbg = RxUtil.LIZ;
            Observable<R> observableCompose = tabList.compose(new C945080aal());
            if (observableCompose != 0) {
                return observableCompose.subscribe(new AConsumerS93S0100000_5((Function1) new ALambdaS34S0100100_5(j, (long) successCallback, (Function1<? super AbstractC19783912Ly, Unit>) 14), 3), new AConsumerS93S0100000_5((Function1) new ALambdaS34S0100100_5(j, (long) failCallback, (Function1<? super AbstractC19783912Ly, Unit>) 15), 3));
            }
            return null;
        }
        return null;
    }

    public final Disposable LJ(long j, long j2, String wantListenCursor, long j3, String queryId, boolean z, Function1<? super C12M5<GetListenSongListResponse>, Unit> successCallBack, Function1<? super Throwable, Unit> failCallBack) {
        Observable<C12M5<GetListenSongListResponse>> listenSongList;
        Intrinsics.checkNotNullParameter(wantListenCursor, "wantListenCursor");
        Intrinsics.checkNotNullParameter(queryId, "queryId");
        Intrinsics.checkNotNullParameter(successCallBack, "successCallBack");
        Intrinsics.checkNotNullParameter(failCallBack, "failCallBack");
        KtvCommonApi ktvCommonApi = (KtvCommonApi) LiveClient.get().getService(KtvCommonApi.class);
        if (ktvCommonApi != null && (listenSongList = ktvCommonApi.getListenSongList(j2, wantListenCursor, j3, queryId, z)) != null) {
            C1637570sbg c1637570sbg = RxUtil.LIZ;
            Observable<R> observableCompose = listenSongList.compose(new C945080aal());
            if (observableCompose != 0) {
                return observableCompose.subscribe(new AConsumerS93S0100000_5((Function1) new ALambdaS34S0100100_5(j, (long) successCallBack, (Function1<? super AbstractC19783912Ly, Unit>) 8), 3), new AConsumerS93S0100000_5((Function1) new ALambdaS34S0100100_5(j, (long) failCallBack, (Function1<? super AbstractC19783912Ly, Unit>) 9), 3));
            }
            return null;
        }
        return null;
    }

    public final Disposable LJIIIIZZ(int i, long j, long j2, long j3, long j4, String toUserId, Function1 successCallback, Function1 failCallback) {
        Observable<AbstractC19783912Ly> observablePinSong;
        Intrinsics.checkNotNullParameter(toUserId, "toUserId");
        Intrinsics.checkNotNullParameter(successCallback, "successCallback");
        Intrinsics.checkNotNullParameter(failCallback, "failCallback");
        KtvCommonApi ktvCommonApi = (KtvCommonApi) LiveClient.get().getService(KtvCommonApi.class);
        if (ktvCommonApi != null && (observablePinSong = ktvCommonApi.pinSong(j2, j3, j4, KtExtFunsKt.parseLong(toUserId), toUserId, i)) != null) {
            C1637570sbg c1637570sbg = RxUtil.LIZ;
            Observable<R> observableCompose = observablePinSong.compose(new C945080aal());
            if (observableCompose != 0) {
                return observableCompose.subscribe(new AConsumerS93S0100000_5((Function1) new ALambdaS34S0100100_5(j, (long) successCallback, (Function1<? super AbstractC19783912Ly, Unit>) 16), 3), new AConsumerS93S0100000_5((Function1) new ALambdaS34S0100100_5(j, (long) failCallback, (Function1<? super AbstractC19783912Ly, Unit>) 17), 3));
            }
            return null;
        }
        return null;
    }

    public final Disposable LJIIIZ(long j, long j2, long j3, long j4, String toUserId, boolean z, int i, int i2, Function1<? super AbstractC19783912Ly, Unit> successCallback, Function1<? super Throwable, Unit> failCallback) {
        Observable<AbstractC19783912Ly> observableRemoveSong;
        Intrinsics.checkNotNullParameter(toUserId, "toUserId");
        Intrinsics.checkNotNullParameter(successCallback, "successCallback");
        Intrinsics.checkNotNullParameter(failCallback, "failCallback");
        KtvCommonApi ktvCommonApi = (KtvCommonApi) LiveClient.get().getService(KtvCommonApi.class);
        if (ktvCommonApi != null && (observableRemoveSong = ktvCommonApi.removeSong(j2, j3, j4, KtExtFunsKt.parseLong(toUserId), toUserId, z, i, i2)) != null) {
            C1637570sbg c1637570sbg = RxUtil.LIZ;
            Observable<R> observableCompose = observableRemoveSong.compose(new C945080aal());
            if (observableCompose != 0) {
                return observableCompose.subscribe(new AConsumerS93S0100000_5((Function1) new ALambdaS34S0100100_5(j, (long) successCallback, (Function1<? super AbstractC19783912Ly, Unit>) 18), 3), new AConsumerS93S0100000_5((Function1) new ALambdaS34S0100100_5(j, (long) failCallback, (Function1<? super AbstractC19783912Ly, Unit>) 19), 3));
            }
            return null;
        }
        return null;
    }

    public final Disposable LIZIZ(long j, long j2, long j3, long j4, int i, String addSongSource, String artistIds, String coldStartSongSource, String str, Function1<? super C12M5<PromptsResult>, Unit> successCallback, Function1<? super Throwable, Unit> failCallback) {
        Observable<C12M5<PromptsResult>> observableAddSong;
        Intrinsics.checkNotNullParameter(addSongSource, "addSongSource");
        Intrinsics.checkNotNullParameter(artistIds, "artistIds");
        Intrinsics.checkNotNullParameter(coldStartSongSource, "coldStartSongSource");
        Intrinsics.checkNotNullParameter(successCallback, "successCallback");
        Intrinsics.checkNotNullParameter(failCallback, "failCallback");
        KtvCommonApi ktvCommonApi = (KtvCommonApi) LiveClient.get().getService(KtvCommonApi.class);
        if (ktvCommonApi != null && (observableAddSong = ktvCommonApi.addSong(j2, j3, j4, i, addSongSource, artistIds, coldStartSongSource, str)) != null) {
            C1637570sbg c1637570sbg = RxUtil.LIZ;
            Observable<R> observableCompose = observableAddSong.compose(new C945080aal());
            if (observableCompose != 0) {
                return observableCompose.subscribe(new AConsumerS93S0100000_5((Function1) new ALambdaS34S0100100_5(j, (long) successCallback, (Function1<? super AbstractC19783912Ly, Unit>) 2), 3), new AConsumerS93S0100000_5((Function1) new ALambdaS34S0100100_5(j, (long) failCallback, (Function1<? super AbstractC19783912Ly, Unit>) 3), 3));
            }
            return null;
        }
        return null;
    }

    public final Disposable LJI(long j, long j2, String str, int i, int i2, String str2, int i3, long j3, long j4, String str3, Function1<? super C12M5<GetSongListResponse>, Unit> successCallback, Function1<? super Throwable, Unit> failCallback) {
        Observable<C12M5<GetSongListResponse>> songList;
        Intrinsics.checkNotNullParameter(successCallback, "successCallback");
        Intrinsics.checkNotNullParameter(failCallback, "failCallback");
        KtvCommonApi ktvCommonApi = (KtvCommonApi) LiveClient.get().getService(KtvCommonApi.class);
        if (ktvCommonApi != null && (songList = ktvCommonApi.getSongList(j2, str, i, i2, str2, i3, j3, Long.valueOf(j4), str3)) != null) {
            C1637570sbg c1637570sbg = RxUtil.LIZ;
            Observable<R> observableCompose = songList.compose(new C945080aal());
            if (observableCompose != 0) {
                return observableCompose.subscribe(new AConsumerS93S0100000_5((Function1) new ALambdaS34S0100100_5(j, (long) successCallback, (Function1<? super AbstractC19783912Ly, Unit>) 12), 3), new AConsumerS93S0100000_5((Function1) new ALambdaS34S0100100_5(j, (long) failCallback, (Function1<? super AbstractC19783912Ly, Unit>) 13), 3));
            }
            return null;
        }
        return null;
    }

    public final Disposable LJIIJ(long j, String query, String anchorId, long j2, int i, int i2, int i3, String searchId, int i4, String str, Function1<? super C12M5<KtvSearchSongsResponse>, Unit> successCallback, Function1<? super Throwable, Unit> failCallback) {
        Observable<C12M5<KtvSearchSongsResponse>> observableSearchSong;
        Intrinsics.checkNotNullParameter(query, "query");
        Intrinsics.checkNotNullParameter(anchorId, "anchorId");
        Intrinsics.checkNotNullParameter(searchId, "searchId");
        Intrinsics.checkNotNullParameter(successCallback, "successCallback");
        Intrinsics.checkNotNullParameter(failCallback, "failCallback");
        KtvCommonApi ktvCommonApi = (KtvCommonApi) LiveClient.get().getService(KtvCommonApi.class);
        if (ktvCommonApi != null && (observableSearchSong = ktvCommonApi.searchSong(query, KtExtFunsKt.parseLong(anchorId), anchorId, j2, i, i2, i3, searchId, i4, str)) != null) {
            C1637570sbg c1637570sbg = RxUtil.LIZ;
            Observable<R> observableCompose = observableSearchSong.compose(new C945080aal());
            if (observableCompose != 0) {
                return observableCompose.subscribe(new AConsumerS93S0100000_5((Function1) new ALambdaS34S0100100_5(j, (long) successCallback, (Function1<? super AbstractC19783912Ly, Unit>) 20), 3), new AConsumerS93S0100000_5((Function1) new ALambdaS34S0100100_5(j, (long) failCallback, (Function1<? super AbstractC19783912Ly, Unit>) 21), 3));
            }
            return null;
        }
        return null;
    }
}
