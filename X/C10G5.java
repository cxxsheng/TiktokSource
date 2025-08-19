package X;

import X.C1008460cEz;
import X.C10G5;
import X.C19252710Dq;
import X.C19253410Dx;
import Y.ACallableS131S0200000_38;
import Y.AConsumerS125S0100000_38;
import android.os.SystemClock;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.ss.android.constants.CommonConstants;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.favorites.api.AwemeFeedApi;
import com.ss.android.ugc.aweme.favorites.api.FavoritesFolderApi;
import com.ss.android.ugc.aweme.favorites.ui.video.ActionsOnFavoritesVideos;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.FeedItemList;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS922S0100000_38;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10G5, reason: invalid class name */
/* loaded from: classes33.dex */
public final class C10G5 extends AbstractC1023460cdB<Aweme, List<? extends Aweme>> implements C0BMY {
    public final MutableLiveData<ActionsOnFavoritesVideos> a;
    public final MutableLiveData<Integer> b;
    public final MutableLiveData<Map<Integer, Aweme>> c;
    public final MutableLiveData<Integer> d;
    public final NextLiveData<Integer> e;
    public boolean f;
    public long g;
    public int h;
    public Long i;
    public Long j;
    public Disposable k;

    @Override // X.C0G80
    public final boolean checkParams(Object... p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        return true;
    }

    @Override // X.AbstractC1023460cdB
    public final boolean needCheckEmptyForQueryType() {
        return false;
    }

    @Override // X.AbstractC1023460cdB
    public final boolean isHasMore() {
        return this.f;
    }

    @Override // X.AbstractC1023460cdB
    public final List<Aweme> getItems() {
        List<Aweme> list = (List) this.mData;
        if (list == null) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        return list;
    }

    public final void LJIIJJI() {
        if (Intrinsics.areEqual(this.j, this.i)) {
            return;
        }
        Disposable disposable = this.k;
        if (disposable != null && !disposable.isDisposed()) {
            this.mIsLoading = false;
        }
        Disposable disposable2 = this.k;
        if (disposable2 != null) {
            disposable2.dispose();
        }
    }

    @Override // X.C0BMY
    public final boolean Za() {
        Map<Integer, Aweme> value = this.c.getValue();
        if (value == null || value.size() < 50) {
            return false;
        }
        return true;
    }

    @Override // X.C0BMY
    public final List<Aweme> KV() {
        if (this.c.getValue() == null) {
            this.c.setValue(new LinkedHashMap());
        }
        Map<Integer, Aweme> value = this.c.getValue();
        Intrinsics.checkNotNull(value);
        Collection collectionValues = MapsKt__MapsJVMKt.toSortedMap(value).values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        return CollectionsKt___CollectionsKt.toMutableList(collectionValues);
    }

    public C10G5() {
        MutableLiveData<ActionsOnFavoritesVideos> mutableLiveData = new MutableLiveData<>();
        mutableLiveData.setValue(ActionsOnFavoritesVideos.ACTION_NORMAL_DISPLAY);
        this.a = mutableLiveData;
        MutableLiveData<Integer> mutableLiveData2 = new MutableLiveData<>();
        mutableLiveData2.setValue(0);
        this.b = mutableLiveData2;
        this.c = new MutableLiveData<>();
        MutableLiveData<Integer> mutableLiveData3 = new MutableLiveData<>();
        mutableLiveData3.setValue(0);
        this.d = mutableLiveData3;
        NextLiveData<Integer> nextLiveData = new NextLiveData<>();
        nextLiveData.setValue(0);
        this.e = nextLiveData;
        new MutableLiveData().setValue(Boolean.FALSE);
        this.h = 20;
        this.i = 0L;
    }

    @Override // X.AbstractC1023460cdB
    public final void loadMoreList(Object... p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        LJIILIIL(this, this.g);
    }

    @Override // X.AbstractC1023460cdB
    public final void refreshList(Object... p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        LJIILIIL(this, 0L);
    }

    public static List LJIILL(C10G5 c10g5) {
        List<Aweme> listKV = c10g5.KV();
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listKV, 10));
        Iterator<T> it = listKV.iterator();
        while (it.hasNext()) {
            String aid = ((Aweme) it.next()).getAid();
            if (aid == null) {
                aid = "";
            }
            arrayList.add(aid);
        }
        return CollectionsKt___CollectionsKt.reversed(arrayList);
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [T, java.util.List] */
    /* JADX WARN: Type inference failed for: r3v1, types: [T, java.util.Collection, java.util.List] */
    @Override // X.C0G80
    public final void handleData(Object obj) {
        ?? r3 = (List) obj;
        int i = this.mListQueryType;
        if (i != 1) {
            if (i == 4) {
                T t2 = this.mData;
                if (t2 == 0) {
                    this.mData = r3;
                    return;
                } else {
                    if (r3 == 0) {
                        return;
                    }
                    ?? mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) t2);
                    if (!mutableList.addAll(r3)) {
                        return;
                    }
                    this.mData = mutableList;
                    return;
                }
            }
            return;
        }
        this.mData = r3;
    }

    public static void LJIILIIL(final C10G5 c10g5, long j) {
        final boolean z;
        int i;
        final boolean z2;
        int i2 = c10g5.h;
        c10g5.getClass();
        final long jElapsedRealtime = SystemClock.elapsedRealtime();
        long jLongValue = 0;
        if (j != 0) {
            z = true;
        } else {
            z = false;
        }
        ActionsOnFavoritesVideos value = c10g5.a.getValue();
        if (value == null || ((i = C10G9.LIZ[value.ordinal()]) != 1 && i != 2)) {
            C10GE c10geLIZ = C19252910Ds.LIZ();
            c10geLIZ.getClass();
            c10geLIZ.LIZIZ = "favorite_page";
            Long l = c10g5.i;
            c10g5.j = l;
            if (l != null) {
                jLongValue = l.longValue();
            }
            c10g5.k = FavoritesFolderApi.LIZLLL(i2, jLongValue, j).subscribe(new AConsumerS125S0100000_38((Function1) new Function1<FeedItemList, Unit>() { // from class: com.ss.android.ugc.aweme.favorites.viewmodel.FavoritesVideoListViewModel$fetchData$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(FeedItemList feedItemList) {
                    FeedItemList feedItemList2 = feedItemList;
                    C10G5 c10g52 = this.this$0;
                    boolean z3 = true;
                    if (feedItemList2.getHasMore() != 1) {
                        z3 = false;
                    }
                    c10g52.f = z3;
                    this.this$0.g = feedItemList2.getCursor();
                    this.this$0.handleResponse(feedItemList2.getItems());
                    C10G5 c10g53 = this.this$0;
                    long j2 = jElapsedRealtime;
                    boolean z4 = z;
                    c10g53.getClass();
                    C10G5.LJIIZILJ(j2, "folder_detail_video_list", z4);
                    return Unit.INSTANCE;
                }
            }, 57), new AConsumerS125S0100000_38((Function1) new ALambdaS922S0100000_38(c10g5, 332), 57));
            return;
        }
        if (c10g5.a.getValue() == ActionsOnFavoritesVideos.ACTION_ADD_VIDEOS) {
            z2 = true;
        } else {
            z2 = false;
        }
        AwemeFeedApi.LIZ.getClass();
        Object objCreate = RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).create(CommonConstants.LIZIZ).create(AwemeFeedApi.class);
        Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
        AwemeFeedApi awemeFeedApi = (AwemeFeedApi) objCreate;
        Long l2 = c10g5.i;
        if (l2 != null) {
            jLongValue = l2.longValue();
        }
        awemeFeedApi.getAwemeCollection(j, i2, jLongValue, "").subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS125S0100000_38((Function1) new Function1<FeedItemList, Unit>() { // from class: com.ss.android.ugc.aweme.favorites.viewmodel.FavoritesVideoListViewModel$fetchData$ignoreDisposable$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(FeedItemList feedItemList) {
                FeedItemList feedItemList2 = feedItemList;
                if (feedItemList2 != null) {
                    C10G5 c10g52 = this.this$0;
                    c10g52.getClass();
                    C1008460cEz.LIZIZ().LIZ(c10g52.mHandler, new ACallableS131S0200000_38(c10g52, feedItemList2, 0), 0);
                }
                this.this$0.getClass();
                if (feedItemList2 == null) {
                    C19253410Dx.LJ(null, false);
                } else if (feedItemList2.status_code != 0) {
                    C19253410Dx.LJ(C19252710Dq.LIZ(feedItemList2), false);
                } else {
                    C19253410Dx.LJ(null, true);
                }
                if (z2) {
                    C10G5 c10g53 = this.this$0;
                    long j2 = jElapsedRealtime;
                    boolean z3 = z;
                    c10g53.getClass();
                    C10G5.LJIIZILJ(j2, "folder_detail_add_video_list", z3);
                }
                return Unit.INSTANCE;
            }
        }, 57), new AConsumerS125S0100000_38((Function1) new ALambdaS922S0100000_38(c10g5, 333), 57));
    }

    public static void LJIIZILJ(long j, String str, boolean z) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("type", str);
        eventMapBuilderNewBuilder.appendParam("duration", SystemClock.elapsedRealtime() - j);
        eventMapBuilderNewBuilder.appendParam("is_load_more", z ? 1 : 0);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("col_folder_request_quality", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.favorites.viewmodel.FavoritesVideoListViewModel", "com.ss.android.ugc.aweme.favorites.viewmodel.FavoritesVideoListViewModel", "mobRequestDuration", "(JLjava/lang/String;Z)V", "0");
    }

    @Override // X.C0BMY
    public final void pu0(int i, Aweme data, boolean z) {
        Map<Integer, Aweme> value;
        Intrinsics.checkNotNullParameter(data, "data");
        if (this.c.getValue() == null) {
            this.c.setValue(new LinkedHashMap());
        }
        if (z) {
            if (!Za() && (value = this.c.getValue()) != null) {
                value.put(Integer.valueOf(i), data);
                return;
            }
            return;
        }
        Map<Integer, Aweme> value2 = this.c.getValue();
        if (value2 != null) {
            value2.remove(Integer.valueOf(i));
        }
    }
}
