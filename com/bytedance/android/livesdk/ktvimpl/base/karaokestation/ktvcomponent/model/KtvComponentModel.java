package com.bytedance.android.livesdk.ktvimpl.base.karaokestation.ktvcomponent.model;

import X.AbstractC19783912Ly;
import X.C12M5;
import X.C1637570sbg;
import X.C945080aal;
import Y.AConsumerS93S0100000_5;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.ktv.common.model.api.WantToSingSongListResponse;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.livesdk.ktvimpl.ktvcomponent.api.KtvComponentApi;
import com.bytedance.android.livesdk.ktvimpl.ktvcomponent.model.GetListenSongListResponse;
import com.bytedance.android.livesdk.ktvimpl.ktvcomponent.model.KtvSongWaitingListResponse;
import com.bytedance.android.livesdk.ktvimpl.multichorus.api.GetMultiChorusWaitingListResponse;
import com.bytedance.android.livesdk.ktvimpl.multichorus.api.MultiChorusApi;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS34S0100100_5;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class KtvComponentModel {
    public static final /* synthetic */ int LIZ = 0;

    public final Disposable LIZ(long j, long j2, long j3, Function1<? super C12M5<Object>, Unit> successCallBack, Function1<? super Throwable, Unit> failCallBack) {
        Observable<C12M5<Object>> observableApplyWantListenSong;
        Intrinsics.checkNotNullParameter(successCallBack, "successCallBack");
        Intrinsics.checkNotNullParameter(failCallBack, "failCallBack");
        KtvComponentApi ktvComponentApi = (KtvComponentApi) LiveClient.get().getService(KtvComponentApi.class);
        if (ktvComponentApi != null && (observableApplyWantListenSong = ktvComponentApi.applyWantListenSong(j2, j3)) != null) {
            C1637570sbg c1637570sbg = RxUtil.LIZ;
            Observable<R> observableCompose = observableApplyWantListenSong.compose(new C945080aal());
            if (observableCompose != 0) {
                return observableCompose.subscribe(new AConsumerS93S0100000_5((Function1) new ALambdaS34S0100100_5(j, (long) successCallBack, (Function1<? super AbstractC19783912Ly, Unit>) 52), 28), new AConsumerS93S0100000_5((Function1) new ALambdaS34S0100100_5(j, (long) failCallBack, (Function1<? super AbstractC19783912Ly, Unit>) 53), 28));
            }
            return null;
        }
        return null;
    }

    public final Disposable LIZIZ(long j, long j2, long j3, Function1 successCallBack, Function1 failCallBack) {
        Observable<C12M5<Object>> observableChooseSong;
        Intrinsics.checkNotNullParameter(successCallBack, "successCallBack");
        Intrinsics.checkNotNullParameter(failCallBack, "failCallBack");
        KtvComponentApi ktvComponentApi = (KtvComponentApi) LiveClient.get().getService(KtvComponentApi.class);
        if (ktvComponentApi != null && (observableChooseSong = ktvComponentApi.chooseSong(j2, j3, 7)) != null) {
            C1637570sbg c1637570sbg = RxUtil.LIZ;
            Observable<R> observableCompose = observableChooseSong.compose(new C945080aal());
            if (observableCompose != 0) {
                return observableCompose.subscribe(new AConsumerS93S0100000_5((Function1) new ALambdaS34S0100100_5(j, (long) successCallBack, (Function1<? super AbstractC19783912Ly, Unit>) 54), 28), new AConsumerS93S0100000_5((Function1) new ALambdaS34S0100100_5(j, (long) failCallBack, (Function1<? super AbstractC19783912Ly, Unit>) 55), 28));
            }
            return null;
        }
        return null;
    }

    public final Disposable LIZLLL(long j, long j2, String waitingUserListCursor, Function1 successCallBack, Function1 failCallBack) {
        Observable<C12M5<GetMultiChorusWaitingListResponse>> multiChorusWaitingList;
        Intrinsics.checkNotNullParameter(waitingUserListCursor, "waitingUserListCursor");
        Intrinsics.checkNotNullParameter(successCallBack, "successCallBack");
        Intrinsics.checkNotNullParameter(failCallBack, "failCallBack");
        MultiChorusApi multiChorusApi = (MultiChorusApi) LiveClient.get().getService(MultiChorusApi.class);
        if (multiChorusApi != null && (multiChorusWaitingList = multiChorusApi.getMultiChorusWaitingList(j2, (int) 50, waitingUserListCursor)) != null) {
            C1637570sbg c1637570sbg = RxUtil.LIZ;
            Observable<R> observableCompose = multiChorusWaitingList.compose(new C945080aal());
            if (observableCompose != 0) {
                return observableCompose.subscribe(new AConsumerS93S0100000_5((Function1) new ALambdaS34S0100100_5(j, (long) successCallBack, (Function1<? super AbstractC19783912Ly, Unit>) 58), 28), new AConsumerS93S0100000_5((Function1) new ALambdaS34S0100100_5(j, (long) failCallBack, (Function1<? super AbstractC19783912Ly, Unit>) 59), 28));
            }
            return null;
        }
        return null;
    }

    public final Disposable LJ(long j, long j2, String waitingUserListCursor, Function1<? super C12M5<KtvSongWaitingListResponse>, Unit> successCallBack, Function1<? super Throwable, Unit> failCallBack) {
        Observable<C12M5<KtvSongWaitingListResponse>> songWaitingList;
        Intrinsics.checkNotNullParameter(waitingUserListCursor, "waitingUserListCursor");
        Intrinsics.checkNotNullParameter(successCallBack, "successCallBack");
        Intrinsics.checkNotNullParameter(failCallBack, "failCallBack");
        KtvComponentApi ktvComponentApi = (KtvComponentApi) LiveClient.get().getService(KtvComponentApi.class);
        if (ktvComponentApi != null && (songWaitingList = ktvComponentApi.getSongWaitingList(j2, waitingUserListCursor)) != null) {
            C1637570sbg c1637570sbg = RxUtil.LIZ;
            Observable<R> observableCompose = songWaitingList.compose(new C945080aal());
            if (observableCompose != 0) {
                return observableCompose.subscribe(new AConsumerS93S0100000_5((Function1) new ALambdaS34S0100100_5(j, (long) successCallBack, (Function1<? super AbstractC19783912Ly, Unit>) 60), 28), new AConsumerS93S0100000_5((Function1) new ALambdaS34S0100100_5(j, (long) failCallBack, (Function1<? super AbstractC19783912Ly, Unit>) 61), 28));
            }
            return null;
        }
        return null;
    }

    public final Disposable LJFF(long j, long j2, long j3, String wantSingCursor, Function1<? super C12M5<WantToSingSongListResponse>, Unit> successCallBack, Function1<? super Throwable, Unit> failCallBack) {
        Observable<C12M5<WantToSingSongListResponse>> wantSingSongList;
        Intrinsics.checkNotNullParameter(wantSingCursor, "wantSingCursor");
        Intrinsics.checkNotNullParameter(successCallBack, "successCallBack");
        Intrinsics.checkNotNullParameter(failCallBack, "failCallBack");
        KtvComponentApi ktvComponentApi = (KtvComponentApi) LiveClient.get().getService(KtvComponentApi.class);
        if (ktvComponentApi != null && (wantSingSongList = ktvComponentApi.getWantSingSongList(j2, j3, wantSingCursor)) != null) {
            C1637570sbg c1637570sbg = RxUtil.LIZ;
            Observable<R> observableCompose = wantSingSongList.compose(new C945080aal());
            if (observableCompose != 0) {
                return observableCompose.subscribe(new AConsumerS93S0100000_5((Function1) new ALambdaS34S0100100_5(j, (long) successCallBack, (Function1<? super AbstractC19783912Ly, Unit>) 62), 28), new AConsumerS93S0100000_5((Function1) new ALambdaS34S0100100_5(j, (long) failCallBack, (Function1<? super AbstractC19783912Ly, Unit>) 63), 28));
            }
            return null;
        }
        return null;
    }

    public final Disposable LIZJ(long j, long j2, String wantListenCursor, long j3, String queryId, boolean z, Function1<? super C12M5<GetListenSongListResponse>, Unit> successCallBack, Function1<? super Throwable, Unit> failCallBack) {
        Observable<C12M5<GetListenSongListResponse>> listenSongList;
        Intrinsics.checkNotNullParameter(wantListenCursor, "wantListenCursor");
        Intrinsics.checkNotNullParameter(queryId, "queryId");
        Intrinsics.checkNotNullParameter(successCallBack, "successCallBack");
        Intrinsics.checkNotNullParameter(failCallBack, "failCallBack");
        KtvComponentApi ktvComponentApi = (KtvComponentApi) LiveClient.get().getService(KtvComponentApi.class);
        if (ktvComponentApi != null && (listenSongList = ktvComponentApi.getListenSongList(j2, wantListenCursor, j3, queryId, z)) != null) {
            C1637570sbg c1637570sbg = RxUtil.LIZ;
            Observable<R> observableCompose = listenSongList.compose(new C945080aal());
            if (observableCompose != 0) {
                return observableCompose.subscribe(new AConsumerS93S0100000_5((Function1) new ALambdaS34S0100100_5(j, (long) successCallBack, (Function1<? super AbstractC19783912Ly, Unit>) 56), 28), new AConsumerS93S0100000_5((Function1) new ALambdaS34S0100100_5(j, (long) failCallBack, (Function1<? super AbstractC19783912Ly, Unit>) 57), 28));
            }
            return null;
        }
        return null;
    }
}
