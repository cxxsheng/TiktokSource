package com.bytedance.android.livesdk.chatroom.vs_base.data;

import X.AnonymousClass0701;
import X.C12M5;
import X.C1637570sbg;
import X.C1708306fm;
import X.C941030aUE;
import X.C945080aal;
import X.InterfaceC18373071k;
import X.InterfaceC18377071o;
import Y.AConsumerS91S0100000_3;
import Y.AFunctionS439S0100000_3;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.livesdk.chatroom.vs_base.api.ReplayListApi;
import com.bytedance.android.livesdkapi.depend.model.live.episode.Episode;
import com.bytedance.android.livesdkapi.depend.model.live.episode.EpisodeGroup;
import com.bytedance.android.livesdkapi.depend.model.live.episode.SeasonBasicInfo;
import com.bytedance.android.livesdkapi.depend.model.live.episode.main.IMainEpisode;
import com.bytedance.ies.sdk.widgets.NextLiveData;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS355S0000000_3;
import kotlin.jvm.internal.ALambdaS476S0200000_3;
import kotlin.jvm.internal.ALambdaS887S0100000_3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class ReplayPlayListProvider {
    public final long LIZ;
    public final long LIZIZ;
    public final InterfaceC18373071k LIZJ;
    public final NextLiveData<List<EpisodeGroup>> LIZLLL;
    public long LJ;
    public boolean LJFF;
    public Throwable LJI;
    public final List<EpisodeGroup> LJII;
    public final CompositeDisposable LJIIIIZZ;
    public final NextLiveData<Boolean> LJIIIZ;
    public final NextLiveData<Boolean> LJIIJ;
    public boolean LJIIJJI;

    public final List<Episode> LIZIZ() {
        List<EpisodeGroup> list = this.LJII;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        Iterator<EpisodeGroup> it = list.iterator();
        while (it.hasNext()) {
            List<Episode> listEmptyList = it.next().episodes;
            if (listEmptyList == null) {
                listEmptyList = CollectionsKt__CollectionsKt.emptyList();
            }
            arrayList.add(listEmptyList);
        }
        return CollectionsKt__IterablesKt.flatten(arrayList);
    }

    public final Observable<List<EpisodeGroup>> LIZJ() {
        Observable<C941030aUE<ReplayListApi.ReplayListData>> replayList = ((ReplayListApi) AnonymousClass0701.LJIILIIL().getService(ReplayListApi.class)).getReplayList(this.LIZ, this.LIZIZ);
        if (replayList != null) {
            return replayList.map(new AFunctionS439S0100000_3((Function1) AFLambdaS355S0000000_3.get$arr$(435), 25));
        }
        return null;
    }

    public final void LIZLLL() {
        Observable<List<EpisodeGroup>> observableSubscribeOn;
        Observable<List<EpisodeGroup>> observableObserveOn;
        Disposable disposableSubscribe;
        Observable<List<EpisodeGroup>> observableLIZJ = LIZJ();
        if (observableLIZJ != null && (observableSubscribeOn = observableLIZJ.subscribeOn(Schedulers.io())) != null && (observableObserveOn = observableSubscribeOn.observeOn(AndroidSchedulers.mainThread())) != null && (disposableSubscribe = observableObserveOn.subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS887S0100000_3(this, 663), 443), new AConsumerS91S0100000_3((Function1) new ALambdaS887S0100000_3(this, 664), 443))) != null) {
            RxUtilKt.LIZIZ(disposableSubscribe, this.LJIIIIZZ);
        }
    }

    public final Episode LIZ(long j) {
        EpisodeGroup next;
        List<Episode> listEmptyList;
        Iterator<EpisodeGroup> it = this.LJII.iterator();
        loop0: while (true) {
            if (it.hasNext()) {
                next = it.next();
                List<Episode> list = next.episodes;
                if (list != null && (!(list instanceof Collection) || !list.isEmpty())) {
                    Iterator<T> it2 = list.iterator();
                    while (it2.hasNext()) {
                        if (((Episode) it2.next()).getId() == j) {
                            break loop0;
                        }
                    }
                }
            } else {
                next = null;
                break;
            }
        }
        EpisodeGroup episodeGroup = next;
        if (episodeGroup == null || (listEmptyList = episodeGroup.episodes) == null) {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        if (j <= 0 || listEmptyList.isEmpty()) {
            return null;
        }
        boolean z = false;
        for (Episode episode : listEmptyList) {
            if (!z) {
                if (episode.getId() == j) {
                    z = true;
                }
            } else {
                return episode;
            }
        }
        return listEmptyList.get(0);
    }

    public final void LJFF(Episode episode) throws NumberFormatException {
        long j;
        long j2;
        String strLIZ;
        String strLIZ2;
        Integer seasonType;
        Intrinsics.checkNotNullParameter(episode, "episode");
        Boolean value = this.LJIIIZ.getValue();
        Boolean bool = Boolean.TRUE;
        if (Intrinsics.areEqual(value, bool) || Intrinsics.areEqual(this.LJIIJ.getValue(), bool) || this.LJIIJJI) {
            return;
        }
        this.LJIIIZ.setValue(bool);
        ReplayListApi replayListApi = (ReplayListApi) AnonymousClass0701.LJIILIIL().getService(ReplayListApi.class);
        String str = episode.seasonId;
        if (str != null) {
            j = Long.parseLong(str);
        } else {
            j = 0;
        }
        long id = episode.getId();
        long j3 = this.LJ;
        if (episode.isMatchEpisode()) {
            j2 = 1;
        } else {
            j2 = 2;
        }
        IMainEpisode iMainEpisode = (IMainEpisode) episode.castToOrNull(IMainEpisode.class);
        if (iMainEpisode != null) {
            strLIZ = C1708306fm.LIZ(iMainEpisode);
        } else {
            strLIZ = null;
        }
        IMainEpisode iMainEpisode2 = (IMainEpisode) episode.castToOrNull(IMainEpisode.class);
        if (iMainEpisode2 != null) {
            strLIZ2 = C1708306fm.LIZ(iMainEpisode2);
        } else {
            strLIZ2 = null;
        }
        SeasonBasicInfo seasonBasicInfo = episode.seasonBasicInfo;
        if (seasonBasicInfo != null) {
            seasonType = seasonBasicInfo.getSeasonType();
        } else {
            seasonType = null;
        }
        Observable<C12M5<ReplayListApi.GetMoreReplayListResponse>> morePlayList = replayListApi.getMorePlayList(j, id, false, j3, 10, j2, strLIZ, strLIZ2, seasonType, Long.valueOf(episode.roomId));
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        this.LJIIIIZZ.add(morePlayList.compose(new C945080aal()).subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS887S0100000_3(this, 666), 443), new AConsumerS91S0100000_3((Function1) new ALambdaS887S0100000_3(this, 667), 443)));
    }

    public ReplayPlayListProvider(long j, long j2, InterfaceC18373071k callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.LIZ = j;
        this.LIZIZ = j2;
        this.LIZJ = callback;
        this.LIZLLL = new NextLiveData<>();
        this.LJII = new ArrayList();
        this.LJIIIIZZ = new CompositeDisposable();
        this.LJIIIZ = new NextLiveData<>();
        this.LJIIJ = new NextLiveData<>();
        LIZLLL();
    }

    public final void LJ(long j, long j2, InterfaceC18377071o interfaceC18377071o) {
        Boolean value = this.LJIIIZ.getValue();
        Boolean bool = Boolean.TRUE;
        if (Intrinsics.areEqual(value, bool)) {
            return;
        }
        this.LJIIIZ.setValue(bool);
        Observable<C12M5<ReplayListApi.GetSeriesReplayListResponse>> seriesReplayList = ((ReplayListApi) AnonymousClass0701.LJIILIIL().getService(ReplayListApi.class)).getSeriesReplayList(this.LIZ, j, j2);
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        this.LJIIIIZZ.add(seriesReplayList.compose(new C945080aal()).subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS476S0200000_3(this, interfaceC18377071o, 90), 443), new AConsumerS91S0100000_3((Function1) new ALambdaS887S0100000_3(this, 665), 443)));
    }
}
